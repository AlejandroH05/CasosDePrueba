package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class CP10 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String adminEmail = "user1@testing.com";
        String adminPassword = "12345";

        try {
            driver.get("http://localhost:4200/login");
            driver.manage().window().maximize();

            WebElement email = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("email"))
            );
            email.sendKeys(adminEmail);

            WebElement password = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("password"))
            );
            password.sendKeys(adminPassword);

            WebElement submit = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.className("btn-dark"))
            );
            submit.click();

            wait.until(ExpectedConditions.urlContains("dashboard-admin"));

            driver.get("http://localhost:4200/ver-usuarios");

            WebElement buscador = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector("input[placeholder='Buscar usuario...']")
                    )
            );
            buscador.sendKeys("mathias");

            WebElement filaMathias = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//tbody/tr[.//span[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'mathias')]]")
                    )
            );

            WebElement selectRol = filaMathias.findElement(By.tagName("select"));

            Select select = new Select(selectRol);

            String rolActual = select.getFirstSelectedOption().getAttribute("value");
            System.out.println("Rol actual de mathias: " + rolActual);

            if (!rolActual.equals("entrenador")) {
                System.out.println("El usuario mathias no tiene rol entrenador actualmente.");
            } else {
                select.selectByValue("directivo");

                Alert confirmacion = wait.until(ExpectedConditions.alertIsPresent());
                System.out.println(confirmacion.getText());
                confirmacion.accept();

                wait.until(ExpectedConditions.attributeToBe(selectRol, "value", "directivo"));

                System.out.println("Rol nuevo de mathias: directivo");
                System.out.println("Prueba exitosa: mathias cambió de entrenador a directivo.");
            }

            Thread.sleep(3000);

        } finally {
            driver.quit();
        }
    }
}
