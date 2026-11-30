package pravalli;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static java.lang.Thread.sleep;

public class Alerts {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        // 1. Simple Alert (OK only)
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

        Alert alert = driver.switchTo().alert();

        System.out.println("Alert text: " + alert.getText());

        sleep(3000);

        alert.accept();


        // 2. Confirm Alert (OK / Cancel)
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();

        Alert confirm = driver.switchTo().alert();

        System.out.println("Confirm text: " + confirm.getText());

        sleep(3000);

        confirm.dismiss();


        // 3. Prompt Alert (Text box + OK / Cancel)
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();

        Alert prompt = driver.switchTo().alert();

        System.out.println("Prompt text: " + prompt.getText());

        sleep(3000);

        prompt.sendKeys("Hello Selenium");

        sleep(2000);

        prompt.accept();

        // Close Browser
        driver.quit();
    }
}
