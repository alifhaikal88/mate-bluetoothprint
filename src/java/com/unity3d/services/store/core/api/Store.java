/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.ads.gmascar.handlers.WebViewErrorHandler
 *  com.unity3d.services.core.webview.bridge.WebViewCallback
 *  com.unity3d.services.core.webview.bridge.WebViewExposed
 *  com.unity3d.services.store.StoreError
 *  com.unity3d.services.store.StoreEvent
 *  com.unity3d.services.store.core.StoreExceptionHandler
 *  java.lang.Class
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.util.ArrayList
 *  org.json.JSONArray
 *  org.json.JSONException
 */
package com.unity3d.services.store.core.api;

import com.unity3d.services.ads.gmascar.handlers.WebViewErrorHandler;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import com.unity3d.services.core.webview.bridge.WebViewExposed;
import com.unity3d.services.store.StoreError;
import com.unity3d.services.store.StoreEvent;
import com.unity3d.services.store.StoreMonitor;
import com.unity3d.services.store.core.StoreExceptionHandler;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

public class Store {
    private static final StoreExceptionHandler storeExceptionHandler = new StoreExceptionHandler(new WebViewErrorHandler());

    @WebViewExposed
    public static void getPurchaseHistory(Integer n2, String string, Integer n3, WebViewCallback webViewCallback) {
        if (!StoreMonitor.isInitialized()) {
            webViewCallback.error((Enum)StoreError.NOT_INITIALIZED, new Object[0]);
            return;
        }
        StoreMonitor.getPurchaseHistory(n2, string, n3);
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void getPurchases(Integer n2, String string, WebViewCallback webViewCallback) {
        if (!StoreMonitor.isInitialized()) {
            webViewCallback.error((Enum)StoreError.NOT_INITIALIZED, new Object[0]);
            return;
        }
        StoreMonitor.getPurchases(n2, string);
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void getSkuDetails(Integer n2, String string, JSONArray jSONArray, WebViewCallback webViewCallback) {
        if (!StoreMonitor.isInitialized()) {
            webViewCallback.error((Enum)StoreError.NOT_INITIALIZED, new Object[0]);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int n3 = 0;
        do {
            if (n3 >= jSONArray.length()) break;
            arrayList.add((Object)jSONArray.getString(n3));
            ++n3;
        } while (true);
        try {
            StoreMonitor.getSkuDetails(n2, string, (ArrayList<String>)arrayList);
        }
        catch (JSONException jSONException) {
            storeExceptionHandler.handleStoreException(StoreEvent.SKU_DETAILS_LIST_REQUEST_ERROR, n2.intValue(), (Exception)((Object)jSONException));
        }
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void initialize(WebViewCallback webViewCallback) {
        try {
            StoreMonitor.initialize(storeExceptionHandler);
            webViewCallback.invoke(new Object[0]);
            return;
        }
        catch (Exception exception) {
            StoreError storeError = StoreError.UNKNOWN_ERROR;
            Object[] arrobject = new Object[]{exception.getMessage(), exception.getClass().getName()};
            webViewCallback.error((Enum)storeError, arrobject);
            return;
        }
    }

    @WebViewExposed
    public static void isFeatureSupported(Integer n2, final String string, WebViewCallback webViewCallback) {
        if (!StoreMonitor.isInitialized()) {
            webViewCallback.error((Enum)StoreError.NOT_INITIALIZED, new Object[0]);
            return;
        }
        new Thread(new Runnable(){

            public void run() {
                StoreMonitor.isFeatureSupported(Integer.this, string);
            }
        }).start();
        webViewCallback.invoke(new Object[0]);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @WebViewExposed
    public static void startPurchaseTracking(JSONArray jSONArray, WebViewCallback webViewCallback) {
        if (!StoreMonitor.isInitialized()) {
            webViewCallback.error((Enum)StoreError.NOT_INITIALIZED, new Object[0]);
            return;
        }
        ArrayList arrayList = new ArrayList();
        try {
            for (int n2 = 0; n2 < jSONArray.length(); ++n2) {
                arrayList.add((Object)jSONArray.getString(n2));
            }
        }
        catch (JSONException jSONException) {
            StoreError storeError = StoreError.JSON_ERROR;
            Object[] arrobject = new Object[]{jSONException.getMessage()};
            webViewCallback.error((Enum)storeError, arrobject);
            return;
        }
        StoreMonitor.startPurchaseTracking((ArrayList<String>)arrayList);
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void stopPurchaseTracking(WebViewCallback webViewCallback) {
        if (!StoreMonitor.isInitialized()) {
            webViewCallback.error((Enum)StoreError.NOT_INITIALIZED, new Object[0]);
            return;
        }
        StoreMonitor.stopPurchaseTracking();
        webViewCallback.invoke(new Object[0]);
    }

}

