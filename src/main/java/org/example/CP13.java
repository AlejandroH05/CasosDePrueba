package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class CP13 {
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

            driver.get("http://localhost:4200/ver-equipos");

            WebElement tabla = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.tagName("table"))
            );


            Thread.sleep(3000);

            System.out.println("Prueba exitosa: lista de equipos visible correctamente.");

        } finally {
            driver.quit();
        }
    }
}
