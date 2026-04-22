package org.example.sof3041sp26sof3041_01;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;
public class SeleniumWebDriverTest {
    private WebDriver webDriver;

    @BeforeEach
    void setup() {

        WebDriverManager.chromedriver().setup();
        webDriver = new ChromeDriver();
    }

    @Test
    void testSteps() throws InterruptedException {

        // open
        webDriver.get("https://anupdamoda.github.io/AceOnlineShoePortal/index.html");

        // click menu
        Thread.sleep(2000);
        webDriver.findElement(By.xpath("//*[@id=\"menuToggle\"]/input")).click();

        // log in
        Thread.sleep(2000);
        webDriver.findElement(By.xpath("//*[@id=\"menu\"]/a[2]/li")).click();

        // input values via forms
        Thread.sleep(2000);
        webDriver.findElement(By.xpath("//*[@id=\"usr\"]")).sendKeys("sa");
        webDriver.findElement(By.xpath("//*[@id=\"pwd\"]")).sendKeys("sa");

        // submit forms
        Thread.sleep(2000);
        webDriver.findElement(By.xpath("//*[@id=\"second_form\"]/input")).click();

        // tests
        Thread.sleep(2000);
        WebElement webElement = webDriver.findElement(By.xpath("//*[@id=\"ShoeType\"]"));

        Assertions.assertEquals("Formal Shoes", webElement.getText());

        //
        Thread.sleep(5000);
        webDriver.quit();
    }
}
