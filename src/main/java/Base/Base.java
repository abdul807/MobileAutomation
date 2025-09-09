package Base;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.URL;
import java.time.Duration;

public class Base {
	public static AndroidDriver getDriver() throws Exception {
    UiAutomator2Options opts = new UiAutomator2Options()
        .setPlatformName("Android")
        .setAutomationName("UiAutomator2")
        .setDeviceName("emulator")
        // Use your APK path here
        .setApp(System.getProperty("user.dir") + "\\apps\\MyApp.apk");

    AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), opts);
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    return driver;

   
  }
}