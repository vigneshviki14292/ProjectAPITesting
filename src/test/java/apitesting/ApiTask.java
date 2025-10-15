package apitesting;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ApiTask {

	public static void main(String[] args) throws IOException, ParseException {
	
		JSONParser jsonParser=new JSONParser();
		Object object = jsonParser.parse(new FileReader("C:\\Users\\LENOVO\\eclipse-workspace\\APItesting\\src\\test\\resources\\apisample.json"));
		
		JSONObject jsonObject=(JSONObject)object;
		
		Object object1 = jsonObject.get("data");
		JSONObject data=(JSONObject)object1;
		
		Object id = data.get("id");
		System.out.println(id);
		
		Object flightName = data.get("flightName");
		System.out.println(flightName);
		
		Object Country = data.get("Country");
		System.out.println(Country);
		
		Object Destinations = data.get("Destinations");
		System.out.println(Destinations);
		
		Object URL = data.get("URL");
		System.out.println(URL);
		
		Object Created_Date = data.get("Created_Date");
		System.out.println(Created_Date);
		
		Object Updated_Date = data.get("Updated_Date");
		System.out.println(Updated_Date);
		
		Object object2 = jsonObject.get("support");
		JSONObject support=(JSONObject)object2;
		
		Object url = support.get("url");
		System.out.println(url);
		
		Object text = support.get("text");
		System.out.println(text);
		
	}
}
