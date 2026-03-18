package AppiumFramework.iOSAppium;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class iOSActions {
	
	IOSDriver driver;
	
	public iOSActions(IOSDriver driver) 
	{
	    this.driver = driver;
	}

	
	public void longPressAction(WebElement ele)
	{
		Map<String, Object> params = new HashMap<>();
        params.put("direction", "down");
        params.put("percent", 0.8);

        driver.executeScript("mobile:scroll", params);
		
	}
      
}