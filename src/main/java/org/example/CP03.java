package org.example;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CP03 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(12));

        try {
            driver.get("http://localhost:4200/login");
            driver.manage().window().maximize();

            WebElement email = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("email"))
            );
            email.sendKeys("correo_no_registrado@gmail.com");

            WebElement password = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("password"))
            );
            password.sendKeys("123456");

            WebElement submit = wait.until(
                    ExpectedConditions.elementToBeClickable(By.className("btn-dark"))
            );
            submit.click();

            WebElement validation = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error-message, .alert-error"))
            );

            System.out.println("Error mostrado: " + validation.getText());
            System.out.println("URL actual: " + driver.getCurrentUrl());

            Thread.sleep(3000);
        } finally {
            driver.quit();
        }
    }
}