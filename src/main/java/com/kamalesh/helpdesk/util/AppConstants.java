package com.kamalesh.helpdesk.util;

public class AppConstants {

    private AppConstants() {
        // Prevent object creation
    }

    // Ticket statuses
    public static final String TICKET_OPEN = "OPEN";
    public static final String TICKET_IN_PROGRESS = "IN_PROGRESS";
    public static final String TICKET_RESOLVED = "RESOLVED";
    public static final String TICKET_CLOSED = "CLOSED";

    // Ticket priorities
    public static final String PRIORITY_LOW = "LOW";
    public static final String PRIORITY_MEDIUM = "MEDIUM";
    public static final String PRIORITY_HIGH = "HIGH";
    public static final String PRIORITY_URGENT = "URGENT";

    // Admin roles
    public static final String ROLE_ADMIN = "ADMIN";
    public static final String ROLE_SUPPORT_STAFF = "SUPPORT_STAFF";
}