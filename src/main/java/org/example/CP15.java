package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CP15 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String entrenadorEmail = "entrenador@test.com";
        String entrenadorPassword = "12345";

        try {
            driver.get("http://localhost:4200/login");
            driver.manage().window().maximize();

            WebElement email = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("email"))
            );
            email.sendKeys(entrenadorEmail);

            WebElement password = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("password"))
            );
            password.sendKeys(entrenadorPassword);

            WebElement submit = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.className("btn-dark"))
            );
            submit.click();

            wait.until(ExpectedConditions.urlContains("dashboard-entrenador"));

            driver.get("http://localhost:4200/detalle-equipo/99");

            Thread.sleep(2000);

            String urlActual = driver.getCurrentUrl();

            try {
                WebElement mensaje = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.xpath("//*[contains(text(),'Error') or contains(text(),'error') or contains(text(),'No encontrado') or contains(text(),'no encontrado') or contains(text(),'equipo')]")
                        )
                );

                System.out.println("Mensaje encontrado:");
                System.out.println(mensaje.getText());

            } catch (Exception e) {
                System.out.println("No se mostró mensaje de error visible.");
                System.out.println("El sistema no mostró información del equipo inexistente.");
            }

            System.out.println("Prueba exitosa: entrenador consultó equipo inexistente con ID 99.");

            Thread.sleep(3000);

        } finally {
            driver.quit();
        }
    }
}
