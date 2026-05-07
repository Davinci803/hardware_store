CREATE TABLE products (
    id BIGSERIAL PRIMARY KEY,
    serial_number VARCHAR(255) NOT NULL UNIQUE,
    manufacturer VARCHAR(255) NOT NULL,
    price NUMERIC(12, 2) NOT NULL CHECK (price > 0),
    quantity_in_stock INTEGER NOT NULL CHECK (quantity_in_stock >= 0),
    type VARCHAR(50) NOT NULL CHECK (type IN ('DESKTOP', 'LAPTOP', 'MONITOR', 'HARD_DRIVE'))
);

CREATE TABLE desktop_computers (
    id BIGINT PRIMARY KEY REFERENCES products(id) ON DELETE CASCADE,
    form_factor VARCHAR(50) NOT NULL CHECK (form_factor IN ('DESKTOP', 'NETTOP', 'MONOBLOCK'))
);

CREATE TABLE laptops (
    id BIGINT PRIMARY KEY REFERENCES products(id) ON DELETE CASCADE,
    screen_size VARCHAR(50) NOT NULL CHECK (screen_size IN ('INCH_13', 'INCH_14', 'INCH_15', 'INCH_17'))
);

CREATE TABLE monitors (
    id BIGINT PRIMARY KEY REFERENCES products(id) ON DELETE CASCADE,
    diagonal_inches NUMERIC(5, 2) NOT NULL CHECK (diagonal_inches > 0)
);

CREATE TABLE hard_drives (
    id BIGINT PRIMARY KEY REFERENCES products(id) ON DELETE CASCADE,
    capacity_gb INTEGER NOT NULL CHECK (capacity_gb > 0)
);
