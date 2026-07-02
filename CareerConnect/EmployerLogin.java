package CareerConnect;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EmployerLogin {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("http://cameringroup.com/camerin_jobportal");
		driver.manage().window().maximize();

//      #33-header and footer presence
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      System.out.println(driver.findElements(By.tagName("header")).isEmpty());
//      System.out.println(driver.findElements(By.tagName("footer")).isEmpty());
//      
//      #34-blank values 
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//	    Thread.sleep(2000); 
//      
//      #35-email validation
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.name("email")).sendKeys("abcgmail.com");
//      driver.findElement(By.name("password")).sendKeys("Test@123");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//		Thread.sleep(2000);
//      
//      #36-password validation
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.name("email")).sendKeys("anjana@gmail.com");
//      driver.findElement(By.name("password")).sendKeys("Tes");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      Thread.sleep(2000);
//      
//      #37-login with valid credentials
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//      driver.findElement(By.name("password")).sendKeys("Anjana26");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      Thread.sleep(2000);
//      
//  	#38-create account link navigation
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.linkText("Create New Account")).click();
//      Thread.sleep(2000);
//
//      #39-toggle button
//      driver.findElement(By.xpath("/html/body/header/div/div[2]/a[1]")).click();
//      WebElement pass = driver.findElement(By.name("password"));
//      pass.sendKeys("Test@123");
//      WebElement toggleEmp = driver.findElement(By.id("eyeIcon"));
//      // Show password
//      toggleEmp.click();
//      Thread.sleep(2000);
//      // Hide password again
//      toggleEmp.click();
//      Thread.sleep(2000);
//      
//      #40-back to home functionality
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"index.php\"]")).click();
//      Thread.sleep(2000);
//      
//      #71-Logout
//      driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//      driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//      driver.findElement(By.name("password")).sendKeys("Anjana26");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/account/logout.php\" and @class=\"logout-btn\"]")).click();
//      driver.findElement(By.className("back-home")).click();
//      Thread.sleep(2000);

		driver.close();
	}

}
