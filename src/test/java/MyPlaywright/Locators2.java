package MyPlaywright;

import java.util.List;

import org.testng.Assert;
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

public class Locators2 {

	private static Playwright playwright;
	private static Browser browser;
	private static BrowserContext browserContext;
	Page page;

	@BeforeClass
	public static void setUpBrowser() {
		playwright = Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setTimeout(30000));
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
	void searchForPliers()
	{
		page.navigate("https://practicesoftwaretesting.com/");
		page.getByPlaceholder("Search").fill("pliers");
		page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Search")).click();
		
		PlaywrightAssertions.assertThat(page.locator(".card-title")).hasCount(4);
List<String> productNames =	page.getByTestId("product-name").allTextContents();
//PlaywrightAssertions.assertThat(page.locator("product-name").filter());
Assert.assertTrue(productNames.stream().allMatch(s->s.contains("Plier")));
Locator outOfStock =page.locator(".card").filter(new Locator.FilterOptions().setHasText("Out of stock")).getByTestId("product-name");
PlaywrightAssertions.assertThat(outOfStock).hasText("Long Nose Pliers");

	}

}
