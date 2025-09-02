package com.urbanladder.utils;

import java.io.IOException;

public class AllureOpener {
 
	public static void openAllureReport() {
		try {
			// Step 1: Generate Allure report
			ProcessBuilder generate = new ProcessBuilder(
 
					"C:\\allure-2.29.0\\bin\\allure.bat", "generate",
					"C:\\Users\\2421212\\OneDrive - Cognizant\\Desktop\\UrbanLadder\\allure-results", "-o",
					"target/allure-report", "--clean");
			generate.inheritIO(); // Optional: shows output in console
			Process genProcess = generate.start();
			genProcess.waitFor();
 
			// Step 2: Open Allure report in browser
			ProcessBuilder open = new ProcessBuilder("C:\\allure-2.29.0\\bin\\allure.bat", "open",
					"target/allure-report");
			open.inheritIO();
			Process openProcess = open.start();
			openProcess.waitFor();
 
		} catch (IOException | InterruptedException e) {
			e.printStackTrace();
		}
	}
 
}