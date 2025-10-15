package com.apibaseclass;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class APIBaseClass {

	 RequestSpecification reqSpec;;
	  Response response;

	  public void initRestAssured() {
	    reqSpec = RestAssured.given();
	  }

	  public void addHeader(String key, String value) {
	    reqSpec = reqSpec.header(key, value);
	  }

	  public void addPayload(String body) {
	    reqSpec = reqSpec.body(body);
	  }

	  public Response getResponse(String type, String endpoint) {
	    switch (type) {
	    case "GET":
	      response = reqSpec.get(endpoint);
	      break;
	    case "POST":
	      response = reqSpec.post(endpoint);
	      break;
	    case "PUT":
	      response = reqSpec.put(endpoint);
	      break;
	    case "PATCH":
	      response = reqSpec.patch(endpoint);
	      break;
	    case "DELETE":
	      response = reqSpec.delete(endpoint);
	      break;

	    default:
	      break;
	    }
	    return response;
	  }

	  public int getStatusCode(Response response) {
	    int statusCode = response.getStatusCode();
	    return statusCode;
	  }

	  public String getResBodyAsString(Response response) {
	    String asString = response.asString();
	    return asString;
	  }

	  public String getResBodyAsPrettyString(Response response) {
	    String asPrettyString = response.asPrettyString();
	    return asPrettyString;
	  }

	  public void printResponse(Response response) {
	    int statusCode = getStatusCode(response);
	    System.out.println("Status Code :" + statusCode);

	    String resBodyAsPrettyString = getResBodyAsPrettyString(response);
	    System.out.println("Response Body: " + resBodyAsPrettyString);

	  }
}
