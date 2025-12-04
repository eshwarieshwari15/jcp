package jenkins;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class JenkinsPracticesTest {
	
	@Test
	public void jenkinsPracticeTest()
	{
		Reporter.log("hii jenkin", true);
		Reporter.log("bye jenkin",true);
	}

}
