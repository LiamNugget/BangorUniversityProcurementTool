# Bangor Procurement Software

A command-line procurement management system for tracking purchases. Built with Java and SQLite.

## Features

- Add new purchases (unit name, quantity, price)
- View all existing purchases
- Update purchases by ID
- Delete purchases by ID
- Input validation with error handling

## Requirements

- Java 19+
- Dependencies included in `lib/`:
  - SQLite JDBC 3.45.1.0
  - SLF4J 1.7.36

## Setup

```bash
# Compile
javac -cp "lib/*" -d bin src/cli/ProcurementCLI.java src/database/*.java src/model/*.java src/util/*.java

# Run
java -cp "bin:lib/*" cli.ProcurementCLI
```

On Windows, use `;` instead of `:` in the classpath:

```cmd
java -cp "bin;lib/*" cli.ProcurementCLI
```

## Database

SQLite database stored at `db_data/db_data.db`. To create a fresh database, run the schema script:

```bash
sqlite3 db_data/db_data.db < db_data/schema.sql
```

## Project Structure

```
src/
├── cli/
│   └── ProcurementCLI.java    # Main menu interface
├── database/
│   ├── DatabaseConnector.java  # SQLite connection handler
│   ├── InsertRecord.java       # Add purchases
│   ├── ViewRecords.java        # List purchases
│   ├── UpdateRecord.java       # Update purchases
│   └── DeleteRecord.java       # Remove purchases
├── model/
│   └── Purchase.java           # Purchase data model
└── util/
    └── InputHelper.java        # Shared input validation
```
