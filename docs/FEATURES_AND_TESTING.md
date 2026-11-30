# BankEase feature map and manual test guide

## Customer navigation
Dashboard → My Accounts → Account Details; Open Account → My Applications; Deposit; Withdraw; Fund Transfer; Transaction History; Notifications; My Profile.

## Administrator navigation
Dashboard → Customer Management → Customer Details; Account Management; Account Requests; Transaction Monitoring; Reports & Analytics; Notifications; Admin Profile.

## Suggested end-to-end test

1. Sign in as administrator and verify the admin dashboard.
2. Register two customer accounts in separate browser sessions.
3. Sign in as customer A and submit a Savings account application with a small test opening deposit.
4. Return to admin and approve the application. Confirm the account number is created.
5. Repeat for customer B so there is a recipient account.
6. As customer A, deposit a test amount, withdraw a smaller amount, and transfer an amount to customer B.
7. Confirm sender and recipient balances and both transfer transaction entries.
8. Freeze customer A's account in the admin panel and verify that deposit, withdrawal and transfer are blocked.
9. Reactivate it and verify that operations work again.
10. Verify that customer A cannot access customer B's account by changing the account ID in a URL.
11. Verify that account requests and transaction records remain visible to the correct roles.

Use only disposable local test data. This educational application is not intended for real financial transactions.
