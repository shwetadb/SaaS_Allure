package saas.tests;

import java.awt.HeadlessException;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import saas.base.BaseTest;
import saas.pages.ChatPage;
import saas.pages.LoginPage;



public class Admin05_ChatTest extends BaseTest {
	public  ChatPage chat;
	public LoginPage login;
	
	@BeforeMethod
	public void excutebefore() throws IOException {
		login = new LoginPage(page);
		chat = new ChatPage(page, properties);
	}
	
	@Test(priority = 0, description ="Checking the Chat by selecting random model")
	public void checkchatRandomModel() throws InterruptedException {
		login.ValidAdminUser();
		chat.openchat();
	}
	
	
	
	@Test(priority = 1, description ="Checking the Question gets copy pasted")
	public void checkCopyQuestion() throws InterruptedException {
		login.ValidAdminUser();
		chat.copyInput();
	}
	
	@Test(priority = 2, description ="Checking the Curl Execution")
	public void checkCurlExecution() throws InterruptedException, HeadlessException, UnsupportedFlavorException, IOException {
		login.ValidAdminUser();
		chat.copyCurl();
	}

	
	
	@Test(priority = 3, description ="Checking the Log Details")
	public void checkLogsDetails() throws InterruptedException {
		login.ValidAdminUser();
		chat.getLogs();
	}
}
