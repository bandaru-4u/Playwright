package MyPlaywright;

import org.testng.Assert;
import org.testng.annotations.*;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class UsingBrowserContext {

	private static Playwright playwright;
	private static Browser browser;
private static BrowserContext browserContext;
	Page page;

	@BeforeClass
	public static void setUpBrowser() {
		playwright = Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
				.setHeadless(false)
				.setTimeout(50000)
				);
	browserContext=browser.newContext();
	
	}
	
	@AfterClass
	void tearDownBrowser() {
		browser.close();
		playwright.close();
	}

	@BeforeMethod
	public void setUp() {
		page=browserContext.newPage();
	}
	
	
	@Test
	void getPageTitle() {
		page.navigate("https://practicesoftwaretesting.com/");
		String title = page.title();
		System.out.println(title);
		Assert.assertTrue(title.contains("Practice Software Testing"));
	}

	
	@Test
	void searchByKeyword() {
page.navigate("https://practicesoftwaretesting.com/");
page.locator("[placeholder='Search']").click();
int itemCount=page.locator(".card").count();
Assert.assertTrue(itemCount>0);
	}

	
}
