package org.example;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CP16 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String adminEmail = "user1@testing.com";
        String adminPassword = "12345";

        String nombreEquipo = "Equipo Editado Selenium";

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

            driver.get("http://localhost:4200/ver-equipos");

            WebElement buscador = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector("input[placeholder='Buscar por nombre...']")
                    )
            );

            buscador.sendKeys(nombreEquipo);

            WebElement filaEquipo = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//tbody/tr[.//*[contains(text(),'" + nombreEquipo + "')]]")
                    )
            );

            WebElement botonEliminar = filaEquipo.findElement(
                    By.cssSelector("button.btn-delete")
            );

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});",
                    botonEliminar
            );

            Thread.sleep(500);

            botonEliminar.click();

            Alert confirmacion = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println(confirmacion.getText());
            confirmacion.accept();

            Alert alertaFinal = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println(alertaFinal.getText());
            alertaFinal.accept();

            System.out.println("Prueba exitosa: equipo eliminado correctamente.");

            Thread.sleep(3000);

        } finally {
            driver.quit();
        }
    }
}
