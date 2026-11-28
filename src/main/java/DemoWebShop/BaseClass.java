package DemoWebShop;

	import java.time.Duration;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.openqa.selenium.safari.SafariDriver;
	import org.testng.annotations.BeforeClass;
	import org.testng.annotations.Parameters;


	public class BaseClass {
		public static WebDriver driver=null;
		public static ChromeOptions options=null;
	    @Parameters({"browser","url"})
	    @BeforeClass
	    public void preCondition(String browser,String url) {
	    	options=new ChromeOptions();
	    	options.addArguments("--incognito");
	    	if(browser.equalsIgnoreCase("chrome")) {
	    		driver=new ChromeDriver(options);
	    	}else if(browser.equalsIgnoreCase("firefox")) {
	    		driver=new FirefoxDriver();
	    	}else if(browser.equalsIgnoreCase("edge")) {
	    		driver=new EdgeDriver();
	    	}else if(browser.equalsIgnoreCase("safari") ){
	    		driver=new SafariDriver();
	    	}else {
	    		driver=new ChromeDriver(options);
	    	}
	    	driver.manage().window().maximize();
	    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	    	driver.get(url);
	    	System.out.println("I am PreCondition");
	    }
	}