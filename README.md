# BankEase – Online Banking Management System

BankEase is a Java 17 and Spring Boot web application for learning and demonstrating basic online banking workflows. It has separate multi-page Customer and Administrator portals with a clean red-and-white interface.

> **Educational project only.** BankEase is not connected to a real bank and must not be used to handle real money or sensitive production banking data.

## Main features

### Customer portal
- Customer registration and secure login (BCrypt password hashing).
- Dedicated dashboard with balance and account summaries, quick actions and recent activity.
- View accounts and individual account details.
- Submit Savings or Current account applications with contact, address and nominee information.
- Track account application status.
- Deposit, withdraw and transfer funds between BankEase accounts.
- Validate positive amounts, account ownership, active status and sufficient balance.
- View transaction history and search transaction rows.
- Update display name and change password.
- In-app notifications for application decisions and banking activity.

### Administrator portal
- Separate administrator dashboard and navigation.
- Customer list, search and customer detail page.
- Account list, search and status filters.
- Activate or freeze accounts; permanently delete an account after confirmation.
- Review, approve or reject account applications. Approval creates the account number and opening-deposit record.
- Read-only system-wide transaction monitoring.
- Basic account and transaction summaries with simple bar visualisations.
- Administrative alerts, profile update and password change.

## Technology stack

- Java 17
- Spring Boot 3.4.5
- Spring MVC and Thymeleaf
- Spring Security
- Spring Data JPA / Hibernate
- MySQL
- HTML, CSS and JavaScript
- Maven

## Requirements

1. JDK 17 or later.
2. IntelliJ IDEA (or another Java IDE).
3. MySQL Server and MySQL Workbench.
4. Maven support (IntelliJ can import and run the Maven project).

## Important: preserve your existing database

This project is designed to continue using your existing database named `bankease`.

**Before the first upgraded run, back up the existing database. Do not drop or recreate it.** From PowerShell or Command Prompt:

```powershell
mysqldump -u root -p bankease > bankease_backup_before_upgrade.sql
```

Check that the backup file was created and that your existing database contains the expected tables and records. The application uses `spring.jpa.hibernate.ddl-auto=update`, so Hibernate can add the new `account_requests` and `notifications` tables and any compatible missing columns. It does not intentionally delete existing tables or records. Review any schema changes before using valuable data.

The `database/bankease.sql` file is intentionally non-destructive. If the database already exists, you do not need to import it again.

## Configure the MySQL connection

The application does not contain a database password. It reads the password from the `DB_PASSWORD` environment variable.

### Option A – IntelliJ IDEA

1. Open the `BankEase` project in IntelliJ.
2. Open **Run → Edit Configurations**.
3. Select the `BankEaseApplication` run configuration (create an Application configuration if required).
4. Set the main class to `com.bankease.BankEaseApplication`.
5. Add this environment variable under **Environment variables**:

   `DB_PASSWORD=your_local_mysql_password`

6. Keep the default connection settings in `src/main/resources/application.properties`, or set `DB_URL` and `DB_USERNAME` if your MySQL setup differs.
7. Apply the configuration.

### Option B – PowerShell

```powershell
$env:DB_PASSWORD = "your_local_mysql_password"
mvn spring-boot:run
```

Do not commit your real password, `.env` files, or local configuration to GitHub.

## Database setup

If you are setting up a new local environment with no `bankease` database, create it once:

```sql
CREATE DATABASE IF NOT EXISTS bankease;
```

For your existing installation, keep the existing `bankease` database and use the backup-first upgrade steps above.

## Run the application

1. Open the folder containing `pom.xml` in IntelliJ IDEA.
2. Allow IntelliJ to import Maven dependencies.
3. Configure `DB_PASSWORD` as described above.
4. Run `src/main/java/com/bankease/BankEaseApplication.java`.
5. Open [http://localhost:8081](http://localhost:8081).

The application uses port `8081` by default. You can override it with the `SERVER_PORT` environment variable.

## Initial administrator login

If no administrator with this email exists, the application creates one on startup:

- Email: `admin@bankease.com`
- Initial password: `Admin@123`

The bootstrap process only creates this account when it does not already exist. It does **not** reset an existing administrator's password. Change the initial password after the first login.

Customers can register from the login page.

## Main page routes

| Area | Route |
|---|---|
| Login | `/login` |
| Customer registration | `/register` |
| Customer dashboard | `/customer/dashboard` |
| My accounts | `/account/details` |
| Open account application | `/account/open` |
| My applications | `/account/requests` |
| Deposit | `/account/deposit` |
| Withdraw | `/account/withdraw` |
| Fund transfer | `/account/transfer` |
| Transaction history | `/account/transactions` |
| Customer profile | `/profile` |
| Customer notifications | `/notifications` |
| Admin dashboard | `/admin/dashboard` |
| Customer management | `/admin/customers` |
| Account management | `/admin/accounts` |
| Account requests | `/admin/requests` |
| Transaction monitoring | `/admin/transactions` |
| Reports | `/admin/reports` |

## Project structure

```text
BankEase/
├── database/                 # Non-destructive database setup notes
├── docs/                     # Setup and testing notes
├── src/
│   ├── main/java/com/bankease/
│   │   ├── config/            # Spring Security configuration
│   │   ├── controller/        # Authentication, customer, admin and profile routes
│   │   ├── entity/            # JPA entities
│   │   ├── repository/        # Spring Data repositories
│   │   └── service/           # Banking and notification business logic
│   └── main/resources/
│       ├── static/css/        # Red-and-white responsive theme
│       ├── static/js/         # Table search interactions
│       ├── templates/         # Customer, admin and authentication pages
│       └── application.properties
├── .env.example
├── .gitignore
└── pom.xml
```

## Testing checklist

- Register a new customer and sign in.
- Submit an account application and verify that it appears as Pending.
- Sign in as admin and approve or reject the request.
- Verify that an approved account appears in the customer's My Accounts page.
- Test a valid deposit and confirm the balance and transaction history update.
- Test a withdrawal with sufficient and insufficient funds.
- Test a transfer between two active accounts.
- Freeze an account as admin and confirm that restricted operations are blocked.
- Reactivate the account and test again.
- Verify that a customer cannot access another customer's account by changing the URL.
- Verify that customer routes cannot be used to access administrator pages.
- Check that pre-existing customer and account records remain present after the database upgrade.

## Notes and limitations

- Account deletion permanently removes the selected account and its associated transaction rows. This is a destructive educational feature; confirm the account and keep database backups.
- Transfer records are stored as a debit entry on the sender account and a credit entry on the recipient account.
- Reports are basic application summaries, not audited financial statements.
- The project has not been independently security-audited or validated for production banking use.
- Before deploying or sharing a public repository, verify that no credentials, private customer data or local secrets are included.

## Author

**Jinal Choudhary**  
GitHub: [JinalChoudhari](https://github.com/JinalChoudhari)
