package CareerConnect;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JobseekerDashboard {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.get("http://cameringroup.com/camerin_jobportal");
		driver.manage().window().maximize();
      
//      #93-home nav
//      driver.findElement(By.xpath("//a[@href='/camerin_jobportal/jobseeker']")).click();
//      driver.findElement(By.id("email")).sendKeys("Anna@gmail.com");
//      driver.findElement(By.id("password")).sendKeys("Anna@123");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      driver.findElement(By.xpath("/html/body/header/div/nav/a[1]")).click();
//		Thread.sleep(2000);
//
//      #94-find jobs
//      driver.findElement(By.xpath("//a[@href='/camerin_jobportal/jobseeker']")).click();
//      driver.findElement(By.id("email")).sendKeys("Anna@gmail.com");
//      driver.findElement(By.id("password")).sendKeys("Anna@123");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      driver.findElement(By.xpath("/html/body/header/div/nav/a[2]")).click();
//		Thread.sleep(2000);
//		
//      #95-application list
//      driver.findElement(By.xpath("//a[@href='/camerin_jobportal/jobseeker']")).click();
//      driver.findElement(By.id("email")).sendKeys("Anna@gmail.com");
//      driver.findElement(By.id("password")).sendKeys("Anna@123");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      driver.findElement(By.xpath("/html/body/header/div/nav/a[3]")).click();
//		Thread.sleep(2000);
//      
//      #96-view Btn  
//      driver.findElement(By.xpath("//a[@href='/camerin_jobportal/jobseeker']")).click();
//      driver.findElement(By.id("email")).sendKeys("Anna@gmail.com");
//      driver.findElement(By.id("password")).sendKeys("Anna@123");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      driver.findElement(By.xpath("/html/body/header/div/nav/a[2]")).click();
//      driver.findElement(By.className("btn-view")).click();
//      driver.findElement(By.xpath("//div[@class='job-description']")).isDisplayed();
//		Thread.sleep(2000);
//     
//      #97-logout
//      driver.findElement(By.xpath("//a[@href='/camerin_jobportal/jobseeker']")).click();
//      driver.findElement(By.id("email")).sendKeys("Anna@gmail.com");
//      driver.findElement(By.id("password")).sendKeys("Anna@123");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      driver.findElement(By.xpath("/html/body/header/div/nav/a[2]")).click();
//      driver.findElement(By.xpath("/html/body/header/div/div/a")).click();

		driver.close();
	}

}
