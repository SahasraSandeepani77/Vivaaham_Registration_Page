package basetest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseTest
{
    public static Properties config ;
    public static WebDriver driver ;


    public void driverInitialization()
    {
       driver = new ChromeDriver();
       //driver = new EdgeDriver();

        driver.get(config.getProperty("url"));
        //driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Integer.parseInt(config.getProperty("pageloadTime"))));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();

    }



    public void readPropertyFile() throws IOException {
        try {
            FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+ "\\src\\test\\resources\\property\\config.properties");
            config = new Properties();
            config.load(fis);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

}
