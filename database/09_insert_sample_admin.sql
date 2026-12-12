

INSERT INTO ADMINS (
    FULL_NAME,
    EMAIL,
    PASSWORD_HASH,
    ROLE
)
VALUES (
    'Rahul Sharma',
    'rahul@example.com',
    'sample_hash_456',
    'SUPPORT_STAFF'
);

COMMIT;

SELECT * FROM ADMINS;

SELECT EMPLOYEE_ID, FULL_NAME, EMAIL
FROM EMPLOYEES;

SELECT ADMIN_ID, FULL_NAME, EMAIL, ROLE
FROM ADMINS;

SELECT CATEGORY_ID, CATEGORY_NAME
FROM TICKET_CATEGORIES;



INSERT INTO TICKETS (
    EMPLOYEE_ID,
    CATEGORY_ID,
    ASSIGNED_ADMIN_ID,
    SUBJECT,
    DESCRIPTION,
    PRIORITY,
    STATUS
)
VALUES (
    1,
    1,
    1,
    'Laptop keyboard not working',
    'Some keys on my laptop keyboard are not responding. Please check and resolve the issue.',
    'HIGH',
    'OPEN'
);

COMMIT;

SELECT * FROM TICKETS;









