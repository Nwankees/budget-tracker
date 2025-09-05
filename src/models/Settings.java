package models;

import org.bson.Document;
import java.util.HashMap;
import java.util.Map;

public class Settings {
    private static Settings instance;

    private Settings() {
        this.flashingEffect = "On";
        load();
    }

    public static Settings getInstance() {
        if (instance == null) {
            instance = new Settings();
        }
        return instance;
    }

    private MongoConnector dbManager = new MongoConnector();

    // --- Setting Fields ---
    private String flashingEffect;
    public static final String FLASHING_KEY = "flashingEffect";



    // --- Getters and Setters ---
    public String getFlashingEffect() {
        return flashingEffect;
    }

    public void setFlashingEffect(String flashingEffect) {
        this.flashingEffect = flashingEffect;
    }

    public void load() {
        Document settingsDoc = dbManager.getSettings();

        if (settingsDoc != null) {
            this.flashingEffect = settingsDoc.getString(FLASHING_KEY);
        }
    }

    public void save() {
        Map<String, Object> settingsToSave = new HashMap<>();
        settingsToSave.put(FLASHING_KEY, this.flashingEffect);

        dbManager.saveSettings(settingsToSave);
    }
}