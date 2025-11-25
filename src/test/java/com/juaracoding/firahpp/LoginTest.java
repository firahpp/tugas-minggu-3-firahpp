package com.juaracoding.firahpp;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.juaracoding.firahpp.pages.InventoryPage;
import com.juaracoding.firahpp.pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(priority = 1, enabled = true)
    @Parameters({"username", "password"})
    public void loginSuccessWithValidCredentialTest(String username, String password) throws InterruptedException {
     
      LoginPage loginPage = new LoginPage(driver);
      loginPage.login(username, password, 500);
      InventoryPage inventoryPage = new InventoryPage(driver);
      Assert.assertEquals(inventoryPage.getPathURL(), "/inventory.html");
    
    }
    }