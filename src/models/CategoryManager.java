package models;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CategoryManager {

    private static LinkedHashMap<String, List<String>> categories;
    private static MongoConnector connector;
    private static BudgetTracker budgetTrackerInstance;

    static {
        connector = new MongoConnector();
        budgetTrackerInstance = new BudgetTracker();
        loadCategoriesFromDatabase();
    }

    private static void loadCategoriesFromDatabase() {
        LinkedHashMap<String, List<String>> loaded = connector.loadCategories();
        if (loaded != null && !loaded.isEmpty()) {
            categories = loaded;
            System.out.println("Categories loaded successfully from database.");
        } else {
            System.out.println("No categories found in database, initializing with default categories.");
            categories = new LinkedHashMap<>();
            categories.put("Spending", new ArrayList<>(Arrays.asList("Groceries", "Dining & Restaurants", "Fast Food",
                    "Gas & Fuel", "Transportation", "Shopping", "Clothing", "Entertainment", "Travel",
                    "Personal Care", "Health & Fitness")));
            categories.put("Household & Bills", new ArrayList<>(Arrays.asList("Rent or Mortgage", "Utilities", "Internet",
                    "Mobile Phone", "Subscriptions", "Insurance")));
            categories.put("Financial", new ArrayList<>(Arrays.asList("Credit Card Payments", "Loan Payments",
                    "Bank Fees", "Interest Charges", "Investments", "Savings Deposits")));
            categories.put("Income", new ArrayList<>(Arrays.asList("Paycheck", "Bonuses", "Refunds", "Government Benefits",
                    "Cash Back")));
            categories.put("Others", new ArrayList<>(Arrays.asList("Gifts & Donations", "Education", "Childcare", "Pets",
                    "Miscellaneous", "Transfers")));
            connector.saveCategories(categories);
        }
    }

    private static void saveCategoriesToDatabase() {
        connector.saveCategories(categories);
    }


    public static LinkedHashMap<String, List<String>> getCategories() {
        return categories;
    }

    public static List<String> getSubCategories(String mainCategory) {
        return categories.getOrDefault(mainCategory, new ArrayList<>());
    }

    public static List<String> getMainCategories() {
        return new ArrayList<>(categories.keySet());
    }

    public static void addMainCategory(String mainCategory) {
        if (!categories.containsKey(mainCategory)) {
            categories.put(mainCategory, new ArrayList<>());
            saveCategoriesToDatabase(); // Save
            System.out.println("Main category '" + mainCategory + "' added.");
        } else {
            System.out.println("Main category '" + mainCategory + "' already exists.");
        }
    }

    public static void addSubCategory(String mainCategory, String subCategory) {
        List<String> subCategoryList = categories.get(mainCategory);

        if (subCategoryList == null) {
            subCategoryList = new ArrayList<>();
            categories.put(mainCategory, subCategoryList);
            System.out.println("Main category '" + mainCategory + "' created for adding subcategory.");
        }

        if (!subCategoryList.contains(subCategory)) {
            subCategoryList.add(subCategory);
            saveCategoriesToDatabase();
            System.out.println("Subcategory '" + subCategory + "' added to '" + mainCategory + "'.");
        } else {
            System.out.println("Subcategory '" + subCategory + "' already exists under '" + mainCategory + "'.");
        }
    }

    public static boolean removeMainCategory(String mainCategory) {
        if (!categories.containsKey(mainCategory)) {
            System.out.println("Main category '" + mainCategory + "' not found.");
            return false;
        }

        if (budgetTrackerInstance.doesMainCategoryHaveTransactions(mainCategory)) {
            System.out.println("Cannot remove main category '" + mainCategory + "' because it has associated transactions.");
            return false;
        }

        categories.remove(mainCategory);
        saveCategoriesToDatabase();
        System.out.println("Main category '" + mainCategory + "' removed.");
        return true;
    }

    public static boolean removeSubCategory(String mainCategory, String subCategory) {
        List<String> subCategoryList = categories.get(mainCategory);
        if (subCategoryList == null) {
            System.out.println("Main category '" + mainCategory + "' not found.");
            return false;
        }

        if (!subCategoryList.contains(subCategory)) {
            System.out.println("Subcategory '" + subCategory + "' not found under '" + mainCategory + "'.");
            return false;
        }

        if (budgetTrackerInstance.doesSubCategoryHaveTransactions(subCategory)) {
            System.out.println("Cannot remove subcategory '" + subCategory + "' because it has associated transactions.");
            return false;
        }

        if (subCategoryList.remove(subCategory)) {
            saveCategoriesToDatabase();
            System.out.println("Subcategory '" + subCategory + "' removed from '" + mainCategory + "'.");
            return true;
        }
        return false;
    }
}