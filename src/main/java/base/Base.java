package base;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Browser.NewContextOptions;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Base {
	
	public static Properties properties;
	public static File file;
	public static FileInputStream fileInputStream;
	public static Playwright playwright;
	public static Browser browser;
	public static BrowserContext browserContext;
	public static Page page;
	
	public static Properties getProperties(String fileName) {
		properties = new Properties();
		try {
			fileInputStream = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\utils\\"+fileName+".properties");
			try {
				properties.load(fileInputStream);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return properties;
	}
	
	public static Page optBrowser(String fileName) {
		List<String>ax = new ArrayList<>();
		ax.add("--start-maximized");
		playwright = Playwright.create();
		browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setArgs(ax));
		browserContext=browser.newContext(new NewContextOptions().setViewportSize(null));
		page=browserContext.newPage();
		page.navigate(getProperties(fileName).getProperty("url"));
		System.out.println(getProperties(fileName).getProperty("url"));
		return page;
		
	}
	

}
