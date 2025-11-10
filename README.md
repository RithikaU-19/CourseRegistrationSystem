# 🎓 University Course Registration System

A **Java Swing + MySQL** desktop application that allows **students**, **professors**, and **admins** to efficiently manage university course registrations through an intuitive graphical interface.

## 🚀 Features

### 👩‍🎓 Student Module

* Register and log in as a student
* View all available courses
* Register for a course
* Drop a registered course
* View all enrolled courses

### 👨‍🏫 Professor Module

* Register and log in as a professor
* View available courses
* Select courses to teach
* View course offerings and enrolled students

### 🛠️ Admin Module

* Log in as admin (default credentials: `admin / admin123`)
* Create, modify, or remove courses
* View all existing courses

---

## 🗃️ Database Structure (MySQL)

Database name: **`course_registration`**

use the database.db code to create database just copy paste the code to the mysql.

It contains the following tables:

* `students`
* `professors`
* `courses`
* `registrations`
* `teaches`

## ⚙️ Setup Instructions

### Prerequisites

* **Java JDK 8 or higher**
* **MySQL Server**
* **MySQL Connector JAR** (`mysql-connector-j-9.5.0.jar`)
* **IDE** (Eclipse / IntelliJ / VS Code)

### Steps

1. Clone this repository:

   ```bash
   git clone https://github.com/<your-username>/course-registration-system.git
   ```
2. Import the project into your IDE.
3. Add the **MySQL Connector JAR** to your project’s classpath.
4. Run the provided SQL script in MySQL.
5. Update the database connection details in the code if needed:

   ```java
   conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/course_registration", "root", "root");
   ```
6. Run the project:

   ```bash
   javac -cp "lib/mysql-connector-j-9.5.0.jar" CourseRegistrationSystem.java
   java -cp ".;lib/mysql-connector-j-9.5.0.jar" CourseRegistrationSystem
   ```

---

## 🖼️ Screenshots

<img width="717" height="514" alt="Screenshot 2025-11-10 150905" src="https://github.com/user-attachments/assets/afce833e-ec35-46ab-96c7-e6c222fa3c26" />
<img width="714" height="498" alt="Screenshot 2025-11-10 150918" src="https://github.com/user-attachments/assets/033958ad-3475-487c-b0af-1db183468dab" />
<img width="846" height="573" alt="Screenshot 2025-11-10 152735" src="https://github.com/user-attachments/assets/08580266-ddfc-4c1c-8d3e-39f71a0744c2" />
<img width="852" height="627" alt="Screenshot 2025-11-10 152743" src="https://github.com/user-attachments/assets/c2b70eab-386e-4de5-872b-a73c29cc2384" />
<img width="753" height="578" alt="Screenshot 2025-11-10 152827" src="https://github.com/user-attachments/assets/15e1c12a-257e-453f-9989-f283a5410f03" />
<img width="847" height="605" alt="Screenshot 2025-11-10 152937" src="https://github.com/user-attachments/assets/254e7443-4481-4f48-a7c4-de5a2192f38a" />


## 🧩 Tech Stack

* **Frontend:** Java Swing
* **Backend:** Java JDBC
* **Database:** MySQL
* **IDE Used:** IntelliJ IDEA / Eclipse
* **Library:** MySQL Connector J

---

## 🏫 Project Overview

This system demonstrates the use of **object-oriented programming**, **database connectivity**, and **modular design** in Java.
It supports three distinct roles—**Student**, **Professor**, and **Admin**—each with dedicated functionalities to manage course enrollments, offerings, and maintenance.

---

## 🧠 Future Enhancements

* Add password encryption for better security
* Include course scheduling and timing management
* Generate downloadable student course reports
* Support multiple admin accounts

---

## 🧑‍💻 Author

**Rithika Umasankar**
📧 [rithika2k2005@gmail.com](mailto:rithika2k2005@gmail.com)
💻 *Developed as part of the Software Project Course*

