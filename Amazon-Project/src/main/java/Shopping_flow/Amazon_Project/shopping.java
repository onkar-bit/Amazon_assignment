package Shopping_flow.Amazon_Project;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class shopping {
	
	public String read(String Key) throws IOException {
		Properties properties = new Properties();
		FileInputStream fs = new FileInputStream("C:\\Users\\onkar\\eclipse-workspace\\Amazon-Project\\Properties\\input.properties");
		properties.load(fs);
		String val = properties.getProperty(Key);
		return val;
	}

	WebDriver driver;
	
	@BeforeMethod
	public void launchbrowser() {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\onkar\\eclipse-workspace\\Amazon-Project\\Driver\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	
	@Test
	public void shoppingflow() throws IOException, InterruptedException {
		driver.get(read("url"));
		
		//Login
		WebElement signin = driver.findElement(By.xpath("//span[@id='nav-link-accountList-nav-line-1']"));
		signin.click();
		
		WebElement email = driver.findElement(By.xpath("//input[@id='ap_email_login']"));
		email.sendKeys(read("email"));
		
		WebElement continuebutton = driver.findElement(By.xpath("//input[@class='a-button-input']"));
		continuebutton.click();
		
		WebElement password = driver.findElement(By.xpath("//input[@id='ap_password']"));
		password.sendKeys(read("password"));
		
		WebElement clicksignin = driver.findElement(By.xpath("//input[@id='signInSubmit']"));
		clicksignin.click();
		
		//Thread.sleep(10000);
		
		/*WebElement clicksubmit = driver.findElement(By.xpath("//span[@id='cvf-submit-otp-button-announce']"));
		clicksubmit.click();*/
		
		//Thread.sleep(10000);
		
		//Search Products
		WebElement searchproduct = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		searchproduct.sendKeys(read("product_name")+Keys.ENTER);
		
		//Add to cart
		WebElement firstproduct = driver.findElement(By.xpath("(//button[text()='Add to cart'])[1]"));
		firstproduct.click();
		
		WebElement secondproduct = driver.findElement(By.xpath("(//button[text()='Add to cart'])[2]"));
		secondproduct.click();
		
		//Verify 2 items added
		String cartadded = driver.findElement(By.xpath("(//span[text()='2'])[1]")).getText();
		Assert.assertEquals(cartadded,"2", "Two items added in cart successfully");
		System.out.println(cartadded +" items added successfully");
		
		//Remove product from cart
		WebElement cartbutton = driver.findElement(By.xpath("(//span[@class='nav-line-2'])[3]"));
		cartbutton.click();
		
		WebElement removefirstproduct = driver.findElement(By.xpath("(//span[@class='a-icon a-icon-small-trash'])[1]"));
		removefirstproduct.click();
		
		String cartremoved1= driver.findElement(By.xpath("(//span[text()='1'])[1]")).getText();
		Assert.assertEquals(cartremoved1, "1");

		String removefirstproductmsg= driver.findElement(By.xpath("(//a[@class='a-link-normal sc-product-link'])[1]")).getText();
		System.out.println(cartremoved1+ "st item " + removefirstproductmsg+ " removed successfully");
		
		//Remove second product
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement removesecondproduct = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[@class='a-icon a-icon-small-trash'])[1]")));
		removesecondproduct.click();
		
		String cartremoved2 = driver.findElement(By.xpath("(//span[text()='0'])[1]")).getText();
		Assert.assertEquals(cartremoved2, "0");
		
		String removesecondproductmsg= driver.findElement(By.xpath("(//a[@class='a-link-normal sc-product-link'])[1]")).getText();
		System.out.println("2nd item " +removesecondproductmsg + " removed successfully");
		System.out.println(cartremoved2+ " items left in the cart");
		
		//Logout
		WebElement logout = driver.findElement(By.xpath("//div[@id='nav-link-accountList']//a"));
		Actions act =  new Actions(driver);
		act.moveToElement(logout).build().perform();
		
		WebElement signout = driver.findElement(By.xpath("//span[text()='Sign Out']"));
		signout.click();
		
	}
	
	@AfterMethod
	public void close() {
		driver.quit();
	}
}
