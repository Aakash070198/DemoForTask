package stepdef;

import base.Base;
import io.cucumber.java.en.*;
import pom.CreateNew;
import pom.Login;

import java.io.IOException;

public class StepDef extends Base {
    Login Log = new Login();
    CreateNew CN = new CreateNew();


    @Given("User enter the FB url")
    public void user_enter_the_fb_url() throws InterruptedException {
        OpenBrowser();
        EnterTheURL("https://www.facebook.com/");
        maxize();
        Thread.sleep(1000);
    }

    @Then("enter the details")
    public void enter_the_details() throws InterruptedException, IOException {
        EnterTheDetails();
        Thread.sleep(2000);
        ScreenShot("AfterEnterTheDetails");

    }

    @Then("click the login button")
    public void click_the_login_button() throws InterruptedException, IOException {
        //ScreenShot("LoginPage");
        //Log.button();
        //Thread.sleep(2000);
    }

    @Then("click the create new account")
    public void click_the_create_new_account() {
       Log.CreateNew();


    }

    @Then("fill the details")
    public void fill_the_details() {
        CN.FillTheDetails();


    }
}
