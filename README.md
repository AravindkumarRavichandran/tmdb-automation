# TMDB Movie QA Automation

**Repository:** `tmdb-automation`  
**Tech Stack:** Java · Selenium · TestNG · RestAssured · ExtentReports · Log4j2 · Maven · AllureReports

---

## Testing Strategy

### Objective
To validate the functional correctness of the TMDB Discover website [https://tmdb-discover.surge.sh](https://tmdb-discover.surge.sh)  
focusing on **filtering**, **pagination**, and **API behavior**, ensuring the platform behaves consistently across user actions.

### Approach
1. **UI Functional Tests**
   - Validate filters: Category, Type, Genre, Year, Rating.
   - Test pagination navigation and consistency of results.
   - Validate Search functionality filter out the movies as expected

2. **API Validation (Baisc)**
   - Validate API endpoint reachability.
   - Ensure response status and structure (HTML).

3. **Negative Testing**
   - Invalid URLs (e.g., `/xyz`)
   - Invalid input values for filters (future years, invalid rating).
   - Verify invalid search filter (eg. 'qweasd')

4. **Cross-verification**
   - Validate accessibility attributes (`alt`, `aria-checked`) for UI controls.

---

## Framework Overview

### Library & Purpose
- Selenium 4.20.0 -  Web UI automation
- TestNG 7.8.0 -  Test orchestration
- RestAssured 5.5.0 - API testing and JSON parsing
- ExtentReports 5.1.1 - HTML reporting with screenshots
- Log4j2 2.22.0 - Logging framework
- Commons IO 2.13.0 - File and screenshot handling
- Maven - Build and dependency management

### Reports & Logs

- Allure Report: /allure-results
- Extent HTML Report: /reports/Extent*.html
- Execution Logs: logs/automation.log 

> On test failure, screenshots are automatically captured and attached to the Extent HTML Report.

---

## CI/CD Integration Readiness
The framework is CI-ready and runs in headless Chrome mode (--headless=new) for seamless Jenkins execution. It generates all key artifacts — HTML reports, screenshots, Allure reports and logs — under reports/ and logs/. The Jenkins pipeline executes tests via Maven, and a post-build step archives the ExtentReport and screenshots. The report is finalized with extent.flush() during teardown to ensure all results are captured before build completion

> ✅ Framework fully CI-ready

---

## Running the Tests

### Prerequisites
- JDK 17 or higher  
- Maven 3.9+  
- Chrome browser (latest)

### Run Command
```bash
mvn clean test