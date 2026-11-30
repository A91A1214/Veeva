# Day 10 – Thread.sleep() in Selenium

## What is Thread.sleep()?

`Thread.sleep()` is a Java method that pauses the current thread for a specified amount of time.

In Selenium, it can be used to pause test execution before performing the next action.

## Syntax

```java
Thread.sleep(3000);
```

The time is specified in milliseconds.

- 1000 milliseconds = 1 second
- 3000 milliseconds = 3 seconds

## Example

```java
Thread.sleep(3000);
```

This pauses the execution for 3 seconds.

## Important Points

- `Thread.sleep()` always waits for the specified duration.
- It can slow down automation tests.
- It may throw `InterruptedException`, so it must be handled.
- In Selenium, explicit waits are generally preferred because they wait for a condition instead of a fixed time.

## Source Code

See [ThreadSleepDemo.java](src/main/java/pravalli/ThreadSleepDemo.java).