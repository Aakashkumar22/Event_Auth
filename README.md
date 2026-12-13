# 🎟️ Event Ticket Booking System

A full-stack Event Booking System built for the Incubyte TDD Kata. It features a robust Spring Boot backend, a MySQL database, and a responsive Single Page Application (SPA) frontend built with Vanilla JavaScript and Tailwind CSS.

## 🎥 Click here for Demo of the Project
👉 [Project demo Link click 👉 Here to watch](https://drive.google.com/file/d/1XvirgcHCCZxIyvOMuYmE7D25InfGjS7V/view?usp=sharing)

Link: <https://drive.google.com/file/d/1XvirgcHCCZxIyvOMuYmE7D25InfGjS7V/view?usp=sharing>

## ✨ Features
- **Authentication:** JWT-based login and registration with Role-Based Access Control (Admin vs. User).
- **Event Management (Admin):** Create, update, delete events, and add seats to existing events.
- **Event Search (Public):** Search events by name, venue, category, date range, or price range.
- **Booking System (User):** Book tickets, view personal bookings, and cancel bookings.
- **Business Rules Enforced:** 
  - Unique event codes.
  - No booking past events.
  - Ticket counts cannot exceed available seats.
  - Cancellations return seats to the event pool.
- **TDD:** Comprehensive test suite using JUnit 5 and Mockito.
  
## 🛠️ Tech Stack
- **Backend:** Java 17, Spring Boot 3.x, Spring Security (JWT), Spring Data JPA
- **Database:** MySQL 8
- **Frontend:** HTML5, Vanilla JavaScript, Tailwind CSS (via CDN)
- **Testing:** JUnit 5, Mockito, Spring Boot Test (MockMvc)
- **Build Tool:** Gradle
- 

---
##  🚀 Setup Instructions

### Prerequisites
- Java 17 or higher
- MySQL 8+
- Gradle (or use the included `./gradlew` wrapper)

### 1. Database Setup
1. Open your MySQL client and create a database named `event_booking`:
   ```sql
   CREATE DATABASE event_booking;

### Application Configuration
2. Open src/main/resources/application.properties and update the database credentials to match your local setup:

### application .properties
spring.datasource.url=jdbc:mysql://localhost:3306/event_booking?createDatabaseIfNotExist=true
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD

### Running the Application
In the root directory, run the backend:

bash
/gradlew bootRun
- **The application will start on http://localhost:8081**.

Open your browser and navigate to the frontend:
http://localhost:8081/index.html

### Running Tests
- **To execute the TDD test suite, run:**

bash
/gradlew test
### Screenshots



### Login Page
<img width="959" height="415" alt="image" src="https://github.com/user-attachments/assets/e01bcc75-0473-4e9c-a008-8c7ff4f25d50" />
<img width="956" height="455" alt="image" src="https://github.com/user-attachments/assets/b5c7921f-96a8-4d26-83b7-3ccee31e2b3a" />



### Event Dashboard (User View)

<img width="959" height="457" alt="image" src="https://github.com/user-attachments/assets/f8f6eef9-f4bd-4624-bacb-41c003ee24e1" />


### Admin Panel (Create & Manage Events)


<img width="948" height="479" alt="image" src="https://github.com/user-attachments/assets/1526fb63-0ae9-4396-809d-912c5cab1ae7" />
<img width="953" height="452" alt="image" src="https://github.com/user-attachments/assets/402677cd-1022-493f-aa56-d542690aaa95" />




### My Bookings (User View)
<img width="671" height="271" alt="image" src="https://github.com/user-attachments/assets/8b7e41e3-bc83-4413-813c-ac5414b0eb58" />
<img width="949" height="473" alt="image" src="https://github.com/user-attachments/assets/5358cc76-2fec-45d6-a49c-fb55e21614ac" />
<img width="951" height="439" alt="image" src="https://github.com/user-attachments/assets/69806fc9-2097-4bbf-818a-414af95462ac" />


## Database Registered Users
<img width="623" height="265" alt="image" src="https://github.com/user-attachments/assets/09ea9b5b-70b6-4160-aa90-223a85b9a49b" />

### Database Registered Bookings
<img width="637" height="266" alt="image" src="https://github.com/user-attachments/assets/cf7281cd-d047-4c74-9bc5-9e20cdf9a949" />


##  Registered Events
<img width="654" height="198" alt="image" src="https://github.com/user-attachments/assets/0734675b-2428-4dac-a3a4-d14e30e8b21b" />



### Test Report
<img width="817" height="445" alt="image" src="https://github.com/user-attachments/assets/438bdfb7-f6d4-494a-82b0-9a83aa645d7d" />

<img width="877" height="386" alt="image" src="https://github.com/user-attachments/assets/135af86c-fe7e-451b-a249-1098209ebeb4" />



### My AI Usage
Which AI tools were used?
- **I used an AI assistant (Claude/ChatGPT) to assist with code generation, architectural planning, and debugging throughout this assessment**.

  ### How was it used?
- **Boilerplate Generation: Used AI to generate initial Spring Boot entity structures, repository interfaces, and DTOs to save time on repetitive syntax**.

### TDD: 
- **Used AI to brainstorm edge cases for the Booking rules (e.g., canceling after the event starts, double-canceling, insufficient seats)**.

- **Debugging: Used AI to troubleshoot Spring Security 6 configuration errors, specifically resolving the CORS conflicts, AuthenticationManager bean injection, and the postProcess crash.**

### Frontend: 
- **Used AI to generate the Vanilla JS and Tailwind CSS SPA quickly to fulfill the full-stack requirement without getting bogged down in React build tooling**

### Documentation: Used AI to help structure this README and format the API documentation.

### Reflection on AI Impact
- **Using AI significantly accelerated the development process, particularly for syntax-heavy configurations like Spring Security 6 and Tailwind CSS. It allowed me to focus on the core business logic and TDD rather than getting stuck on configuration syntax.**

- **However, AI-generated code required strict review. For example, early AI-generated code had flaws like missing the ROLE_ prefix in Spring Security, using deprecated WebMvcConfigurer CORS, and missing the NullPointerException checks for seatsAvailable. The TDD process and manual debugging were crucial in catching these flaws and ensuring the backend is robust and production-ready.**



## Future Scope

If given more time, the following features would be implemented to make the system production-ready and scalable:

1. **Payment Gateway Integration:** Integrate Stripe or Razorpay to handle actual financial transactions during the booking process.
2. **Concurrency Control:** Implement Optimistic Locking (`@Version`) or Pessimistic Locking in the database to handle race conditions. This prevents the "double-booking" issue when thousands of users try to book the last remaining ticket simultaneously.
3. **Email Notifications:** Integrate JavaMailSender or SendGrid to send automated ticket confirmations and cancellation emails to users.
4. **Pagination & Sorting:** Refactor the `GET /api/events` and `GET /api/bookings/me` endpoints to return `Page<T>` instead of `List<T>`. This is critical for performance as the database grows.
5. **React/Next.js Frontend:** Migrate the Vanilla JS frontend to a modern React framework with State Management (Redux/Zustand) for better component reusability and state handling.
6. **Caching:** Introduce Redis to cache frequently accessed events (like the dashboard) to reduce database load.
7. **Rate Limiting:** Implement Bucket4j or a similar library to prevent API abuse (e.g., brute-force attacks on the login endpoint).
8. **Role Management UI:** Build a UI for the Admin to promote a normal User to an Admin, or manage user bans.


