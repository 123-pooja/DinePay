DinePay

Food Delivery & Digital Banking Integration System

DinePay is a self-developed food delivery web application with a simulated digital banking payment system. It allows users to browse food items, manage their shopping cart, complete checkout, and experience different payment methods.

The project also includes automated UI testing using Selenium WebDriver and TestNG.

Technology Stack

Frontend

- HTML5
- CSS3
- JavaScript

Automation Testing

- Java
- Selenium WebDriver
- TestNG
- Maven
- Chrome WebDriver

Main Features

Food Ordering

- Browse available food items
- View popular food categories
- Add food items to cart
- Update item quantities
- Remove items from cart
- Store cart information using LocalStorage

Checkout

- Customer details
- Delivery address
- Order summary
- Total amount calculation
- Form validation

Payment Integration (Simulation)

- UPI payment simulation
- Debit card payment simulation
- Net banking simulation
- Demo bank login
- OTP verification
- Cash on Delivery
- Payment success and failure handling
- Order confirmation

Note: Payment methods are simulated for educational purposes. No real banking transactions or payment gateway integrations are performed.

Selenium Automation Testing

The project includes 38 Selenium TestNG test methods covering:

- Homepage and food listings
- Cart functionality
- Quantity management
- Checkout and form validation
- Order summary and amount verification
- UPI payment
- Debit card validation
- Net banking
- Demo bank login
- OTP verification
- Cash on Delivery
- Payment success and failure scenarios

Test Execution Results

Metric| Result
Total Test Methods| 38
Passed| 38
Failed| 0
Skipped| 0
Build Status| SUCCESS

Tests are executed using Maven and organized through the TestNG suite configuration.

How to Run the Project

1. Clone the repository

git clone https://github.com/123-pooja/DinePay.git

2. Open the project

Open the DinePay folder in IntelliJ IDEA.

3. Run the frontend

Open "frontend/index.html" in a browser.

4. Execute Selenium tests

Run the following Maven command from the project root:

mvn test

5. Generate the HTML test report

mvn surefire-report:report

The Maven Surefire report is generated at:

target/site/surefire-report.html

The TestNG report is available under:

target/surefire-reports/index.html

Project Status

- Frontend development completed.
- Shopping cart and checkout functionality implemented.
- Simulated payment workflows implemented.
- Selenium automation suite completed.
- 38 test methods passed in the full Maven test execution.
- HTML test reports generated.

Author

DinePay – Personal Development and Automation Testing Project.