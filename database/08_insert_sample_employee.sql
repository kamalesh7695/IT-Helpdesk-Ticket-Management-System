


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








