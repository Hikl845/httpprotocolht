package org.example;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public class HttpStatusChecker {
    public String getStatusImage(int code) throws Exception{
        String urlImage = "https:/http.cat/" + code + ".jpg";

        URL url = new URL(urlImage);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.connect();

        int responseCode = connection.getResponseCode();

        if(responseCode == 200){
            return urlImage;
        }
        else if (responseCode == 404) {
            throw new Exception("Image for HTTP status " + code + " not found.");
        }
        else{
            throw new Exception("Unexpected response code: " + responseCode);
        }
    }
}
