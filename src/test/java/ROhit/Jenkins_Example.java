package ROhit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Jenkins_Example {
	
	WebDriver driver = new ChromeDriver();
	@Test
	public void openGoogle() throws InterruptedException {
		driver.get("https://www.google.com/search?sca_esv=1afbf681b4747b67&rlz=1C1RXQR_enIN1140IN1141&sxsrf=ANbL-n6gjBdDWjOj2ORP-KScFu7x_4F1DQ:1772166996324&q=continental+gt+images&udm=2&source=univ&fir=POX5L_ullqWpyM%252C_aEq4VPsUoHXLM%252C_%253BWFfGp5H2U2tdbM%252CIJ8tRwguOKU8UM%252C_%253BHoKcIP7JDnVzHM%252CFVpyWfh2lZML5M%252C_%253ByVZs7yu9ot0t2M%252CtOrVZD0n5NO5eM%252C_%253Ba0kfPxbUdAsXqM%252Cws1Fe2vmd7Wa5M%252C_%253B6rmpIJKg7os-sM%252CI1aR_Qb5BcKwkM%252C_%253BaKtM_imsA8cPPM%252CIJ8tRwguOKU8UM%252C_%253BzoIM9gRnbfSq5M%252CIqRVm5oMq1BHYM%252C_%253BWbyp5mfaKUu_yM%252Cws1Fe2vmd7Wa5M%252C_%253BnJARvqJEWmt0AM%252CaNzvdQyc65hhrM%252C_%253BBelYcxBguyz31M%252CYkI3CH-2YhZJ6M%252C_%253BAlYtyaQ3W4bRLM%252CVfODWSsXjPhwRM%252C_%253BUSfuny7dARORdM%252CIqRVm5oMq1BHYM%252C_%253BEKFGEI94Fy_P5M%252CWAu6_GV8RS3DpM%252C_%253BA5gUBDo8nfOxUM%252CVfODWSsXjPhwRM%252C_%253B-eXYlXTe-KmsBM%252CqXz6c0h_XUxHPM%252C_%253BCngSwCsOSsV4cM%252CAv9ybY3CsLxM7M%252C_%253BLDfOA8Y9Y9FG2M%252CZNyIUYxFlG31pM%252C_%253BvKpI1EQ77wBeRM%252CaNzvdQyc65hhrM%252C_%253BotYiU7r4K7MQzM%252C2MBKL-mWkDvqQM%252C_%253B9JGDL5nqB5LoxM%252C0Q-jCkgC2f7i-M%252C_%253BkMO5pztuwX7SdM%252CaNzvdQyc65hhrM%252C_%253B-MT6s391Brl6uM%252CO-xHeRtZJgdAyM%252C_%253BapP-iYUWOYgphM%252CzLEpDlHOjPA5gM%252C_&usg=AI4_-kTJMa11GcTG4Z3AW3Mxh7i5LJYnGA&sa=X&sqi=2&ved=2ahUKEwiyubHC7PiSAxUGxTgGHVBPFwIQ7Al6BAgWEAU&biw=1920&bih=911&dpr=1#sv=CAMSVhoyKhBlLS1lWFlsWFRlLUttc0JNMg4tZVhZbFhUZS1LbXNCTToOcVh6NmMwaF9YVXhIUE0gBCocCgZtb3NhaWMSEGUtLWVYWWxYVGUtS21zQk0YADABGAcgsYbVoAEwAkoIEAIYAiACKAI");
		Thread.sleep(2000);
		System.out.println("Search for Bikes ");
	}
	
	 @BeforeMethod
	    public void beforeMethod() throws InterruptedException {
		driver.get("https://www.google.com");
		Thread.sleep(2000);
	    System.out.println("Before Method - Open the google site");
	    }
	 
	 @AfterMethod
	 public void afterMethod() {
		 System.out.println("After Method Runs");
		 
	 }
	 
	 @BeforeClass
	 public void beforeClass() {
	     driver.manage().window().maximize();
	 }
	 
	 @AfterClass
	 public void afterClass() {
		 driver.quit();
		 System.out.println("After Class : Browser is closed");
	 }

}
