
<%@ page import="java.util.List" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.kamalesh.helpdesk.model.Ticket" %>

<%!
    private String escapeHtml(String value) {
        if (value == null) {
            return "";
        }

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#x27;");
    }
%>

<%
    List<Ticket> tickets =
            (List<Ticket>) request.getAttribute("tickets");

    SimpleDateFormat dateFormat =
            new SimpleDateFormat("dd-MM-yyyy HH:mm");

    String contextPath = request.getContextPath();

    String success = request.getParameter("success");
%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>My Tickets - IT Helpdesk</title>

    <link rel="stylesheet"
          href="<%= contextPath %>/css/style.css">

</head>

<body>

<div class="container">

    <!-- Page Header -->

    <div class="card">

        <h1>My Support Tickets</h1>

        <p>
            View and track all your IT support requests.
        </p>

        <% if ("created".equals(success)) { %>

            <p style="color:green;">
                Ticket created successfully!
            </p>

        <% } else if ("cancelled".equals(success)) { %>

            <p style="color:green;">
                Ticket cancelled successfully!
            </p>

        <% } %>

        <a href="<%= contextPath %>/create-ticket.html"
           class="btn">
            Create New Ticket
        </a>

    </div>


    <!-- Ticket List -->

    <div class="card">

        <h2>My Tickets</h2>

        <% if (tickets == null || tickets.isEmpty()) { %>

            <p>
                You have not created any tickets yet.
            </p>

            <a href="<%= contextPath %>/create-ticket.html"
               class="btn">
                Create Your First Ticket
            </a>

        <% } else { %>

            <p>
                <strong>Total Tickets:</strong>
                <%= tickets.size() %>
            </p>

            <% for (Ticket ticket : tickets) { %>

                <div class="card">

                    <h3>
                        Ticket #<%= ticket.getTicketId() %>
                    </h3>

                    <p>
                        <strong>Subject:</strong>
                        <%= escapeHtml(ticket.getSubject()) %>
                    </p>

                    <p>
                        <strong>Category:</strong>
                        <%= escapeHtml(ticket.getCategoryName()) %>
                    </p>

                    <p>
                        <strong>Priority:</strong>
                        <%= escapeHtml(ticket.getPriority()) %>
                    </p>

                    <p>
                        <strong>Status:</strong>
                        <%= escapeHtml(ticket.getStatus()) %>
                    </p>

                    <p>
                        <strong>Assigned Admin:</strong>

                        <% if (ticket.getAssignedAdminId() == null) { %>

                            Not assigned yet

                        <% } else { %>

                            Admin #<%= ticket.getAssignedAdminId() %>

                        <% } %>

                    </p>

                    <p>
                        <strong>Created At:</strong>

                        <% if (ticket.getCreatedAt() != null) { %>

                            <%= dateFormat.format(ticket.getCreatedAt()) %>

                        <% } else { %>

                            Not available

                        <% } %>

                    </p>


                    <!-- View Details Button -->

                    <a href="<%= contextPath %>/employee/ticket/details?ticketId=<%= ticket.getTicketId() %>"
                       class="btn">
                        View Details
                    </a>


                    <!-- Cancel Ticket Button -->

                    <% if ("OPEN".equals(ticket.getStatus())) { %>

                        <br><br>

                        <form method="POST"
                              action="<%= contextPath %>/employee/ticket/update"
                              onsubmit="return confirm('Are you sure you want to cancel this ticket?');">

                            <input type="hidden"
                                   name="ticketId"
                                   value="<%= ticket.getTicketId() %>">

                            <button type="submit" class="btn">
                                Cancel Ticket
                            </button>

                        </form>

                    <% } %>

                </div>

            <% } %>

        <% } %>

    </div>


    <!-- Ticket Status Guide -->

    <div class="card">

        <h2>Ticket Status Guide</h2>

        <p>
            <strong>OPEN:</strong>
            Ticket submitted.
        </p>

        <p>
            <strong>IN_PROGRESS:</strong>
            Support team is working on it.
        </p>

        <p>
            <strong>RESOLVED:</strong>
            Issue has been fixed.
        </p>

        <p>
            <strong>CLOSED:</strong>
            Ticket has been closed.
        </p>

        <p>
            <strong>CANCELLED:</strong>
            Ticket was cancelled.
        </p>

    </div>


    <!-- Navigation -->

    <div class="card">

        <a href="<%= contextPath %>/employee-dashboard.html">
            Back to Dashboard
        </a>

    </div>

</div>

<script src="<%= contextPath %>/js/script.js"></script>

</body>
</html>
