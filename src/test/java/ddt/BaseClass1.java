package ddt;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import Utility.FileUtility;

	public class BaseClass1 {

	    public WebDriver driver;

	    // Precondition: Launch browser and open application
	    @BeforeMethod
	    public void preCondition() throws IOException{

        String browser = FileUtility.fromProperties("browser");
	        String url = FileUtility.fromProperties("url");

	        if (browser.equalsIgnoreCase("chrome")) {
	            driver = new ChromeDriver();
	        } else if (browser.equalsIgnoreCase("firefox")) {
	            driver = new FirefoxDriver();
	        } else if (browser.equalsIgnoreCase("edge")) {
	            driver = new EdgeDriver();
	        } else {
	            throw new IllegalArgumentException(
	                "Invalid browser: " + browser
	            );
	        }

	        driver.manage().window().maximize();

	        driver.manage().timeouts()
	              .implicitlyWait(Duration.ofSeconds(10));

	        driver.get(url);
	    }

	    // Login
	
	    
	    public void login() throws IOException {

	        String username = FileUtility.fromProperties("username");
	        String password = FileUtility.fromProperties("password");

	        driver.findElement(By.className("ico-login")).click();

	        driver.findElement(By.id("Email")).sendKeys(username);

	        driver.findElement(By.id("Password")).sendKeys(password);

	        driver.findElement(
	        	    By.xpath("//input[@value='Log in']")
	        	).click();
	    }

	    // Logout
	    public void logout() {

	        driver.findElement(By.className("ico-logout")).click();
	    }

	    // Postcondition: Close browser
	    @AfterMethod(alwaysRun = true)
	    public void postCondition() {

	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}