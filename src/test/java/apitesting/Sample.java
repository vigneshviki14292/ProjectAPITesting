package apitesting;

import java.io.FileReader;
import java.io.IOException;
import java.util.Collection;
import java.util.Set;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class Sample {

	public static void main(String[] args) throws IOException, ParseException {
		
		JSONParser jsonparser=new JSONParser();
		
		Object object = jsonparser.parse(new FileReader("C:\\Users\\LENOVO\\eclipse-workspace\\APItesting\\src\\test\\resources\\vicky.json"));
		
		JSONObject jsonObject = (JSONObject)object;
		
		Object id = jsonObject.get("id");
		System.out.println(id);
		
		Object name = jsonObject.get("name");
		System.out.println(name);
		
		Object email = jsonObject.get("email");
		System.out.println(email);
		
		Object street = jsonObject.get("street");
		System.out.println(street);
		
		Object city = jsonObject.get("city");
		System.out.println(city);
		
		Object state = jsonObject.get("state");
		System.out.println(state);
		
		Object zipcode = jsonObject.get("zipcode");
		System.out.println(zipcode);
		
		System.out.println("iteration--------------VALUE----------------");
		
		Collection values = jsonObject.values();
		for (Object eachvalue : values) {
			System.out.println(eachvalue);
		}
		
		System.out.println("iteration--------------KEY----------------");

		Set keySet = jsonObject.keySet();
		for (Object eachkey : keySet) {
		System.out.println(eachkey);
			}	
		
		System.out.println("iteration--------------KEY & VALUE ----------------");
		Set entrySet = jsonObject.entrySet();
		for (Object eachset : entrySet) {
			System.out.println(eachset);
		}
		
		}
	}
