package day02;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.awt.*;

public class P03_pageMethodlari {

    public static void main(String[] args) throws InterruptedException {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int widht = screenSize.width;
        int height = screenSize.height;
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        // setHeadless(true)= hic pencere acmadan testi tamamlar
        // setHeadless(false)= pencere acarak testi tamamlar
        Page page = browser.newPage();
        page.navigate("https://www.testotomasyonu.com");
        page.setViewportSize(widht, height);
        Thread.sleep(2000);
        System.out.println(page.title());
        page.navigate("https://www.wisequarter.com");
        Thread.sleep(2000);
        System.out.println(page.title());
        page.goBack();
        page.reload();
        Thread.sleep(2000);
        System.out.println(page.title());
        page.goForward();
        Thread.sleep(2000);
        System.out.println(page.title());
        page.goBack();
        Thread.sleep(5000);
        page.click("//*[@id='global-search']");
        Thread.sleep(2000);
        System.out.println(page.title());


        page.close();
        browser.close();
        playwright.close();
    }
}