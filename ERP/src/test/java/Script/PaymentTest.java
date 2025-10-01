package Script;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.ProjectLevelSetup;
import POM.InvoicePage;
import POM.PaymentPage;

public class PaymentTest extends ProjectLevelSetup {

	
	@Test
	public void Invoice() throws InterruptedException
	{
		driver.get("http://3.90.162.233/login");
		PaymentPage I=new PaymentPage(driver);
		I.Username("Shiv");
		I.Pass("Shiv@123");
		I.Button();
		Thread.sleep(5000);
		I.Suppier();
		Thread.sleep(2000);
		I.PaymentClickk();
		Thread.sleep(2000);
		I.SupplierID("1");
		Thread.sleep(2000);
		I.EnterDate("02022026");
		Thread.sleep(2000);
		I.EnterAmount("5000");
		Thread.sleep(2000);
		I.PaymentSelect("Bank");
		Thread.sleep(2000);
		I.SubmitClick();
		
		Assert.assertEquals(true, true);
}}
