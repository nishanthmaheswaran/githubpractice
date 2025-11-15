import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class DMS {
	@Test(groups= {"Name"})
	public void MName(){
		System.out.println("Hari");
		
	}
	@Parameters({"Salary","Love"})
	@Test(groups= {"Salary"})
	public void Salary(String sal,String Love) {
		System.out.println("9 LPA");
		System.out.println(sal);
		System.out.println(Love);
	}
	@Test(groups= {"Com"})
	public void CurrentComp() {
		System.out.println("AGF");
	}

}
