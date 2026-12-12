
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


INSERT INTO TICKET_HISTORY (
    TICKET_ID,
    CHANGED_BY_EMPLOYEE_ID,
    OLD_STATUS,
    NEW_STATUS,
    OLD_ASSIGNED_ADMIN_ID,
    NEW_ASSIGNED_ADMIN_ID,
    CHANGE_NOTE
)
VALUES (
    1,
    1,
    NULL,
    'OPEN',
    NULL,
    1,
    'Ticket created by employee and assigned to support staff.'
);

COMMIT;

SELECT * FROM TICKET_HISTORY;










