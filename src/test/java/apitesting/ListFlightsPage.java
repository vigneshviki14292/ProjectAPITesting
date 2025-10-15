package apitesting;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ListFlightsPage {
	public static void main(String[] args) throws IOException, ParseException {
		
		JSONParser jsonParser=new JSONParser();
		Object object = jsonParser.parse(new FileReader("C:\\Users\\LENOVO\\eclipse-workspace\\APItesting\\src\\test\\resources\\listflightspage1.json"));
		
		JSONObject jsonObject=(JSONObject)object;
		
		Object page = jsonObject.get("page");
		System.out.println("PAGE No:"+page);
		
		Object per_page = jsonObject.get("per_page");
		System.out.println(per_page);
		
		Object total = jsonObject.get("total");
		System.out.println(total);
		
		Object total_pages = jsonObject.get("total_pages");
		System.out.println(total_pages);
		
		System.out.println("---------------------------------------------");

		Object object2 = jsonObject.get("data");
		JSONArray array=(JSONArray)object2;
		
		for (int i = 0; i < array.size(); i++) {
			
			Object list = array.get(i);
			JSONObject data=(JSONObject)list;
			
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
			
			System.out.println("---------------------------------------------");
		}
		
		Object object3 = jsonObject.get("support");
		JSONObject support=(JSONObject)object3;
		
		Object url = support.get("url");
		System.out.println(url);
		
		Object text = support.get("text");
		System.out.println(text);
		
	}
}
