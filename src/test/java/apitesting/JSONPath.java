package apitesting;

import com.apibaseclass.APIBaseClass;

import io.restassured.response.Response;

public class JSONPath extends APIBaseClass{
	
	static Object object;
	public void createFlight() {
		
		initRestAssured();
		addHeader("Content-Type", "application/json");
		addPayload("{\r\n"
				+ "    \"flightName\": \"AirIndia\",\r\n"
				+ "    \"Country\": \"India\",\r\n"
				+ "    \"Destinations\": \"87\",\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n"
				+ "}");
		
		Response response = getResponse("POST", "https://omrbranch.com/api/flights");
		
		printResponse(response);
		
		Object object = response.jsonPath().get("data.id");
		
		System.out.println(object);
	}
	
	public void singleFlight() {
		
		initRestAssured();
		addHeader("Content-Type", "application/json");
		
		Response response = getResponse("GET", "https://omrbranch.com/api/flight/" +object);
		
		printResponse(response);
		
	}
	
	public void updateFlightPut() {

		initRestAssured();
		addHeader("Content-Type", "application/json");
		addPayload("{\r\n"
				+ "    \"flightName\": \"AirIndia\",\r\n"
				+ "    \"Country\": \"India\",\r\n"
				+ "    \"Destinations\": 94,\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n"
				+ "}");
		
		Response response = getResponse("PUT", "https://omrbranch.com/api/flight/"+object);
		
		printResponse(response);
		
	}
	
	public void updateFlightPatch() {

		initRestAssured();
		addHeader("Content-Type", "application/json");
		addPayload("{\r\n"
				+ "    \"Destinations\": 24\r\n"
				+ "}");
		
		Response response = getResponse("PATCH", "https://omrbranch.com/api/flight/"+object);
		
		printResponse(response);
		
	}
	
	public void deleteFlight() {

		initRestAssured();
		addHeader("Content-Type", "application/json");
		addPayload("{\r\n"
				+ "    \"Destinations\": 24\r\n"
				+ "}");
		
		Response response = getResponse("DELETE", "https://omrbranch.com/api/flight/"+object);
		
		printResponse(response);
		
	}
	
public void listFlight() {
		
		initRestAssured();
		addHeader("Content-Type", "application/json");
		
		Response response = getResponse("GET", "https://omrbranch.com/api/flights?page=3067");
		
		Object object = response.jsonPath().get("data.id");
		
		System.out.println(object);

}
	public static void main(String[] args) {
		JSONPath jp=new JSONPath();
		jp.createFlight();
		jp.singleFlight();
		jp.updateFlightPut();
		jp.updateFlightPatch();
		//jp.deleteFlight();
		jp.listFlight();
	}

}
