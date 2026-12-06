# Shopping Cart BDD

Behaviour Driven Development test suite for a simple Shopping Cart, built with
**Cucumber 7**, **JUnit 5**, and **Maven** — Automated Software Testing lab (Part A).

## System Under Test (`shop.Cart`)
- **Catalogue:** Pen $2, Notebook $5, Backpack $40, Headphones $60 (max 10 of each)
- **Discount codes:** `SAVE10` = 10% off; `SAVE20` = 20% off on subtotals of $100+
- **Shipping:** $5, free when the discounted subtotal is $50 or more

## Requirements
- Java 17+
- Maven 3.8+

## Project Structure
```
shopping-cart-bdd/
├── pom.xml
├── README.md
├── reports/                         # generated HTML + JSON reports
└── src/
    ├── main/java/shop/Cart.java     # the system under test
    └── test/
        ├── java/
        │   ├── runner/RunCucumberTest.java
        │   └── steps/
        │       ├── World.java            # shared state (picocontainer)
        │       ├── CartSteps.java        # main step definitions
        │       └── CartErrorSteps.java   # error-handling steps
        └── resources/
            ├── features/cart.feature
            └── junit-platform.properties
```

## How to Run

### Run all tests
```
mvn test
```

### Run by tag
```
mvn test "-Dcucumber.filter.tags=@smoke"
mvn test "-Dcucumber.filter.tags=@negative"
mvn test "-Dcucumber.filter.tags=not @negative"
```

## Reports
After running the tests, open:
- `reports/cucumber-report.html` — visual report
- `reports/cucumber-report.json` — raw data

## Features Covered
- Gherkin scenarios (Given/When/Then/And/But), step definitions, negative scenarios
- Background, Scenario Outline with Examples, Data Tables
- Custom parameter type (money), Hooks, Tags
- Shared World via picocontainer with expected-error checks