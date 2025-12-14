package report;

import org.openqa.selenium.devtools.v140.page.model.LaunchHandler;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import dynamic_code.baseclass;

public class createreport extends baseclass {

	private static final String HitUrl() = null;

	public static void main(String[] args) {
		
    String projectpath = System.getProperty("user.dir");
	ExtentSparkReporter esr=new ExtentSparkReporter(projectpath+"\\Report\\ReportGenerated\\");
	
	esr.config().setDocumentTitle(" automation report");
	esr.config().setReportName("commerce report");
	esr.config().setTheme(Theme.DARK);
	
	ExtentReports er=new ExtentReports();
	er.attachReporter(esr);
	
	//system configuration
	er.setSystemInfo("OS" ," Window11" );
	er.setSystemInfo("tester"," harshal");
	er.setSystemInfo("browser", "chrome");
	er.setSystemInfo("environment", "stp");
	er.setSystemInfo("application", "amazon");
	
	ExtentTest wx = er.createTest(" Browser");
	
	wx.log(Status.INFO,"opening browser");
	
	ExtentTest wx1 = er.createTest("launch browser");
	
	wx1.log(Status.PASS,"browser launched successfully");
	
	ExtentTest wx2 = er.createTest("login button");
	
	wx2.log(Status.FAIL,"login button not found");
	
	ExtentTest wx3 = er.createTest("payment test");
	
	wx3.log(Status.SKIP,"payment test skipped");
	
	launch_browser("chrome");
	
	HitUrl()
	
 }

	private static void launch_browser(String string) {
		// TODO Auto-generated method stub
		
	}

	
		
		
	}

}
