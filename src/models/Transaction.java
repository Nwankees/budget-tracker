package models;

import java.time.LocalDate;

public class Transaction {
    private double amount;
    private String description;
    private String[] category; // [main, sub]
    private String mainCategory;
    private String subCategory;
    private LocalDate date;


    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public String[] getCategory() {
        return category;
    }

    public String getDate() {
        if (date == null || date.equals("null")) {
            return null;
        }
        return date.toString();
    }

    public LocalDate getDateAsLocalDate() {
        return date;
    }

    public String getMainCategory() {
        if (category == null || category.length != 2) {
            return null;
        }
        this.mainCategory = this.category[0];
        return this.mainCategory;
    }

    public String getSubCategory() {
        if (category == null || category.length != 2) {
            return null;
        }
        this.subCategory = this.category[1];
        return this.subCategory;
    }

    public void setAmount(double amt) {
        amount = amt;
    }

    public void setDescription(String desc) {
        if (desc.length() <= 40) {
            description = desc;
        } else {
            System.out.println("Description too long (" + desc.length() + "). Max is 40 characters.");
        }
    }

    public void setCategory(String mainCategory, String subCategory) {
        category = new String[2];
        category[0] = mainCategory;
        category[1] = subCategory;
    }

    public void setDate() {
        this.date = LocalDate.now();
    }

    public void setDate(String dateString) {
        if (dateString == null) {
            date = null;
        }
        else {
            if (dateString.isBlank()) {
                date = LocalDate.now();
            }
            else {
                date = LocalDate.parse(dateString);
            }
        }
    }

}
