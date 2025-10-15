package apitesting;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Rest {

	RequestSpecification reqSpec;
	
	public void createFlight() {
		System.out.println("*-----------------CREATE-FLIGHT-----------------*");
		reqSpec = RestAssured.given();	
		reqSpec = reqSpec.header("content-type","application/json");
		
		reqSpec.body("{\r\n"
				+ "    \"flightName\": \"AirIndia\",\r\n"
				+ "    \"Country\": \"India\",\r\n"
				+ "    \"Destinations\": \"87\",\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n"
				+ "}\r\n"
				+ "");
		Response response = reqSpec.post("https://omrbranch.com/api/flights");
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);
		
		String asString = response.asString();
		System.out.println(asString);
		
		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);		
	}
	
	public void updateFlightPut() {
		System.out.println("*---------------UPATED-FLIGHT-PUT---------------*");
		reqSpec = RestAssured.given();
		reqSpec = reqSpec.header("content-type","application/json");
		reqSpec.body("{\r\n"
				+ "    \"flightName\": \"AirIndia\",\r\n"
				+ "    \"Country\": \"India\",\r\n"
				+ "    \"Destinations\": 52,\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n"
				+ "}");
		Response put = reqSpec.put("https://omrbranch.com/api/flight/54961");
		System.out.println(put.getStatusCode());
		System.out.println(put.asString());
		System.out.println(put.asPrettyString());
	}
	
	public void updateFlightPatch() {
		System.out.println("*---------------UPATED-FLIGHT-PATCH-------------*");
		reqSpec = RestAssured.given();
		reqSpec = reqSpec.header("coutent-type","application/json");
		reqSpec.body("{\r\n"
				+ "    \"Destinations\": 36\r\n"
				+ "}\r\n"
				+ "");
		Response patch = reqSpec.patch("https://omrbranch.com/api/flight/55135");
		System.out.println(patch.getStatusCode());
		System.out.println(patch.asString());
		System.out.println(patch.asPrettyString());
	}
	
	public void listFlightGet() {
		System.out.println("*---------------LIST-FLIGHT-GET-----------------*");
		 reqSpec = RestAssured.given();
		 reqSpec = reqSpec.header("content-type","application/json");
		 
		 Response response = reqSpec.get("https://omrbranch.com/api/flights?page=1");
		 System.out.println(response.getStatusCode());
		 System.out.println(response.asString());
		 System.out.println(response.asPrettyString());
	}
	
	public void singleFlightGet() {
		System.out.println("*---------------SINGLE-FLIGHT-GET---------------*");
		reqSpec = RestAssured.given();
		reqSpec = reqSpec.header("content-type","application/json");
		
		Response response = reqSpec.get("https://omrbranch.com/api/flight/55140");
		System.out.println(response.getStatusCode());
		System.out.println(response.asString());
		System.out.println(response.asPrettyString());
	}
	
	public void deleteFlight() {
		System.out.println("*---------------DELETE-FLIGHT-------------------*");
		 reqSpec = RestAssured.given();
		 reqSpec = reqSpec.header("content-type","application/json");
		 
		 Response delete = reqSpec.delete("https://omrbranch.com/api/flight/55143");
		 System.out.println(delete.getStatusCode());
		 System.out.println(delete.asString());
		 System.out.println(delete.asPrettyString());
	}
	public static void main(String[] args) {
		Rest rest=new Rest();
		rest.createFlight();
		rest.updateFlightPut();
		rest.updateFlightPatch();
		rest.listFlightGet();
		rest.singleFlightGet();
		rest.deleteFlight();
	}
}
