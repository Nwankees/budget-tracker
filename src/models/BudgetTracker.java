package models;

import com.mongodb.client.FindIterable;
import org.bson.Document;

import java.time.LocalDate;
import java.util.ArrayList;

public class BudgetTracker {
    public MongoConnector getConnector() {
        return connector;
    }

    private final MongoConnector connector = new MongoConnector();
    private final ArrayList<Transaction> transactionsList = new ArrayList<>();
    private double totalBudget;
    private double remainingBudget;

    public double getTotalBudget() {
        Document budgetDoc = connector.getBudgetDocument();
        if (budgetDoc != null && budgetDoc.containsKey("totalBudget")) {
            this.totalBudget = budgetDoc.getDouble("totalBudget");
            return this.totalBudget;
        }
        return 0.0;
    }

    public double getRemainingBudget() {
        Document budgetDoc = connector.getBudgetDocument();
        if (budgetDoc != null && budgetDoc.containsKey("remainingBudget")) {
            this.remainingBudget = budgetDoc.getDouble("remainingBudget");
            return this.remainingBudget;
        }
        return 0.0;
    }

    public LocalDate getBudgetSetDate() {
        Document budgetDoc = connector.getBudgetDocument();
        if (budgetDoc != null && budgetDoc.containsKey("budgetSetDate")) {
            String dateString = budgetDoc.getString("budgetSetDate");
            if (dateString != null && !dateString.isEmpty()) {
                return LocalDate.parse(dateString);
            }
        }
        return null;
    }

    public void setTotalBudget(double budgetAmount) {
        this.totalBudget = budgetAmount;
        this.remainingBudget = budgetAmount;
        connector.saveBudgetAmounts(this.totalBudget, this.remainingBudget, LocalDate.now().toString());
    }

    public void updateRemainingBudget(double amount, String mainCategory) {
        getTotalBudget();
        getRemainingBudget();

        if ("Income".equalsIgnoreCase(mainCategory)) {
            this.remainingBudget += amount;
        } else {
            this.remainingBudget -= amount;
        }

        LocalDate budgetDate = getBudgetSetDate();
        String dateString = (budgetDate != null) ? budgetDate.toString() : LocalDate.now().toString();
        connector.saveBudgetAmounts(this.totalBudget, this.remainingBudget, dateString);
    }

    public void addTransaction(Transaction transaction) {
        transactionsList.add(transaction);
    }

    public ArrayList<Transaction> getRecentTransactions() {
        return connector.getRecentTransactionDocuments();
    }

    public ArrayList<Transaction> getAllTransactions() {
        return connector.getAllTransactions();
    }

    public ArrayList<Transaction> getAllTransactions(int year, int month) {
        return connector.getAllTransactions(year, month);
    }

    public void saveToDatabase() {
        connector.mongoSaveTransaction(transactionsList);
    }

    public double mainCategoryAmountSum(String mainCategoryValue) {
        FindIterable<Document> results = connector.transactionsQueryResult("mainCategory", mainCategoryValue);
        double sum = 0;
        if (results != null) {
            for (Document document : results) {
                sum += document.getDouble("amount");
            }
        }
        return sum;
    }

    public double mainCategoryAmountSum(String mainCategoryValue, int year, int month) {
        FindIterable<Document> results = connector.transactionsQueryResult("mainCategory", mainCategoryValue, year, month);
        double sum = 0;
        if (results != null) {
            for (Document document : results) {
                sum += document.getDouble("amount");
            }
        }
        return sum;
    }

    public double subCategoryAmountSum(String subCategoryValue) {
        FindIterable<Document> results = connector.transactionsQueryResult("subCategory", subCategoryValue);
        double sum = 0;
        if (results != null) {
            for (Document document : results) {
                sum += document.getDouble("amount");
            }
        }
        return sum;
    }

    public double subCategoryAmountSum(String subCategoryValue, int year, int month) {
        FindIterable<Document> results = connector.transactionsQueryResult("subCategory", subCategoryValue, year, month);
        double sum = 0;
        if (results != null) {
            for (Document document : results) {
                sum += document.getDouble("amount");
            }
        }
        return sum;
    }

    public boolean doesMainCategoryHaveTransactions(String mainCategory) {
        return connector.hasTransactionsForField("mainCategory", mainCategory);
    }

    public boolean doesSubCategoryHaveTransactions(String subCategory) {
        return connector.hasTransactionsForField("subCategory", subCategory);
    }
}