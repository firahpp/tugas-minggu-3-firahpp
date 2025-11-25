package com.juaracoding.firahpp;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.juaracoding.firahpp.pages.InventoryPage;

public class InventoryTest extends BaseTest {
    private InventoryPage inventoryPage;

  //Test Case 3 : Verifikasi fungsi "Add to cart"
    @Test(priority = 1, enabled = true)
    @Parameters({"username", "password"})
    public void vverifyAddToCartFunctionality(String username, String password) throws InterruptedException {
      preTestLogin(username, password);
  
      inventoryPage = new InventoryPage(driver);
  
      inventoryPage.getHeaderComponent().setButtonAddToCart("//button[@data-test='add-to-cart-sauce-labs-backpack']");
      inventoryPage.getHeaderComponent().setButtonRemoveCart("//button[@data-test='remove-sauce-labs-backpack']");
  
      inventoryPage.getHeaderComponent().clickButtonAddToCart();
  
      Assert.assertFalse(inventoryPage.getHeaderComponent().isVisibleButtonAddToCart());
      Assert.assertTrue(inventoryPage.getHeaderComponent().isVisibleButtonRemoveToCart());
  
      Assert.assertEquals(inventoryPage.getHeaderComponent().getTotalCart(), 1);
      

    }
    }
