# NEXORA Digital Marketing Management System

NEXORA is my final project for **ITS1066 – Professional Software Project in IT** (HDSE 77). 
It is a JavaFX desktop application for managing the daily work of a digital marketing agency. 
The system keeps clients, services, quotations, campaigns, creative work, employees and payments in one MySQL database.

**Student:** M. Sashini Upeksha  
**Student ID:** 252771022

## Main features

- Login with separate Admin, Manager, Employee and Client workspaces
- Client, employee, service, package and subscription management
- Service requests, quotations, review and approval, and invoice creation
- Campaigns, projects, tasks, content and graphic design reviews
- Attendance, leave, payroll and salary payment records
- Invoices, partial payments, balances and payment receipts
- Dashboard summaries, light/dark themes, search and role-based access
- CSV, Excel and JasperReports PDF downloads

The PDF reports include separate layouts for invoices, quotations, payment receipts and salary slips. 
Report templates are stored as JRXML files in `src/main/resources/reports`.

## Technologies

Java 26, JavaFX, FXML, CSS, MySQL, JDBC, Maven and JasperReports 7.1.1.

## Run the project

1. Install **JDK 26** and start a local MySQL server.
2. Create the database by running [`database/schema.sql`](database/schema.sql) in MySQL Workbench. The database name is `nexora_db`.
3. Open `pom.xml` in IntelliJ IDEA and reload the Maven dependencies.
4. Update the database connection if your MySQL username or password is different. The default is `root` / `1234` on `localhost:3306`. You can set `NEXORA_DB_URL`, `NEXORA_DB_USER` and `NEXORA_DB_PASSWORD` as environment variables.
5. Run `lk.ijse.nexora.AppInitializer` from IntelliJ IDEA. You can also run the Maven JavaFX target with `mvn javafx:run`.

On a new database with no users, the login screen allows creation of the first Admin account. Use a password of at least eight characters.

## Project structure

| Path | Contents                                                |
| --- |---------------------------------------------------------|
| `src/main/java/lk/ijse/nexora/controller` | JavaFX controllers and screen actions                   |
| `src/main/java/lk/ijse/nexora/model` | Model classes                                           |
| `src/main/java/lk/ijse/nexora/model/core` | Database access, validation, permissions and report logic |
| `src/main/resources/view` | FXML screens                                            |
| `src/main/resources/css` | Application styles and light/dark themes                |
| `src/main/resources/reports` | JasperReports JRXML templates                           |
| `database` | MySQL schema |                                          

The main application flow is 
**FXML screen → controller → model/core → MySQL**. 
The report screen creates business summaries from saved records. 
In a module table, selecting an Invoice, Quotation, Payment or SalaryPayment record and clicking 
**Download PDF** creates its document or receipt. 
**Export CSV** saves plain data; **Export Excel** creates a formatted workbook.

## Scope

Social account and post details are stored locally.
The project does not publish directly to social platforms or send email/SMS. 
