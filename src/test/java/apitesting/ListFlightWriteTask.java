package apitesting;

import java.io.File;
import java.util.ArrayList;

import com.page1write.pojo.DataPage1;
import com.page1write.pojo.Page1;
import com.page1write.pojo.SupportPage1;

import tools.jackson.databind.ObjectMapper;

public class ListFlightWriteTask {
public static void main(String[] args) {
	File file=new File("C:\\Users\\LENOVO\\eclipse-workspace\\APItesting\\src\\test\\resources\\writepage1.json");
	
	ObjectMapper Mapper=new ObjectMapper();
		
	ArrayList<DataPage1> data=new ArrayList<>();
	
	DataPage1 dp=new DataPage1(548,"AirCanada","India","8716","https:\\/\\/en.wikipedia.org\\/wiki\\/Air_Canada");
	DataPage1 dp1=new DataPage1(143,"AirCanada","India","8712","https:\\/\\/en.wikipedia.org\\/wiki\\/Air_Canada");
	DataPage1 dp2=new DataPage1(548,"AirIndia","India","8711","https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India");
	DataPage1 dp3=new DataPage1(54,"AirIndia","India","8710","https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India");
	data.add(dp);
	data.add(dp1);
	data.add(dp2);
	data.add(dp3);
	
	SupportPage1 sPage1=new SupportPage1("https:\\/\\/omrbranch.com","For Joining Automation Course, Please Contact-Velmurugan 9944152058");
	
	
	Page1 page1=new Page1(1,54,55,15,data,sPage1);

	
	Mapper.writeValue(file, page1);
	
	System.out.println("---------------Done-------------------");
	
	
	
	
	
	
}
}
