package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class CP12 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String adminEmail = "user1@testing.com";
        String adminPassword = "12345";

        try {
            driver.get("http://localhost:4200/login");
            driver.manage().window().maximize();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email"))).sendKeys(adminEmail);
            driver.findElement(By.id("password")).sendKeys(adminPassword);
            driver.findElement(By.className("btn-dark")).click();

            wait.until(ExpectedConditions.urlContains("dashboard-admin"));

            driver.get("http://localhost:4200/crear-equipo");

            WebElement botonGuardar = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button[type='submit']"))
            );

            botonGuardar.click();

            WebElement error = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.className("error-message"))
            );

            System.out.println(error.getText());

            Thread.sleep(3000);

            System.out.println("Prueba exitosa: el sistema muestra validación por campos vacíos.");

        } finally {
            driver.quit();
        }
    }
}
