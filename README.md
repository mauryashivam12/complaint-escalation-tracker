# Complaint & Escalation Tracker

A production-inspired Spring Boot REST API that manages customer complaints with SLA-based automatic escalation.

## Features

- Raise complaints with priority levels (LOW, MEDIUM, HIGH)
- Assign complaints to support agents
- SLA-based auto escalation via scheduled background job
- 3-level escalation chain: Agent → Manager → Senior Manager
- Full audit trail of every escalation event
- Global exception handling with consistent error responses
- Input validation on all request bodies

## Tech Stack

- Java 17
- Spring Boot 3.x
- Spring Data JPA
- MySQL
- Lombok
- Maven

## Getting Started

### Prerequisites
- Java 17
- MySQL
- Maven

### Setup

1. Clone the repository
   git clone https://github.com/mauryashivam12/complaint-escalation-tracker.git

2. Create a MySQL database
   CREATE DATABASE complaint_tracker;

3. Set environment variables
   DB_USERNAME=your_mysql_username
   DB_PASSWORD=your_mysql_password

4. Run the application
   mvn spring-boot:run

### ER Diagram
![ER Diagram](./docs/ER-Diagram.png)

## API Endpoints

### Departments
- POST /api/departments - Create department

### Users
- POST /api/users - Register user
- GET /api/users/{id} - Get user by id

### Agents
- POST /api/agents - Register agent
- GET /api/agents - Get all agents

### Complaints
- POST /api/complaints - Raise a complaint
- GET /api/complaints/{id} - Get complaint by id
- PUT /api/complaints/{id}/assign - Assign to agent
- PUT /api/complaints/{id}/status - Update status
- GET /api/complaints/user/{userId} - Get complaints by user
- GET /api/complaints/status/{status} - Filter by status

### Escalation
- POST /api/escalation-rules - Create SLA rule
- GET /api/escalation-rules - Get all rules
- GET /api/escalations/{complaintId} - Get escalation history

## Escalation Flow

OPEN → ASSIGNED → IN_PROGRESS → RESOLVED
↓ (SLA breached)
ESCALATED (assigned to Manager)
↓ (SLA breached again)
ESCALATED_L2 (assigned to Senior Manager)



## Author
Shivam Maurya
GitHub: https://github.com/mauryashivam12