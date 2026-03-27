package tests;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import base.Base;

public class Demo extends Base {

	@BeforeSuite
	public void start() {
		optBrowser("pro");
	}
	@Test
	public void testName() throws Exception {
		
		
	}
	@AfterSuite
	public void pause() {
		page.pause();
	}
}
