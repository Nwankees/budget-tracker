package controllers;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.util.Duration;
import models.BudgetTracker;
import models.Settings;
import models.Transaction;

import java.time.LocalDate;
import java.util.ArrayList;

public class BudgetTrackerController {

    @FXML private TableView<Transaction> recentTransactionsTable;
    @FXML private TableColumn<Transaction, String> dateColumn;
    @FXML private TableColumn<Transaction, Double> amountColumn;
    @FXML private TableColumn<Transaction, String> descriptionColumn;
    @FXML private Label remainingBudgetLabel;
    @FXML private Label totalBudgetLabel;
    @FXML private ImageView infoImage;
    @FXML private HBox setBudgetBox;
    @FXML private TextField budgetField;
    @FXML private Label newMonthLabel;

    private BudgetTracker budgetTracker = new BudgetTracker();
    private Timeline flashingTimeline;

    public BudgetTracker getBudgetTracker() {
        return this.budgetTracker;
    }

    @FXML
    public void initialize() {
        setupTable();
        setupBudgetDisplay();
        Tooltip tooltip = new Tooltip("Unspent Budget color changes based on amount remaining.");
        tooltip.setShowDelay(Duration.millis(100));
        Tooltip.install(infoImage, tooltip);
    }

    private void setupBudgetDisplay() {
        LocalDate today = LocalDate.now();
        LocalDate budgetSetDate = budgetTracker.getBudgetSetDate();

        newMonthLabel.setVisible(false);

        if (budgetSetDate == null) {
            showBudgetInput();
            totalBudgetLabel.setText("$0.00");
            remainingBudgetLabel.setText("$0.00");
        } else if (budgetSetDate.getYear() < today.getYear() ||
                (budgetSetDate.getYear() == today.getYear() && budgetSetDate.getMonthValue() < today.getMonthValue())) {
            newMonthLabel.setText("It's a new month! Please set a new budget.");
            newMonthLabel.setVisible(true);
            showBudgetInput();
            totalBudgetLabel.setText("$" + String.format("%.2f", budgetTracker.getTotalBudget()));
            remainingBudgetLabel.setText("$" + String.format("%.2f", budgetTracker.getRemainingBudget()));
        } else {
            totalBudgetLabel.setText("$" + String.format("%.2f", budgetTracker.getTotalBudget()));
            updateRemainingBudgetDisplay();
            showBudgetLabel();
        }
    }

    @FXML
    private void handleSetBudget() {
        try {
            double budgetAmount = Double.parseDouble(budgetField.getText().trim());
            if (budgetAmount <= 0) return;

            budgetTracker.setTotalBudget(budgetAmount);

            totalBudgetLabel.setText("$" + String.format("%.2f", budgetAmount));
            updateRemainingBudgetDisplay();
            showBudgetLabel();
            newMonthLabel.setVisible(false);

        } catch (NumberFormatException e) {
            System.err.println("Invalid number format for budget.");
        }
    }

    private void showBudgetLabel() {
        totalBudgetLabel.setVisible(true);
        totalBudgetLabel.setManaged(true);
        setBudgetBox.setVisible(false);
        setBudgetBox.setManaged(false);
    }

    private void showBudgetInput() {
        totalBudgetLabel.setVisible(false);
        totalBudgetLabel.setManaged(false);
        setBudgetBox.setVisible(true);
        setBudgetBox.setManaged(true);
    }

    public void updateRemainingBudgetDisplay() {
        double remaining = budgetTracker.getRemainingBudget();
        remainingBudgetLabel.setText("$" + String.format("%.2f", remaining));
        updateFlashingBehavior();
    }

    private void setupTable() {
        ArrayList<Transaction> recentTransactions = budgetTracker.getRecentTransactions();
        ObservableList<Transaction> transactionsList = FXCollections.observableArrayList(recentTransactions);
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        amountColumn.setCellValueFactory(new PropertyValueFactory<>("amount"));
        descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("description"));
        amountColumn.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(Double amount, boolean empty) {
                super.updateItem(amount, empty);
                if (empty || amount == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText("$" + String.format("%.2f", amount));
                    Transaction transaction = getTableView().getItems().get(getIndex());
                    if ("Income".equalsIgnoreCase(transaction.getMainCategory())) {
                        setStyle("-fx-text-fill: #33cc33;");
                    } else {
                        setStyle("-fx-text-fill: #ff4d4d;");
                    }
                }
            }
        });
        recentTransactionsTable.setItems(transactionsList);
    }

    private void updateFlashingBehavior() {
        if (flashingTimeline != null) {
            flashingTimeline.stop();
        }
        double totalBudget = budgetTracker.getTotalBudget();
        double remainingBudget = budgetTracker.getRemainingBudget();
        if (totalBudget == 0) {
            remainingBudgetLabel.setTextFill(Color.WHITE);
            return;
        }
        String flashingSetting = Settings.getInstance().getFlashingEffect();
        if ("On".equals(flashingSetting)) {
            flashingTimeline = new Timeline();
            flashingTimeline.setCycleCount(Timeline.INDEFINITE);
            if (remainingBudget < (0.5 * totalBudget)) {
                flashingTimeline.getKeyFrames().addAll(
                        new KeyFrame(Duration.seconds(0.4), e -> remainingBudgetLabel.setTextFill(Color.WHITE)),
                        new KeyFrame(Duration.seconds(0.8), e -> remainingBudgetLabel.setTextFill(Color.RED)));
            } else if (remainingBudget < (0.75 * totalBudget)) {
                flashingTimeline.getKeyFrames().addAll(
                        new KeyFrame(Duration.seconds(0.5), e -> remainingBudgetLabel.setTextFill(Color.WHITE)),
                        new KeyFrame(Duration.seconds(1.0), e -> remainingBudgetLabel.setTextFill(Color.ORANGE)));
            } else {
                remainingBudgetLabel.setTextFill(Color.web("#33cc33"));
                return;
            }
            flashingTimeline.play();
        } else {
            if (remainingBudget < (0.5 * totalBudget)) {
                remainingBudgetLabel.setTextFill(Color.RED);
            } else if (remainingBudget < (0.75 * totalBudget)) {
                remainingBudgetLabel.setTextFill(Color.ORANGE);
            } else {
                remainingBudgetLabel.setTextFill(Color.web("#33cc33"));
            }
        }
    }
}