package genericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

public class SeleniumUtility {
	public void accessToApplication(WebDriver driver, String URL)
	{
		driver.get(URL);
	}
	
public void implicitWait(WebDriver driver, int maxTime)
    {
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(maxTime));
	}

public void maximizeWindow(WebDriver driver)
{
  driver.manage().window().maximize();	
}


///////////////************ Handling Dropdowns ****************/////////////////////////

public void selectOptionByIndex(WebElement dropdownEle, int index)
{
  	Select sel = new Select(dropdownEle);
  	sel.selectByIndex(index);
}

public void selectOptionByValue(WebElement dropdownEle,String valueAttribute)
{
	Select sel = new Select(dropdownEle);
	sel.selectByValue(valueAttribute);
}

public void selectOptionByVisibleText(WebElement dropdownEle, String visibleText)
{
	Select sel = new Select(dropdownEle);
	sel.selectByVisibleText(visibleText);
}

public void deselectOptionByVisibleText(WebElement dropdownEle, String visibleText)
{
	Select sel = new Select(dropdownEle);
	sel.deselectByVisibleText(visibleText);
}

//////////////*********** Handling Alert *************////////////

public void acceptAlert(WebDriver driver)
{
	driver.switchTo().alert().accept();
}

public void dismissAlert(WebDriver driver)
{
	driver.switchTo().alert().dismiss();
}

public String getAlertMessage(WebDriver driver)
{
	String value = driver.switchTo().alert().getText();
	return value;
}

public void sendMessageToAlert(WebDriver driver, String date)
{
   driver.switchTo().alert().sendKeys(date);	
}

////////////////********* Handling Mouse Action ************/////////////

public void mouseHoveringAction(WebDriver driver, WebElement targetEle)
{
	Actions act = new Actions(driver);
	act.moveToElement(targetEle).perform();
	
}

public void doubleClickOperatin(WebDriver driver, WebElement targetEle)
{
	Actions act = new Actions(driver);
	act.doubleClick(targetEle).perform();
}

//////////////************** Taking Screenshot of WebPage***********////////

public String captureWebpageScreenShot(WebDriver driver, String screenshotName) throws IOException

{
   TakesScreenshot ts = (TakesScreenshot)driver;
   File src = ts.getScreenshotAs(OutputType.FILE);
   File dest = new File(".\\Screenshots\\"+screenshotName+"+.png");
   Files.copy(src, dest);
   return dest.getAbsolutePath();     //used for listeners
}








}
