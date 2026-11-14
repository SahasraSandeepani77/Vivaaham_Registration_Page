package vivaakam_testcases;

import basetest.BaseTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.RegistrationPage;
import pages.SOSPage;

import java.io.IOException;

public class Registration_Test extends BaseTest {

    @BeforeMethod
    public void setup() throws IOException
    {
        readPropertyFile();
        driverInitialization();

        // Login flow - once per class only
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



        @Test(priority =1)
        public void verifyRegistrationPage() throws InterruptedException
        {
           // Thread.sleep(5000);
            //System.out.println(driver.getPageSource());

            RegistrationPage registration = new RegistrationPage();
            registration.waitForPageToLoad();

            boolean pageload = registration.isRegistrationPageDisplayed();
            System.out.println("Registration Page loaded? " + pageload);
            //Assert.assertTrue(registration.isRegistrationPageDisplayed());

            String title = registration.getPageTitle();
            System.out.println("Page Title: " + title);
            Assert.assertEquals(title, "Vivaakam");

            boolean isDisplayed = registration.isEmailDisplayed();
            System.out.println("Email displayed? " + isDisplayed);
            Assert.assertTrue(isDisplayed, "Email field is not displayed!");

            String actualEmail = registration.getEmailValue();
            System.out.println("Email value: " + actualEmail);
            Assert.assertEquals(actualEmail, "sahasra@infyinnos.com");

            boolean Fname = registration.isFirstNameVisible();
            System.out.println("First Name is displayed? " + Fname);
            Assert.assertTrue(Fname, "Email field is not displayed!");

            boolean InitialName = registration.isInitialsVisible();
            System.out.println("Initial Name is Displayed? " +InitialName);
            Assert.assertTrue(InitialName, "InitialName field is not displayed!");

            boolean Country = registration.isCountryVisible();
            System.out.println("Country is Displayed? "+Country);
            Assert.assertTrue(Country,"Country field is not displayed!");

            boolean Residential = registration.isResidentialStatusVisible();
            System.out.println("Residential is Displayed? "+Residential);
            Assert.assertTrue(Residential,"Residential field is not displayed!");

            boolean PhoneNumber = registration.isPhoneVisible();
            System.out.println("PhoneNumber is Displayed? "+PhoneNumber);
            Assert.assertTrue(PhoneNumber,"PhoneNumber field is not displayed!");

            boolean CreatedBy = registration.isCreatedByVisible();
            System.out.println("CreatedBy is Displayed? "+CreatedBy);
            Assert.assertTrue(CreatedBy,"CreatedBy field is not displayed!");

            boolean Religion = registration.isReligionVisible();
            System.out.println("Religion is Displayed? "+Religion);
            Assert.assertTrue(Religion,"Religion field is not displayed!");

            boolean Communit = registration.isCommunityVisible();
            System.out.println("Communit is Displayed? "+Communit);
            Assert.assertTrue(Communit,"Communit field is not displayed!");

            boolean DOB = registration.isDOBVisible();
            System.out.println("DOB is Displayed? "+DOB);
            Assert.assertTrue(DOB,"DOB field is not displayed!");

            boolean Gender = registration.isGenderVisible();
            System.out.println("Genderl is Displayed? "+Gender);
            Assert.assertTrue(Gender,"Gender field is not displayed!");

            boolean SubmitButton = registration.isSubmitButtonVisible();
            System.out.println("SubmitButton is Displayed? "+SubmitButton);
            Assert.assertTrue(SubmitButton,"SubmitButton field is not displayed!");

//            boolean SubmitButtonE = registration.isSubmitButtonEnabled();
//            System.out.println("SubmitButtonE is Displayed? "+SubmitButtonE);
//            Assert.assertTrue(SubmitButtonE,"Residential field is not displayed!");
//
//            boolean Cancelbtn = registration.isSubmitButtonEnabled();
//            System.out.println("Cancelbtn is Displayed? "+Cancelbtn);
//            Assert.assertTrue(Cancelbtn,"Cancel Button field is not displayed!");

            boolean Terms = registration.isTermsVisible();
            System.out.println("Terms is Displayed? "+Terms);
            Assert.assertTrue(Terms,"Residential field is not displayed!");

            boolean Privacy = registration.isPrivacyVisible();
            System.out.println("Privacyl is Displayed? : "+Privacy + "\n" );
            Assert.assertTrue(Privacy,"Privacy field is not displayed!");


        }


//    @AfterMethod
//    public void tearDown() {
//        driver.quit();
//    }


    @Test(priority = 3)
    public void verify_Validaions()
    {

        RegistrationPage registration = new RegistrationPage();

        // Select Terms and Conditions and Privacy
        registration.selectTermsAndPrivacy();

        // Click Submit
        registration.clickSubmit();

        // Verify required messages displayed
        System.out.println("Validation count : " + registration.getValidationMessageCount());

        for(WebElement error : registration.getValidationMessages()) {
            System.out.println(error.getText());
        }


        Assert.assertEquals(
                registration.getValidationMessageCount(),
                9,
                "Validation count is not matching"
        );

    }

    @Test (priority = 2)
    public void verify_Submit_Without_Terms_And_Privacy_Selection()
    {
           RegistrationPage registration = new RegistrationPage();
           registration.waitForPageToLoad();


           registration.scrollToTop();
           registration.enterFirstName("Sahasra");
           registration.enterInitials("Sandeepani");
           registration.selectCountry();
           registration.selectResidentialStatus();
           registration.enterPhoneNumber("12345678910");
           registration.selectCreatedBy();
           registration.selectReligion();
           registration.selectCommunity();
           registration.selectGender();

        // Check Submit button status
        boolean isSubmitEnabled = registration.isSubmitButtonEnabled();

        System.out.println("Submit Button Enabled : " + isSubmitEnabled);


        // Verify button is disabled
        Assert.assertFalse(
                isSubmitEnabled,
                "Submit button should be disabled when Terms and Privacy are not selected");

    }
   @Test(priority = 0)
    public void clearMandatoryFields()
    {
        RegistrationPage registration = new RegistrationPage();
        registration.waitForPageToLoad();


        registration.enterFirstName("Sahasra");
        registration.enterInitials("Sandeepani");
        registration.selectCountry();
        registration.selectResidentialStatus();
        registration.enterPhoneNumber("125345678910");

        registration.selectTermsAndPrivacy();

        registration.scrollToTop();
        registration.selectCreatedBy();
        registration.selectReligion();
        registration.selectCommunity();
        registration.selectGender();

        registration.clearMandatoryFields();

        registration.scrollToDown();
        registration.clickSubmit();

        // Verify validation messages
        Assert.assertEquals(
                registration.getValidationMessageCount(),
                9,
                "Validation count is not matching"
        );

        // Verify Submit button is disabled
        Assert.assertFalse(
                registration.isSubmitButtonEnabled(),
                "Submit button should be disabled"



        );
    }

    @AfterMethod
    public void tearDown()
    {
        if (driver != null) {
            driver.quit();
        }

    }

}