package pages;

import basetest.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SOSPage extends BaseTest
{
   //WebDriver driver;


    public SOSPage()
    {
      //this.driver = BaseTest.driver;
        super();
        PageFactory.initElements(BaseTest.driver,this);

    }


    @FindBy(xpath =" /html[1]/body[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/button[1]") WebElement signInButton;

    //@FindBy(xpath = "//button[@id='GoogleExchange']") WebElement google_link;
    @FindBy(xpath = "//button[@id='AzureADCommonExchange']") WebElement microsoft;
    
    //@FindBy(xpath = "//input[@id='identifierId']") WebElement email_name;
    @FindBy(xpath = "//input[@id='i0116']") WebElement microsoft_email;

    //@FindBy(xpath = "//span[normalize-space()='Next']") WebElement loadingSpinner;
    @FindBy(xpath = "/html[1]/body[1]/div[1]/form[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[3]/div[1]/div[1]/div[1]/div[4]/div[1]/div[1]/div[1]/div[1]/input[1]") WebElement Click_Signin_Next;

    @FindBy(xpath = "//input[@id='i0118']") WebElement send_password;

    @FindBy(xpath="/html/body/div/form[1]/div/div/div[2]/div[1]/div/div/div/div/div/div[3]/div/div[2]/div/div[5]/div/div/div/div/input") WebElement ClickLast;

    @FindBy(xpath = "//input[@id='idBtn_Back']") WebElement condition;

    public void waitForPageToLoad()
    {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

    }


    public void  newone()
    {
       // System.out.println(text_new);
         signInButton.click();
    }

    public void befor_reg()
    {
       microsoft.click();
    }

    public void email_add()
    {
        microsoft_email.sendKeys(config.getProperty("email"));
    }

    public void next_click()
    {
        Click_Signin_Next.click();
    }

    public void SendPWD()
    {
        send_password.sendKeys(config.getProperty("password"));
    }

    public void Newbutton()
    {
        ClickLast.click();
    }

    public void Noclick ()
    {
        condition.click();
    }









}
