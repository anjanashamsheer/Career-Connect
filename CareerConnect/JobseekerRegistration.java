package CareerConnect;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JobseekerRegistration {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("http://cameringroup.com/camerin_jobportal");
		driver.manage().window().maximize();
		
//      #72-reg
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/jobseeker\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/job-seeker\"]")).click();
//      Thread.sleep(2000);
//      
//      #73-blank values
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/jobseeker\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/job-seeker\"]")).click();
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      Thread.sleep(2000);      
//  	
//      #74-reg with valid name
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/jobseeker\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/job-seeker\"]")).click();
//      driver.findElement(By.id("name")).sendKeys("Anjana");
//      driver.findElement(By.id("email")).sendKeys("A@gmail.com");
//      driver.findElement(By.id("password")).sendKeys("Anjana123");
//      driver.findElement(By.id("department")).sendKeys("IT");
//      driver.findElement(By.id("phone")).sendKeys("7034481269");
//      driver.findElement(By.id("qualification")).sendKeys("BCA");
//      driver.findElement(By.id("course")).sendKeys("Software Testing");
//      driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
//      Thread.sleep(2000);
//      
//      #75-reg with invalid name
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/jobseeker\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/job-seeker\"]")).click();
//      driver.findElement(By.id("name")).sendKeys("111");
//      driver.findElement(By.id("email")).sendKeys("A@gmail.com");
//      driver.findElement(By.id("password")).sendKeys("Anjana123");
//      driver.findElement(By.id("department")).sendKeys("IT");
//      driver.findElement(By.id("phone")).sendKeys("7034481269");
//      driver.findElement(By.id("qualification")).sendKeys("BCA");
//      driver.findElement(By.id("course")).sendKeys("Software Testing");
//      driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
//      Thread.sleep(2000);
//      
//      #76-reg with valid email
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/jobseeker\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/job-seeker\"]")).click();
//      driver.findElement(By.id("name")).sendKeys("Anju");
//      driver.findElement(By.id("email")).sendKeys("Anju@gmail.com");
//      driver.findElement(By.id("password")).sendKeys("Anjana123");
//      driver.findElement(By.id("department")).sendKeys("IT");
//      driver.findElement(By.id("phone")).sendKeys("7034481269");
//      driver.findElement(By.id("qualification")).sendKeys("BCA");
//      driver.findElement(By.id("course")).sendKeys("Software Testing");
//      driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
//      Thread.sleep(2000);
//      
//		#77-reg with invalid email
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/jobseeker\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/job-seeker\"]")).click();
//      driver.findElement(By.id("name")).sendKeys("Anju");
//      driver.findElement(By.id("email")).sendKeys("Anjugmail.com");
//      driver.findElement(By.id("password")).sendKeys("Anjana123");
//      driver.findElement(By.id("department")).sendKeys("IT");
//      driver.findElement(By.id("phone")).sendKeys("7034481269");
//      driver.findElement(By.id("qualification")).sendKeys("BCA");
//      driver.findElement(By.id("course")).sendKeys("Software Testing");
//      driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
//      Thread.sleep(2000);
//      
//      #78-reg with valid password
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/jobseeker\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/job-seeker\"]")).click();
//      driver.findElement(By.id("name")).sendKeys("Reshma");
//      driver.findElement(By.id("email")).sendKeys("Reshma@gmail.com");
//      driver.findElement(By.id("password")).sendKeys("Reshma@123");
//      driver.findElement(By.id("department")).sendKeys("IT");
//      driver.findElement(By.id("phone")).sendKeys("7034481269");
//      driver.findElement(By.id("qualification")).sendKeys("BCA");
//      driver.findElement(By.id("course")).sendKeys("Software Testing");
//      driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
//      Thread.sleep(2000);
      
