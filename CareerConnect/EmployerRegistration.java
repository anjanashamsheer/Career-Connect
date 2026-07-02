package CareerConnect;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class EmployerRegistration {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
	
		WebDriver driver=new ChromeDriver();
		driver.get("http://cameringroup.com/camerin_jobportal");
		driver.manage().window().maximize();
		
		
		
//      #19-Header and footer presence
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"register\"]")).click();
//      System.out.println(driver.findElements(By.tagName("header")).isEmpty());
//      System.out.println(driver.findElements(By.tagName("footer")).isEmpty());
//      
//      #20-blank value submission
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"register\"]")).click();
//      Thread.sleep(1000);
//         
//      #21-dropdown is clickable
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"register\"]")).click();        
//      WebElement departmentDropdown = driver.findElement(By.name("department"));
//      departmentDropdown.click();
//      Thread.sleep(1000);
//      
//      #22-name validation
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"register\"]")).click();
//      Select role = new Select(driver.findElement(By.name("role")));
//      role.selectByIndex(1);
//      Select department = new Select(driver.findElement(By.name("department")));
//      department.selectByIndex(1);
//      driver.findElement(By.name("name")).sendKeys("12345");
//      driver.findElement(By.name("email")).sendKeys("testuser@gmail.com");
//      driver.findElement(By.name("phone")).sendKeys("9876543210");
//      driver.findElement(By.name("password")).sendKeys("Test@123");
//      driver.findElement(By.name("confirm_password")).sendKeys("Test@123");
//      driver.findElement(By.id("submitBtn")).click();
//      Thread.sleep(1000);
//		
//      #23-email validation 
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"register\"]")).click();
//      Select role = new Select(driver.findElement(By.name("role")));
//      role.selectByIndex(1);
//      Select department = new Select(driver.findElement(By.name("department")));
//      department.selectByIndex(1);
//      driver.findElement(By.name("name")).sendKeys("Anjana");
//      driver.findElement(By.name("email")).sendKeys("abcgmail.com");
//      driver.findElement(By.name("phone")).sendKeys("9876543210");
//      driver.findElement(By.name("password")).sendKeys("Test@123");
//      driver.findElement(By.name("confirm_password")).sendKeys("Test@123");
//      driver.findElement(By.id("submitBtn")).click();
//      Thread.sleep(1000);
//      	
//      #24-phone number validation
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"register\"]")).click();
//      Select role = new Select(driver.findElement(By.name("role")));
//      role.selectByIndex(1);
//      Select department = new Select(driver.findElement(By.name("department")));
//      department.selectByIndex(1);
//      driver.findElement(By.name("name")).sendKeys("Anjana");
//      driver.findElement(By.name("email")).sendKeys("abc@gmail.com");
//      driver.findElement(By.name("phone")).sendKeys("9876");
//      driver.findElement(By.name("password")).sendKeys("Test@123");
//      driver.findElement(By.name("confirm_password")).sendKeys("Test@123");
//      driver.findElement(By.id("submitBtn")).click(); 
//      Thread.sleep(1000);
//     
//      #25-password validation
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"register\"]")).click();
//      Select role = new Select(driver.findElement(By.name("role")));
//      role.selectByIndex(1);
//      Select department = new Select(driver.findElement(By.name("department")));
//      department.selectByIndex(1);
//      driver.findElement(By.name("name")).sendKeys("Anjana");
//      driver.findElement(By.name("email")).sendKeys("abc@gmail.com");
//      driver.findElement(By.name("phone")).sendKeys("9876543210");
//      driver.findElement(By.name("password")).sendKeys("Test");
//      driver.findElement(By.name("confirm_password")).sendKeys("Test");
//      driver.findElement(By.id("submitBtn")).click(); 
//      Thread.sleep(1000);
//  	
//		#26-password mismatch validation
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"register\"]")).click();
//      Select role = new Select(driver.findElement(By.name("role")));
//      role.selectByIndex(1);
//      Select department = new Select(driver.findElement(By.name("department")));
//      department.selectByIndex(1);
//      driver.findElement(By.name("name")).sendKeys("Anjana");
//      driver.findElement(By.name("email")).sendKeys("abc@gmail.com");
//      driver.findElement(By.name("phone")).sendKeys("9876543210");
//      driver.findElement(By.name("password")).sendKeys("Test@123");
//      driver.findElement(By.name("confirm_password")).sendKeys("Test");
//      driver.findElement(By.id("submitBtn")).click(); 
//      Thread.sleep(1000);
//      	
//      #27-password guidelines
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"register\"]")).click();
//      System.out.println(driver.findElement(By.xpath("//ul[@class='rule-list']")).isDisplayed());
//      Thread.sleep(1000);
//
//      #28-toggle button
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"register\"]")).click();
//      driver.findElement(By.name("password")).sendKeys("Test@123");;
//      WebElement toggleButton = driver.findElement(By.xpath("//button[contains(@class,'toggle')]"));
//      // Show password
//      toggleButton.click();
//      Thread.sleep(1000);
//      // Hide password again
//      toggleButton.click();
//      Thread.sleep(1000);
//      
//      #29-Register button is clickable & Successful registration reg with valid credentials 
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"register\"]")).click();
//      Select role = new Select(driver.findElement(By.name("role")));
//      role.selectByIndex(1);
//      Select department = new Select(driver.findElement(By.name("department")));
//      department.selectByIndex(1);
//      driver.findElement(By.name("name")).sendKeys("Anjana");
//      driver.findElement(By.name("email")).sendKeys("abc@gmail.com");
//      driver.findElement(By.name("phone")).sendKeys("9876543210");
//      driver.findElement(By.name("password")).sendKeys("Test@123");
//      driver.findElement(By.name("confirm_password")).sendKeys("Test@123");
//      driver.findElement(By.id("submitBtn")).click(); 
//      Thread.sleep(1000);
//      
//      #30-verification existance
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"register\"]")).click();
//      String pageSource = driver.getPageSource();
//      if(pageSource.contains("OTP") || pageSource.contains("Verify") || pageSource.contains("verification")) {
//          System.out.println("PASS - Email/Phone verification is required");
//      }
//      else {
//          System.out.println("FAIL - Email/Phone verification is not required");
//      }
//      Thread.sleep(1000);
//      
//      #31-already registered mobile or email        
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"register\"]")).click();
//      Select role = new Select(driver.findElement(By.name("role")));
//      role.selectByIndex(1);
//      Select department = new Select(driver.findElement(By.name("department")));
//      department.selectByIndex(1);
//      driver.findElement(By.name("name")).sendKeys("Athira");
//      driver.findElement(By.name("email")).sendKeys("abc@gmail.com");
//      driver.findElement(By.name("phone")).sendKeys("9876543210");
//      driver.findElement(By.name("password")).sendKeys("Tst@123");
//      driver.findElement(By.name("confirm_password")).sendKeys("Tst@123");
//      driver.findElement(By.id("submitBtn")).click();
//      Thread.sleep(1000);
//      	
//      #32-Login navigation 
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"register\"]")).click();       
//      driver.findElement(By.linkText("Login")).click();
//      Thread.sleep(2000);

	    driver.close();

	}

}
