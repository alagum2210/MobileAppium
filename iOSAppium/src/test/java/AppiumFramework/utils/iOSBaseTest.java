package AppiumFramework.utils;


import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;
import java.net.URL;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import AppiumFramework.iOSAppium.HomePage;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class iOSBaseTest {
	
	public IOSDriver driver;
	public AppiumDriverLocalService service;
	public HomePage homePage;
	
	public void bringSimulatorToFront() {
        try {
            String[] cmd = {
                "osascript",
                "-e",
                "tell application \"Simulator\" to activate"
            };
            Runtime.getRuntime().exec(cmd);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
	@BeforeClass
	public void ConfigureAppium() throws MalformedURLException
	{
		System.out.println(">>> BEFORE CLASS IS RUNNING <<<");

	//service=new AppiumServiceBuilder().withAppiumJS(new File("/usr/local/lib/node_modules/appium/build/lib/main.js")).withIPAddress("127.0.0.1").usingPort(4723).build();
	//service.start();
		
		bringSimulatorToFront();
		
		XCUITestOptions options = new XCUITestOptions();
		options.setDeviceName("iPhone 17");
		options.setApp("/Users/ashwanth/Library/Developer/Xcode/DerivedData/UIKitCatalog-ghgvybctvblorkcyarmebknvnvpn/Build/Products/Debug-iphonesimulator/UIKitCatalog.app");
		options.setPlatformVersion("26.3");
		options.setPlatformName("iOS");
		options.setWdaLaunchTimeout(Duration.ofSeconds(40));
		options.setUsePrebuiltWda(false);
		options.setShouldTerminateApp(true);
		options.setCapability("appium:skipServerInstallation", true);

		
		System.out.println(">>> Creating IOSDriver now...");

		driver = new IOSDriver(
                URI.create("http://127.0.0.1:4723").toURL(),
                options);
		System.out.println(">>> IOSDriver created <<<");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		homePage = new HomePage(driver);
	}
	@AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
       // if (service != null) service.stop();
    }
	
}
	
