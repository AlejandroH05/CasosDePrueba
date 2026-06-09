package org.example;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CP14 {

    public static void escribirAngular(WebDriver driver, WebElement elemento, String valor) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].value = arguments[1];" +
                        "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
                        "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));" +
                        "arguments[0].dispatchEvent(new Event('blur', { bubbles: true }));",
                elemento,
                valor
        );
    }

    public static void seleccionarAngular(WebDriver driver, WebElement select, String valor) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].value = arguments[1];" +
                        "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
                select,
                valor
        );
    }

    public static void aceptarAlertaSiExiste(WebDriver driver, WebDriverWait wait) {
        try {
            Alert alerta = wait.until(ExpectedConditions.alertIsPresent());
            alerta.accept();
        } catch (Exception ignored) {
        }
    }

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        String adminEmail = "user1@testing.com";
        String adminPassword = "12345";

        String equipoExistente = "Equipo Selenium";
        String nuevoNombre = "Equipo Editado Selenium";
        String nuevoAnio = "2021";
        String nuevaCategoria = "Mayores";
        String nuevaDescripcion = "Equipo actualizado correctamente desde Selenium.";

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
                    ExpectedConditions.elementToBeClickable(By.className("btn-dark"))
            );
            submit.click();

            wait.until(ExpectedConditions.urlContains("dashboard-admin"));

            driver.get("http://localhost:4200/ver-equipos");

            WebElement buscador = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector("input[placeholder='Buscar por nombre...']")
                    )
            );

            escribirAngular(driver, buscador, equipoExistente);

            WebElement filaEquipo = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//tbody/tr[.//*[contains(text(),'" + equipoExistente + "')]]")
                    )
            );

            WebElement botonEditar = filaEquipo.findElement(
                    By.cssSelector("button.btn-edit")
            );

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});",
                    botonEditar
            );

            Thread.sleep(500);

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();",
                    botonEditar
            );

            wait.until(ExpectedConditions.urlContains("editar-equipo"));

            WebElement titulo = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//h1[contains(text(),'Editar equipo')]")
                    )
            );


            WebElement nombre = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector("input[formcontrolname='nombre']")
                    )
            );

            WebElement anio = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector("input[formcontrolname='ano_fundacion']")
                    )
            );

            WebElement categoria = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector("select[formcontrolname='categoria']")
                    )
            );

            WebElement descripcion = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector("textarea[formcontrolname='descripcion']")
                    )
            );

            Thread.sleep(1000);

            escribirAngular(driver, nombre, nuevoNombre);
            escribirAngular(driver, anio, nuevoAnio);
            seleccionarAngular(driver, categoria, nuevaCategoria);
            escribirAngular(driver, descripcion, nuevaDescripcion);


            WebElement guardar = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector("button[type='submit']")
                    )
            );

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});",
                    guardar
            );

            Thread.sleep(500);

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();",
                    guardar
            );

            aceptarAlertaSiExiste(driver, wait);

            wait.until(ExpectedConditions.urlContains("ver-equipos"));

            System.out.println("Prueba exitosa: se editó un equipo existente correctamente.");

            Thread.sleep(3000);

        } finally {
            driver.quit();
        }
    }
}
