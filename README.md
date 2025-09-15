# Financial Transaction Tracker (FTT)

Contributing Authors:
- Queszel Martin
- Pavitra Srivastava
- T Nguyen Thanh Khoi
- D Tran Gia Khanh

---

## Overview
The Financial Transaction Tracker is a JavaFX desktop application designed to help users track, categorize, and analyze personal or family financial transactions. It supports multiple buyers, categorization of expenses, and provides detailed export reports in CSV and Excel formats.

---

## Features

### Core Functionality
- Transaction Import: Reads CSV/Excel files with bank transactions using a custom Reader class.
- Expense Categorization:
  - Automatic categorization based on transaction descriptions and keyword mapping.
  - Supports custom categories.
- Multi-Buyer Support: Assign transactions to different buyers and track spending per buyer.
- Export & Reporting:
  - Export transactions to CSV/XLSX.
  - Summarize transactions per category and per buyer.
  - Monthly breakdown sheets.
  - Generate text reports for spending trends.
- MVC Architecture: Clear separation between Model, View, and Controller for maintainable code.

### Technical Highlights
- UI: Built with JavaFX, including editable tables and dynamic views.
- Excel Handling: Uses Apache POI for reading/writing XLSX files.
- Data Structures: HashMaps, ObservableLists, and custom models for buyers and categories.
- Extensible: Can add new categories or buyers easily.

---

## Project Structure

src/
├── Category.java            # Handles categories and auto-assignment logic
├── CategoryModel.java       # Stores per-buyer totals per category
├── Exporter.java            # Handles CSV/XLSX exports, summaries, and reports
├── ExportPreviewRow.java    # Supports export preview functionality
├── FTTController.java       # Main controller connecting UI and models
├── FTTViewBuilder.java      # Builds JavaFX UI components
├── Main.java                # Entry point of the application
├── MonthlyTotalModel.java   # Tracks monthly totals
├── Reader.java              # Reads CSV/Excel input files
├── TotalMonthlyByBuyer.java # Summarizes monthly totals per buyer
├── Transaction.java         # Represents individual transactions
├── TransactionModel.java    # Model representation for UI binding

---

## How to Run
1. Ensure Maven is installed.
2. Clone the repository.
3. Compile and build:
   mvn clean install
4. Run the application:
   mvn javafx:run

---

## Future Enhancements (All being implemented by Pavitra Srivastava (Me))
- Database storage for persistent transaction management.
- Web-based dashboard for visualization of spending trends.
- Advanced analytics (ROI, category trends, month-to-month comparisons).
- Automated ETL pipeline to ingest multiple sources.