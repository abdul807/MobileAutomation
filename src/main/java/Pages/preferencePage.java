package Pages;

import org.openqa.selenium.By;

import io.appium.java_client.android.AndroidDriver;

public class preferencePage {
    private AndroidDriver driver;

    // Locators
    private By preference = By.xpath("//*[@text='Preference']");
    private By preferenceDependencies = By.xpath("//*[@index='2']");
    private By wifiCheckbox = By.id("android:id/checkbox");
    
    
    // Constructor
    public preferencePage(AndroidDriver driver) {
        this.driver = driver;
    }
    
    public void openPreference() {
        driver.findElement(preference).click();
    }
    
    public void openPreferenceDependencies() {
        driver.findElement(preferenceDependencies).click();
    }
    public void checkWifi() {
        driver.findElement(wifiCheckbox).click();
    }

}
