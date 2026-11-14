package vivaakam_testcases;

import basetest.BaseTest;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.SOSPage;

import java.io.IOException;

public class SOS_Page_Test extends BaseTest
{
    @BeforeMethod
    public void setup() throws IOException
    {
         readPropertyFile();
         driverInitialization();
    }


    @Test
    public void signup ()
    {

        SOSPage home = new SOSPage();
        home.waitForPageToLoad();
        home.newone();
        home.befor_reg();
        home.email_add();
        home.next_click();
        home.SendPWD();
        home.Newbutton();
        home.Noclick();
    }

    @AfterMethod
    public void tearDown()
    {
        if (driver != null) {
            driver.quit();
        }
    }

    
}
