package MyPlaywright;

import org.testng.Assert;
import org.testng.annotations.*;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class SamplePlaywrightTest {

	Playwright playwright;
	Browser browser;
	Page page;

	@BeforeTest
	void setUp() {
		playwright = Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
				.setHeadless(false)
				.setTimeout(50000)
				);
		page = browser.newPage();
	}
	
	@AfterTest
	void tearDown() {
		browser.close();
		playwright.close();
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
