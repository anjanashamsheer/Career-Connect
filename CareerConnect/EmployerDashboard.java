package CareerConnect;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class EmployerDashboard {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("http://cameringroup.com/camerin_jobportal");
		driver.manage().window().maximize();
		
//      #41-logo presence
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//      driver.findElement(By.name("password")).sendKeys("Anjana26");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//		WebElement home=driver.findElement(By.xpath("//div[@class='logo']"));
//	    boolean display=home.isDisplayed();
//	    System.out.println("Logo button is displayed:"+display);
//      
//      #42-header and footer present
//      driver.get("http://cameringroup.com/camerin_jobportal/jobs");
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//      driver.findElement(By.name("password")).sendKeys("Anjana26");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      System.out.println(driver.findElements(By.tagName("header")).isEmpty());
//      System.out.println(driver.findElements(By.tagName("footer")).isEmpty());
//   
//      #43-Home
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//      driver.findElement(By.name("password")).sendKeys("Anjana26");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/employee-dashboard\"]")).click();
//      Thread.sleep(2000);
//      
//      #44-Work For You
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//      driver.findElement(By.name("password")).sendKeys("Anjana26");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/workforyou\"]")).click();
//      Thread.sleep(2000);
//      
//      #45-Followups
//      driver.get("http://cameringroup.com/camerin_jobportal/jobs");
//      driver.findElement(By.xpath("//a[text()=\" Employer Login\"]")).click();
//      driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//      driver.findElement(By.name("password")).sendKeys("Anjana26");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/followup\"]")).click();
//      Thread.sleep(2000);
//      
//      #46-Add Job  
//      driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//      driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//      driver.findElement(By.name("password")).sendKeys("Anjana26");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      Thread.sleep(2000);
//      driver.findElement(By.xpath("//a[text()=\" Work For You\"]")).click();
//      driver.findElement(By.xpath("(//a[text()='➕ Job'])[49]")).click();
//      Thread.sleep(2000);
//      
//      #47-View Job
//      driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//      driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//      driver.findElement(By.name("password")).sendKeys("Anjana26");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/workforyou\"]")).click();
//      driver.findElement(By.xpath("(//a[contains(text(),\"View\")])[49]")).click();
//      Thread.sleep(2000);
//    
//	    #48-Job post
//      driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//      driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//      driver.findElement(By.name("password")).sendKeys("Anjana26");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/workforyou\"]")).click();
//      driver.findElement(By.xpath("(//a[text()='➕ Job'])[2]")).click();
//      driver.findElement(By.id("post_name")).sendKeys("Automation Tester");
//      driver.findElement(By.id("vacancies")).sendKeys("5");
//      driver.findElement(By.id("qualification")).sendKeys("BCA");     
//      driver.findElement(By.id("experience")).sendKeys("0-5");
//      driver.findElement(By.id("salary")).sendKeys("not disclosed");
//      driver.findElement(By.id("status")).sendKeys("not disclosed");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      Thread.sleep(2000);
//    
//      #49-edit Btn
//      driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//      driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//      driver.findElement(By.name("password")).sendKeys("Anjana26");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/workforyou\"]")).click();
//      driver.findElement(By.xpath("(//a[contains(text(),\"View\")])[2]")).click();
//      Thread.sleep(2000);
//      driver.findElement(By.xpath("//a[contains(text(),\"Edit\")]")).click();
//      driver.findElement(By.id("job_description")).sendKeys("Automation Tester Updated");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      Thread.sleep(2000);
//    
//      #50-delete Btn //
//      driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//      driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//      driver.findElement(By.name("password")).sendKeys("Anjana26");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/workforyou\"]")).click();
//      driver.findElement(By.xpath("(//a[contains(text(),\"View\")])[49]")).click();
//      Thread.sleep(2000);
//      driver.findElement(By.xpath("//a[contains(text(),\"Delete\")]")).click();
//      Alert alert = driver.switchTo().alert();
//      alert.accept();
//    //alert.dismiss();
//      Thread.sleep(2000);
//   	
//   	#51-dropdown seletable
//      driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//      driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//      driver.findElement(By.name("password")).sendKeys("Anjana26");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/followup\"]")).click();
//   	Select status = new Select(driver.findElement(By.id("status_34")));
//   	status.selectByValue("Completed");
//   	System.out.println("PASS - Status dropdown is selectable");
//      Thread.sleep(2000);
//   		
//      #52-status updation
//      driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//      driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//      driver.findElement(By.name("password")).sendKeys("Anjana26");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/followup\"]")).click();
//   	Select statusChng = new Select(driver.findElement(By.id("status_34")));
//   	statusChng.selectByValue("Cancelled");
//      Thread.sleep(2000);
//		
//      #53-date updation
//      driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//      driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//      driver.findElement(By.name("password")).sendKeys("Anjana26");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/followup\"]")).click();    	
//   	WebElement date =driver.findElement(By.id("next_date_34"));
//   	date.clear();
//   	date.sendKeys("10-07-2026");
//      Thread.sleep(2000);
//   	 
//      #54-save Btn
//      driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//      driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//      driver.findElement(By.name("password")).sendKeys("Anjana26");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/followup\"]")).click();    
//      Select statusUp = new Select(driver.findElement(By.xpath("//table/tbody/tr[3]//select")));
//   	statusUp.selectByValue("Cancelled");
//   	WebElement date =driver.findElement(By.id("next_date_36"));
//   	date.clear();
//   	date.sendKeys("10-09-2026");
//   	driver.findElement(By.xpath("/html/body/div/div/div/table/tbody/tr[3]/td[6]/button")).click();
//   	Thread.sleep(2000);
//   	Alert alert = driver.switchTo().alert();
//   	String alertText = alert.getText();
//   	alert.accept();
//      Thread.sleep(2000);
//       
//      #55-unrealistic date presence
//      driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//      driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//      driver.findElement(By.name("password")).sendKeys("Anjana26");
//      driver.findElement(By.xpath("//button[@type='submit']")).click();
//      driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/followup\"]")).click();    
//      Thread.sleep(2000);
//  
//       #56-Alert display
//       driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//       driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//       driver.findElement(By.name("password")).sendKeys("Anjana26");
//       driver.findElement(By.xpath("//button[@type='submit']")).click();
//       driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/followup\"]")).click();  
//   	 Select status = new Select(driver.findElement(By.id("status_34")));
//	     status.selectByValue("Completed");
//  	 WebElement date =driver.findElement(By.id("next_date_34"));
//  	 date.clear();
//  	 date.sendKeys("10-07-2026");
//       driver.findElement(By.xpath("//button[@type=\"button\"]")).click();
//       Thread.sleep(2000);
//       
//       #57-dashboard heading
//       driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//       driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//       driver.findElement(By.name("password")).sendKeys("Anjana26");
//       driver.findElement(By.xpath("//button[@type='submit']")).click();
//       Thread.sleep(2000);
//
//       #58-dashboard URL  
//       driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//       driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//       driver.findElement(By.name("password")).sendKeys("Anjana26");
//       driver.findElement(By.xpath("//button[@type='submit']")).click();
//       driver.getCurrentUrl();
//       Thread.sleep(2000);
//		
//       #59-add company 
//       driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//       driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//       driver.findElement(By.name("password")).sendKeys("Anjana26");
//       driver.findElement(By.xpath("//button[@type='submit']")).click();
//       driver.findElement(By.xpath("//a[text()=\"➕ Add Company\"]")).click();
//		 Thread.sleep(2000);
//       
//       #60-view company
//       driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//       driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//       driver.findElement(By.name("password")).sendKeys("Anjana26");
//       driver.findElement(By.xpath("//button[@type='submit']")).click();
//       driver.findElement(By.xpath("//a[text()=\"📋 View Companies\"]")).click();
//		 Thread.sleep(2000);
//       
//       #61-view & update Interviews
//       driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//       driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//       driver.findElement(By.name("password")).sendKeys("Anjana26");
//       driver.findElement(By.xpath("//button[@type='submit']")).click();
//       driver.findElement(By.xpath("//a[text()=\"🗂️ View & Update Interviews\"]")).click();
//		 Thread.sleep(2000);
//       
//       #62-View & Update Students
//       driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//       driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//       driver.findElement(By.name("password")).sendKeys("Anjana26");
//       driver.findElement(By.xpath("//button[@type='submit']")).click();
//       driver.findElement(By.xpath("//a[text()=\"👥 View & Update Students\"]")).click();
//		 Thread.sleep(2000);     
//       
//       #63-add company blank submission
//       driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//       driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//       driver.findElement(By.name("password")).sendKeys("Anjana26");
//       driver.findElement(By.xpath("//button[@type='submit']")).click();        
//       driver.findElement(By.xpath("//a[text()=\"➕ Add Company\"]")).click();
//       driver.findElement(By.xpath("//button[@type='submit']")).click();
//		 Thread.sleep(2000);     
//
//		 #64-company name validation
//       driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//       driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//       driver.findElement(By.name("password")).sendKeys("Anjana26");
//       driver.findElement(By.xpath("//button[@type='submit']")).click();        
//       driver.findElement(By.xpath("//a[text()=\"➕ Add Company\"]")).click();
//       driver.findElement(By.name("company_name")).sendKeys("Abc");
//       driver.findElement(By.id("contact_number")).sendKeys("9876543210");
//       driver.findElement(By.id("contact_person")).sendKeys("Anjana");
//       driver.findElement(By.id("designation")).sendKeys("Manager");
//       driver.findElement(By.id("person_contact_no")).sendKeys("7865456789");
//       driver.findElement(By.id("email")).sendKeys("Test@gmail.com");
//       driver.findElement(By.id("status")).sendKeys("followup");
//       driver.findElement(By.id("location")).sendKeys("kochi");
//       driver.findElement(By.name("remark")).sendKeys("easy");
//       driver.findElement(By.xpath("//button[@type='submit']")).click();
//		 Thread.sleep(2000);     
//       
//       #65-submitted form is present is company list
//       driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//       driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//       driver.findElement(By.name("password")).sendKeys("Anjana26");
//       driver.findElement(By.xpath("//button[@type='submit']")).click();        
//       driver.findElement(By.xpath("//a[text()=\"➕ Add Company\"]")).click();
//       driver.findElement(By.name("company_name")).sendKeys("Marvelous");
//       driver.findElement(By.id("contact_number")).sendKeys("8976540000");
//       driver.findElement(By.id("contact_person")).sendKeys("Aneeja");
//       driver.findElement(By.id("designation")).sendKeys("Manager");
//       driver.findElement(By.id("person_contact_no")).sendKeys("9000000678");
//       driver.findElement(By.id("email")).sendKeys("Marvelous123@gmail.com");
//       driver.findElement(By.id("status")).sendKeys("followup");
//       driver.findElement(By.id("location")).sendKeys("kozhikode");
//       driver.findElement(By.name("remark")).sendKeys("good response");
//       driver.findElement(By.xpath("//button[@type='submit']")).click();
//       Thread.sleep(3000);
//		
//       #66-Add anew company Btn
//       driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//       driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//       driver.findElement(By.name("password")).sendKeys("Anjana26");
//       driver.findElement(By.xpath("//button[@type='submit']")).click();
//       driver.findElement(By.xpath("//a[text()=\"📋 View Companies\"]")).click();
//       driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/add_company\"]")).click();
//       Thread.sleep(3000);
//     
//       #67-search bar
//       driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//       driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//       driver.findElement(By.name("password")).sendKeys("Anjana26");
//       driver.findElement(By.xpath("//button[@type='submit']")).click();
//       driver.findElement(By.xpath("//a[text()=\"📋 View Companies\"]")).click();
//       WebElement search= driver.findElement(By.xpath("//input[@name=\"search\"]"));
//       search.click();
//       search.sendKeys("Aneeja");
//       Thread.sleep(3000);
//   
//       #68
//       driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//       driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//       driver.findElement(By.name("password")).sendKeys("Anjana26");
//       driver.findElement(By.xpath("//button[@type='submit']")).click();
//       driver.findElement(By.xpath("//a[text()=\"👥 View & Update Students\"]")).click();
//   	 driver.findElement(By.xpath("(//button[@name='update_verification'])[1]")).click();
//       Thread.sleep(3000);
//		
//       #69
//       driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//       driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//       driver.findElement(By.name("password")).sendKeys("Anjana26");
//       driver.findElement(By.xpath("//button[@type='submit']")).click();
//       driver.findElement(By.xpath("//a[text()=\"👥 View & Update Students\"]")).click();
//       Select status = new Select(driver.findElement(By.name("verification_status")));
//	     status.selectByVisibleText("Verified");
//       Thread.sleep(3000);
//   	
//   	 #70
//   	 driver.findElement(By.xpath("//a[contains(text(),'Employer Login')]")).click();
//       driver.findElement(By.name("email")).sendKeys("anjanashamsheer@gmail.com");
//       driver.findElement(By.name("password")).sendKeys("Anjana26");
//       driver.findElement(By.xpath("//button[@type='submit']")).click();
//       driver.findElement(By.xpath("//a[@href=\"/camerin_jobportal/account/logout.php\" and @class=\"logout-btn\"]")).click();
//       Thread.sleep(3000);

		 driver.close();
	}

}
