package pages;

import basetest.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class RegistrationPage extends BaseTest
{
    public RegistrationPage ()
    {
       // this.driver = BaseTest.driver;
        super();
        PageFactory.initElements(BaseTest.driver,this);
    }

    // Page Elements
    @FindBy(xpath = "//div[@class='MuiBox-root css-1mj6kni']//div//img[@alt='Vivaakam Logo']") WebElement  registrationTitle;

    @FindBy(xpath = "//input[@type='text' and @value='sahasra@infyinnos.com']") WebElement txtEmail;

    @FindBy(xpath ="//body/div[@id='root']/div[@class='registration']/div[@class='registration__body']/div[@class='container']/div[@class='registration__card']/div[@class='row g-4']/div[@class='col-12 col-lg-6']/div[2]/input[1]") WebElement txtFirstName;

    @FindBy(xpath = "//body/div[@id='root']/div[@class='registration']/div[@class='registration__body']/div[@class='container']/div[@class='registration__card']/div[@class='row g-4']/div[@class='col-12 col-lg-6']/div[3]/input[1]") WebElement txtInitials;

    @FindBy(xpath = "//input[@placeholder='Select country']") WebElement drpCountry;

    @FindBy(xpath = "//input[@placeholder='Select residential status']") WebElement drpResidentialStatus;

    @FindBy(xpath = "//input[@placeholder='1 (702) 123-4567']") WebElement txtPhoneNumber;

    @FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/input[1]") WebElement drpCreatedBy;

    @FindBy(xpath = "//input[@placeholder='Select religion']") WebElement drpReligion;

    @FindBy(xpath = "//input[@placeholder='Select community']") WebElement drpCommunity;

    @FindBy(xpath = "//input[@id='dob']") WebElement txtDOB;

    @FindBy(xpath = "//input[@placeholder='Select gender']") WebElement drpGender;

    @FindBy(xpath = "//button[normalize-space()='Submit']") WebElement btnSubmit;

    @FindBy(xpath = "//button[normalize-space()='Cancel']") WebElement cancelbtn;

    @FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[3]/div[1]/input[1]") WebElement termsLink;

    @FindBy(xpath = "//input[@id='privacy']") WebElement privacyLink;

    @FindBy(xpath = "//p[@class='registration__error' and normalize-space()='This field is required']")
    List<WebElement> validationMessages;

    @FindBy(xpath = "//p[@class='registration__subtitle']")
    WebElement pageBody;



    public void waitForPageToLoad()
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

    }


    // Validation Methods----------------------------------------------------->

    public String getPageTitle()
    {
        return driver.getTitle();

    }

    public boolean isRegistrationPageDisplayed()
    {
        return registrationTitle.isDisplayed();

    }


    public boolean isEmailDisplayed()
    {
        return txtEmail.isDisplayed();
    }
    public String getEmailValue()
    {
        return txtEmail.getAttribute("value");
    }
    public boolean isFirstNameVisible()
    {
        return txtFirstName.isDisplayed();
    }
    public boolean isInitialsVisible()
    {
        return txtInitials.isDisplayed();
    }
    public boolean isCountryVisible()
    {
        return drpCountry.isDisplayed();
    }
    public boolean isResidentialStatusVisible()
    {
        return drpResidentialStatus.isDisplayed();
    }
    public boolean isPhoneVisible()
    {
        return txtPhoneNumber.isDisplayed();
    }
    public boolean isCreatedByVisible()
    {
        return drpCreatedBy.isDisplayed();
    }
    public boolean isReligionVisible()
    {
        return drpReligion.isDisplayed();
    }
    public boolean isCommunityVisible()
    {
        return drpCommunity.isDisplayed();
    }
    public boolean isDOBVisible()
    {
        return txtDOB.isDisplayed();
    }
    public boolean isGenderVisible()
    {
        return drpGender.isDisplayed();
    }
    public boolean isSubmitButtonVisible()
    {
        return btnSubmit.isDisplayed();
    }
    public boolean isSubmitButtonEnabled()
    {
        return btnSubmit.isEnabled();
    }
    public boolean iscancelButton()
    {
        return cancelbtn.isEnabled();
    }
    public boolean isTermsVisible() {return termsLink.isDisplayed();}
    public boolean isPrivacyVisible()
    {
        return privacyLink.isDisplayed();
    }




    // Registration page details --------------->

    public void selectTermsAndPrivacy() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));


        wait.until(ExpectedConditions.visibilityOf(termsLink));

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                termsLink
        );

        wait.until(ExpectedConditions.elementToBeClickable(termsLink));
        termsLink.click();


        wait.until(ExpectedConditions.visibilityOf(privacyLink));

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                privacyLink
        );

        wait.until(ExpectedConditions.elementToBeClickable(privacyLink));
        privacyLink.click();
    }

    public void scrollToTop() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 0)");
    }

    public void scrollToDown() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 500)");
    }


    public void clickSubmit() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.elementToBeClickable(btnSubmit));

        btnSubmit.click();
    }

    public int getValidationMessageCount(){

        return validationMessages.size();
    }

    public List<WebElement> getValidationMessages() {
        return validationMessages;
    }

  // Send Keys --------------------------->

    public void enterFirstName(String name)
    {
        txtFirstName.sendKeys(name);
    }

    public void enterInitials(String initials)
    {
        txtInitials.sendKeys(initials);
    }

    public void  enterPhoneNumber (String number)
    {
        txtPhoneNumber.sendKeys(number);
    }

    //Drop Down Details -------------------------------------->

    /* public void selectCountry()     //---------One By One---------//
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Click country textbox
        drpCountry.click();

        // Type country name
        drpCountry.sendKeys("Sri");

        // Wait for dropdown option
        WebElement countryOption = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//*[normalize-space()='Sri Lanka']")
                )
        );

        countryOption.click();
    } */

    public void selectReactDropdown(WebElement dropdown, String optionValue)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Click dropdown input
        wait.until(ExpectedConditions.elementToBeClickable(dropdown));
        dropdown.click();

        // Type value (React autocomplete dropdown නම්)
        dropdown.sendKeys(optionValue);

        // Select option from dropdown
        WebElement option = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//*[normalize-space()='" + optionValue + "']")
                )
        );

        option.click();

        // Verify selected value
        wait.until(driver ->
                dropdown.getAttribute("value").equals(optionValue)
        );
    }

    public void selectCountry()
    {
        selectReactDropdown(drpCountry, "Sri Lanka");
    }

    public void selectResidentialStatus()
    {
        selectReactDropdown(drpResidentialStatus, "Student Visa");
    }

    public void selectCreatedBy()
    {
        selectReactDropdown(drpCreatedBy, "Selfs");
    }

    public void selectReligion()
    {
        selectReactDropdown(drpReligion, "Christian (Roman Catholic)");
    }

    public void selectCommunity()
    {
        selectReactDropdown(drpCommunity, "Sinhalas");
    }

    public void selctDob()
    {
        selectReactDropdown(txtDOB, "2002/07/22");
    }

    public void selectGender()
    {
        selectReactDropdown(drpGender, "Male");
    }


    public void clearReactDropdown(WebElement dropdown)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click selected value (clears it)
        wait.until(ExpectedConditions.elementToBeClickable(dropdown)).click();

        // Click outside to close dropdown
        wait.until(ExpectedConditions.elementToBeClickable(pageBody)).click();
    }

    public void clearMandatoryFields()
    {
        txtFirstName.clear();
        txtInitials.clear();
        txtPhoneNumber.clear();
       // txtDOB.clear();

        clearReactDropdown(drpCountry);
        clearReactDropdown(drpResidentialStatus);
        clearReactDropdown(drpCreatedBy);
        clearReactDropdown(drpReligion);
        clearReactDropdown(drpCommunity);
        clearReactDropdown(drpGender);
    }



}
