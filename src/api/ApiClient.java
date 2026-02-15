package api;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * API client class for using http get requests and retrieving xml responses.
 *
 * The ApiClient is designed to connect to a specified API endpoint, get the response,
 * and return it as a clean XML string.
 */
public class ApiClient {

    public ApiClient() {

    }
    /**
     * Makes a http get request to the specified API URL and retrieves the response, makes it an XML string.
     *
     * @param apiUrl the URL to the API
     * @return the xml string
     * @throws Exception if there is an error during the http request.
     */
    public String getXmlResponse(String apiUrl) throws Exception {
        URL url = new URL(apiUrl);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");

        int responseCode = connection.getResponseCode();
        if (responseCode == 200) { // 200 är när hämtningen lyckades
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream())
            );
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line);
            }
            reader.close();

            String xml = content.toString();
            xml = xml.replace("\uFEFF", "");
            return xml;
        } else
            return null;
    }
}
