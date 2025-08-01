/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Application
 *  android.app.Application$ActivityLifecycleCallbacks
 *  android.content.Context
 *  com.unity3d.services.core.properties.ClientProperties
 *  com.unity3d.services.core.webview.WebViewApp
 *  com.unity3d.services.core.webview.WebViewEventCategory
 *  com.unity3d.services.store.StoreEvent
 *  com.unity3d.services.store.core.StoreExceptionHandler
 *  com.unity3d.services.store.core.StoreLifecycleListener
 *  com.unity3d.services.store.gpbl.BillingResultResponseCode
 *  com.unity3d.services.store.gpbl.IBillingClientStateListener
 *  com.unity3d.services.store.gpbl.bridges.PurchaseHistoryRecordBridge
 *  com.unity3d.services.store.gpbl.bridges.SkuDetailsBridge
 *  com.unity3d.services.store.listeners.IPurchaseHistoryResponseListener
 *  com.unity3d.services.store.listeners.IPurchaseUpdatedResponseListener
 *  com.unity3d.services.store.listeners.IPurchasesResponseListener
 *  com.unity3d.services.store.listeners.ISkuDetailsResponseListener
 *  com.unity3d.services.store.listeners.PurchasesResponseListener
 *  java.lang.ClassNotFoundException
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.IllegalAccessException
 *  java.lang.Integer
 *  java.lang.NoSuchMethodException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.reflect.InvocationTargetException
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.unity3d.services.store;

import android.app.Application;
import android.content.Context;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;
import com.unity3d.services.store.StoreEvent;
import com.unity3d.services.store.core.StoreExceptionHandler;
import com.unity3d.services.store.core.StoreLifecycleListener;
import com.unity3d.services.store.gpbl.BillingResultResponseCode;
import com.unity3d.services.store.gpbl.IBillingClientStateListener;
import com.unity3d.services.store.gpbl.StoreBilling;
import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import com.unity3d.services.store.gpbl.bridges.PurchaseBridge;
import com.unity3d.services.store.gpbl.bridges.PurchaseHistoryRecordBridge;
import com.unity3d.services.store.gpbl.bridges.SkuDetailsBridge;
import com.unity3d.services.store.listeners.IPurchaseHistoryResponseListener;
import com.unity3d.services.store.listeners.IPurchaseUpdatedResponseListener;
import com.unity3d.services.store.listeners.IPurchasesResponseListener;
import com.unity3d.services.store.listeners.ISkuDetailsResponseListener;
import com.unity3d.services.store.listeners.PurchasesResponseListener;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

public class StoreMonitor {
    private static AtomicBoolean _isInitialized = new AtomicBoolean(false);
    private static StoreLifecycleListener _lifecycleListener;
    private static StoreBilling _storeBilling;
    private static StoreExceptionHandler _storeExceptionHandler;

    public static void getPurchaseHistory(int n, String string, int n2) {
        try {
            _storeBilling.getPurchaseHistory(string, n2, new IPurchaseHistoryResponseListener(){

                public void onBillingResponse(BillingResultBridge billingResultBridge, List<PurchaseHistoryRecordBridge> list) {
                    JSONArray jSONArray = new JSONArray();
                    if (list != null) {
                        Iterator iterator = list.iterator();
                        while (iterator.hasNext()) {
                            jSONArray.put((Object)((PurchaseHistoryRecordBridge)iterator.next()).getOriginalJson());
                        }
                    }
                    WebViewApp webViewApp = WebViewApp.getCurrentApp();
                    WebViewEventCategory webViewEventCategory = WebViewEventCategory.STORE;
                    StoreEvent storeEvent = StoreEvent.PURCHASE_HISTORY_LIST_REQUEST_RESULT;
                    Object[] arrobject = new Object[]{val$operationId, jSONArray};
                    webViewApp.sendEvent((Enum)webViewEventCategory, (Enum)storeEvent, arrobject);
                }
            });
            return;
        }
        catch (Exception exception) {
            _storeExceptionHandler.handleStoreException(StoreEvent.PURCHASE_HISTORY_LIST_REQUEST_ERROR, n, exception);
            return;
        }
    }

    public static void getPurchases(int n, String string) {
        try {
            _storeBilling.getPurchases(string, (IPurchasesResponseListener)new PurchasesResponseListener(Integer.valueOf((int)n), StoreEvent.PURCHASES_REQUEST_RESULT, StoreEvent.PURCHASES_REQUEST_ERROR));
            return;
        }
        catch (Exception exception) {
            _storeExceptionHandler.handleStoreException(StoreEvent.PURCHASES_REQUEST_ERROR, n, exception);
            return;
        }
    }

