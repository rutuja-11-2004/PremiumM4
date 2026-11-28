package ddt;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class login extends BaseClass1{
@Test
public void tc_01() {}

public void shopping() throws InterruptedException{
	driver.findElement(By.id("small-searchterm")).sendKeys("14.1-inch Laptop");
	
	driver.findElement(By.xpath("//input[@value='Search']")).click();
	driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
	driver.findElement(By.className("ico-cart")).click();
}
}