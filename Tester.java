import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class Tester
{
	@Test(groups= {"Name"})
	public void TName() {
	System.out.println("Vishnu");	
	}
	@Test(groups= {"Salary"})
	public void Salary() {
		System.out.println("10 LPA");
	}
	@Test(groups= {"Com"})
	public void CurrentComp() {
		System.out.println("CTS");
	}
	@Test(dataProvider="getData")
	public void UP(String Username,String Password) {
		System.out.println(Username);
		System.out.println(Password);
	}
	@DataProvider
	public Object[][] getData() {
		Object[][] data=new Object[2][2];
		data[0][0]="a";
		data[0][1]="b";
		data[1][0]="c";
		data[1][1]="d";
		return data;
	}
	
}
