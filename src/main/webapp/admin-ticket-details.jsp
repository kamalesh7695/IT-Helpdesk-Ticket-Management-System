
<%@ page import="java.util.List" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.kamalesh.helpdesk.model.Ticket" %>
<%@ page import="com.kamalesh.helpdesk.model.Admin" %>
<%@ page import="com.kamalesh.helpdesk.model.TicketHistory" %>
<%
    Ticket ticket = (Ticket) request.getAttribute("ticket");
    List<Admin> admins = (List<Admin>) request.getAttribute("admins");
    List<TicketHistory> historyList =
            (List<TicketHistory>) request.getAttribute("historyList");

    String contextPath = request.getContextPath();

    SimpleDateFormat dateFormat =
            new SimpleDateFormat("dd-MM-yyyy HH:mm");
%>
<%!
    private String esc(String value) {
        if (value == null) return "";

        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin - Ticket Details</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; background: #f4f6f9; }
        .section { background: white; padding: 20px; margin-bottom: 20px; border-radius: 6px; }
        label { display: block; margin-top: 12px; font-weight: bold; }
        input, select, button { padding: 9px; margin-top: 6px; }
        button { cursor: pointer; background: #263b5e; color: white; border: 0; }
        table { width: 100%; border-collapse: collapse; background: white; }
        th, td { padding: 10px; border: 1px solid #ddd; text-align: left; }
        th { background: #263b5e; color: white; }
        .success { color: green; }
    </style>
</head>
<body>

<% if (ticket != null) { %>

<h1>Manage Ticket #<%= ticket.getTicketId() %></h1>

<p>
    <a href="<%= contextPath %>/admin/tickets">Back to All Tickets</a>
    |
    <a href="<%= contextPath %>/admin-dashboard.html">Dashboard</a>
</p>

<% if ("assigned".equals(request.getParameter("success"))) { %>
    <p class="success">Ticket assignment updated successfully.</p>
<% } else if ("updated".equals(request.getParameter("success"))) { %>
    <p class="success">Ticket status and priority updated successfully.</p>
<% } %>

<div class="section">
    <h2>Ticket Information</h2>

    <p><b>Ticket ID:</b> <%= ticket.getTicketId() %></p>
    <p><b>Employee ID:</b> <%= ticket.getEmployeeId() %></p>
    <p><b>Subject:</b> <%= esc(ticket.getSubject()) %></p>
    <p><b>Category:</b> <%= esc(ticket.getCategoryName()) %></p>
    <p><b>Description:</b> <%= esc(ticket.getDescription()) %></p>
    <p><b>Priority:</b> <%= esc(ticket.getPriority()) %></p>
    <p><b>Status:</b> <%= esc(ticket.getStatus()) %></p>
    <p><b>Assigned Admin ID:</b>
        <%= ticket.getAssignedAdminId() == null
                ? "Not assigned"
                : ticket.getAssignedAdminId() %>
    </p>
    <p><b>Created:</b>
        <%= ticket.getCreatedAt() == null
                ? "-"
                : dateFormat.format(ticket.getCreatedAt()) %>
    </p>
    <p><b>Last Updated:</b>
        <%= ticket.getUpdatedAt() == null
                ? "-"
                : dateFormat.format(ticket.getUpdatedAt()) %>
    </p>
</div>

<div class="section">
    <h2>Assign Support Staff</h2>

    <form method="post"
          action="<%= contextPath %>/admin/ticket/assign">

        <input type="hidden" name="ticketId"
               value="<%= ticket.getTicketId() %>">

        <label>Select Active Admin / Support Staff</label>

        <select name="adminId">
            <option value="">Unassigned</option>

            <% if (admins != null) {
                for (Admin admin : admins) { %>

                <option value="<%= admin.getAdminId() %>"
                    <%= ticket.getAssignedAdminId() != null
                            && ticket.getAssignedAdminId() == admin.getAdminId()
                            ? "selected" : "" %>>

                    <%= esc(admin.getFullName()) %>
                    (ID: <%= admin.getAdminId() %> -
                    <%= esc(admin.getRole()) %>)

                </option>

            <%  }
               } %>
        </select>

        <br>
        <button type="submit">Save Assignment</button>
    </form>
</div>

<div class="section">
    <h2>Update Ticket Status and Priority</h2>

    <form method="post"
          action="<%= contextPath %>/admin/ticket/update">

        <input type="hidden" name="ticketId"
               value="<%= ticket.getTicketId() %>">

        <label>Status</label>
        <select name="status" required>
            <option value="OPEN"
                <%= "OPEN".equals(ticket.getStatus()) ? "selected" : "" %>>
                OPEN
            </option>

            <option value="IN_PROGRESS"
                <%= "IN_PROGRESS".equals(ticket.getStatus()) ? "selected" : "" %>>
                IN_PROGRESS
            </option>

            <option value="RESOLVED"
                <%= "RESOLVED".equals(ticket.getStatus()) ? "selected" : "" %>>
                RESOLVED
            </option>

            <option value="CLOSED"
                <%= "CLOSED".equals(ticket.getStatus()) ? "selected" : "" %>>
                CLOSED
            </option>
        </select>

        <label>Priority</label>
        <select name="priority" required>
            <option value="LOW"
                <%= "LOW".equals(ticket.getPriority()) ? "selected" : "" %>>
                LOW
            </option>

            <option value="MEDIUM"
                <%= "MEDIUM".equals(ticket.getPriority()) ? "selected" : "" %>>
                MEDIUM
            </option>

            <option value="HIGH"
                <%= "HIGH".equals(ticket.getPriority()) ? "selected" : "" %>>
                HIGH
            </option>

            <option value="URGENT"
                <%= "URGENT".equals(ticket.getPriority()) ? "selected" : "" %>>
                URGENT
            </option>
        </select>

        <br>
        <button type="submit">Update Ticket</button>
    </form>
</div>

<div class="section">
    <h2>Ticket History</h2>

    <% if (historyList != null && !historyList.isEmpty()) { %>

    <table>
        <thead>
        <tr>
            <th>Changed By</th>
            <th>Old Status</th>
            <th>New Status</th>
            <th>Old Assigned Admin</th>
            <th>New Assigned Admin</th>
            <th>Note</th>
            <th>Date</th>
        </tr>
        </thead>

        <tbody>
        <% for (TicketHistory history : historyList) { %>
            <tr>
                <td>
                    <% if (history.getChangedByAdminId() != null) { %>
                        Admin #<%= history.getChangedByAdminId() %>
                    <% } else if (history.getChangedByEmployeeId() != null) { %>
                        Employee #<%= history.getChangedByEmployeeId() %>
                    <% } else { %>
                        System
                    <% } %>
                </td>

                <td><%= esc(history.getOldStatus()) %></td>
                <td><%= esc(history.getNewStatus()) %></td>

                <td>
                    <%= history.getOldAssignedAdminId() == null
                            ? "Unassigned"
                            : history.getOldAssignedAdminId() %>
                </td>

                <td>
                    <%= history.getNewAssignedAdminId() == null
                            ? "Unassigned"
                            : history.getNewAssignedAdminId() %>
                </td>

                <td><%= esc(history.getChangeNote()) %></td>

                <td>
                    <%= history.getChangedAt() == null
                            ? "-"
                            : dateFormat.format(history.getChangedAt()) %>
                </td>
            </tr>
        <% } %>
        </tbody>
    </table>

    <% } else { %>
        <p>No history records found for this ticket.</p>
    <% } %>
</div>

<% } else { %>
    <h2>Ticket not found.</h2>
<% } %>

</body>
</html>
