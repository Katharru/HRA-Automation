package Script;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.ProjectLevelSetup;
import POM.GRNPage;

public class GRNTest extends ProjectLevelSetup{
	
	
	@Test
	public void CheckGRN() throws InterruptedException
	{
		driver.get("http://3.90.162.233/login");
		GRNPage G=new GRNPage(driver);
		
		G.Username("Shiv");
		Thread.sleep(2000);;
		G.Pass("Shiv@123");
		Thread.sleep(2000);;
		G.Button();
		Thread.sleep(5000);
		G.ClcikSupplierManager();
	    G.ClickGRN();
	    Thread.sleep(2000);
	    G.EnterNumbers("9");
	    G.EnterDatee("11042025");
	    Thread.sleep(2000);
	    G.EnterRecievedBy("Harshal");
	    G.EnterNote("OK");
	    Thread.sleep(2000);
	    G.Submit();
	    Thread.sleep(2000);
	    
	    
	    Alert alert=driver.switchTo().alert();
		alert.accept();
		
		String Actual=driver.findElement(By.xpath("//h3[text()='Submitted GRNs']")).getText();
		String Expected="Submitted GRNs";
		Assert.assertEquals(Actual, Expected);
	}
	

}
