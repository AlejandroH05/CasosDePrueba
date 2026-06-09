package org.example;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CP01 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.get("http://localhost:4200/register");
            driver.manage().window().maximize();

            WebElement nombre = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("nombre"))
            );
            nombre.sendKeys("Alan");

            WebElement email = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("email"))
            );
            email.sendKeys("alan" + System.currentTimeMillis() + "@gmail.com");

            WebElement password = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("password"))
            );
            password.sendKeys("123456");

            WebElement submit = wait.until(
                    ExpectedConditions.elementToBeClickable(By.className("btn-dark"))
            );
            submit.click();

            Alert alerta = wait.until(ExpectedConditions.alertIsPresent());
            String textoAlerta = alerta.getText();
            System.out.println("Alerta: " + textoAlerta);
            alerta.accept();

            wait.until(ExpectedConditions.urlContains("/login"));

            System.out.println("Prueba exitosa: usuario registrado y redireccionado al login");
            System.out.println("URL actual: " + driver.getCurrentUrl());

            Thread.sleep(3000);
        } finally {
            driver.quit();
        }
    }
}
