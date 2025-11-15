import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Developer {
	@Test(groups= {"Name"})
	public void DName(){
	
		System.out.println("Sudha");
		throw new RuntimeException("err");
		
	}
	@Test(groups= {"Salary"})
	public void Salary() {
		System.out.println("22LPA");
	}
	@Parameters({"Salary"})
	@Test(groups= {"Com"},enabled=true)
	public void CurrentComp(String Sal)
	{
		System.out.println("Iqvia");
		System.out.println(Sal);
	}
}
