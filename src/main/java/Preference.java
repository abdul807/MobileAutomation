import org.openqa.selenium.By;

import Base.Base;
import io.appium.java_client.android.AndroidDriver;

public class Preference extends Base {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
	       AndroidDriver driver = getDriver();  // call method from Base
	        driver.findElement(By.xpath("//*[@text='Preference']")).click();
	        driver.findElement(By.xpath("//*[@index='2']")).click();
	        driver.findElement(By.id("android:id/checkbox")).click();
	}

}
