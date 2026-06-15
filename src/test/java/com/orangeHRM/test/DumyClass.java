package com.orangeHRM.test;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import com.orangeHRM.Base.Baseclass;

public class DumyClass extends Baseclass {
@Test
	public void dumytest() {
		String title = driver.getTitle();
		assert title.equals("OrangeHRM"):"Test Failed : title not match";
		System.out.println("Title is matching");
	}
}
