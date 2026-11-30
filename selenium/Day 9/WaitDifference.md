
# Selenium Waits - Differences

## 1. Thread.sleep()

- **What it is:** A Java method, not part of Selenium.
- **Waits for:** A fixed time.
- **Scope:** Only the line where it is written.
- **Continues early:** No, it always waits the full time.
- **Polling interval:** None.
- **Ignores exceptions:** No.
- **Failure:** Never fails, just wastes time.

## 2. Implicit Wait

- **What it is:** A Selenium setting on the driver.
- **Waits for:** Up to a maximum time for an element to be found.
- **Scope:** Global, for every findElement in the session.
- **Continues early:** Yes, as soon as the element is found.
- **Polling interval:** Fixed internally (about 500 ms).
- **Ignores exceptions:** Only NoSuchElementException.
- **Failure:** NoSuchElementException.

### Syntax

```java
driver.manage().timeouts()
      .implicitlyWait(Duration.ofSeconds(10));
```

## 3. Explicit Wait

- **What it is:** A Selenium class (WebDriverWait).
- **Waits for:** Up to a maximum time for a specific condition.
- **Scope:** One element or condition at a time.
- **Continues early:** Yes, as soon as the condition is true.
- **Polling interval:** Fixed at 500 ms by default.
- **Ignores exceptions:** Only NoSuchElementException by default.
- **Failure:** TimeoutException.

### Syntax

```java
WebDriverWait wait =
    new WebDriverWait(driver, Duration.ofSeconds(10));

wait.until(ExpectedConditions.visibilityOfElementLocated(
    By.id("username")
));
```

## 4. Fluent Wait

- **What it is:** A Selenium class (FluentWait).
- **Waits for:** Up to a maximum time for a condition, checked at your chosen interval.
- **Scope:** One element or condition at a time.
- **Continues early:** Yes, as soon as the condition is true.
- **Polling interval:** You set it, for example every 2 seconds.
- **Ignores exceptions:** You choose which exceptions to ignore.
- **Failure:** TimeoutException.

### Syntax

```java
FluentWait<WebDriver> wait =
    new FluentWait<>(driver)
        .withTimeout(Duration.ofSeconds(15))
        .pollingEvery(Duration.ofMillis(500))
        .ignoring(NoSuchElementException.class);
```

---

## 5. Comparison Table

| Feature | Thread.sleep() | Implicit Wait | Explicit Wait | Fluent Wait |
|---|---|---|---|---|
| Type | Java method | Selenium setting | WebDriverWait | FluentWait |
| Wait | Fixed time | Maximum time | Maximum time | Maximum time |
| Scope | One line | Global | Specific condition | Specific condition |
| Early exit | No | Yes | Yes | Yes |
| Polling | None | Internal | Default 500 ms | Customizable |
| Exceptions | No | NoSuchElement | NoSuchElement by default | Customizable |
| Failure | Wastes time | NoSuchElementException | TimeoutException | TimeoutException |

## 6. Important Points to Remember

1. Thread.sleep() always waits for the specified time.
2. Implicit Wait applies globally to element location.
3. Explicit Wait waits for a particular condition.
4. Fluent Wait allows customization of polling interval.
5. WebDriverWait is a specialization of FluentWait.
