/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.webview.bridge.IInvocationCallbackInvoker
 *  com.unity3d.services.core.webview.bridge.IWebViewBridge
 *  com.unity3d.services.core.webview.bridge.SharedInstances
 *  com.unity3d.services.core.webview.bridge.WebViewCallback
 *  java.lang.Class
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicInteger
 */
package com.unity3d.services.core.webview.bridge;

import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.webview.bridge.CallbackStatus;
import com.unity3d.services.core.webview.bridge.IInvocationCallbackInvoker;
import com.unity3d.services.core.webview.bridge.IWebViewBridge;
import com.unity3d.services.core.webview.bridge.SharedInstances;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class Invocation {
    private static AtomicInteger _idCount = new AtomicInteger(0);
    private static Map<Integer, Invocation> _invocationSets;
    private IInvocationCallbackInvoker _invocationCallbackInvoker;
    private int _invocationId;
    private ArrayList<ArrayList<Object>> _invocations;
    private ArrayList<ArrayList<Object>> _responses;
    private final IWebViewBridge _webViewBridge;

    public Invocation() {
        this(SharedInstances.INSTANCE.getWebViewAppInvocationCallbackInvoker(), SharedInstances.INSTANCE.getWebViewBridge());
    }

    public Invocation(IInvocationCallbackInvoker iInvocationCallbackInvoker, IWebViewBridge iWebViewBridge) {
        this._invocationCallbackInvoker = iInvocationCallbackInvoker;
        this._webViewBridge = iWebViewBridge;
        this._invocationId = _idCount.getAndIncrement();
        if (_invocationSets == null) {
            _invocationSets = new HashMap();
        }
        _invocationSets.put((Object)this._invocationId, (Object)this);
    }

    public Invocation(IWebViewBridge iWebViewBridge) {
        this(SharedInstances.INSTANCE.getWebViewAppInvocationCallbackInvoker(), iWebViewBridge);
    }

    public static Invocation getInvocationById(int n2) {
        Class<Invocation> class_ = Invocation.class;
        synchronized (Invocation.class) {
            block5 : {
                Map<Integer, Invocation> map = _invocationSets;
                if (map == null) break block5;
                if (!map.containsKey((Object)n2)) break block5;
                Invocation invocation = (Invocation)_invocationSets.get((Object)n2);
                // ** MonitorExit[var4_1] (shouldn't be in output)
                return invocation;
            }
            return null;
            finally {
                // ** MonitorExit[var4_1] (shouldn't be in output)
            }
        }
    }

    public void addInvocation(String string, String string2, Object[] arrobject, WebViewCallback webViewCallback) {
        if (this._invocations == null) {
            this._invocations = new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)string);
        arrayList.add((Object)string2);
        arrayList.add((Object)arrobject);
        arrayList.add((Object)webViewCallback);
        this._invocations.add((Object)arrayList);
    }

    public int getId() {
        return this._invocationId;
    }

    public ArrayList<ArrayList<Object>> getResponses() {
        return this._responses;
    }

    public boolean nextInvocation() {
        ArrayList<ArrayList<Object>> arrayList = this._invocations;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList)this._invocations.remove(0);
            String string = (String)arrayList2.get(0);
            String string2 = (String)arrayList2.get(1);
            Object[] arrobject = (Object[])arrayList2.get(2);
            WebViewCallback webViewCallback = (WebViewCallback)arrayList2.get(3);
            try {
                this._webViewBridge.handleInvocation(string, string2, arrobject, webViewCallback);
                return true;
            }
            catch (Exception exception) {
                Object[] arrobject2 = new Object[]{string, string2, Arrays.toString((Object[])arrobject)};
                DeviceLog.exception(String.format((String)"Error handling invocation %s.%s(%s)", (Object[])arrobject2), exception);
                return true;
            }
        }
        return false;
    }

    public void sendInvocationCallback() {
        _invocationSets.remove((Object)this.getId());
        this._invocationCallbackInvoker.invokeCallback(this);
    }

    public /* varargs */ void setInvocationResponse(CallbackStatus callbackStatus, Enum enum_, Object ... arrobject) {
        if (this._responses == null) {
            this._responses = new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)callbackStatus);
        arrayList.add((Object)enum_);
        arrayList.add((Object)arrobject);
        this._responses.add((Object)arrayList);
    }
}

