package CareerConnect;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JobseekerLogin {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("http://cameringroup.com/camerin_jobportal");
		driver.manage().window().maximize();
		
//      #88-login with valid credentials
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/jobseeker\"]")).click();
//      driver.findElement(By.id("email")).sendKeys("Anna@gmail.com");
//      driver.findElement(By.id("password")).sendKeys("Anna@123");
//      driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
//      Thread.sleep(2000);
//      
//      #89-login with invalid credentials
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/jobseeker\"]")).click();
//      driver.findElement(By.id("email")).sendKeys("Annagmail.com");
//      driver.findElement(By.id("password")).sendKeys("Anna123");
//      driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
//      Thread.sleep(2000);
//		
//		#90-blank submission
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/jobseeker\"]")).click();
//      driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
//      Thread.sleep(2000);          }
//      
//      #91-toggle button
//      driver.get("http://cameringroup.com/camerin_jobportal/jobs");
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/jobseeker\"]")).click();
//      WebElement passwordField = driver.findElement(By.id("password"));
//      passwordField.sendKeys("Test@123");
//      WebElement toggleButton = driver.findElement(By.id("eyeIcon"));
//      // Show password
//      toggleButton.click();
//      Thread.sleep(2000);
//      // Hide password again
//      toggleButton.click();
//      Thread.sleep(2000);
//		
//		#92-back to home nav        
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/jobseeker\"]")).click();
//      driver.findElement(By.className("back-link")).click();
//      Thread.sleep(2000);
	

		driver.close();
      
	}

}
