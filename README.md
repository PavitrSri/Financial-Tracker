# Financial Transaction Tracker (FTT)

A JavaFX desktop application for tracking, categorizing, and analyzing personal and family financial transactions with multi-user support and comprehensive reporting.

---

## Overview

The Financial Transaction Tracker is a robust desktop application that enables users to import bank transactions, automatically categorize expenses, track spending across multiple buyers, and generate detailed financial reports. Built with JavaFX and Apache POI for seamless Excel integration.

---

## Features

### Core Functionality

✅ **Transaction Import**
- Reads CSV/Excel files containing bank transaction data
- Custom Reader class with error handling and data validation
- Supports large transaction files (10,000+ records)

✅ **Intelligent Expense Categorization**
- Automatic categorization based on transaction descriptions and keyword mapping
- Custom category creation and management
- Category-based spending analytics

✅ **Multi-Buyer Support**
- Assign transactions to different buyers
- Track individual and shared expenses
- Per-buyer spending analysis

✅ **Advanced Export & Reporting**
- Export to CSV/XLSX formats
- Category and buyer breakdowns
- Monthly summary sheets
- Text-based spending trend reports

✅ **MVC Architecture**
- Clean separation of Model, View, and Controller
- Maintainable, scalable codebase

---

## Technologies

- **Language:** Java
- **UI Framework:** JavaFX
- **Build Tool:** Maven
- **Libraries:** Apache POI (Excel processing)
- **Architecture:** Model-View-Controller (MVC)
- **Data Structures:** HashMap, ObservableList, custom domain models

---

## My Contributions

As **Project Manager** and **Developer** on this 4-person Agile development team:

- Led project planning, sprint coordination, and task delegation across the team
- Managed project timeline, milestones, and deliverables to ensure on-time completion
- Designed and implemented CSV/Excel file reader using Apache POI with robust error handling for processing 10,000+ transaction records
- Developed data validation logic for transaction imports with comprehensive error checking
- Created dynamic export functionality for CSV/XLSX reports with category and buyer breakdowns
- Built interactive JavaFX UI with editable transaction tables and live data updates
- Implemented monthly summary generation system with automated reporting

---

## How to Run
```bash
# Ensure Maven is installed
# Clone the repository
git clone https://github.com/PavitrSri/financial-transaction-tracker

# Navigate to project directory
cd financial-transaction-tracker

# Compile and build
mvn clean install

# Run the application
mvn javafx:run
```

---

## Sample Use Case

1. Import your bank's CSV/Excel transaction export
2. Review auto-categorized transactions
3. Assign transactions to family members (buyers)
4. Generate monthly spending reports
5. Export analysis to Excel for further review

---

## Future Enhancements

- Database integration for transaction persistence
- Graphical charts and visualizations

---

## Note

This is a clone of the original team repository for public demonstration purposes.

---

## Contact

**Pavitra Srivastava**  
[LinkedIn](https://linkedin.com/in/pavitr-sr) | [GitHub](https://github.com/PavitrSri) | pavitra.srivastava@unb.ca
