package day01;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.awt.*;

public class P02_firstTest {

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
        page.setViewportSize(widht,height);
        Thread.sleep(2000);
        System.out.println(page.title());

        page.close();
        browser.close();
        playwright.close();
        }
    }

