IT HELPDESK - COMPLETE JAVASCRIPT PACKAGE

This ZIP contains all 50 JavaScript files in one js/ folder, plus this README.

INSTALLATION
1. Extract this ZIP.
2. Copy the js folder into:
   src/main/webapp/
3. If src/main/webapp/js already exists, merge the files and replace script.js.
4. Keep README.txt inside src/main/webapp/js/ if you want the documentation beside the code.
5. Do not put js inside WEB-INF or create js/js.

IMPORTANT
- Your supplied HTML pages already include js/script.js. The updated script.js loads the shared modules in order.
- These files provide frontend helpers and optional interactions. They do NOT authenticate users, create tickets, save comments, update Oracle, or enforce permissions.
- HTML form action URLs (such as employee/login and ticket/create) still need matching Java Servlets and backend validation.
- Some optional helpers activate only when matching data attributes are added to HTML. See the comments in each file.
- Browser-side validation is for usability only. Validate all data again in Java on the server.
- Local form drafts, if enabled with data-save-draft, use this browser's localStorage. Do not enable that feature for sensitive data.
- This package does not automatically add HTML elements or redesign pages.

FILE GROUPS
Core: validation, password, navigation, alerts, forms, filters, FAQ, accessibility, utilities.
Authentication/profile: auth-ui, registration, login-ui, password-reset, profile-ui.
Tickets: ticket-form, ticket-list, ticket-details, ticket-status, ticket-priority, ticket-assignment, ticket-comments, ticket-history, ticket-feedback, ticket-attachments.
Admin/employee: category-ui, staff-ui, employee-ui, admin-dashboard, employee-dashboard, reports-ui.
General UI: date-range, search-ui, sort-ui, pagination-ui, notifications-ui, announcements-ui, settings-ui, modal-ui, theme-ui, table-ui, print-export, form-drafts, character-counter, file-input, session-ui, loading-ui, keyboard-shortcuts, page-init, dom-ready.
