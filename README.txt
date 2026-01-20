StyleStop68 - Textile Shop Management System
==============================================

Project Structure (MVC Architecture):
-------------------------------------
- src/model      : Data classes (User.java)
- src/view       : UI classes (LoginView.java, DashboardView.java)
- src/controller : Logic classes (UserController.java, ProductController.java)
- src/database   : Database connection (DBConnection.java)

Prerequisites:
--------------
1. Java Development Kit (JDK) 8 or later.
2. MySQL Server (e.g., XAMPP, WAMP).
3. NetBeans IDE (recommended) or any Java IDE.

Setup Instructions:
-------------------
1. Database Setup:
   - Open your MySQL management tool (e.g., phpMyAdmin).
   - Import the `database.sql` file located in this folder.
     OR
   - Copy the contents of `database.sql` and run it in your SQL query window.
   - This will create the database `style_stop_68` and the necessary tables.

2. Run the Application:
   - Open the project in your IDE.
   - Run the `src/view/LoginView.java` file.

Login Credentials:
------------------
- Manager (Admin)
  Username: admin
  Password: admin123

- Clerk (Sales)
  Username: clerk
  Password: clerk123

Troubleshooting:
----------------
- If you get a "Connection Error", ensure your MySQL server is running and the credentials in `src/database/DBConnection.java` match your setup.
