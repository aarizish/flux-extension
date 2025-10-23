package in.aarizish.flux;

import android.app.Activity;
import com.google.appinventor.components.annotations.*;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.AndroidNonvisibleComponent;
import com.google.appinventor.components.runtime.ComponentContainer;
import com.google.appinventor.components.runtime.EventDispatcher;
import org.json.JSONObject;
import java.io.IOException;
import java.util.Iterator;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.MediaType;

@DesignerComponent(
        version = 1,
        description = "Flux simplifies API calls by managing API keys, headers, and parameters. With native RapidAPI support, it retrieves and parses JSON data seamlessly, streamlining integration for faster app development.",
        category = ComponentCategory.EXTENSION,
        nonVisible = true,
        iconName = "https://blogger.googleusercontent.com/img/b/R29vZ2xl/AVvXsEism6xki66bwhdFpIm4Q7h0MwUoGnA847I-it0QfEztAfR1es69LTeHaubJG85mi44dXn5TSgdSLR9QcKUUb0t1HZpVRbC673aFWtYKB6XxBdEZ3wEAZluZp-1zjO9rYhJvWHY7tFRS-C1fAbfMdJ_RYfrv7VZOZR4WjsnjuzuWMB5D0GdlPiBhRqbHDAQ/s320/flux.png")

@SimpleObject(external = true)
@UsesLibraries(libraries = "okhttp-3.9.0.jar, okio-1.13.0.jar, json-20220924.jar")
@UsesPermissions(permissionNames = "android.permission.INTERNET")

public class Flux extends AndroidNonvisibleComponent {

    private String apiKey;
    private String apiUrl;
    private String headers;
    private String parameters;
    private String requestMethod;
    private OkHttpClient client;

    public Flux(ComponentContainer container) {
        super(container.$form());
        client = new OkHttpClient();
        requestMethod = "GET";
    }

    @SimpleFunction(description = "Set the API key for authorization. Use your RapidAPI key or any valid API key.")
    public void SetApiKey(String key) {
        this.apiKey = key;
    }

    @SimpleFunction(description = "Set the API URL for the request (e.g., https://example.com/api).")
    public void SetApiUrl(String url) {
        this.apiUrl = url;
    }

    @SimpleFunction(description = "Set custom headers as a JSON string (e.g., {\"HeaderName\": \"HeaderValue\"}).")
    public void SetHeaders(String headersJson) {
        this.headers = headersJson;
    }

    @SimpleFunction(description = "Set parameters for the API request as a query string (e.g., 'param1=value1&param2=value2').")
    public void SetParameters(String params) {
        this.parameters = params;
    }

    @SimpleFunction(description = "Set the HTTP request method. Options are GET and POST. Default is GET.")
    public void SetRequestMethod(String method) {
        if ("GET".equalsIgnoreCase(method) || "POST".equalsIgnoreCase(method)) {
            this.requestMethod = method.toUpperCase();
        } else {
            Error("Invalid request method. Please use GET or POST.");
        }
    }

    @SimpleFunction(description = "Make the API call with the provided details. Call this after setting everything.")
    public void MakeApiCall() {
        if (apiUrl == null || apiKey == null) {
            Error("API URL or API Key is missing. Provide both before making the call.");
            return;
        }

        Request.Builder requestBuilder = new Request.Builder()
            .url(apiUrl + (parameters != null ? "?" + parameters : ""));

        if ("POST".equals(requestMethod)) {
            MediaType mediaType = MediaType.parse("application/json");
            RequestBody body = RequestBody.create(mediaType, "{}");
            requestBuilder.post(body);
        } else {
            requestBuilder.get();
        }

        requestBuilder.addHeader("x-rapidapi-key", apiKey);
        try {
            if (headers != null && !headers.isEmpty()) {
                JSONObject headersObj = new JSONObject(headers);
                Iterator<String> keys = headersObj.keys();
                while (keys.hasNext()) {
                    String key = keys.next();
                    requestBuilder.addHeader(key, headersObj.getString(key));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            Error("Error parsing headers: " + e.getMessage());
            return;
        }

        client.newCall(requestBuilder.build()).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                e.printStackTrace();
                Error("Request failed: " + e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    final String apiResponse = response.body().string();
                    form.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            GotResponse(apiResponse);
                        }
                    });
                } else {
                    Error("Request failed with status code: " + response.code());
                }
            }
        });
    }

    @SimpleEvent(description = "Triggered when an error occurs during the API request. Includes request failure, missing parameters, or invalid API keys.")
    public void Error(String errorMessage) {
        EventDispatcher.dispatchEvent(this, "Error", errorMessage);
    }

    @SimpleEvent(description = "Triggered when the API request succeeds. Returns the full JSON response.")
    public void GotResponse(String responseJson) {
        EventDispatcher.dispatchEvent(this, "GotResponse", responseJson);
    }
}
