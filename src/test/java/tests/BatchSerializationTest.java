
package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BatchSerializationTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {

            driver.get("https://pharmatrack-staging.com/login");

            driver.manage().window().maximize();

            // LOGIN

            driver.findElement(By.id("email"))
                    .sendKeys("qualitymanager@test.com");

            driver.findElement(By.id("password"))
                    .sendKeys("Password123");

            driver.findElement(By.xpath("//button[text()='Login']"))
                    .click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h1[contains(text(),'Dashboard')]")));

            // NAVIGATE TO BATCH SERIALIZATION

            driver.findElement(By.xpath("//span[text()='Batch Serialization']"))
                    .click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h2[contains(text(),'Batch Serialization')]")));

            // FILE UPLOAD

            WebElement uploadElement = driver.findElement(
                    By.xpath("//input[@type='file']")
            );

            String filePath = System.getProperty("user.dir")
                    + "/test-data/valid_batch_data.csv";

            uploadElement.sendKeys(filePath);

            // GENERATE SERIAL CODES

            driver.findElement(By.xpath("//button[text()='Generate Serial Codes']"))
                    .click();

            // ASSERT SUCCESS TOAST

            WebElement toastMessage = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.className("toast-message"))
            );

            String actualToast = toastMessage.getText();

            if (actualToast.equals("Batch queued for serialization.")) {
                System.out.println("SUCCESS TOAST VERIFIED");
            } else {
                System.out.println("TOAST VERIFICATION FAILED");
            }

            // ASSERT TABLE DATA

            WebElement tableRow = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//table/tbody/tr"))
            );

            if (tableRow.isDisplayed()) {
                System.out.println("BATCH RECORDS DISPLAYED IN TABLE");
            } else {
                System.out.println("TABLE RECORD VALIDATION FAILED");
            }

            System.out.println("TEST EXECUTED SUCCESSFULLY");

        } catch (Exception e) {

            System.out.println("TEST FAILED");
            e.printStackTrace();

        } finally {

            driver.quit();
        }
    }
}
