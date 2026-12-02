package day02;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.awt.*;

public class P05_pageCheckBox {
    public static void main(String[] args) throws InterruptedException {

        Dimension screenSize= Toolkit.getDefaultToolkit().getScreenSize();
        int width = screenSize.width;
        int height = screenSize.height;
        Playwright playwright =Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.setViewportSize(width,height);

        // Sayfayi ac
        page.navigate("https://the-internet.herokuapp.com/checkboxes");

        // ilk checkbox'i isaretle
        page.check("(//input[@type='checkbox'])[1]");
        Thread.sleep(3000);

        page.uncheck("(//input[@type='checkbox'])[2]");
        page.mouse().wheel(0,500);
        //page.uncheck("(//span[@class='checkmark'])[1]");
        // Aldığımız hatanın temel nedeni, Playwright'ın .uncheck()
        // metodunun yalnızca gerçek HTML onay kutusu olan
        // <input type="checkbox"> (veya role="checkbox")
        // elementleriyle çalışmasıdır.

        Thread.sleep(2000);

        page.close();
        browser.close();
        playwright.close();
    }
}
