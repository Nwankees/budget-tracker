package controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import models.BudgetTracker;
import models.CategoryManager;
import models.Transaction;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class ExpensesController {
    @FXML private TableView<Transaction> allTransactionsTable;
    @FXML private TableColumn<Transaction, String> dateColumn;
    @FXML private TableColumn<Transaction, String> amountColumn;
    @FXML private TableColumn<Transaction, String> descriptionColumn;
    @FXML private TableColumn<Transaction, String> mainCategoryColumn;
    @FXML private TableColumn<Transaction, String> subCategoryColumn;

    @FXML private ComboBox<String> monthSelector;
    @FXML private ComboBox<Integer> yearSelector;
    @FXML private Pagination pagination;

    private BudgetTracker budgetTracker = new BudgetTracker();
    private ArrayList<Transaction> filteredExpenses;
    private final static int rowsPerPage = 7;

    @FXML
    public void initialize() {
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        amountColumn.setCellValueFactory(new PropertyValueFactory<>("amount"));
        descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("description"));
        mainCategoryColumn.setCellValueFactory(new PropertyValueFactory<>("mainCategory"));
        subCategoryColumn.setCellValueFactory(new PropertyValueFactory<>("subCategory"));

        populateDateSelectors();

        monthSelector.setOnAction(e -> updateFilteredData());
        yearSelector.setOnAction(e -> updateFilteredData());

        updateFilteredData();
    }

    private void populateDateSelectors() {
        int currentYear = LocalDate.now().getYear();
        List<Integer> years = Stream.concat(Stream.of((Integer)null),
                        IntStream.rangeClosed(currentYear - 5, currentYear + 5).boxed())
                .collect(Collectors.toList());
        yearSelector.setItems(FXCollections.observableArrayList(years));

        List<String> months = Stream.concat(Stream.of((String)null),
                        List.of(Month.values()).stream()
                                .map(month -> month.toString().charAt(0) + month.toString().substring(1).toLowerCase()))
                .collect(Collectors.toList());
        monthSelector.setItems(FXCollections.observableArrayList(months));
    }

    public void updateFilteredData() {
        Integer year = yearSelector.getValue();
        String monthName = monthSelector.getValue();
        Integer month = (monthName == null) ? null : Month.valueOf(monthName.toUpperCase()).getValue();

        List<Transaction> allTransactions = budgetTracker.getAllTransactions();
        Stream<Transaction> transactionStream = allTransactions.stream();

        // Date filtering
        if (year != null) {
            transactionStream = transactionStream.filter(t -> t.getDateAsLocalDate() != null && t.getDateAsLocalDate().getYear() == year);
        }
        if (month != null) {
            transactionStream = transactionStream.filter(t -> t.getDateAsLocalDate() != null && t.getDateAsLocalDate().getMonthValue() == month);
        }

        // Expense category filtering
        List<String> expenseCategories = CategoryManager.getMainCategories().stream()
                .filter(cat -> !cat.equals("Income"))
                .collect(Collectors.toList());
        transactionStream = transactionStream.filter(t -> expenseCategories.contains(t.getMainCategory()));

        filteredExpenses = transactionStream.collect(Collectors.toCollection(ArrayList::new));

        // Configure pagination
        int pageCount = (int) Math.ceil((double) filteredExpenses.size() / rowsPerPage);
        if (pageCount == 0) pageCount = 1;
        pagination.setPageCount(pageCount);
        pagination.setCurrentPageIndex(0);

        pagination.setPageFactory(this::createPage);
    }

    private Node createPage(int pageIndex) {
        int fromIndex = pageIndex * rowsPerPage;
        int toIndex = Math.min(fromIndex + rowsPerPage, filteredExpenses.size());

        List<Transaction> pageData = filteredExpenses.subList(fromIndex, toIndex);
        allTransactionsTable.setItems(FXCollections.observableArrayList(pageData));

        return allTransactionsTable;
    }
}