//      #79 -reg with invalid password       
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/jobseeker\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/job-seeker\"]")).click();
//      driver.findElement(By.id("name")).sendKeys("Reshma");
//      driver.findElement(By.id("email")).sendKeys("Reshma@gmail.com");
//      driver.findElement(By.id("password")).sendKeys("123");
//      driver.findElement(By.id("department")).sendKeys("IT");
//      driver.findElement(By.id("phone")).sendKeys("7034481269");
//      driver.findElement(By.id("qualification")).sendKeys("BCA");
//      driver.findElement(By.id("course")).sendKeys("Software Testing");
//      driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
//      Thread.sleep(2000);
//      Alert alert = driver.switchTo().alert();
//      alert.accept(); 
//      Thread.sleep(2000);
//      
//		#80-reg with valid phone
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/jobseeker\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/job-seeker\"]")).click();
//      driver.findElement(By.id("name")).sendKeys("Anu");
//      driver.findElement(By.id("email")).sendKeys("Anu@gmail.com");
//      driver.findElement(By.id("password")).sendKeys("Anu@123");
//      driver.findElement(By.id("department")).sendKeys("IT");
//      driver.findElement(By.id("phone")).sendKeys("6734589026");
//      driver.findElement(By.id("qualification")).sendKeys("BBA");
//      driver.findElement(By.id("course")).sendKeys("Accounts");
//      driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
//      Thread.sleep(2000);
//      
//      #81-reg with invalid phone 
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/jobseeker\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/job-seeker\"]")).click();
//      driver.findElement(By.id("name")).sendKeys("Anu");
//      driver.findElement(By.id("email")).sendKeys("Anu@gmail.com");
//      driver.findElement(By.id("password")).sendKeys("Anu@123");
//      driver.findElement(By.id("department")).sendKeys("IT");
//      driver.findElement(By.id("phone")).sendKeys("673aaa");
//      driver.findElement(By.id("qualification")).sendKeys("BBA");
//      driver.findElement(By.id("course")).sendKeys("Accounts");
//      driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
//      Thread.sleep(2000);
//      
//      #82-reg with IT option
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/jobseeker\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/job-seeker\"]")).click();
//      driver.findElement(By.id("name")).sendKeys("Ann");
//      driver.findElement(By.id("email")).sendKeys("Ann@gmail.com");
//      driver.findElement(By.id("password")).sendKeys("Ann@123");
//      WebElement departmentDropdown = driver.findElement(By.id("department"));
//      Select department = new Select(departmentDropdown);
//      department.selectByValue("1");        
//      driver.findElement(By.id("phone")).sendKeys("8790755432");
//      driver.findElement(By.id("qualification")).sendKeys("BBA");
//      driver.findElement(By.id("course")).sendKeys("Accounts");
//      driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
//      Thread.sleep(2000);
//      
//		#83-reg with NON IT option
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/jobseeker\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/job-seeker\"]")).click();
//      driver.findElement(By.id("name")).sendKeys("Anna");
//      driver.findElement(By.id("email")).sendKeys("Anna@gmail.com");
//      driver.findElement(By.id("password")).sendKeys("Anna@123");
//      WebElement departmentDropdown = driver.findElement(By.id("department"));
//      Select department = new Select(departmentDropdown);
//      department.selectByValue("2");        
//      driver.findElement(By.id("phone")).sendKeys("8790755432");
//      driver.findElement(By.id("qualification")).sendKeys("BBA");
//      driver.findElement(By.id("course")).sendKeys("Accounts");
//      driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
//      Thread.sleep(2000);
//      
//      #84-reg with invalid qualification
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/jobseeker\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/job-seeker\"]")).click();
//      driver.findElement(By.id("name")).sendKeys("Anna");
//      driver.findElement(By.id("email")).sendKeys("Anna123@gmail.com");
//      driver.findElement(By.id("password")).sendKeys("Anna@123");
//      WebElement departmentDropdown = driver.findElement(By.id("department"));
//      Select department = new Select(departmentDropdown);
//      department.selectByValue("2");        
//      driver.findElement(By.id("phone")).sendKeys("8790755432");
//      driver.findElement(By.id("qualification")).sendKeys("#21243");
//      driver.findElement(By.id("course")).sendKeys("Accounts");
//      driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
//      Thread.sleep(2000);
//		
//      #85-reg with valid qualification
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/jobseeker\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/job-seeker\"]")).click();
//      driver.findElement(By.id("name")).sendKeys("james");
//      driver.findElement(By.id("email")).sendKeys("james123@gmail.com");
//      driver.findElement(By.id("password")).sendKeys("jam@123");
//      WebElement departmentDropdown = driver.findElement(By.id("department"));
//      Select department = new Select(departmentDropdown);
//      department.selectByValue("1");        
//      driver.findElement(By.id("phone")).sendKeys("87543546789");
//      driver.findElement(By.id("qualification")).sendKeys("#21243");
//      driver.findElement(By.id("course")).sendKeys("Hardware");
//      driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
//      Thread.sleep(2000);
//      
//		#86-reg with invalid course
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/jobseeker\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/job-seeker\"]")).click();
//      driver.findElement(By.id("name")).sendKeys("Anna");
//      driver.findElement(By.id("email")).sendKeys("Anna13@gmail.com");
//      driver.findElement(By.id("password")).sendKeys("Anna@123");
//      WebElement departmentDropdown = driver.findElement(By.id("department"));
//      Select department = new Select(departmentDropdown);
//      department.selectByValue("2");        
//      driver.findElement(By.id("phone")).sendKeys("8790755432");
//      driver.findElement(By.id("qualification")).sendKeys("BA");
//      driver.findElement(By.id("course")).sendKeys("@#!%");
//      driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
//      Thread.sleep(2000);
//		
//		#87-reg with valid course
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/jobseeker\"]")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/job-seeker\"]")).click();
//      driver.findElement(By.id("name")).sendKeys("Jovita");
//      driver.findElement(By.id("email")).sendKeys("Jo13@gmail.com");
//      driver.findElement(By.id("password")).sendKeys("JO@123");
//      WebElement departmentDropdown = driver.findElement(By.id("department"));
//      Select department = new Select(departmentDropdown);
//      department.selectByValue("2");        
//      driver.findElement(By.id("phone")).sendKeys("3345566777");
//      driver.findElement(By.id("qualification")).sendKeys("BCA");
//      driver.findElement(By.id("course")).sendKeys("Mernstack");
//      driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
//      Thread.sleep(2000);
//		
		driver.close();
	}

}
