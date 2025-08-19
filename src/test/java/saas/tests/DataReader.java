package saas.tests;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class DataReader {
	private static final String FILE_PATH = System.getProperty("user.dir") + "/src/test/resources/Testdata.json";

    public static String getJsonData(String key) {
        try {
            // Parse JSON file
            JSONParser parser = new JSONParser();
            JSONObject jsonObject = (JSONObject) parser.parse(new FileReader(FILE_PATH));

            // Get the value for the given key
            System.out.println((String) jsonObject.get(key));
            return (String) jsonObject.get(key);

        } catch (IOException | ParseException e) {
            e.printStackTrace();
            throw new RuntimeException("Error reading JSON file: " + FILE_PATH);
        }
    }


}
