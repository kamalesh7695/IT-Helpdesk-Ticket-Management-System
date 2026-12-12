# IT Helpdesk & Ticket Management System

A web-based IT Helpdesk application developed using Java, Jakarta Servlets, JDBC, Oracle Database, HTML, CSS and JavaScript.

The application allows employees to raise IT support tickets and track their progress. Support staff can manage tickets, assign them and update their status.

## Application Screenshots

### 1. Homepage
![Homepage](screenshots/01-homepage.png.png)

### 2. Employee Login
![Employee Login](screenshots/02-employee-login.png.png)

### 3. Employee Dashboard
![Employee Dashboard](screenshots/03-employee-dashboard.png.png)

### 4. Create Ticket
![Create Ticket](screenshots/04-create-ticket.png.png)

### 5. My Tickets
![My Tickets](screenshots/05-my-tickets.png.png)

### 6. Ticket Details
![Ticket Details](screenshots/06-ticket-details.png.png)

### 7. Admin Login
![Admin Login](screenshots/07-admin-login.png.png)

### 8. Admin Dashboard
![Admin Dashboard](screenshots/08-admin-dashboard.png.png)

### 9. Admin Tickets
![Admin Tickets](screenshots/09-admin-tickets.png.png)

### 10. Admin Ticket Details
![Admin Ticket Details](screenshots/10-admin-ticket-details.png.png)

## Technologies Used

- Java 17
- Jakarta Servlets 6.0
- JDBC
- Oracle Database Free
- HTML5
- CSS3
- JavaScript
- Apache Tomcat 10.1
- Maven
- IntelliJ IDEA

## Features

### Employee Module
- Employee registration and login
- Secure password hashing using PBKDF2
- Employee dashboard
- Create support tickets
- View submitted tickets
- View ticket details
- Add comments to tickets
- View ticket history
- Cancel open tickets
- Session-based authentication

### Admin Module
- Admin login and logout
- Admin dashboard
- View all support tickets
- View ticket details
- Assign tickets to support staff
- Update ticket status
- Update ticket priority
- View ticket history

## Ticket Management

### Ticket Priorities
- LOW
- MEDIUM
- HIGH
- URGENT

### Ticket Statuses
- OPEN
- IN_PROGRESS
- RESOLVED
- CLOSED
- CANCELLED

## Database

Oracle Database is used to store employee accounts, admin accounts, tickets, categories, comments and ticket history.

Main database tables:

- EMPLOYEES
- ADMINS
- TICKET_CATEGORIES
- TICKETS
- TICKET_COMMENTS
- TICKET_HISTORY

## Project Setup

### Prerequisites

- JDK 17
- Oracle Database Free
- Apache Tomcat 10.1
- Maven
- IntelliJ IDEA

### Database Configuration

Configure the following environment variables before running the application:

- `HELPDESK_DB_URL`
- `HELPDESK_DB_USERNAME`
- `HELPDESK_DB_PASSWORD`

Example database URL:

`jdbc:oracle:thin:@//localhost:1521/freepdb1`

Never commit database passwords or other secrets to GitHub.

### Build the Project

Run:

```bash
mvn clean package
```

### Deploy the Application

Deploy the generated WAR file:

`target/it-helpdesk-ticket-management-system-1.0-SNAPSHOT.war`

Copy it to the Apache Tomcat `webapps` directory and start Tomcat.

Open the application:

`http://localhost:8080/it-helpdesk-ticket-management-system-1.0-SNAPSHOT/`

## Security

- Password hashing using PBKDF2
- Session-based authentication
- Protected employee and admin pages
- Database credentials managed through environment variables

## Developer

Developed as a Java web development portfolio project.