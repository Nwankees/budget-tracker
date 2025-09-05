package controllers;

import application.BudgetTrackerUI;
import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;

public class LineGraphChartController {

    @FXML
    private Button pieChartButton;
    @FXML
    private LineChart<String, Number> budgetLineChart;

    public void initialize() {
        loadLineChartData();
    }

    public void loadLineChartData() {
        XYChart.Series<String, Number> incomeSeries = new XYChart.Series<>();
        incomeSeries.setName("Income");
        XYChart.Series<String, Number> spendingSeries = new XYChart.Series<>();
        spendingSeries.setName("Spending");

        incomeSeries.getData().add(new XYChart.Data<>("2025-01", 3000));
        incomeSeries.getData().add(new XYChart.Data<>("2025-02", 3200));
        incomeSeries.getData().add(new XYChart.Data<>("2025-03", 3100));

        spendingSeries.getData().add(new XYChart.Data<>("2025-01", 1500));
        spendingSeries.getData().add(new XYChart.Data<>("2025-02", 1700));
        spendingSeries.getData().add(new XYChart.Data<>("2025-03", 1400));

        budgetLineChart.getData().clear();
        budgetLineChart.getData().addAll(incomeSeries, spendingSeries);
    }


    public void goToPieChart() {
        BudgetTrackerUI.switchToPieChartsScene();
    }
}