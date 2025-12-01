package pom;

import base.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Login extends Base {
   // public By login = By.xpath("//button[@name='login']");
    public By CNBBtn = By.linkText("Create new account");

    public void button() {
      //  WebElement btn = driver.findElement(login);
        //Press(btn);
    }

    public void CreateNew() {
        WebElement NBbtn = driver.findElement(CNBBtn);
        Press(NBbtn);
    }
}



