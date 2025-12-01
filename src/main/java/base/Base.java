package base;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;

public class Base {
    public static WebDriver driver;

    public static void OpenBrowser(){
        driver = new ChromeDriver();

    }
    public static void EnterTheURL(String URL){
        driver.get(URL);
    }
    public static void EnterTheDetails(){
        WebElement Username = driver.findElement(By.xpath("//input[@name='email']"));
        Username.sendKeys("Aakash");
        WebElement Password = driver.findElement(By.xpath("//input[@name='pass']"));
        Password.sendKeys("8765639");

    }
    public static void Press(WebElement element){
        element.click();
    }
    public static void ScreenShot(String imgname) throws IOException {
        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File ScreenShotAs = takesScreenshot.getScreenshotAs(OutputType.FILE);
        File Path = new File("D:\\TakeScreenShot"+imgname+".jpg");
        com.google.common.io.Files.copy(ScreenShotAs,Path);
    }
    public static void maxize(){
        driver.manage().window().maximize();
    }
    public void Aakash(){

    }



}
