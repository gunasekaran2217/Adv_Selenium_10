package Com.DemoWebShop_GenericUtility;

public interface FrameWorkConstants {
	JavaUtility javautil=new JavaUtility();
			
	static String propertyFilePath="src/test/resources/testData/testData.properties";
	
	static String excelFilePath="src/test/resources/testData/addressData.xlsx";
	
	static String screenshotPath="./screenshots/"+javautil.localDateAndTime()+".png";
	
	static String reportsPath="./reports/"+javautil.localDateAndTime()+".html";

}
