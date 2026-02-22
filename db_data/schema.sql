CREATE TABLE IF NOT EXISTS procurement_data (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    unit_name TEXT NOT NULL,
    unit_quantity INTEGER NOT NULL,
    unit_price REAL NOT NULL
);
