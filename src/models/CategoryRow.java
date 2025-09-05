package models;

public class CategoryRow {
    private String mainCategory;
    private String subCategories;

    public CategoryRow(String mainCategory, String subCategories) {
        this.mainCategory = mainCategory;
        this.subCategories = subCategories;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public String getSubCategories() {
        return subCategories;
    }
}