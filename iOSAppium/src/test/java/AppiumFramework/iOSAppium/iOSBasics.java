package AppiumFramework.iOSAppium;

import org.testng.annotations.Test;
import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.testng.annotations.Test;

import AppiumFramework.utils.iOSBaseTest;
import io.appium.java_client.AppiumBy;

public class iOSBasics extends iOSBaseTest {

    @Test
    public void iOSBasicsTest() throws InterruptedException {

        Thread.sleep(3000);
       homePage.selectAlertViews();
       // driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == 'Text Entry'`]")).click();
       //fillTextLabel("Hello World");
      driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeCell")).sendKeys("Hello World");
        
        driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`label=='OK'`]")).click();
        driver.findElement(AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND name == 'Confirm / Cancel'")).click();

        String message = driver.findElement(AppiumBy.iOSNsPredicateString("name BEGINSWITH[c] 'A message'")).getText();
        System.out.println(message);

        driver.findElement(AppiumBy.accessibilityId("Confirm")).click();
        driver.findElement(AppiumBy.accessibilityId("BackButton")).click();
        driver.findElement(AppiumBy.iOSNsPredicateString("name == 'Steppers'")).click();

        WebElement ele = driver.findElement(
                AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == 'Increment'`][3]"));

        // ---- W3C Long Press (5 seconds) ----
        int centerX = ele.getRect().getX() + ele.getRect().getWidth() / 2;
        int centerY = ele.getRect().getY() + ele.getRect().getHeight() / 2;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence longPress = new Sequence(finger, 1);

        longPress.addAction(finger.createPointerMove(Duration.ZERO,
                PointerInput.Origin.viewport(), centerX, centerY));
        longPress.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        longPress.addAction(new org.openqa.selenium.interactions.Pause(finger, Duration.ofSeconds(5)));
        longPress.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Arrays.asList(longPress));
    }
}
