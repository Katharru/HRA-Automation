package Script;

import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;

import Base.ProjectLevelSetup;
import POM.SupplierManagerAddSupplier;



public class AddSupplier extends ProjectLevelSetup {

	
	@Test
	public void CheckAddSuppliers() throws InterruptedException
	{
		driver.get("http://3.90.162.233/login");
		SupplierManagerAddSupplier s=new SupplierManagerAddSupplier(driver);
		s.Username("Shiv");
		Thread.sleep(2000);
		s.Pass("Shiv@123");
		Thread.sleep(2000);
		s.Button();
		Thread.sleep(5000);
		s.Suppier();
		Thread.sleep(2000);
		s.ClickAddSupplier();
		Thread.sleep(2000);
		s.Name("Rushikesh");
		Thread.sleep(2000);
		Thread.sleep(2000);
		s.EnterrEmail("rushikathar3399@gmail.com");
		Thread.sleep(2000);
		s.EnterPhone("7666775065");
		Thread.sleep(2000);
		s.EnterAdress("Mumbai");
		Thread.sleep(2000);
		s.ClickSiubmit();
		
	
	String ActualURL=	s.checkUrl();
		String Expected="http://3.90.162.233/supplier-purchase/suppliers/new";
		Assert.assertEquals(ActualURL, Expected);
	}
}
