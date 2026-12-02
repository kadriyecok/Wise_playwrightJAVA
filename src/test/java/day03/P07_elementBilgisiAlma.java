package day03;

import com.microsoft.playwright.*;

import java.awt.*;

public class P07_elementBilgisiAlma {

    public static void main(String[] args) throws InterruptedException {

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int widht= screenSize.width;
        int height = screenSize.height;
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.setViewportSize(widht,height);

        page.navigate("https://www.testotomasyonu.com");
        System.out.println(page.textContent(".heading-lg"));
        //Locator topText = page.getByText(" Top Selling Products  ");
        //System.out.println(topText.innerText());

        //System.out.println(page.getByText(" Top Selling Products  "));


        page.click(".menu-icon-text");
        System.out.println(page.innerText("#submitlogin"));
        Thread.sleep(2000);

        page.close();
        browser.close();
        playwright.close();
    }
}
