package pom;

import base.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class CreateNew extends Base {
    public By First = By.name("firstname");
    public By Last = By.name("lastname");
    public By Birth = By.id("day");
    public By SelectBirth = By.xpath("(//option[@value='7'])[1]");
    public By Month = By.id("month");
    public By SelectMonth =By.xpath("(//option[@value='1'])[2]");
    public By Year = By.id("year");
    public By SelectYear = By.xpath("//option[@value='1998']");
    public By Gender = By.xpath("(//input[@class='_8esa'])[2]");
    public By Mobile = By.id("u_0_h_Y6");


    public void FillTheDetails() {
        WebElement Fname = driver.findElement(First);
        // Press(Fname);
        Fname.sendKeys("Aakash");
        WebElement Lname = driver.findElement(Last);
        //Press(Lname);
        Lname.sendKeys("Amirtharaj");
        WebElement BArrow = driver.findElement(Birth);
        Press(BArrow);
        WebElement SBD = driver.findElement(SelectBirth);
        Press(SBD);
        WebElement Mon = driver.findElement(Month);
        Press(Mon);
        WebElement SM = driver.findElement(SelectMonth);
        Press(SM);
        WebElement Yr = driver.findElement(Year);
        Press(Yr);
        WebElement SYr = driver.findElement(SelectYear);
        Press(SYr);
        WebElement SG = driver.findElement(Gender);
        Press(SG);
        WebElement Mo = driver.findElement(Mobile);
        Press(Mo);
        Mo.sendKeys("987654321");




    }

}
