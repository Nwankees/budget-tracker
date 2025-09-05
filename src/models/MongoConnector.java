package models;

import com.mongodb.client.*;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import com.mongodb.client.model.UpdateOptions;
import org.bson.Document;
import org.bson.conversions.Bson;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.mongodb.client.model.Filters.eq;

class MongoConnector {
    private MongoCollection<Document> transactionCollections;
    private MongoCollection<Document> budgetAmountsCollection;
    private MongoCollection<Document> settingsCollection;
    private MongoCollection<Document> categoriesCollection;

    MongoConnector() {
        MongoClient client = MongoClients.create("mongodb://localhost:27017/");
        MongoDatabase db = client.getDatabase("budget_tracker");
        transactionCollections = db.getCollection("transactions");
        budgetAmountsCollection = db.getCollection("budget amounts");
        settingsCollection = db.getCollection("settings");
        categoriesCollection = db.getCollection("categories");
    }

    public void saveBudgetAmounts(double totalBudget, double remainingBudget, String dateString) {
        Document filter = new Document("_id", "user_budget");
        Document update = new Document("$set",
                new Document("totalBudget", totalBudget)
                        .append("remainingBudget", remainingBudget)
                        .append("budgetSetDate", dateString)
        );
        UpdateOptions options = new UpdateOptions().upsert(true);
        budgetAmountsCollection.updateOne(filter, update, options);
        System.out.println("Budget Values Updated!");
    }

    public Document getBudgetDocument() {
        return budgetAmountsCollection.find(eq("_id", "user_budget")).first();
    }

    public void mongoSaveTransaction(ArrayList<Transaction> transactionArrayList) {
        for (Transaction transaction : transactionArrayList) {
            Document transactionDoc = new Document();
            double transactionAmount = transaction.getAmount();
            String transactionDesc = transaction.getDescription();
            String[] transactionCategory = transaction.getCategory();
            String transactionDate = transaction.getDate();
            transactionDoc.append("date", transactionDate)
                    .append("amount", transactionAmount)
                    .append("description", transactionDesc)
                    .append("mainCategory", transactionCategory[0])
                    .append("subCategory", transactionCategory[1]);
            transactionCollections.insertOne(transactionDoc);
            System.out.println("Transaction Saved");
        }
    }

    public ArrayList<Transaction> mongoLoadTransaction() {
        ArrayList<Transaction> transactions = new ArrayList<>();
        FindIterable<Document> results = transactionCollections.find();
        for (Document document : results) {
            Transaction transaction = new Transaction();
            transaction.setDate(document.getString("date"));
            transaction.setAmount(document.getDouble("amount"));
            transaction.setDescription(document.getString("description"));
            transaction.setCategory(document.getString("mainCategory"), document.getString("subCategory"));
            transactions.add(transaction);
        }
        return transactions;
    }

    public ArrayList<Transaction> getRecentTransactionDocuments() {
        ArrayList<Transaction> recentTransactions = new ArrayList<>();
        FindIterable<Document> transactionDocument = transactionCollections.find()
                .sort(Sorts.descending("_id"))
                .limit(6);
        for (Document document : transactionDocument) {
            Transaction tempTransaction = new Transaction();
            tempTransaction.setDate(document.getString("date"));
            tempTransaction.setAmount(document.getDouble("amount"));
            tempTransaction.setDescription(document.getString("description"));
            tempTransaction.setCategory(document.getString("mainCategory"), document.getString("subCategory"));
            recentTransactions.add(tempTransaction);
        }
        return recentTransactions;
    }

    public ArrayList<Transaction> getAllTransactions() {
        ArrayList<Transaction> allTransactions = new ArrayList<>();
        FindIterable<Document> transactionDocument = transactionCollections.find().sort(Sorts.descending("_id"));
        for (Document document : transactionDocument) {
            Transaction tempTransaction = new Transaction();
            tempTransaction.setDate(document.getString("date"));
            tempTransaction.setAmount(document.getDouble("amount"));
            tempTransaction.setDescription(document.getString("description"));
            tempTransaction.setCategory(document.getString("mainCategory"), document.getString("subCategory"));
            allTransactions.add(tempTransaction);
        }
        return allTransactions;
    }

    public ArrayList<Transaction> getAllTransactions(int year, int month) {
        ArrayList<Transaction> allTransactions = new ArrayList<>();
        String monthStr = String.format("%02d", month);
        String regex = String.format("^%d-%s-.*", year, monthStr);
        Bson dateFilter = Filters.regex("date", regex);
        FindIterable<Document> transactionDocument = transactionCollections.find(dateFilter).sort(Sorts.descending("_id"));
        for (Document document : transactionDocument) {
            Transaction tempTransaction = new Transaction();
            tempTransaction.setDate(document.getString("date"));
            tempTransaction.setAmount(document.getDouble("amount"));
            tempTransaction.setDescription(document.getString("description"));
            tempTransaction.setCategory(document.getString("mainCategory"), document.getString("subCategory"));
            allTransactions.add(tempTransaction);
        }
        return allTransactions;
    }

    public FindIterable<Document> transactionsQueryResult(String fieldToFind, String valueToFind) {
        return transactionCollections.find(eq(fieldToFind, valueToFind));
    }

    public FindIterable<Document> transactionsQueryResult(String fieldToFind, String valueToFind, int year, int month) {
        String monthStr = String.format("%02d", month);
        String regex = String.format("^%d-%s-.*", year, monthStr);
        Bson dateFilter = Filters.regex("date", regex);
        Bson categoryFilter = eq(fieldToFind, valueToFind);
        Bson combinedFilter = Filters.and(dateFilter, categoryFilter);
        return transactionCollections.find(combinedFilter);
    }

    public void saveSettings(Map<String, Object> settingsToSave) {
        Document filter = new Document("_id", "app_settings");
        Document update = new Document("$set", new Document(settingsToSave));
        UpdateOptions options = new UpdateOptions().upsert(true);
        settingsCollection.updateOne(filter, update, options);
    }

    public Document getSettings() {
        return settingsCollection.find(eq("_id", "app_settings")).first();
    }

    public void saveCategories(LinkedHashMap<String, List<String>> categoriesToSave) {
        Document categoriesDoc = new Document("_id", "app_categories");
        Document categoryMapDoc = new Document();
        for (Map.Entry<String, List<String>> entry : categoriesToSave.entrySet()) {
            categoryMapDoc.append(entry.getKey(), entry.getValue());
        }
        categoriesDoc.append("data", categoryMapDoc);
        UpdateOptions options = new UpdateOptions().upsert(true);
        categoriesCollection.updateOne(new Document("_id", "app_categories"), new Document("$set", categoriesDoc), options);
    }

    public LinkedHashMap<String, List<String>> loadCategories() {
        Document categoriesDoc = categoriesCollection.find(eq("_id", "app_categories")).first();
        if (categoriesDoc == null || !categoriesDoc.containsKey("data")) {
            return null;
        }
        Document categoryMapDoc = (Document) categoriesDoc.get("data");
        LinkedHashMap<String, List<String>> loadedCategories = new LinkedHashMap<>();
        for (String mainCategory : categoryMapDoc.keySet()) {
            List<String> subCategories = (List<String>) categoryMapDoc.get(mainCategory);
            loadedCategories.put(mainCategory, subCategories);
        }
        return loadedCategories;
    }

    public boolean hasTransactionsForField(String fieldName, String value) {
        return transactionCollections.find(eq(fieldName, value)).limit(1).first() != null;
    }
}