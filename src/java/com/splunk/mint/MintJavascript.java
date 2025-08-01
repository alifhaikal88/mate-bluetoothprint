/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Application
 *  android.location.Location
 *  android.webkit.JavascriptInterface
 *  android.webkit.WebView
 *  com.splunk.mint.ActionError
 *  com.splunk.mint.ActionView
 *  java.io.BufferedReader
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.Reader
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Future
 *  org.json.JSONObject
 */
package com.splunk.mint;

import android.app.Application;
import android.location.Location;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.splunk.mint.ActionError;
import com.splunk.mint.ActionView;
import com.splunk.mint.Mint;
import com.splunk.mint.MintLogLevel;
import com.splunk.mint.SequentialExecutor;
import com.splunk.mint.network.NetLogManager;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import org.json.JSONObject;

public class MintJavascript {
    private static final SequentialExecutor executor = new SequentialExecutor();
    private Application app;
    private HashMap<String, Object> jExtraData = new HashMap(1);
    private WebView webview;

    public MintJavascript(Application application, WebView webView) {
        this.app = application;
        this.webview = webView;
        this.jExtraData.put((Object)"webview", (Object)true);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static HashMap<String, Object> JsonStringToExtraData(String string2) {
        Class<MintJavascript> class_ = MintJavascript.class;
        synchronized (MintJavascript.class) {
            HashMap hashMap = new HashMap(2);
            if (string2 == null) return hashMap;
            if (string2.length() <= 4) return hashMap;
            boolean bl = string2.equals((Object)"undefined");
            if (!bl) {
                try {
                    JSONObject jSONObject = new JSONObject(string2);
                    Iterator iterator = jSONObject.keys();
                    while (iterator.hasNext()) {
                        String string3 = (String)iterator.next();
                        hashMap.put((Object)string3, jSONObject.get(string3));
                    }
                    return hashMap;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
                return hashMap;
            }
            return hashMap;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void loadJavaScript(StringBuilder stringBuilder, String string2) {
        try {
            String string3;
            BufferedReader bufferedReader = new BufferedReader((Reader)new InputStreamReader(MintJavascript.class.getResourceAsStream(string2)));
            while ((string3 = bufferedReader.readLine()) != null) {
                stringBuilder.append(string3);
            }
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static String loadMintJavascript() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("javascript:");
        MintJavascript.loadJavaScript(stringBuilder, "tracekit.js");
        MintJavascript.loadJavaScript(stringBuilder, "mint.js");
        return stringBuilder.toString();
    }

    @JavascriptInterface
    public void addExtraData(String string2, String string3) {
        Mint.addExtraData(string2, string3);
    }

    @JavascriptInterface
    public void clearExtraData() {
        Mint.clearExtraData();
    }

    @JavascriptInterface
    public void closeSession() {
        Mint.closeSession(this.app);
    }

    @JavascriptInterface
    public void flush() {
        Mint.flush();
    }

    @JavascriptInterface
    public void initAndStartSession(String string2) {
        Mint.initAndStartSession(this.app, string2);
    }

    @JavascriptInterface
    public void initAndStartSessionHEC(String string2, String string3) {
        Mint.initAndStartSessionHEC(this.app, string2, string3);
    }

    @JavascriptInterface
    public void javascriptError(final String string2, final String string3, final String string4, final String string5, final String string6) {
        ExecutorService executorService = executor.getExecutor();
        Runnable runnable = new Runnable(){

            public void run() {
                String string22 = string6;
                byte by = string22 != null && string22.toLowerCase().contains((CharSequence)"true") ? (byte)0 : 1;
                ActionError actionError = new ActionError(0, string2, string3, string4, string5, MintJavascript.this.jExtraData, by);
                actionError.save();
            }
        };
        executorService.submit(runnable);
    }

    @JavascriptInterface
    public void leaveBreadcrumb(String string2) {
        Mint.leaveBreadcrumb(string2);
    }

    @JavascriptInterface
    public void logEvent(String string2, String string3) {
        HashMap<String, Object> hashMap = MintJavascript.JsonStringToExtraData(string3);
        hashMap.putAll(this.jExtraData);
        Mint.logEvent(string2, MintLogLevel.Info, hashMap);
    }

    @JavascriptInterface
    public void logNetwork(String string2, String string3, String string4, String string5, String string6) {
        NetLogManager.getInstance().logNetworkRequest(string3, string2, System.currentTimeMillis() - Long.valueOf((String)string4), System.currentTimeMillis(), Integer.valueOf((String)string5), 0L, Long.valueOf((String)string6), "", this.jExtraData);
    }

    @JavascriptInterface
    public void logView(String string2, String string3, String string4, String string5, String string6, String string7, String string8) {
        HashMap hashMap = new HashMap(2);
        hashMap.put((Object)"webview", (Object)true);
        hashMap.putAll(MintJavascript.JsonStringToExtraData(string8));
        Integer n = string3 == null ? null : Integer.valueOf((String)string3);
        Integer n2 = string4 == null ? null : Integer.valueOf((String)string4);
        Integer n3 = string5 == null ? null : Integer.valueOf((String)string5);
        Integer n4 = string6 == null ? null : Integer.valueOf((String)string6);
        ActionView.logView((String)string2, (Integer)n2, (Integer)n4, (Integer)n3, (String)string7, (Integer)n, (HashMap)hashMap);
    }

    @JavascriptInterface
    public void removeExtraData(String string2) {
        Mint.removeExtraData(string2);
    }

    @JavascriptInterface
    public void setApplicationEnvironment(String string2) {
        Mint.setApplicationEnvironment(string2);
    }

    @JavascriptInterface
    public void setLocation(double d2, double d3, long l) {
        Location location = new Location("");
        location.setLatitude(d2);
        location.setLongitude(d3);
        location.setTime(l);
        Mint.setLocation(location);
    }

    @JavascriptInterface
    public void setLogging(int n, String string2) {
        Mint.setLogging(n, string2);
    }

    @JavascriptInterface
    public void setUserIdentifier(String string2) {
        Mint.setUserIdentifier(string2);
    }

    @JavascriptInterface
    public void startSession() {
        Mint.startSession(this.app);
    }

    @JavascriptInterface
    public String timerStart(String string2) {
        return Mint.timerStart(string2);
    }

    @JavascriptInterface
    public void timerStop(String string2) {
        Mint.timerStop(string2);
    }

    @JavascriptInterface
    public void transactionCancel(String string2, String string3, String string4) {
        HashMap<String, Object> hashMap = MintJavascript.JsonStringToExtraData(string4);
        hashMap.putAll(this.jExtraData);
        Mint.transactionCancel(string2, string3, hashMap);
    }

    @JavascriptInterface
    public String transactionStart(String string2, String string3) {
        HashMap<String, Object> hashMap = MintJavascript.JsonStringToExtraData(string3);
        hashMap.putAll(this.jExtraData);
        return Mint.transactionStart(string2, hashMap);
    }

    @JavascriptInterface
    public void transactionStop(String string2, String string3) {
        HashMap<String, Object> hashMap = MintJavascript.JsonStringToExtraData(string3);
        hashMap.putAll(this.jExtraData);
        Mint.transactionStop(string2, hashMap);
    }

}

