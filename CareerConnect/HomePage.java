package CareerConnect;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HomePage {

	public static void main(String[] args)throws InterruptedException {
		// TODO Auto-generated method stub
		
//		  #1
		  WebDriver driver=new ChromeDriver();
		  driver.get("http://cameringroup.com/camerin_jobportal");
		  driver.manage().window().maximize();
        
//        #2-title
//        String expectedTitle = "Career Connect"; 
//        String actualTitle = driver.getTitle();
//
//        if(actualTitle.equals(expectedTitle)) {
//            System.out.println("PASS - Title has displayed correctly");
//        } 
//        else {
//            System.out.println("FAIL - Wrong title has displayed");
//        }
//        
//        #3-logo
//        WebElement home=driver.findElement(By.xpath("//div[@class='logo']"));
//	      boolean display=home.isDisplayed();
//	      System.out.println("Logo button is displayed:"+display);
//        
//        #4-Home(Verify navigation)
//        driver.findElement(By.xpath("//a[text()=\"Home\"]")).click();
//        Thread.sleep(1000);
//        
//        #5-Find Jobs(Verify navigation)
//        driver.findElement(By.xpath("//a[text()=\"Find Jobs\"]")).click();
//        Thread.sleep(1000);
//        
//        #6-About Us
//        driver.findElement(By.xpath("//a[text()=\"About Us\"]")).click();
//        Thread.sleep(1000);  
//		
//        #7-Employer login button
//        driver.findElement(By.linkText("Employer Login")).click();
//        Thread.sleep(1000);  
//           
//        #8-Jobseeker login button
//        driver.findElement(By.linkText("Job Seeker")).click();
//        Thread.sleep(1000);  
//
//        #9-Find Jobs Btn
//        driver.findElement(By.linkText("Find Jobs")).click();
//        Thread.sleep(1000);  
//        
//        #10-Post a Job Btn
//        driver.findElement(By.linkText("Post a Job")).click();
//        Thread.sleep(1000);  
//        
//        #11-Job Card
//        driver.findElement(By.className("job-card")).click();
//        Thread.sleep(1000);  
//        
//        #12-Jobs
//        driver.findElement(By.linkText("Jobs")).click();
//        Thread.sleep(1000);  
//        
//        #13-Companies  
//        driver.findElement(By.linkText("Companies")).click();
//        Thread.sleep(1000);  
//        
//        #14-Contact  
//        driver.findElement(By.linkText("Contact")).click();
//        Thread.sleep(1000);      
//
//        #15-social media icon
//        driver.findElement(By.className("fab fa-linkedin")).click();
//        Thread.sleep(1000);
//        driver.findElement(By.className("fab fa-facebook")).click();
//        Thread.sleep(1000);
//        driver.findElement(By.className("fab fa-instagram")).click();
//        Thread.sleep(1000);
//          
//        #16-find jobs content
//        driver.findElement(By.linkText("Find Jobs")).click();
//        Thread.sleep(1000);
//
//        #17-Apply Btn     
//        driver.findElement(By.linkText("Find Jobs")).click();
//        driver.findElement(By.xpath("(//a[contains(@href,'jobseeker')])[1]")).click();
//        Thread.sleep(1000);
//		
//        #18-Apply Btn navigation
//        driver.findElement(By.linkText("Find Jobs")).click();
//        driver.findElement(By.xpath("(//a[contains(@href,'jobseeker')])[1]")).click();
//        Thread.sleep(1000);

        
          driver.close();
	}
}
		


