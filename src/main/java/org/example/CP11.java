package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class CP11 {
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

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("input[formcontrolname='nombre']")
            )).sendKeys("Equipo Selenium");

            driver.findElement(By.cssSelector("input[formcontrolname='ano_fundacion']")).sendKeys("2020");

            WebElement categoria = driver.findElement(By.cssSelector("select[formcontrolname='categoria']"));
            Select selectCategoria = new Select(categoria);
            selectCategoria.selectByVisibleText("Juvenil");

            driver.findElement(By.cssSelector("textarea[formcontrolname='descripcion']"))
                    .sendKeys("Equipo creado correctamente desde Selenium.");

            driver.findElement(By.cssSelector("button[type='submit']")).click();

            Alert alerta = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println(alerta.getText());
            alerta.accept();

            Thread.sleep(3000);

            System.out.println("Prueba exitosa: equipo creado correctamente.");

        } finally {
            driver.quit();
        }
    }
}
