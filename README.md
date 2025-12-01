
FILE STRUCTURE:

src/
├── main/
│   ├── java/com/automation/
│   │   ├── config/
│   │   │   └── ConfigurationManager.java
│   │   ├── driver/
│   │   │   └── DriverManager.java
│   │   ├── pages/
│   │   │   ├── BasePage.java
│   │   │   ├── LoginPage.java
│   │   │   ├── ProductsPage.java
│   │   │   ├── CartPage.java
│   │   │   └── CheckoutPage.java
│   │   ├── utils/
│   │   │   ├── ExcelReader.java
│   │   │   ├── DBConnection.java
│   │   │   ├── RedisClient.java
│   │   │   └── ScreenshotUtils.java
│   │   └── enums/
│   │       └── BrowserType.java
│   └── resources/
│       ├── testdata/
│       │   ├── testdata.xlsx
│       │   └── config.properties
│       └── database/
│           └── testdata.sql
└── test/
    ├── java/com/automation/
    │   ├── runners/
    │   │   └── TestRunner.java
    │   ├── stepdefinitions/
    │   │   ├── LoginSteps.java
    │   │   ├── ProductSteps.java
    │   │   ├── CartSteps.java
    │   │   └── CheckoutSteps.java
    │   └── hooks/
    │       └── TestHooks.java
    └── resources/
        └── features/
            ├── login.feature
            ├── products.feature
            ├── cart.feature
            └── checkout.feature
