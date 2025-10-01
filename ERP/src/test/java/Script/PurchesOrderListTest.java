package Script;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.ProjectLevelSetup;
import POM.PurchesOrderPage;

public class PurchesOrderListTest extends ProjectLevelSetup{

	@Test
	public void CheckPurches() throws InterruptedException
	{
		driver.get("http://3.90.162.233/login");
		PurchesOrderPage P=new PurchesOrderPage(driver);
		P.Username("Shiv");
		P.Pass("Shiv@123");
		P.Button();
		Thread.sleep(5000);
		P.ClcikSupplierManager();
		P.ClickPurches();
		String Actual=driver.findElement(By.xpath("//h2[text()='Purchase Order List']")).getText();
		String Expected="Purchase Order List";
		Assert.assertEquals(Actual, Expected);
	}
	
}
