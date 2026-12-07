package pagepackage;



	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;

	public class pageclass {
		WebDriver driver;
		  @FindBy(xpath="//*[@id=\"username\"]")WebElement username;
		  @FindBy(xpath="//*[@id=\"password\"]")WebElement password;
		  @FindBy(xpath ="//*[@id=\"submit\"]")WebElement loginbtn;
		  
		  
		  public void loginmethod(String student,String Password123)
		  {
			  username.sendKeys(student);
			  password.sendKeys(Password123);
			  loginbtn.click();
		  }

	}

