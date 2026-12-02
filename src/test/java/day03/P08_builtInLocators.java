package day03;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

import java.awt.*;

public class P08_builtInLocators {

    public static void main(String[] args) throws InterruptedException {

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int widht= screenSize.width;
        int height = screenSize.height;
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.setViewportSize(widht,height);

        page.navigate("https://getir.com");
        System.out.println("Site basligi : " + page.title());

        // getByText
        Locator loginText = page.getByText("Giriş yap veya kayıt ol");
        System.out.println("1.Text :" + loginText.innerText());

        // getByRole
        Locator loginText2 = page.getByRole(AriaRole.HEADING,new Page.GetByRoleOptions().setName("Giriş yap veya kayıt ol"));
        System.out.println("2.Text :" + loginText2.innerText());
        //System.out.println("2.Text : " + page.textContent("(//[@data-testid='title'])[2]"));

        // getByPlaceHolder
        page.getByPlaceholder("Telefon Numarası").fill("455-65-32");
        Thread.sleep(4000);

        // getByTestId
        page.getByTestId("button").last().click();
        Thread.sleep(3000);
        //page.getByTestId("button").nth(5).click();
        Locator errorMessage= page.getByText("Lütfen geçerli bir telefon numarası gir.");
        System.out.println(errorMessage.innerText());

        page.close();browser.close();playwright.close();
    }
}
