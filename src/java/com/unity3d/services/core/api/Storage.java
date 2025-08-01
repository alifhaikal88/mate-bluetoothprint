/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.device.Storage
 *  com.unity3d.services.core.device.StorageError
 *  com.unity3d.services.core.device.StorageManager
 *  com.unity3d.services.core.device.StorageManager$StorageType
 *  com.unity3d.services.core.webview.bridge.WebViewCallback
 *  com.unity3d.services.core.webview.bridge.WebViewExposed
 *  java.lang.Boolean
 *  java.lang.Double
 *  java.lang.Enum
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.unity3d.services.core.api;

import com.unity3d.services.core.device.StorageError;
import com.unity3d.services.core.device.StorageManager;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import com.unity3d.services.core.webview.bridge.WebViewExposed;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class Storage {
    @WebViewExposed
    public static void clear(String string, WebViewCallback webViewCallback) {
        com.unity3d.services.core.device.Storage storage = Storage.getStorage(string);
        if (storage != null) {
            if (storage.clearStorage()) {
                webViewCallback.invoke(new Object[]{string});
                return;
            }
            webViewCallback.error((Enum)StorageError.COULDNT_CLEAR_STORAGE, new Object[]{string});
            return;
        }
        webViewCallback.error((Enum)StorageError.COULDNT_GET_STORAGE, new Object[]{string});
    }

    @WebViewExposed
    public static void delete(String string, String string2, WebViewCallback webViewCallback) {
        com.unity3d.services.core.device.Storage storage = Storage.getStorage(string);
        if (storage != null) {
            if (storage.delete(string2)) {
                webViewCallback.invoke(new Object[]{string});
                return;
            }
            webViewCallback.error((Enum)StorageError.COULDNT_DELETE_VALUE, new Object[]{string});
            return;
        }
        webViewCallback.error((Enum)StorageError.COULDNT_GET_STORAGE, new Object[]{string});
    }

    @WebViewExposed
    public static void get(String string, String string2, WebViewCallback webViewCallback) {
        com.unity3d.services.core.device.Storage storage = Storage.getStorage(string);
        if (storage != null) {
            Object object = storage.get(string2);
            if (object == null) {
                webViewCallback.error((Enum)StorageError.COULDNT_GET_VALUE, new Object[]{string2});
                return;
            }
            webViewCallback.invoke(new Object[]{object});
            return;
        }
        webViewCallback.error((Enum)StorageError.COULDNT_GET_STORAGE, new Object[]{string, string2});
    }

    @WebViewExposed
    public static void getKeys(String string, String string2, Boolean bl, WebViewCallback webViewCallback) {
        com.unity3d.services.core.device.Storage storage = Storage.getStorage(string);
        if (storage != null) {
            List list = storage.getKeys(string2, bl.booleanValue());
            if (list != null) {
                Object[] arrobject = new Object[]{new JSONArray((Collection)list)};
                webViewCallback.invoke(arrobject);
                return;
            }
            Object[] arrobject = new Object[]{new JSONArray()};
            webViewCallback.invoke(arrobject);
            return;
        }
        webViewCallback.error((Enum)StorageError.COULDNT_GET_STORAGE, new Object[]{string, string2});
    }

    private static com.unity3d.services.core.device.Storage getStorage(String string) {
        return StorageManager.getStorage((StorageManager.StorageType)StorageManager.StorageType.valueOf((String)string));
    }

    @WebViewExposed
    public static void read(String string, WebViewCallback webViewCallback) {
        com.unity3d.services.core.device.Storage storage = Storage.getStorage(string);
        if (storage != null) {
            storage.readStorage();
            webViewCallback.invoke(new Object[]{string});
            return;
        }
        webViewCallback.error((Enum)StorageError.COULDNT_GET_STORAGE, new Object[]{string});
    }

    @WebViewExposed
    public static void set(String string, String string2, Boolean bl, WebViewCallback webViewCallback) {
        Storage.set(string, string2, (Object)bl, webViewCallback);
    }

    @WebViewExposed
    public static void set(String string, String string2, Double d, WebViewCallback webViewCallback) {
        Storage.set(string, string2, (Object)d, webViewCallback);
    }

    @WebViewExposed
    public static void set(String string, String string2, Integer n, WebViewCallback webViewCallback) {
        Storage.set(string, string2, (Object)n, webViewCallback);
    }

    @WebViewExposed
    public static void set(String string, String string2, Long l, WebViewCallback webViewCallback) {
        Storage.set(string, string2, (Object)l, webViewCallback);
    }

    public static void set(String string, String string2, Object object, WebViewCallback webViewCallback) {
        com.unity3d.services.core.device.Storage storage = Storage.getStorage(string);
        if (storage != null) {
            if (storage.set(string2, object)) {
                webViewCallback.invoke(new Object[]{string2});
                return;
            }
            webViewCallback.error((Enum)StorageError.COULDNT_SET_VALUE, new Object[]{string2});
            return;
        }
        webViewCallback.error((Enum)StorageError.COULDNT_GET_STORAGE, new Object[]{string, string2});
    }

    @WebViewExposed
    public static void set(String string, String string2, String string3, WebViewCallback webViewCallback) {
        Storage.set(string, string2, (Object)string3, webViewCallback);
    }

    @WebViewExposed
    public static void set(String string, String string2, JSONArray jSONArray, WebViewCallback webViewCallback) {
        Storage.set(string, string2, (Object)jSONArray, webViewCallback);
    }

    @WebViewExposed
    public static void set(String string, String string2, JSONObject jSONObject, WebViewCallback webViewCallback) {
        Storage.set(string, string2, (Object)jSONObject, webViewCallback);
    }

    @WebViewExposed
    public static void write(String string, WebViewCallback webViewCallback) {
        com.unity3d.services.core.device.Storage storage = Storage.getStorage(string);
        if (storage != null) {
            if (storage.writeStorage()) {
                webViewCallback.invoke(new Object[]{string});
                return;
            }
            webViewCallback.error((Enum)StorageError.COULDNT_WRITE_STORAGE_TO_CACHE, new Object[]{string});
            return;
        }
        webViewCallback.error((Enum)StorageError.COULDNT_GET_STORAGE, new Object[]{string});
    }
}

