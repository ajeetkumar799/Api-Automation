package api.payload;

public class Payload {

	public static String addPlace() {
		return "{\r\n" + "    \"location\": {\r\n" + "        \"lat\": -38.383494,\r\n"
				+ "        \"lng\": 33.427362\r\n" + "    },\r\n" + "    \"accuracy\": 50,\r\n"
				+ "    \"name\": \"Rahul Shetty Academy\",\r\n" + "    \"phone_number\": \"(+91) 983 893 3937\",\r\n"
				+ "    \"address\": \"29, side layout, cohen 09\",\r\n" + "    \"types\": [\r\n"
				+ "        \"shoe park\",\r\n" + "        \"shop\"\r\n" + "    ],\r\n"
				+ "    \"website\": \"http://rahulshettyacademy.com\",\r\n" + "    \"language\": \"French-IN\"\r\n"
				+ "}";

	}

	public static String updatePlace(String pid) {
		return "{\r\n" + "    \"place_id\": \"49d9804508ac68924f5d2416be0ddd31\",\r\n"
				+ "    \"address\": \"30, side layout1, cohen 010\",\r\n" + "    \"qaclick123\": \"qaclick123\"\r\n"
				+ "}"+pid;

	}

}
