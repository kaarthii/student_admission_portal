# Student Admission Portal

This project is a simple, server-side rendered web application for a University Admission Portal. It allows administrators to create, read, update, and delete student application records.

The application is built using **Jakarta EE** and **JavaServer Faces (JSF)**, intentionally avoiding any external CSS frameworks like Bootstrap to focus on core, backend-driven UI logic.

---

## Features

* **Student Creation:** A registration form to add new students to the system.
* **Student Dashboard:** A complete list of all registered students displayed in a table.
* **Student Editing:** Re-uses the registration form to update the information of an existing student.
* **Student Deletion:** The ability to remove a student record from the dashboard.
* **Confirmation Page:** A success screen shown after a new student is added.

---

## Technology Stack

* **Platform:** Jakarta EE
* **Web Framework:** JavaServer Faces (JSF)
* **View Layer:** XHTML (Facelets)
* **Backend Logic:** JSF Managed Beans (e.g., `StudentBean.java`)
* **Styling:** Plain HTML with minimal inline CSS. No Bootstrap, icons, or custom colors are used.
* **Application Server:** Requires a Jakarta EE compatible server (e.g., WildFly, GlassFish, Payara).

---

## Project Pages

This project consists of four main pages:

1.  **`welcome.xhtml`**
    * The main landing page for the portal.
    * Provides navigation to start a new admission or view the admin dashboard.

2.  **`registration.xhtml`**
    * A form for submitting a new student application.
    * Collects first name, last name, email, phone, age, and desired course.
    * This form is also used for editing existing student records.

3.  **`dashboard.xhtml`**
    * The main admin panel that displays all students in the database.
    * Shows all student details (ID, Name, Contact, Course).
    * Provides "Edit" and "Delete" links for each student.

4.  **`confirmation.xhtml`**
    * A simple success page that appears after a new student is successfully submitted through the registration form.
    * It displays a summary of the data that was just entered.

---

## How to Run

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/your-username/your-repo-name.git](https://github.com/your-username/your-repo-name.git)
    ```

2.  **Open in your IDE:**
    * Open the project in an IDE that supports Java/Jakarta EE (e.g., IntelliJ IDEA Ultimate, Eclipse for Enterprise Developers).

3.  **Configure Application Server:**
    * Ensure you have a Jakarta EE server (like **WildFly**) set up and configured in your IDE.

4.  **Build & Deploy:**
    * Build the project (this will likely create a `.war` file).
    * Deploy the `.war` file to your application server.

5.  **Access the Application:**
    * Once deployed, the application will be available at your server's address. The welcome page is typically at:
    * `http://localhost:8080/admission-portal/welcome.xhtml` (The context path `admission-portal` may vary based on your configuration).
