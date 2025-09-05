package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import models.Settings;

public class SettingsController {

    @FXML
    private ChoiceBox<String> flashingChoiceBox;

    @FXML
    private Button saveButton;

    @FXML
    private Label statusLabel;

    @FXML
    public void initialize() {

        flashingChoiceBox.getItems().addAll("On", "Off");
        String currentSetting = Settings.getInstance().getFlashingEffect();
        flashingChoiceBox.setValue(currentSetting);
        statusLabel.setText("");
    }

    @FXML
    private void handleSaveAction() {
        String selectedValue = flashingChoiceBox.getValue();

        Settings settings = Settings.getInstance();
        settings.setFlashingEffect(selectedValue);

        settings.save();

        statusLabel.setText("Settings saved successfully!");
    }
}