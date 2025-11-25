package com.juaracoding.firahpp;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

import com.juaracoding.firahpp.listener.ScreenshotListener;
import com.juaracoding.firahpp.pages.LoginPage; // Pastikan ini ada jika kamu menggunakan preTestLogin

@Listeners({ScreenshotListener.class})
public abstract class BaseTest {
    
    protected WebDriver driver; 

    @BeforeMethod
    public void setUp(ITestContext context){
        // 1. Buat objek ChromeOptions
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<String, Object>();
        
        // ... (Kode untuk setting Chrome Options) ...
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        prefs.put("safebrowsing.enabled", true); 

        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-notifications");

        // 5. Jalankan Driver dengan options
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        context.setAttribute("driver", driver);
        
        // Sekarang, panggil method yang sudah didefinisikan di luar
        openBrowser("https://www.saucedemo.com/"); 
    }
    
    // --- METHOD YANG DIPINDAHKAN KE LEVEL CLASS ---

    // 1. Method openBrowser
    public void openBrowser(String url) {
        driver.get(url);
    }

    // 2. Method navigateTo
    public void navigateTo(String url){
        driver.get(url);
    }

    // 3. Method quitBrowser
    @AfterMethod
    public void quitBrowser(){
        
        if (driver != null) { 
            driver.quit(); 
        }
    }

    // 4. Method preTestLogin
    // Catatan: Pastikan class LoginPage sudah di-import
    public void preTestLogin(String username, String password) throws InterruptedException {
        // Asumsi class LoginPage ada di com.juaracoding.firahpp.pages
        LoginPage loginPage = new LoginPage(driver);
        // Pastikan method loginPage.login() menerima 3 parameter (driver, username, password)
        loginPage.login(username, password, 500); 
    }
}