package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CP05 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.get("http://localhost:4200/login");
            driver.manage().window().maximize();

            WebElement email = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("email"))
            );
            email.sendKeys("entrenador@test.com");

            WebElement password = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("password"))
            );
            password.sendKeys("12345");

            WebElement submit = wait.until(
                    ExpectedConditions.elementToBeClickable(By.className("btn-dark"))
            );
            submit.click();

            wait.until(
                    ExpectedConditions.urlContains("/dashboard-entrenador")
            );


            driver.get("http://localhost:4200/dashboard-admin");

            Thread.sleep(1000);

            String urlActual = driver.getCurrentUrl();

            if (!urlActual.contains("/dashboard-admin")) {
                System.out.println("Prueba aprobada: el sistema bloqueo el acceso a la ruta de administrador");
            } else {
                System.out.println("Prueba fallida: el entrenador pudo acceder al dashboard administrador");
            }

            Thread.sleep(3000);
        } finally {
            driver.quit();
        }
    }
}