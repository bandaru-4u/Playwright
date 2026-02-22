package MyPlaywright;

import java.nio.file.Path;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;


public class Locators3UsingPlaywrightAnnotation extends BaseTest{
	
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