    public static void getSkuDetails(int n, String string, ArrayList<String> arrayList) {
        try {
            _storeBilling.getSkuDetails(string, arrayList, new ISkuDetailsResponseListener(){

                public void onBillingResponse(BillingResultBridge billingResultBridge, List<SkuDetailsBridge> list) {
                    JSONArray jSONArray = new JSONArray();
                    if (list != null) {
                        Iterator iterator = list.iterator();
                        while (iterator.hasNext()) {
                            jSONArray.put((Object)((SkuDetailsBridge)iterator.next()).getOriginalJson());
                        }
                    }
                    WebViewApp webViewApp = WebViewApp.getCurrentApp();
                    WebViewEventCategory webViewEventCategory = WebViewEventCategory.STORE;
                    StoreEvent storeEvent = StoreEvent.SKU_DETAILS_LIST_REQUEST_RESULT;
                    Object[] arrobject = new Object[]{val$operationId, jSONArray};
                    webViewApp.sendEvent((Enum)webViewEventCategory, (Enum)storeEvent, arrobject);
                }
            });
            return;
        }
        catch (Exception exception) {
            _storeExceptionHandler.handleStoreException(StoreEvent.SKU_DETAILS_LIST_REQUEST_ERROR, n, exception);
            return;
        }
    }

    public static void initialize(StoreExceptionHandler storeExceptionHandler) throws ClassNotFoundException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        StoreBilling storeBilling;
        if (_isInitialized.get()) {
            WebViewApp webViewApp = WebViewApp.getCurrentApp();
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.STORE;
            StoreEvent storeEvent = StoreEvent.INITIALIZATION_REQUEST_RESULT;
            Object[] arrobject = new Object[]{BillingResultResponseCode.OK.getResponseCode()};
            webViewApp.sendEvent((Enum)webViewEventCategory, (Enum)storeEvent, arrobject);
            return;
        }
        _storeExceptionHandler = storeExceptionHandler;
        _storeBilling = storeBilling = new StoreBilling(ClientProperties.getApplicationContext(), new IPurchaseUpdatedResponseListener(){

            public void onBillingResponse(BillingResultBridge billingResultBridge, List<PurchaseBridge> list) {
                if (billingResultBridge.getResponseCode() == BillingResultResponseCode.OK) {
                    JSONArray jSONArray = new JSONArray();
                    if (list != null) {
                        Iterator iterator = list.iterator();
                        while (iterator.hasNext()) {
                            jSONArray.put((Object)((PurchaseBridge)((Object)iterator.next())).toJson());
                        }
                    }
                    WebViewApp.getCurrentApp().sendEvent((Enum)WebViewEventCategory.STORE, (Enum)StoreEvent.PURCHASES_UPDATED_RESULT, new Object[]{jSONArray});
                    return;
                }
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.STORE;
                StoreEvent storeEvent = StoreEvent.PURCHASES_UPDATED_ERROR;
                Object[] arrobject = new Object[]{billingResultBridge.getResponseCode()};
                webViewApp.sendEvent((Enum)webViewEventCategory, (Enum)storeEvent, arrobject);
            }
        });
        storeBilling.initialize(new IBillingClientStateListener(){

            public void onBillingServiceDisconnected() {
                WebViewApp.getCurrentApp().sendEvent((Enum)WebViewEventCategory.STORE, (Enum)StoreEvent.DISCONNECTED_RESULT, new Object[0]);
            }

            public void onBillingSetupFinished(BillingResultBridge billingResultBridge) {
                if (billingResultBridge.getResponseCode() == BillingResultResponseCode.OK) {
                    WebViewApp webViewApp = WebViewApp.getCurrentApp();
                    WebViewEventCategory webViewEventCategory = WebViewEventCategory.STORE;
                    StoreEvent storeEvent = StoreEvent.INITIALIZATION_REQUEST_RESULT;
                    Object[] arrobject = new Object[]{billingResultBridge.getResponseCode()};
                    webViewApp.sendEvent((Enum)webViewEventCategory, (Enum)storeEvent, arrobject);
                    _isInitialized.set(true);
                    return;
                }
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.STORE;
                StoreEvent storeEvent = StoreEvent.INITIALIZATION_REQUEST_FAILED;
                Object[] arrobject = new Object[]{billingResultBridge.getResponseCode()};
                webViewApp.sendEvent((Enum)webViewEventCategory, (Enum)storeEvent, arrobject);
            }
        });
    }

    public static int isFeatureSupported(int n, String string) {
        int n2 = -1;
        try {
            n2 = _storeBilling.isFeatureSupported(string);
            WebViewApp webViewApp = WebViewApp.getCurrentApp();
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.STORE;
            StoreEvent storeEvent = StoreEvent.IS_FEATURE_SUPPORTED_REQUEST_RESULT;
            Object[] arrobject = new Object[]{n, n2};
            webViewApp.sendEvent((Enum)webViewEventCategory, (Enum)storeEvent, arrobject);
            return n2;
        }
        catch (Exception exception) {
            _storeExceptionHandler.handleStoreException(StoreEvent.IS_FEATURE_SUPPORTED_REQUEST_ERROR, n, exception);
            return n2;
        }
    }

    public static boolean isInitialized() {
        return _isInitialized.get();
    }

    public static void startPurchaseTracking(ArrayList<String> arrayList) {
        if (_lifecycleListener != null) {
            StoreMonitor.stopPurchaseTracking();
        }
        _lifecycleListener = new StoreLifecycleListener(arrayList, _storeBilling);
        ClientProperties.getApplication().registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks)_lifecycleListener);
    }

    public static void stopPurchaseTracking() {
        if (_lifecycleListener != null) {
            ClientProperties.getApplication().unregisterActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks)_lifecycleListener);
            _lifecycleListener = null;
        }
    }

}

