
INSERT INTO TICKET_CATEGORIES
    (CATEGORY_NAME, DESCRIPTION)
VALUES
    ('Hardware', 'Laptop, desktop, keyboard, mouse and monitor issues');

INSERT INTO TICKET_CATEGORIES
    (CATEGORY_NAME, DESCRIPTION)
VALUES
    ('Software', 'Software installation, application errors and updates');

INSERT INTO TICKET_CATEGORIES
    (CATEGORY_NAME, DESCRIPTION)
VALUES
    ('Network', 'Internet, Wi-Fi and network connectivity issues');

INSERT INTO TICKET_CATEGORIES
    (CATEGORY_NAME, DESCRIPTION)
VALUES
    ('Access Issues', 'Login, password and account access problems');

INSERT INTO TICKET_CATEGORIES
    (CATEGORY_NAME, DESCRIPTION)
VALUES
    ('Other', 'Other IT-related problems');

COMMIT;

SELECT * FROM TICKET_CATEGORIES;



INSERT INTO EMPLOYEES (
    FULL_NAME,
    EMAIL,
    PASSWORD_HASH,
    DEPARTMENT
)
VALUES (
    'Arun Kumar',
    'arun@example.com',
    'sample_hash_123',
    'IT'
);

COMMIT;

SELECT * FROM EMPLOYEES;







