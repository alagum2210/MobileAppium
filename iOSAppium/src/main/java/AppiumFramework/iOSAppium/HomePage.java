package AppiumFramework.iOSAppium;

import org.openqa.selenium.Alert;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class HomePage extends iOSActions{
	IOSDriver driver;
	
	public HomePage(IOSDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	
	@iOSXCUITFindBy(iOSClassChain="**/XCUIElementTypeStaticText[`label=='Text Entry'`]")
	private WebElement textEntryMenu;
	
	@iOSXCUITFindBy(iOSNsPredicate="type == 'XCUIElementTypeStaticText' AND name == 'Confirm / Cancel'")
	private WebElement ConfirmPopup;
	
	@iOSXCUITFindBy(iOSClassChain="**/XCUIElementTypeCell")
	private WebElement TextBox;
	
	@iOSXCUITFindBy(accessibility="OK")
	private WebElement acceptPopUp;
	
	@iOSXCUITFindBy(iOSNsPredicate="name BEGINSWITH[c] 'A message'")
	private WebElement confirmMessage; 
	
	@iOSXCUITFindBy(iOSNsPredicate="label=='Confirm'")
	private WebElement submit;
	
	@iOSXCUITFindBy(accessibility="Alert Views")
	private WebElement alertViews;
	
	public void selectAlertViews()
	{
		alertViews.click();
	} 
	
	public void fillTextlabel(String name)
	{
		textEntryMenu.click();
		TextBox.sendKeys(name);
		acceptPopUp.click();
		
	}

	
}
