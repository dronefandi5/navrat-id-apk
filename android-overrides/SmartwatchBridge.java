package com.bakoppak.navdar;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import org.json.JSONObject;

public class SmartwatchBridge {
    private final WebView webView;
    private volatile String latestJson = "{\"heartRate\":null,\"spo2\":null,\"steps\":0,\"temp\":null,\"source\":\"Android Bridge\"}";

    public SmartwatchBridge(WebView webView) {
        this.webView = webView;
    }

    public void pushTelemetry(int heartRate, int spo2, int steps, double temp, String source) {
        try {
            JSONObject obj = new JSONObject();
            obj.put("heartRate", heartRate);
            obj.put("spo2", spo2);
            obj.put("steps", steps);
            obj.put("temp", temp);
            obj.put("source", source);
            latestJson = obj.toString();

            final String jsCall = "if (window.onAndroidSmartwatchData) { window.onAndroidSmartwatchData(" + JSONObject.quote(latestJson) + "); }";
            webView.post(() -> webView.evaluateJavascript(jsCall, null));
        } catch (Exception ignored) {}
    }

    @JavascriptInterface
    public String getLatestData() {
        return latestJson;
    }
}
