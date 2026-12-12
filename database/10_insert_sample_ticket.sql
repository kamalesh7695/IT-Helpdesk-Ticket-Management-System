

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


INSERT INTO TICKET_COMMENTS (
    TICKET_ID,
    ADMIN_ID,
    COMMENT_TEXT
)
VALUES (
    1,
    1,
    'We have received your request. Our IT team is checking the keyboard issue.'
);

COMMIT;

SELECT * FROM TICKET_COMMENTS;










