
```
README.md
```

---

#  **Unified Web + Mobile Automation Framework (Selenium + Appium + Cucumber + DI)**

### **Designed using Dependency Injection (PicoContainer) | Supports Local + Remote | Web + Mobile**

---

##  **Overview**

This framework is a **unified automation solution** for:

* **Web Testing** using Selenium
* **Mobile Testing** using Appium (Android/iOS)
* **BDD** using Cucumber
* **Parallel Execution**
* **Local & Remote Execution** (Selenium Grid, BrowserStack, Appium Server)
* **Dependency Injection** using PicoContainer
* **Clean, SOLID architecture**

The framework is designed for **scalability, maintainability, and clear separation of concerns**.

---

##  **Architecture Summary**

### 🔹 **Driver Management**

* `DriverFactory` → Creates Web/Mobile drivers (local/remote)
* `DriverManager` → Holds ThreadLocal driver instance
* `CapabilitiesBuilder` → Builds mobile capabilities

### 🔹 **Dependency Injection (DI)**

* `World` → Scenario-scoped container (Page Objects)
* Cucumber injects `World` into StepDefs & Hooks automatically

### 🔹 **Hooks**

* Create driver
* Navigate to URL (web)
* Attach screenshot on failure
* Quit driver

### 🔹 **Page Objects**

* `BasePage` (Web)
* `MobileBasePage` (Mobile)
* All page classes get driver from `DriverManager` (not constructors)

### 🔹 **Context**

* `TestContext` stores scenario-specific data (OTP, orderId, tokens, flags etc.)

### 🔹 **Configuration**

* `ConfigReader` loads config in this order:

    1. **System property** (`-Dxxx=value`)
    2. **Environment variables**
    3. **Properties file** (env-based)

### 🔹 **Runtests.bat**

Interactive execution:

* Choose Web or Mobile
* Choose Browser
* Choose Local or Remote
* Pass Cucumber tags
* No uppercase/lowercase issues (number-based menu)

---

# 📂 **Folder Structure**

```
src
 └── test
      ├── java
      │     ├── core
      │     │     ├── driver
      │     │     │      ├── DriverManager.java
      │     │     │      ├── DriverFactory.java
      │     │     │      ├── CapabilitiesBuilder.java
      │     │     ├── config
      │     │     │      └── ConfigReader.java
      │     │     ├── context
      │     │     │      └── TestContext.java
      │     │     ├── di
      │     │     │      └── World.java
      │     │     ├── utils
      │     │            └── WaitUtils.java
      │     │     
      │     ├── hooks
      │     │      └── TestHooks.java
      │     ├── pages
      │     │      ├── BasePage.java
      │     │      ├── LoginPage.java
      │     │      └── MobileBasePage.java
      │     ├── steps
      │     │      └── LoginSteps.java
      │     └── runner
      │            └── TestRunner.java
      │
      └── resources
             ├── features
             │      └── login.feature
             ├── devconfiguration.properties
             ├── testconfiguration.properties
             └── other env files...

runtests.bat
pom.xml
README.md
```

---

# ▶ **How to Run the Tests**

### **Step 1: Open Terminal / PowerShell**

```
.\runtests.bat
```

### **Step 2: Choose Platform**

```
1. Web
2. Mobile
```

### **Step 3: Follow the Menu**

You will select:

* Browser (Chrome/Firefox)
* Browser mode (Normal/Headless)
* Execution mode (Local/Remote)
* Cucumber tags
* For mobile → local appium or remote cloud

---

#  **Local Web Execution Example**

```
1  ← select Web
@login
1  ← Chrome
1  ← Normal
1  ← Local
```

Runs:

```
mvn clean test -Dplatform=web -Dbrowser=chrome -Dheadless=false -Dcucumber.filter.tags=@login
```

---

# ☁ **Remote Web Execution Example (Selenium Grid)**

```
1  ← Web
@login
1  ← Chrome
1  ← Normal
2  ← Remote Grid
```

Runs:

```
mvn clean test -Dplatform=web -Dbrowser=chrome -DgridUrl=http://127.0.0.1:4444/wd/hub -Dcucumber.filter.tags=@login
```

---

# 📱 **Local Mobile Execution Example**

```
2  ← Mobile
@mobile
1  ← Local Appium
```

Runs:

```
mvn clean test -Dplatform=mobile -DappiumServerUrl=http://127.0.0.1:4723/wd/hub -Dcucumber.filter.tags=@mobile
```

---

# ☁ **Remote Mobile Execution Example (BrowserStack)**

```
2  ← Mobile
@mobile
2  ← Remote Cloud
```

Runs:

```
mvn clean test -Dplatform=mobile -DgridUrl=https://hub.browserstack.com/wd/hub -Dcucumber.filter.tags=@mobile
```

---

# ⚙ **Configuration Explained**

### File: `devconfiguration.properties`

```
platform=web
browser=chrome
headless=false
url=https://www.flipkart.com
defaultWait=15

# Mobile Defaults
platformName=Android
deviceName=MyDevice
udid=device_udid
appiumServerUrl=http://127.0.0.1:4723/wd/hub
androidAppPackage=com.example.app
androidAppActivity=.MainActivity
```

### Override any value at runtime:

```
-Dbrowser=firefox
-Dplatform=mobile
-DgridUrl=http://your-grid:4444/wd/hub
```

---

# 🧠 **Understanding Page Objects (DI)**

### Your step class receives the PageObjects automatically:

```java
public class LoginSteps {

    private final World world;

    public LoginSteps(World world) {
        this.world = world; // DI INJECTION
    }

    @Given("user logs in")
    public void login() {
        world.loginPage.login("user", "pass");
    }
}
```

No manual object creation.
No driver passing.
No tight coupling.

---

# 🧠 **Understanding TestContext (Parallel-Safe)**

Use TestContext to store **scenario-specific data**, not drivers.

Useful for:

* OTP
* Order IDs
* Tokens
* Temporary data
* Cart size
* API responses

Each scenario gets its **own instance** → perfect for parallel runs.

---

#  **Screenshots on Failure**

Automatically handled in `TestHooks.java`:


---

#  **Reports**

Cucumber produces:

```
target/cucumber.html
target/cucumber.json
target/cucumber-report.html
```

You can also plug in:

* ExtentReports
* Allure Reports
* Spark Reports

(Ask me if you want them integrated.)

---

# **Parallel Execution**

Parallel is controlled through:

```
@DataProvider(parallel = true)
```

And because driver uses **ThreadLocal**, it's fully safe.

---

# 🛠 **Build Tools**

### Requires:

* Java 17+
* Maven
* Chrome/Firefox installed
* Appium installed (for mobile)

---

# 📦 **Adding New Tests**

1. Create a new `.feature` file in `src/test/resources/features`.
2. Create matching StepDefinitions in `steps/`.
3. Add new PageObjects in `pages/`.
4. Register your pages inside `World.java`.

That’s it — DI will handle the rest.

---

# 📚 **Why This Framework Is Powerful**

* True DI (no tight coupling)
* One framework for Web + Mobile
* Supports local + remote runs
* Clean folder structure
* Reusable and scalable
* CI/CD friendly
* Thread-safe driver handling
* Very easy to maintain
* Easy for any teammate to understand
* Professional architecture (SOLID + Clean Code)

---


