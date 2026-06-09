package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CP09 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.get("http://localhost:4200/login");
            driver.manage().window().maximize();

            WebElement email = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("email"))
            );
            email.sendKeys("user1@testing.com");

            WebElement password = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("password"))
            );
            password.sendKeys("12345");

            WebElement submit = wait.until(
                    ExpectedConditions.elementToBeClickable(By.className("btn-dark"))
            );
            submit.click();

            wait.until(ExpectedConditions.urlContains("/dashboard-admin"));

            driver.get("http://localhost:4200/ver-usuarios");

            wait.until(ExpectedConditions.urlContains("/ver-usuarios"));

            WebElement titulo = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(),'Lista de usuarios')]"))
            );

            WebElement tabla = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.tagName("table"))
            );

            System.out.println("Titulo: " + titulo.getText());
            System.out.println("Tabla visible: " + tabla.isDisplayed());
            System.out.println("Prueba exitosa: lista de usuarios visible");

            Thread.sleep(3000);
        } finally {
            driver.quit();
        }
    }
}