/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  com.unity3d.services.core.request.IWebRequestListener
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.net.MalformedURLException
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 */
package com.unity3d.services.core.request;

import android.os.Bundle;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.request.IWebRequestListener;
import com.unity3d.services.core.request.WebRequest;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class WebRequestRunnable
implements Runnable {
    private final String _body;
    private boolean _canceled = false;
    private final int _connectTimeout;
    private WebRequest _currentRequest;
    private final Map<String, List<String>> _headers;
    private final IWebRequestListener _listener;
    private final int _readTimeout;
    private final String _type;
    private final String _url;

    public WebRequestRunnable(String string, String string2, String string3, int n2, int n3, Map<String, List<String>> map, IWebRequestListener iWebRequestListener) {
        this._url = string;
        this._type = string2;
        this._body = string3;
        this._connectTimeout = n2;
        this._readTimeout = n3;
        this._headers = map;
        this._listener = iWebRequestListener;
    }

    private Map<String, List<String>> getResponseHeaders(Bundle bundle) {
        HashMap hashMap;
        if (bundle.size() > 0) {
            hashMap = new HashMap();
            for (String string : bundle.keySet()) {
                Object[] arrobject = bundle.getStringArray(string);
                if (arrobject == null) continue;
                hashMap.put((Object)string, (Object)new ArrayList((Collection)Arrays.asList((Object[])arrobject)));
            }
        } else {
            hashMap = null;
        }
        return hashMap;
    }

    private void makeRequest(String string, String string2, Map<String, List<String>> map, String string3, int n2, int n3) throws MalformedURLException {
        String string4;
        WebRequest webRequest;
        if (this._canceled) {
            return;
        }
        this._currentRequest = webRequest = new WebRequest(string, string2, map, n2, n3);
        if (string3 != null) {
            webRequest.setBody(string3);
        }
        try {
            string4 = this._currentRequest.makeRequest();
        }
        catch (Exception exception) {
            DeviceLog.exception("Error completing request", exception);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName());
            stringBuilder.append(": ");
            stringBuilder.append(exception.getMessage());
            this.onFailed(stringBuilder.toString());
            return;
        }
        if (this._currentRequest.isCanceled()) {
            return;
        }
        Bundle bundle = new Bundle();
        for (String string5 : this._currentRequest.getResponseHeaders().keySet()) {
            if (string5 == null || string5.contentEquals((CharSequence)"null")) continue;
            String[] arrstring = new String[((List)this._currentRequest.getResponseHeaders().get((Object)string5)).size()];
            for (int i2 = 0; i2 < ((List)this._currentRequest.getResponseHeaders().get((Object)string5)).size(); ++i2) {
                arrstring[i2] = (String)((List)this._currentRequest.getResponseHeaders().get((Object)string5)).get(i2);
            }
            bundle.putStringArray(string5, arrstring);
        }
        if (this._currentRequest.isCanceled()) {
            return;
        }
        this.onSucceed(string4, this._currentRequest.getResponseCode(), this.getResponseHeaders(bundle));
        return;
    }

    private void onFailed(String string) {
        this._listener.onFailed(this._url, string);
    }

    private void onSucceed(String string, int n2, Map<String, List<String>> map) {
        this._listener.onComplete(this._url, string, n2, map);
    }

    public void run() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Handling request message: ");
        stringBuilder.append(this._url);
        stringBuilder.append(" type=");
        stringBuilder.append(this._type);
        DeviceLog.debug(stringBuilder.toString());
        try {
            this.makeRequest(this._url, this._type, this._headers, this._body, this._connectTimeout, this._readTimeout);
            return;
        }
        catch (MalformedURLException malformedURLException) {
            DeviceLog.exception("Malformed URL", (Exception)((Object)malformedURLException));
            this.onFailed("Malformed URL");
            return;
        }
    }

    public void setCancelStatus(boolean bl) {
        WebRequest webRequest;
        this._canceled = bl;
        if (bl && (webRequest = this._currentRequest) != null) {
            webRequest.cancel();
        }
    }
}

