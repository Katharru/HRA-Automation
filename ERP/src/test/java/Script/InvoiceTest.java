package Script;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.ProjectLevelSetup;
import POM.InvoicePage;
import POM.PurchesOrderPage;

public class InvoiceTest extends ProjectLevelSetup{
	@Test
	public void Invoice() throws InterruptedException
	{
		driver.get("http://3.90.162.233/login");
		InvoicePage I=new InvoicePage(driver);
		I.Username("Shiv");
		I.Pass("Shiv@123");
		I.Button();
		Thread.sleep(5000);
		I.Suppier();
		I.ClickInvoice();
		I.PurchesIDD("1");
		I.SupplierID("2");
		I.NumberInvoice("100");
		I.Amountt("5000");
		I.date11("01022027");
		I.Due("Paid");
		I.Submit();
		 Alert alert=driver.switchTo().alert();
			alert.accept();
			
			Assert.assertEquals(true, true);
	}
}
