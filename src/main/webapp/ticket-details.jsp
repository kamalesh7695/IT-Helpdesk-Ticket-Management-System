<%@ page import="com.kamalesh.helpdesk.model.Ticket" %>
<%@ page import="com.kamalesh.helpdesk.model.TicketComment" %>
<%@ page import="com.kamalesh.helpdesk.model.TicketHistory" %>
<%@ page import="java.util.List" %>
<%@ page import="java.text.SimpleDateFormat" %>

<%!
    public String escapeHtml(String value) {
        if (value == null) {
            return "";
        }

        return value
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#x27;");
    }
%>

<%
    Ticket ticket = (Ticket) request.getAttribute("ticket");

    if (ticket == null) {
        response.sendError(404, "Ticket not found.");
        return;
    }

    List<TicketComment> comments =
            (List<TicketComment>) request.getAttribute("comments");

    List<TicketHistory> historyList =
            (List<TicketHistory>) request.getAttribute("historyList");

    SimpleDateFormat dateFormat =
            new SimpleDateFormat("dd-MM-yyyy HH:mm");

    String contextPath = request.getContextPath();
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Ticket Details</title>

    <link rel="stylesheet"
          href="<%= contextPath %>/css/style.css">
</head>

<body>

<div class="container">

    <h1>Ticket Details</h1>

    <% if ("comment".equals(request.getParameter("success"))) { %>
        <p class="success-message">
            Comment added successfully!
        </p>
    <% } %>

    <% if ("comment".equals(request.getParameter("error"))) { %>
        <p class="error-message">
            Please enter a valid comment. Maximum length is 2000 characters.
        </p>
    <% } %>

    <section class="ticket-details">

        <h2>Ticket Information</h2>

        <p>
            <strong>Ticket ID:</strong>
            <%= ticket.getTicketId() %>
        </p>

        <p>
            <strong>Subject:</strong>
            <%= escapeHtml(ticket.getSubject()) %>
        </p>

        <p>
            <strong>Category:</strong>
            <%= escapeHtml(ticket.getCategoryName()) %>
        </p>

        <p>
            <strong>Description:</strong>
            <%= escapeHtml(ticket.getDescription()) %>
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

            <%= ticket.getAssignedAdminId() == null
                    ? "Not assigned yet"
                    : ticket.getAssignedAdminId() %>
        </p>

        <p>
            <strong>Created Date:</strong>

            <%= ticket.getCreatedAt() == null
                    ? "Not available"
                    : dateFormat.format(ticket.getCreatedAt()) %>
        </p>

        <p>
            <strong>Last Updated:</strong>

            <%= ticket.getUpdatedAt() == null
                    ? "Not available"
                    : dateFormat.format(ticket.getUpdatedAt()) %>
        </p>

    </section>

    <hr>

    <section class="ticket-comments">

        <h2>Ticket Comments</h2>

        <% if (comments == null || comments.isEmpty()) { %>

            <p>No comments available yet.</p>

        <% } else { %>

            <% for (TicketComment comment : comments) { %>

                <div class="comment-item">

                    <p>
                        <strong>Comment ID:</strong>
                        <%= comment.getCommentId() %>
                    </p>

                    <p>
                        <strong>Posted By:</strong>

                        <% if (comment.getEmployeeId() != null) { %>
                            Employee #<%= comment.getEmployeeId() %>
                        <% } else if (comment.getAdminId() != null) { %>
                            Admin #<%= comment.getAdminId() %>
                        <% } else { %>
                            Unknown
                        <% } %>
                    </p>

                    <p>
                        <strong>Comment:</strong>
                        <%= escapeHtml(comment.getCommentText()) %>
                    </p>

                    <p>
                        <strong>Date:</strong>

                        <%= comment.getCreatedAt() == null
                                ? "Not available"
                                : dateFormat.format(comment.getCreatedAt()) %>
                    </p>

                </div>

                <hr>

            <% } %>

        <% } %>

        <h3>Add a Comment</h3>

        <form method="post"
              action="<%= contextPath %>/ticket/comments">

            <input type="hidden"
                   name="ticketId"
                   value="<%= ticket.getTicketId() %>">

            <textarea
                    name="commentText"
                    rows="4"
                    maxlength="2000"
                    required
                    placeholder="Enter your comment here..."></textarea>

            <br><br>

            <button type="submit">
                Submit Comment
            </button>

        </form>

    </section>

    <hr>

    <section class="ticket-history">

        <h2>Ticket History</h2>

        <% if (historyList == null || historyList.isEmpty()) { %>

            <p>No ticket history available yet.</p>

        <% } else { %>

            <% for (TicketHistory history : historyList) { %>

                <div class="history-item">

                    <p>
                        <strong>Old Status:</strong>
                        <%= escapeHtml(history.getOldStatus()) %>
                    </p>

                    <p>
                        <strong>New Status:</strong>
                        <%= escapeHtml(history.getNewStatus()) %>
                    </p>

                    <p>
                        <strong>Changed By:</strong>

                        <% if (history.getChangedByEmployeeId() != null) { %>
                            Employee #<%= history.getChangedByEmployeeId() %>
                        <% } else if (history.getChangedByAdminId() != null) { %>
                            Admin #<%= history.getChangedByAdminId() %>
                        <% } else { %>
                            System
                        <% } %>
                    </p>

                    <p>
                        <strong>Change Note:</strong>
                        <%= escapeHtml(history.getChangeNote()) %>
                    </p>

                    <p>
                        <strong>Date:</strong>

                        <%= history.getChangedAt() == null
                                ? "Not available"
                                : dateFormat.format(history.getChangedAt()) %>
                    </p>

                </div>

                <hr>

            <% } %>

        <% } %>

    </section>

    <br>

    <a href="<%= contextPath %>/employee/tickets">
        Back to My Tickets
    </a>

    <br><br>

    <a href="<%= contextPath %>/employee-dashboard.html">
        Back to Dashboard
    </a>

</div>

</body>
</html>