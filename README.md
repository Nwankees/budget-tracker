# Budget Tracker (JavaFX + MongoDB)

A desktop **Budget Tracking Application** built with **JavaFX** and **MongoDB** as part of an Honors Contract project at Kennesaw State University.  
The app helps users manage their income, expenses, categories, and monthly budgets with interactive data visualization.

---

## Features
- **Transaction Management** – Add, view, and filter income & expenses
- **Custom Categories** – Create and manage main/sub categories
- **Monthly Budget Reset** – Prompts users to set a new budget at the start of each month
- **Interactive Charts** – Pie chart with drill-down into sub-categories
- **Pagination** – Smooth navigation even with large transaction history
- **MongoDB Integration** – All data is persisted in a database

---

## Tech Stack
- **Language:** Java (JDK 23)
- **Framework:** JavaFX 24
- **Database:** MongoDB
- **Tools:** IntelliJ IDEA, Scene Builder

---

## Project Structure
```
Budget Tracker/
│── src/                 # Java source code
│   ├── application/	   # JavaFX Scenes Maker
│   └── controllers/     # JavaFX controllers
│	 └──models/          # Data models (Transaction, BudgetTracker, CategoryManager, etc.)
│
│── resources/           # FXML, CSS, UI assets
│── docs/                # Documentation & screenshots
│── transactions_csv.txt # Sample dataset
```
---

##  Screenshots

###  Homepage
![Homepage](docs/homepage.png)

###  Transactions History
![Transactions History](docs/transactions_history.png)

###  Overall Budget Chart
![Overall Budget Chart](docs/budget_chart.png)

###  Specific Category Chart
![Specific Category Chart](docs/category_chart.png)


---

## Future Work
- Line graph chart for trends
- Export to CSV/PDF
- Recurring transactions
- Currency & date format settings

---

## Documentation
Full project documentation is available in the [docs/](./docs) folder, including the Honors Proposal write-up.
