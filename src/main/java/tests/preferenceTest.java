package tests;

import java.util.Base64;

import org.testng.annotations.Test;

import Base.Base;
import Pages.preferencePage;
import io.appium.java_client.android.AndroidDriver;

public class preferenceTest extends Base {
	
	@Test

	public void testPreferenceDependencies() throws Exception {
		// TODO Auto-generated method stub
		AndroidDriver driver = getDriver();
		
		preferencePage preferencepage = new preferencePage(driver);
		preferencepage.openPreference();
		preferencepage.openPreferenceDependencies();
		preferencepage.checkWifi();



	}

}
