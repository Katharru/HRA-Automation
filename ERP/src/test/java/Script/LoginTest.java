package Script;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.ProjectLevelSetup;
import POM.LoginPage;

public class LoginTest extends ProjectLevelSetup{
@Test

public void validLogin() throws InterruptedException
{
	
	driver.get("http://3.90.162.233/login");
	LoginPage l=new LoginPage(driver);
	l.Username("Shiv");
	l.Pass("Shiv@123");
	l.Button();
	Thread.sleep(5000);
	String ActualURl=l.checkUrl();
    String Expected="http://3.90.162.233/dashboard";
    
    Assert.assertEquals(ActualURl, Expected);
    
    
	
}
	
	
}
