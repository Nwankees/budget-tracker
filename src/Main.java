import java.util.*;

import models.BudgetTracker;
import models.Transaction;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        //MAIN IS NOW BudgetTrackerUI.java
        //models.MongoConnector connector = new models.MongoConnector();
//        Transaction[] transactions;
//        // Setup: Categories map
//        LinkedHashMap<String, ArrayList<String>> categories = new LinkedHashMap<>();
//        categories.put("Spending", new ArrayList<>(Arrays.asList("Groceries", "Dining & Restaurants", "Fast Food",
//                "Gas & Fuel", "Transportation", "Shopping", "Clothing", "Entertainment", "Travel",
//                "Personal Care", "Health & Fitness")));
//        categories.put("Household & Bills", new ArrayList<>(Arrays.asList("Rent or Mortgage", "Utilities", "Internet",
//                "Mobile Phone", "Subscriptions", "Insurance")));
//        categories.put("Financial", new ArrayList<>(Arrays.asList("Credit Card Payments", "Loan Payments",
//                "Bank Fees", "Interest Charges", "Investments", "Savings Deposits")));
//        categories.put("Income", new ArrayList<>(Arrays.asList("Paycheck", "Bonuses", "Refunds", "Government Benefits",
//                "Cash Back")));
//        categories.put("Others", new ArrayList<>(Arrays.asList("Gifts & Donations", "Education", "Childcare", "Pets",
//                "Miscellaneous", "Transfers")));
//
//        Scanner scanner = new Scanner(System.in);
//
//        //main category
//        String mainCategory = "";
//        while (true) {
//            System.out.println("Choose a main category: " + categories.keySet());
//            mainCategory = scanner.nextLine().trim();
//            if (categories.containsKey(mainCategory)) {
//                break;
//            }
//            System.out.println("You typed an invalid main category. Try again.");
//        }
//
//        //sub-category
//        String subCategory = "";
//        while (true) {
//            System.out.println("Choose a sub-category from: " + categories.get(mainCategory));
//            subCategory = scanner.nextLine().trim();
//            if (categories.get(mainCategory).contains(subCategory)) {
//                break;
//            }
//            System.out.println("You typed an invalid sub category. Try again.");
//        }
//
//        //description
//        System.out.print("Enter a description. Max is  40 characters): ");
//        String desc = scanner.nextLine().trim();
//
//        System.out.println("Enter a date(leave empty is it's today's date) in the format: YYYY-MM-DD.");
//        String date = scanner.nextLine().trim();
//
//
//        Transaction transaction1 = new Transaction();
//        transaction1.setCategory(mainCategory, subCategory);
//        transaction1.setDescription(desc);
//        transaction1.setDate(date);
//
//        System.out.println("\nmodels.Transaction Recorded:");
//        System.out.println("Category: " + Arrays.toString(transaction1.getCategory()));
//        System.out.println("Description: " + transaction1.getDescription());
//
//        BudgetTracker budgetTracker = new BudgetTracker();
//        budgetTracker.addTransaction(transaction1);
//        double balance = budgetTracker.currentBalance();
//        System.out.println(balance);
//        budgetTracker.saveToDatabase();
//        ArrayList<Transaction> transactionsALL = budgetTracker.loadFromDatabase();
//        System.out.println(transactionsALL);
    }
}

//class models.MongoConnector {
//    private MongoCollection<Document> transactionCollections;
//    private MongoCollection<Document> budgetAmountsCollection;
//
//    models.MongoConnector() {
//        MongoClient client = MongoClients.create("mongodb://localhost:27017/");
//        MongoDatabase db = client.getDatabase("budget_tracker");
//        transactionCollections = db.getCollection("transactions");
//        budgetAmountsCollection = db.getCollection("budget amounts");
//    }
//
//    public void saveBudgetAmounts(double totalBudget, double remainingBudget) {
//        Document amountsDoc = new Document();
//        amountsDoc.append("totalBudget", totalBudget);
//        amountsDoc.append("remainingBudget", remainingBudget);
//        System.out.println("Budget Values Updated!");
//    }
//
//    public double[] getBudgetAmounts() {
//        double[] amounts = new double[2];
//        Document latestDoc = budgetAmountsCollection.find().sort(Sorts.descending("_id")).first();
//        if (latestDoc == null) {
//            return null;
//        }
//        double totalBudget = latestDoc.getDouble("totalBudget");
//        double remainingBudget = latestDoc.getDouble("remainingBudget");
//        amounts[0] = totalBudget;
//        amounts[1] = remainingBudget;
//        return amounts;
//    }
//
//    public void mongoSaveTransaction(ArrayList<models.Transaction> transactionArrayList) {
//        for (models.Transaction transaction : transactionArrayList) {
//            Document transactionDoc = new Document();
//
//            double transactionAmount = transaction.getAmount();
//            String transactionDesc = transaction.getDescription();
//            String[] transactionCategory = transaction.getCategory();
//            String transactionDate = transaction.getDate();
//
//            transactionDoc.append("date" , transactionDate)
//                    .append("amount" , transactionAmount)
//                    .append("description" , transactionDesc)
//                    .append("mainCategory" , transactionCategory[0])
//                    .append("subCategory" , transactionCategory[1]);
//
//            transactionCollections.insertOne(transactionDoc);
//            System.out.println("models.Transaction Saved");
//        }
//    }
//
//    public ArrayList<models.Transaction> mongoLoadTransaction() {
//        ArrayList<models.Transaction> transactions = new ArrayList<>();
//        FindIterable<Document> results = transactionCollections.find();
//
//        for (Document document : results) {
//            models.Transaction transaction = new models.Transaction();
//            transaction.setDate(document.getString("date"));
//            transaction.setAmount(document.getDouble("amount"));
//            transaction.setDescription(document.getString("description"));
//            transaction.setCategory(document.getString("mainCategory"), document.getString("subCategory") );
//
//            transactions.add(transaction);
//            System.out.println("Loaded models.Transaction: " + transaction);
//        }
//        System.out.println("Loaded All Transactions.");
//        return transactions;
//    }
//}

