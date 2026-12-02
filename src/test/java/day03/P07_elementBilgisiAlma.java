package day03;

import com.microsoft.playwright.*;

import java.awt.*;
import java.nio.file.Path;
import java.nio.file.Paths;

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

        page.pdf(new Page.PdfOptions().setPath(Paths.get("Desktop:\\P07.pdf")));
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("Desktop:\\P07.png")));

        page.click(".menu-icon-text");
        System.out.println(page.innerText("#submitlogin"));
        System.out.println(page.innerHTML("#submitlogin"));
        if (page.isVisible("#submitlogin")) {
            System.out.println("Sign In butonu gorundu!");
        } else {
            System.out.println("Sign In butonu gorunmedi!");
        }
        Thread.sleep(2000);

        page.navigate("https://the-internet.herokuapp.com/checkboxes");

        if (page.isChecked("(//input[@type='checkbox'])[1]")) {
            System.out.println("Checkbox1 isaretli");
        } else {
            page.check("(//input[@type='checkbox'])[1]");
            System.out.println("Checkbox1 isaretlendi");
        }


        if (page.isChecked("(//input[@type='checkbox'])[2]")) {
            System.out.println("Checkbox2 isaretli");
        } else {
            page.check("(//input[@type='checkbox'])[2]");
            System.out.println("Checkbox2 isaretlendi");
        }

        page.close();
        browser.close();
        playwright.close();
    }
}
