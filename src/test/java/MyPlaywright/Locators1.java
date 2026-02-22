package MyPlaywright;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;

public class Locators1 {

	private static Playwright playwright;
	private static Browser browser;
	private static BrowserContext browserContext;
	Page page;

	@BeforeClass
	public static void setUpBrowser() {
		playwright = Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setTimeout(50000));
		browserContext = browser.newContext();
		playwright.selectors().setTestIdAttribute("data-test");
	}

	@AfterClass
	void tearDownBrowser() {
		browser.close();
		playwright.close();
	}

	@BeforeMethod
	public void setUp() {
		page = browserContext.newPage();
	}

	@Test
	void searchLocators() {
		page.navigate("https://practicesoftwaretesting.com/");
		page.getByText("Bolt Cutters").click();
		//Assert.assertTrue(page.getByText("Bolt Cutters").isVisible());
		PlaywrightAssertions.assertThat(page.getByText("Bolt Cutters")).isVisible();
	page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit")).click();
		page.locator(".nav-item").filter(new Locator.FilterOptions().setHasText("Contact")).click();
		System.out.println(page.locator("h3").textContent());
	}
	
	
	

}
