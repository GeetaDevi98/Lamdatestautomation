package automation;
    import java.net.MalformedURLException;
	import java.net.URL;
	import java.util.HashMap;
    import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.remote.DesiredCapabilities;
	import org.openqa.selenium.remote.RemoteWebDriver;
	import org.testng.Assert;
	import org.testng.annotations.*;

	public class Automation {

	    WebDriver driver;

	    @BeforeClass
	    public void config() throws MalformedURLException {
	        try {
	            String username = "geetadeviadabala05";
	            String accessKey = "LT_27OP4zDa7qCWehCCD3rCeDDj6iOKaeH49mWOIRMdnniw0l2";
	            String gridURL = "https://" + username + ":" + accessKey + "@hub.lambdatest.com/wd/hub";

	           
	            HashMap<String, Object> ltOptions = new HashMap<>();
	            ltOptions.put("build", "LT Build");
	            ltOptions.put("name", "SimpleFormDemoTest");
	            ltOptions.put("platformName", "Windows 10");

	           

	            DesiredCapabilities caps = new DesiredCapabilities();
	            caps.setCapability("browserName", "Chrome");
	            caps.setCapability("browserVersion", "latest");
	            caps.setCapability("LT:Options", ltOptions); 

	            driver = new RemoteWebDriver(new URL(gridURL), caps);
	            driver.manage().window().maximize();

	        } catch (Exception e) {
	            e.printStackTrace();
	            throw new RuntimeException("Driver setup failed: " + e.getMessage());
	        }
	    }

	    @Test
	    public void testSimpleFormDemo() {
	        // Step 1: Open the lamdatest
	        driver.get("https://www.lambdatest.com/selenium-playground");

	        // Step 2: Clickon  Simple Form Demo
	        driver.findElement(By.linkText("Simple Form Demo")).click();

	        // Step 3: Validate that the URL contains simple-form-demo
	        String currentUrl = driver.getCurrentUrl();
	        Assert.assertTrue(currentUrl.contains("simple-form-demo"), "URL does not contain 'simple-form-demo'");

	        // Step 4: input message
	        String inputMessage = "Welcome to LambdaTest";

	        // Step 5: pass the message to the text box
	        WebElement inputBox = driver.findElement(By.id("user-message"));
	        inputBox.sendKeys(inputMessage);

	        // Step 6: Click 
	        driver.findElement(By.id("showInput")).click();

	        // Step 7: Check output message
	        WebElement output = driver.findElement(By.id("message"));
	        String actualMessage = output.getText();
	        Assert.assertEquals(actualMessage, inputMessage, "Displayed message does not match input.");
	    }

	    @AfterClass
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}


