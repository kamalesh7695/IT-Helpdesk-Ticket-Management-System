
<%@ page import="java.util.List" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.kamalesh.helpdesk.model.Ticket" %>
<%
    List<Ticket> tickets =
            (List<Ticket>) request.getAttribute("tickets");

    String contextPath = request.getContextPath();

    SimpleDateFormat dateFormat =
            new SimpleDateFormat("dd-MM-yyyy HH:mm");

    String error = request.getParameter("error");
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
    <title>Admin - Manage Tickets</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; background: #f4f6f9; }
        h1 { color: #222; }
        table { width: 100%; border-collapse: collapse; background: white; }
        th, td { padding: 12px; border: 1px solid #ddd; text-align: left; }
        th { background: #263b5e; color: white; }
        tr:nth-child(even) { background: #f2f2f2; }
        a { color: #145dbf; }
        .message { color: #b00020; margin: 15px 0; }
        .top { margin-bottom: 20px; }
    </style>
</head>
<body>

<div class="top">
    <h1>Admin - Manage Tickets</h1>
    <a href="<%= contextPath %>/admin-dashboard.html">Dashboard</a>
    |
    <a href="<%= contextPath %>/admin/logout">Logout</a>
</div>

<% if ("assignment".equals(error)) { %>
    <p class="message">Unable to assign ticket. Check the selected admin and try again.</p>
<% } else if ("update".equals(error)) { %>
    <p class="message">Unable to update ticket. Please check the ticket details.</p>
<% } %>

<table>
    <thead>
    <tr>
        <th>Ticket ID</th>
        <th>Employee ID</th>
        <th>Subject</th>
        <th>Category</th>
        <th>Priority</th>
        <th>Status</th>
        <th>Assigned Admin ID</th>
        <th>Created</th>
        <th>Action</th>
    </tr>
    </thead>
    <tbody>

    <% if (tickets != null && !tickets.isEmpty()) {
        for (Ticket ticket : tickets) { %>

        <tr>
            <td><%= ticket.getTicketId() %></td>
            <td><%= ticket.getEmployeeId() %></td>
            <td><%= esc(ticket.getSubject()) %></td>
            <td><%= esc(ticket.getCategoryName()) %></td>
            <td><%= esc(ticket.getPriority()) %></td>
            <td><%= esc(ticket.getStatus()) %></td>
            <td>
                <%= ticket.getAssignedAdminId() == null
                        ? "Not assigned"
                        : ticket.getAssignedAdminId() %>
            </td>
            <td>
                <%= ticket.getCreatedAt() == null
                        ? "-"
                        : dateFormat.format(ticket.getCreatedAt()) %>
            </td>
            <td>
                <a href="<%= contextPath %>/admin/ticket/details?ticketId=<%= ticket.getTicketId() %>">
                    Manage
                </a>
            </td>
        </tr>

    <%  }
       } else { %>
        <tr>
            <td colspan="9">No tickets found.</td>
        </tr>
    <% } %>

    </tbody>
</table>

</body>
</html>
