CREATE TABLE foneloan_limit (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(50) NOT NULL,
    customer_number VARCHAR(50) NOT NULL,
    account_number VARCHAR(50) NOT NULL,
    mobile_number VARCHAR(50) NOT NULL,
    one_month_recommended_limit DOUBLE NOT NULL,
    emi_months INT NOT NULL,
    emi_max_amount DOUBLE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    -- Prevent duplicate tenure rows for same customer
    UNIQUE (customer_number, emi_months)
);

INSERT INTO foneloan_limit
(code,customer_number, account_number,mobile_number, one_month_recommended_limit, emi_months, emi_max_amount)
VALUES
    ('abc','1001', '5678','1234567890', 5000.00, 1, 5000.00),
    ('abc','1001', '5678','1234567890', 5000.00, 3, 15000.00),
    ('abc','1001', '5678','1234567890', 5000.00, 6, 30000.0),
    ('abc','1001', '5678','1234567890', 5000.00, 12, 60000.0);
