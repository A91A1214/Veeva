# Selenium Waits - Differences

## 1. Thread.sleep()

- **What it is:** A Java method, not part of Selenium.
- **Waits for:** A fixed time.
- **Scope:** Only the line where it is written.
- **Continues early:** No, it always waits for the full time.
- **Polling interval:** None.
- **Ignores exceptions:** No.
- **Failure:** May waste time if the element is ready earlier. Can throw InterruptedException.

### Syntax

```java
Thread.sleep(3000);

2. Implicit Wait
- What it is: A Selenium setting on the driver.
- Waits for: Up to a maximum time for an element to be found.
- Scope: Global, for every element lookup.
- Continues early: Yes, as soon as the element is found.
- Polling interval: Managed internally by Selenium.
- Ignores exceptions: Retries when an element is not found.
- Failure: NoSuchElementException.

***Syntax:-
driver.manage().timeouts()
       .implicitlyWait(Duration.ofSeconds(10));

Explicit Wait
- What it is: A Selenium class (WebDriverWait).
- Waits for: A specific condition.
- Scope: One element or condition at a time.
- Continues early: Yes, as soon as the condition is true.
- Polling interval: 500 ms by default.
- Ignores exceptions: NotFoundException by default.
- Failure: TimeoutException.

****Syntax:-

WebDriverWait wait = new WebDriverWait(
        driver, Duration.ofSeconds(10));

wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.id("username")
));

4. Fluent Wait
- What it is: A Selenium class (FluentWait).
- Waits for: A condition, up to a maximum time.
- Scope: One element or condition at a time.
- Continues early: Yes, as soon as the condition is true.
- Polling interval: Customizable.
- Ignores exceptions: You choose which exceptions to ignore.
- Failure: TimeoutException.

***syntax:-
FluentWait<WebDriver> wait = new FluentWait<>(driver)
        .withTimeout(Duration.ofSeconds(15))
        .pollingEvery(Duration.ofMillis(500))
        .ignoring(NoSuchElementException.class);

wait.until(d -> d.findElement(By.id("username")).isDisplayed());

**Important Points to Remember:-
1. Thread.sleep() always waits for the specified time unless interrupted.
2. Implicit Wait applies globally to element-location calls.
3. Explicit Wait waits for a particular condition.
4. Fluent Wait allows customization of polling interval and ignored exceptions.
5. WebDriverWait is a specialization of FluentWait