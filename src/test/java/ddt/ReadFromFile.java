package ddt;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import org.openqa.selenium.safari.SafariDriver;

import Utility.FileUtility;

public class ReadFromFile {

    public static WebDriver driver = null;
    public static ChromeOptions option = null;

    public void fromPropertyFile() throws IOException {

        String browser = FileUtility.fromProperties("browser");
        String url = FileUtility.fromProperties("url");
        String username = FileUtility.fromProperties("username");
        String password = FileUtility.fromProperties("password");

        if (browser.equalsIgnoreCase("chrome")) {
            option = new ChromeOptions();
            driver = new ChromeDriver(option);
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else if (browser.equalsIgnoreCase("safari")) {
            driver = new SafariDriver();
        } else {
            throw new IllegalArgumentException(
                "Invalid browser: " + browser
            );
        }

        driver.manage().window().maximize();

        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(15));

        driver.get(url);

        driver.findElement(By.className("ico-login")).click();

        driver.findElement(By.id("Email")).sendKeys(username);

        driver.findElement(By.id("Password")).sendKeys(password);

        driver.findElement(
            By.cssSelector("button.button-1.login-button")
        ).click();

        System.out.println("Login attempted successfully");
    }
}


			//create one baseclass which contain precondition loin logout and postcondition    1 condition  use configuratiion annotation for automatic execution    , neccesart data should be read from configuration file