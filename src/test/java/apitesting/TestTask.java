package apitesting;

import com.apibaseclass.APIBaseClass;

import io.restassured.response.Response;

public class TestTask extends APIBaseClass {
	
	public void listFlight() {
		
		initRestAssured();
		addHeader("Content-Type", "application/json");
		
		Response response = getResponse("GET", "https://omrbranch.com/api/flights?page=1");
		
		printResponse(response);	
	}
	public void singleFlight() {
		
		initRestAssured();
		addHeader("Content-Type", "application/json");

		Response response = getResponse("GET", "https://omrbranch.com/api/flight/55231");
		
		printResponse(response);
	}
	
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
		
	}
	public void updateFlightPut() {
		
		initRestAssured();
		addHeader("Count-Type", "apppication/json");
		addPayload("{\r\n"
				+ "    \"flightName\": \"AirIndia\",\r\n"
				+ "    \"Country\": \"India\",\r\n"
				+ "    \"Destinations\": 15,\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n"
				+ "}\r\n"
				+ "");
		Response response = getResponse("PUT", "https://omrbranch.com/api/flight/55434");
		printResponse(response);
	}
	public void updateFlightPatch() {
		
		initRestAssured();
		addHeader("Content-Type", "application/json");
		addPayload("{\r\n"
				+ "    \"Destinations\": 48\r\n"
				+ "}\r\n"
				+ "");
		Response response = getResponse("PATCH", "https://omrbranch.com/api/flight/55273");
		printResponse(response);
	}
	
	public void deleteFlight() {

		initRestAssured();
		addHeader("Content-Type", "application");
		
		Response response = getResponse("DELETE", "https://omrbranch.com/api/flight/55290");
		printResponse(response);
	}
	public static void main(String[] args) {
		TestTask tt=new TestTask();
		tt.listFlight();
		tt.singleFlight();
		tt.createFlight();
		tt.updateFlightPut();
		tt.updateFlightPatch();
		tt.deleteFlight();
	}

}
