package application;

import controllers.*;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class BudgetTrackerUI extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    private static Stage mainStage;
    private static Scene scene;
    private static Scene categoriesScene;
    private static Scene transactionsScene;
    private static Scene newTransactionScene;
    private static Scene expensesScene;
    private static Scene incomeScene;
    private static Scene pieChartsScene;
    private static Scene lineGraphChartScene;
    private static Scene settingsScene;
    private static Scene addSubCategoryScene;
    private static Scene addMainCategoryScene;
    private static BudgetTrackerController mainController;
    private static CategoriesController categoriesController;
    private static TransactionsController transactionsController;
    private static NewTransactionController newTransactionController;
    private static ExpensesController expensesController;
    private static IncomeController incomeController;
    private static PieChartsController pieChartsController;
    private static LineGraphChartController lineGraphChartController;
    private static SettingsController settingsController;
    private static AddMainCategoryController addMainCategoryController;
    private static AddSubCategoryController addSubCategoryController;

    @Override
    public void start(Stage stage) throws Exception {
        try {
            mainStage = stage;
            //FXML Loaders
            FXMLLoader rootLoader = new FXMLLoader(getClass().getResource("/layout.fxml"));
            Parent root = rootLoader.load();
            mainController = rootLoader.getController();
            FXMLLoader categoriesLoader = new FXMLLoader(getClass().getResource("/categories.fxml"));
            FXMLLoader transactionsLoader = new FXMLLoader(getClass().getResource("/transactions.fxml"));
            FXMLLoader newTransactionLoader = new FXMLLoader(getClass().getResource("/newTransaction.fxml"));
            FXMLLoader expensesLoader = new FXMLLoader(getClass().getResource("/expenses.fxml"));
            FXMLLoader incomeLoader = new FXMLLoader(getClass().getResource("/income.fxml"));
            FXMLLoader pieChartsLoader = new FXMLLoader(getClass().getResource("/pieCharts.fxml"));
            FXMLLoader lineGraphChartLoader = new FXMLLoader(getClass().getResource("/lineGraphChart.fxml"));
            FXMLLoader settingsLoader = new FXMLLoader(getClass().getResource("/settings.fxml"));
            FXMLLoader addMainCategoryLoader = new FXMLLoader(getClass().getResource("/addMainCategory.fxml"));
            FXMLLoader addSubCategoryLoader = new FXMLLoader(getClass().getResource("/addSubCategory.fxml"));

            //Roots

            Parent categoriesRoot = categoriesLoader.load();
            Parent transactionsRoot = transactionsLoader.load();
            Parent newTransactionRoot = newTransactionLoader.load();
            Parent expensesRoot = expensesLoader.load();
            Parent incomeRoot = incomeLoader.load();
            Parent pieChartsRoot = pieChartsLoader.load();
            Parent lineGraphChartRoot = lineGraphChartLoader.load();
            Parent settingsRoot = settingsLoader.load();
            Parent addMainCategoryRoot = addMainCategoryLoader.load();
            Parent addSubCategoryRoot = addSubCategoryLoader.load();

            //Controllers

            categoriesController = categoriesLoader.getController();
            transactionsController = transactionsLoader.getController();
            newTransactionController = newTransactionLoader.getController();
            expensesController = expensesLoader.getController();
            incomeController = incomeLoader.getController();
            pieChartsController = pieChartsLoader.getController();
            lineGraphChartController = lineGraphChartLoader.getController();
            settingsController = settingsLoader.getController();
            addMainCategoryController = addMainCategoryLoader.getController();
            addSubCategoryController = addSubCategoryLoader.getController();
            //pieChartsController.setMainController(mainController);


            //Scene
            scene = new Scene(root);
            categoriesScene = new Scene(categoriesRoot);
//            transactionsScene = new Scene(transactionsRoot);
            newTransactionScene = new Scene(newTransactionRoot);
            expensesScene = new Scene(expensesRoot);
            incomeScene = new Scene(incomeRoot);
            pieChartsScene = new Scene(pieChartsRoot);
            lineGraphChartScene = new Scene(lineGraphChartRoot);
            settingsScene = new Scene(settingsRoot);
            addMainCategoryScene = new Scene(addMainCategoryRoot);
            addSubCategoryScene = new Scene(addSubCategoryRoot);


            String css = this.getClass().getResource("/styles.css").toExternalForm();
            scene.getStylesheets().add(css);
            mainStage.setScene(scene);
            mainStage.setTitle("Budget Tracker");
            mainStage.setResizable(false);
            mainStage.show();
            System.out.println(getMainController());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void switchToHomeScene() {
        try {
            FXMLLoader rootLoader = new FXMLLoader(BudgetTrackerUI.class.getResource("/layout.fxml"));
            Parent root = rootLoader.load();

            BudgetTrackerController rootController = rootLoader.getController();

            Scene newScene = new Scene(root);
            mainStage.setScene(newScene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void switchToCategoriesScene() {
        if (categoriesController != null) {
            categoriesController.refreshTable();
        }
        mainStage.setScene(categoriesScene);
    }

    public static void switchToTransactionsScene() {
        try {
            FXMLLoader loader = new FXMLLoader(BudgetTrackerUI.class.getResource("/transactions.fxml"));
            Parent transactionsRoot = loader.load();

            transactionsController = loader.getController();

            Scene newScene = new Scene(transactionsRoot);
            mainStage.setScene(newScene);


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void switchToNewTransactionScene() {
        if (newTransactionController != null) {
            newTransactionController.refreshPage();
        }
        mainStage.setScene(newTransactionScene);
    }

    public static void switchToExpensesScene() {
        mainStage.setScene(expensesScene);
    }

    public static ExpensesController getExpensesController() {
        return expensesController;
    }

    public static void switchToIncomeScene() {
        mainStage.setScene(incomeScene);
    }

    public static IncomeController getIncomeController() {
        return incomeController;
    }

    public static void switchToPieChartsScene() {
        if (pieChartsController != null) {
            pieChartsController.refreshPieCharts();
        }
        mainStage.setScene(pieChartsScene);
    }

    public static void switchToLineGraphChartScene() {
        mainStage.setScene(lineGraphChartScene);
    }

    public static PieChartsController getPieChartsController() {
        return pieChartsController;
    }

    public static BudgetTrackerController getMainController() {
        return mainController;
    }

    public static LineGraphChartController getLineGraphChartController() {
        return lineGraphChartController;
    }

    public static void switchToSettingsScene() {
        mainStage.setScene(settingsScene);
    }

    public static void switchToAddMainCategoryScene() {
        mainStage.setScene(addMainCategoryScene);
    }

    public static void switchToAddSubCategoryScene() {
        if (addSubCategoryController != null) {
            addSubCategoryController.refreshComboBoxes();
        }
        mainStage.setScene(addSubCategoryScene);
    }

    public static TransactionsController getTransactionsController() {
        return transactionsController;
    }
}