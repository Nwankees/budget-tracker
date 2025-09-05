package controllers;

import application.BudgetTrackerUI;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.AnchorPane;
import javafx.util.Duration;
import models.BudgetTracker;
import models.Transaction;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class PieChartsController {
    @FXML private PieChart budgetPieChart;
    @FXML private Button backToMainCategories;
    @FXML private AnchorPane chartsAnchorRoot;
    @FXML private ComboBox<String> monthSelector;
    @FXML private ComboBox<Integer> yearSelector;

    private boolean isShowingMainCategories = true;
    private BudgetTrackerController mainController;

    @FXML
    public void initialize() {
        budgetPieChart.setAnimated(true);
        mainController = BudgetTrackerUI.getMainController();

        populateDateSelectors();
        monthSelector.setOnAction(e -> onDateSelectionChanged());
        yearSelector.setOnAction(e -> onDateSelectionChanged());

        refreshPieCharts();
    }

    public void refreshPieCharts() {
        if (mainController == null) {
            System.err.println("Error: MainController is null in PieChartsController. Cannot refresh charts.");
            return;
        }
        loadMainPieChartData();
    }

    private void populateDateSelectors() {
        int currentYear = LocalDate.now().getYear();
        List<Integer> years = Stream.concat(Stream.of((Integer) null), IntStream.rangeClosed(currentYear - 5, currentYear + 5).boxed()).collect(Collectors.toList());
        yearSelector.setItems(FXCollections.observableArrayList(years));
        List<String> months = Stream.concat(Stream.of((String) null), List.of(Month.values()).stream().map(month -> month.toString().charAt(0) + month.toString().substring(1).toLowerCase())).collect(Collectors.toList());
        monthSelector.setItems(FXCollections.observableArrayList(months));
    }

    private void onDateSelectionChanged() {
        loadMainPieChartData();
    }

    private List<Transaction> getFilteredTransactions() {
        Integer year = yearSelector.getValue();
        String monthName = monthSelector.getValue();
        Integer month = (monthName == null) ? null : Month.valueOf(monthName.toUpperCase()).getValue();

        List<Transaction> allTransactions = mainController.getBudgetTracker().getAllTransactions();
        Stream<Transaction> transactionStream = allTransactions.stream();

        if (year != null) {
            transactionStream = transactionStream.filter(t -> t.getDateAsLocalDate() != null && t.getDateAsLocalDate().getYear() == year);
        }
        if (month != null) {
            transactionStream = transactionStream.filter(t -> t.getDateAsLocalDate() != null && t.getDateAsLocalDate().getMonthValue() == month);
        }

        return transactionStream.collect(Collectors.toList());
    }

    private void loadMainPieChartData() {
        isShowingMainCategories = true;
        backToMainCategories.setVisible(false);
        budgetPieChart.setTitle("Overall Budget");

        List<Transaction> transactions = getFilteredTransactions();
        Map<String, Double> categorySums = transactions.stream()
                .filter(t -> !"Income".equals(t.getMainCategory()))
                .collect(Collectors.groupingBy(Transaction::getMainCategory, Collectors.summingDouble(Transaction::getAmount)));

        ObservableList<PieChart.Data> mainData = FXCollections.observableArrayList();
        for (Map.Entry<String, Double> entry : categorySums.entrySet()) {
            if (entry.getValue() > 0) {
                mainData.add(new PieChart.Data(entry.getKey(), entry.getValue()));
            }
        }

        budgetPieChart.getData().clear();
        if (!mainData.isEmpty()) {
            budgetPieChart.getData().addAll(mainData);
        } else {
            budgetPieChart.setTitle("No Data for Selected Period");
        }

        for (PieChart.Data slice : budgetPieChart.getData()) {
            Node sliceNode = slice.getNode();
            if (sliceNode == null) continue;
            sliceNode.setOnMouseClicked(e -> loadSubPieChartData(slice.getName()));
            Tooltip tooltip = new Tooltip(slice.getName() + ": $" + String.format("%.2f", slice.getPieValue()));
            Tooltip.install(sliceNode, tooltip);
        }
    }

    private void loadSubPieChartData(String mainCategory) {
        isShowingMainCategories = false;
        backToMainCategories.setVisible(true);
        budgetPieChart.setTitle("Details for “" + mainCategory + "”");

        List<Transaction> transactions = getFilteredTransactions();
        Map<String, Double> subCategorySums = transactions.stream()
                .filter(t -> mainCategory.equals(t.getMainCategory()))
                .collect(Collectors.groupingBy(Transaction::getSubCategory, Collectors.summingDouble(Transaction::getAmount)));

        ObservableList<PieChart.Data> subData = FXCollections.observableArrayList();
        for (Map.Entry<String, Double> entry : subCategorySums.entrySet()) {
            if (entry.getValue() > 0) {
                subData.add(new PieChart.Data(entry.getKey(), entry.getValue()));
            }
        }

        budgetPieChart.getData().clear();
        if (!subData.isEmpty()) {
            budgetPieChart.getData().addAll(subData);
        } else {
            budgetPieChart.setTitle("No Data for “" + mainCategory + "”");
        }

        for (PieChart.Data slice : budgetPieChart.getData()) {
            Node sliceNode = slice.getNode();
            if (sliceNode == null) continue;
            Tooltip tooltip = new Tooltip(slice.getName() + ": $" + String.format("%.2f", slice.getPieValue()));
            Tooltip.install(sliceNode, tooltip);
        }
    }

    @FXML
    private void backToMainCategories(ActionEvent event) {
        if (!isShowingMainCategories) {
            loadMainPieChartData();
        }
    }
}