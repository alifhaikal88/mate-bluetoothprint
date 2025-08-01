/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.net.Uri
 *  android.net.http.SslError
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Message
 *  android.view.KeyEvent
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnLayoutChangeListener
 *  android.webkit.ClientCertRequest
 *  android.webkit.ConsoleMessage
 *  android.webkit.DownloadListener
 *  android.webkit.GeolocationPermissions
 *  android.webkit.GeolocationPermissions$Callback
 *  android.webkit.HttpAuthHandler
 *  android.webkit.JsPromptResult
 *  android.webkit.JsResult
 *  android.webkit.PermissionRequest
 *  android.webkit.RenderProcessGoneDetail
 *  android.webkit.SslErrorHandler
 *  android.webkit.ValueCallback
 *  android.webkit.WebChromeClient
 *  android.webkit.WebChromeClient$CustomViewCallback
 *  android.webkit.WebChromeClient$FileChooserParams
 *  android.webkit.WebResourceError
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebSettings
 *  android.webkit.WebSettings$PluginState
 *  android.webkit.WebSettings$RenderPriority
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.internal.partials.UnityAdsNetworkBridge
 *  com.safedk.android.utils.Logger
 *  java.lang.Boolean
 *  java.lang.Byte
 *  java.lang.CharSequence
 *  java.lang.Character
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.Double
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.NoSuchMethodException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.Short
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Void
 *  java.lang.reflect.Method
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.unity3d.services.ads.webplayer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Message;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ClientCertRequest;
import android.webkit.ConsoleMessage;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.HttpAuthHandler;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.UnityAdsNetworkBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.services.ads.webplayer.WebPlayerBridgeInterface;
import com.unity3d.services.ads.webplayer.WebPlayerEvent;
import com.unity3d.services.ads.webplayer.WebPlayerEventBridge;
import com.unity3d.services.ads.webplayer.WebPlayerViewCache;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.misc.ViewUtilities;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class WebPlayerView
extends WebView {
    private Map<String, String> _erroredSettings;
    private Method _evaluateJavascript = null;
    private JSONObject _eventSettings;
    private Runnable _unsubscribeLayoutChange = null;
    private String viewId;

    public WebPlayerView(Context context, String string2, JSONObject jSONObject, JSONObject jSONObject2) {
        super(context);
        this.viewId = string2;
        WebSettings webSettings = this.getSettings();
        if (Build.VERSION.SDK_INT >= 16) {
            webSettings.setAllowFileAccessFromFileURLs(false);
            webSettings.setAllowUniversalAccessFromFileURLs(false);
        }
        if (Build.VERSION.SDK_INT >= 19) {
            try {
                this._evaluateJavascript = WebView.class.getMethod("evaluateJavascript", new Class[]{String.class, ValueCallback.class});
            }
            catch (NoSuchMethodException noSuchMethodException) {
                DeviceLog.exception("Method evaluateJavascript not found", (Exception)((Object)noSuchMethodException));
                this._evaluateJavascript = null;
            }
        }
        webSettings.setCacheMode(2);
        webSettings.setDatabaseEnabled(false);
        webSettings.setDomStorageEnabled(false);
        webSettings.setGeolocationEnabled(false);
        webSettings.setJavaScriptEnabled(true);
        webSettings.setLoadsImagesAutomatically(true);
        webSettings.setPluginState(WebSettings.PluginState.OFF);
        webSettings.setRenderPriority(WebSettings.RenderPriority.NORMAL);
        webSettings.setSaveFormData(false);
        webSettings.setSavePassword(false);
        this.setHorizontalScrollBarEnabled(false);
        this.setVerticalScrollBarEnabled(false);
        this.setInitialScale(0);
        this.setBackgroundColor(0);
        ViewUtilities.setBackground((View)this, (Drawable)new ColorDrawable(0));
        this.setBackgroundResource(0);
        this.setSettings(jSONObject, jSONObject2);
        this.setWebViewClient((WebViewClient)new WebPlayerClient());
        this.setWebChromeClient((WebChromeClient)new WebPlayerChromeClient());
        this.setDownloadListener((DownloadListener)new WebPlayerDownloadListener());
        this.addJavascriptInterface((Object)new WebPlayerBridgeInterface(string2), "webplayerbridge");
        WebPlayerViewCache.getInstance().addWebPlayer(string2, this);
        this.subscribeOnLayoutChange();
    }

    private void addErroredSetting(String string2, String string3) {
        if (this._erroredSettings == null) {
            this._erroredSettings = new HashMap();
        }
        this._erroredSettings.put((Object)string2, (Object)string3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private <T> T getReturnValue(String string2, Class<T> class_, T t2) {
        Object object;
        JSONObject jSONObject = this._eventSettings;
        if (jSONObject == null) return t2;
        try {
            if (!jSONObject.has(string2) || !this._eventSettings.getJSONObject(string2).has("returnValue")) return t2;
            object = class_.cast(this._eventSettings.getJSONObject(string2).get("returnValue"));
        }
        catch (Exception exception) {
            DeviceLog.exception("Error getting default return value", exception);
        }
        return (T)object;
        return t2;
    }

    private Class<?>[] getTypes(JSONArray jSONArray) throws JSONException, ClassNotFoundException {
        if (jSONArray == null) {
            return null;
        }
        Class[] arrclass = new Class[jSONArray.length()];
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                if (jSONArray.get(i2) instanceof JSONObject) {
                    Class class_ = Class.forName((String)((JSONObject)jSONArray.get(i2)).getString("className"));
                    if (class_ == null) continue;
                    arrclass[i2] = class_;
                    continue;
                }
                arrclass[i2] = this.getPrimitiveClass(jSONArray.get(i2).getClass());
            }
        }
        return arrclass;
    }

    private Object[] getValues(JSONArray jSONArray) throws JSONException, ClassNotFoundException, NoSuchMethodException {
        if (jSONArray == null) {
            return null;
        }
        Object[] arrobject = new Object[jSONArray.length()];
        Object[] arrobject2 = new Object[jSONArray.length()];
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            if (jSONArray.get(i2) instanceof JSONObject) {
                Class class_;
                JSONObject jSONObject = (JSONObject)jSONArray.get(i2);
                Object object = jSONObject.get("value");
                String string2 = jSONObject.getString("type");
                String string3 = jSONObject.has("className") ? jSONObject.getString("className") : null;
                if (string3 == null || !string2.equals((Object)"Enum") || (class_ = Class.forName((String)string3)) == null) continue;
                arrobject2[i2] = Enum.valueOf((Class)class_, (String)((String)object));
                continue;
            }
            arrobject2[i2] = jSONArray.get(i2);
        }
        if (jSONArray != null) {
            System.arraycopy((Object)arrobject2, (int)0, (Object)arrobject, (int)0, (int)jSONArray.length());
        }
        return arrobject;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean hasReturnValue(String string2) {
        JSONObject jSONObject = this._eventSettings;
        if (jSONObject == null) return false;
        try {
            boolean bl;
            if (!jSONObject.has(string2) || !(bl = this._eventSettings.getJSONObject(string2).has("returnValue"))) return false;
            return true;
        }
        catch (Exception exception) {
            DeviceLog.exception("Error getting default return value", exception);
        }
        return false;
    }

    private Object setTargetSettings(Object object, JSONObject jSONObject) {
        if (jSONObject != null) {
            Iterator iterator = jSONObject.keys();
            while (iterator.hasNext()) {
                String string2 = (String)iterator.next();
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray(string2);
                    Class<?>[] arrclass = this.getTypes(jSONArray);
                    object.getClass().getMethod(string2, arrclass).invoke(object, this.getValues(jSONArray));
                }
                catch (Exception exception) {
                    this.addErroredSetting(string2, exception.getMessage());
                    DeviceLog.exception("Setting errored", exception);
                }
            }
        }
        return object;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean shouldCallSuper(String string2) {
        JSONObject jSONObject = this._eventSettings;
        if (jSONObject == null) return true;
        try {
            if (!jSONObject.has(string2)) return true;
            if (!this._eventSettings.getJSONObject(string2).has("callSuper")) return true;
            return this._eventSettings.getJSONObject(string2).getBoolean("callSuper");
        }
        catch (Exception exception) {
            DeviceLog.exception("Error getting super call status", exception);
        }
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean shouldSendEvent(String string2) {
        JSONObject jSONObject = this._eventSettings;
        if (jSONObject == null) return false;
        try {
            if (!jSONObject.has(string2)) return false;
            if (!this._eventSettings.getJSONObject(string2).has("sendEvent")) return false;
            return this._eventSettings.getJSONObject(string2).getBoolean("sendEvent");
        }
        catch (Exception exception) {
            DeviceLog.exception("Error getting send event status", exception);
        }
        return false;
    }

    private void subscribeOnLayoutChange() {
        Runnable runnable = this._unsubscribeLayoutChange;
        if (runnable != null) {
            runnable.run();
        }
        if (Build.VERSION.SDK_INT >= 11) {
            final View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener(){

                public void onLayoutChange(View view, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
                    WebPlayerView.this.onLayoutChange();
                }
            };
            this.addOnLayoutChangeListener(onLayoutChangeListener);
            this._unsubscribeLayoutChange = new Runnable(){

                public void run() {
                    WebPlayerView.this.removeOnLayoutChangeListener(onLayoutChangeListener);
                }
            };
        }
    }

    public void destroy() {
        super.destroy();
        WebPlayerViewCache.getInstance().removeWebPlayer(this.viewId);
        Runnable runnable = this._unsubscribeLayoutChange;
        if (runnable != null) {
            runnable.run();
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.webViewOnTouch((String)"com.unity3d.ads", (WebView)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public Map<String, String> getErroredSettings() {
        return this._erroredSettings;
    }

    public Class<?> getPrimitiveClass(Class<?> class_) {
        String string2 = class_.getName();
        if (string2.equals((Object)"java.lang.Byte")) {
            return Byte.TYPE;
        }
        if (string2.equals((Object)"java.lang.Short")) {
            return Short.TYPE;
        }
        if (string2.equals((Object)"java.lang.Integer")) {
            return Integer.TYPE;
        }
        if (string2.equals((Object)"java.lang.Long")) {
            return Long.TYPE;
        }
        if (string2.equals((Object)"java.lang.Character")) {
            return Character.TYPE;
        }
        if (string2.equals((Object)"java.lang.Float")) {
            return Float.TYPE;
        }
        if (string2.equals((Object)"java.lang.Double")) {
            return Double.TYPE;
        }
        if (string2.equals((Object)"java.lang.Boolean")) {
            return Boolean.TYPE;
        }
        if (string2.equals((Object)"java.lang.Void")) {
            class_ = Void.TYPE;
        }
        return class_;
    }

    public void invokeJavascript(String string2) {
        Utilities.runOnUiThread(new JavaScriptInvocation(string2, this));
    }

    public void onLayoutChange() {
        int[] arrn = new int[2];
        this.getLocationOnScreen(arrn);
        int n2 = arrn[0];
        int n3 = arrn[1];
        int n4 = this.getWidth();
        int n5 = this.getHeight();
        float f2 = Build.VERSION.SDK_INT >= 11 ? this.getAlpha() : 1.0f;
        WebPlayerEventBridge.sendFrameUpdate(this.viewId, n2, n3, n4, n5, f2);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    protected void onSizeChanged(int n2, int n3, int n4, int n5) {
        super.onSizeChanged(n2, n3, n4, n5);
        this.onLayoutChange();
    }

    public void sendEvent(JSONArray jSONArray) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("javascript:window.nativebridge.receiveEvent(");
        stringBuilder.append(jSONArray.toString());
        stringBuilder.append(")");
        this.invokeJavascript(stringBuilder.toString());
    }

    public void setEventSettings(JSONObject jSONObject) {
        this._eventSettings = jSONObject;
    }

    public void setSettings(JSONObject jSONObject, JSONObject jSONObject2) {
        Map<String, String> map = this._erroredSettings;
        if (map != null) {
            map.clear();
        }
        this.setTargetSettings((Object)this.getSettings(), jSONObject);
        this.setTargetSettings((Object)this, jSONObject2);
    }

    private class JavaScriptInvocation
    implements Runnable {
        private String _jsString = null;
        private WebView _webView = null;

        public JavaScriptInvocation(String string2, WebView webView) {
            this._jsString = string2;
            this._webView = webView;
        }

        public void run() {
            if (this._jsString != null) {
                try {
                    if (Build.VERSION.SDK_INT >= 19) {
                        Method method = WebPlayerView.this._evaluateJavascript;
                        WebView webView = this._webView;
                        Object[] arrobject = new Object[]{this._jsString, null};
                        method.invoke((Object)webView, arrobject);
                        return;
                    }
                    UnityAdsNetworkBridge.webviewLoadUrl((WebView)WebPlayerView.this, (String)this._jsString);
                    return;
                }
                catch (Exception exception) {
                    DeviceLog.exception("Error while processing JavaScriptString", exception);
                    return;
                }
            }
            DeviceLog.error("Could not process JavaScript, the string is NULL");
        }
    }

    private class WebPlayerChromeClient
    extends WebChromeClient {
        private WebPlayerChromeClient() {
        }

        public void onCloseWindow(WebView webView) {
            if (WebPlayerView.this.shouldCallSuper("onCloseWindow")) {
                super.onCloseWindow(webView);
            }
            if (WebPlayerView.this.shouldSendEvent("onCloseWindow")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.CLOSE_WINDOW;
                Object[] arrobject = new Object[]{WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            Boolean bl = false;
            if (WebPlayerView.this.shouldCallSuper("onConsoleMessage")) {
                bl = super.onConsoleMessage(consoleMessage);
            }
            if (WebPlayerView.this.shouldSendEvent("onConsoleMessage")) {
                String string2 = consoleMessage != null ? consoleMessage.message() : "";
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.CONSOLE_MESSAGE;
                Object[] arrobject = new Object[]{string2, WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
            if (WebPlayerView.this.hasReturnValue("onConsoleMessage")) {
                bl = (Boolean)WebPlayerView.this.getReturnValue("onConsoleMessage", Boolean.class, true);
            }
            return bl;
        }

        public boolean onCreateWindow(WebView webView, boolean bl, boolean bl2, Message message) {
            Boolean bl3 = false;
            Boolean bl4 = WebPlayerView.this.shouldCallSuper("onCreateWindow") ? Boolean.valueOf((boolean)super.onCreateWindow(webView, bl, bl2, message)) : bl3;
            if (WebPlayerView.this.shouldSendEvent("onCreateWindow")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.CREATE_WINDOW;
                Object[] arrobject = new Object[]{bl, bl2, message, WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
            if (WebPlayerView.this.hasReturnValue("onCreateWindow")) {
                bl4 = (Boolean)WebPlayerView.this.getReturnValue("onCreateWindow", Boolean.class, (Object)bl3);
            }
            return bl4;
        }

        public void onGeolocationPermissionsShowPrompt(String string2, GeolocationPermissions.Callback callback) {
            if (WebPlayerView.this.shouldCallSuper("onGeolocationPermissionsShowPrompt")) {
                super.onGeolocationPermissionsShowPrompt(string2, callback);
            }
            if (WebPlayerView.this.shouldSendEvent("onGeolocationPermissionsShowPrompt")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.GEOLOCATION_PERMISSIONS_SHOW;
                Object[] arrobject = new Object[]{string2, WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public void onHideCustomView() {
            if (WebPlayerView.this.shouldCallSuper("onHideCustomView")) {
                super.onHideCustomView();
            }
            if (WebPlayerView.this.shouldSendEvent("onHideCustomView")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.HIDE_CUSTOM_VIEW;
                Object[] arrobject = new Object[]{WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public boolean onJsAlert(WebView webView, String string2, String string3, JsResult jsResult) {
            Boolean bl = false;
            if (WebPlayerView.this.shouldCallSuper("onJsAlert")) {
                bl = super.onJsAlert(webView, string2, string3, jsResult);
            }
            if (WebPlayerView.this.shouldSendEvent("onJsAlert")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.JS_ALERT;
                Object[] arrobject = new Object[]{string2, string3, jsResult, WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
            if (WebPlayerView.this.hasReturnValue("onJsAlert")) {
                bl = (Boolean)WebPlayerView.this.getReturnValue("onJsAlert", Boolean.class, true);
            }
            return bl;
        }

        public boolean onJsConfirm(WebView webView, String string2, String string3, JsResult jsResult) {
            Boolean bl = false;
            if (WebPlayerView.this.shouldCallSuper("onJsConfirm")) {
                bl = super.onJsConfirm(webView, string2, string3, jsResult);
            }
            if (WebPlayerView.this.shouldSendEvent("onJsConfirm")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.JS_CONFIRM;
                Object[] arrobject = new Object[]{string2, string3, WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
            if (WebPlayerView.this.hasReturnValue("onJsConfirm")) {
                bl = (Boolean)WebPlayerView.this.getReturnValue("onJsConfirm", Boolean.class, true);
            }
            return bl;
        }

        public boolean onJsPrompt(WebView webView, String string2, String string3, String string4, JsPromptResult jsPromptResult) {
            Boolean bl = false;
            if (WebPlayerView.this.shouldCallSuper("onJsPrompt")) {
                bl = super.onJsPrompt(webView, string2, string3, string4, jsPromptResult);
            }
            if (WebPlayerView.this.shouldSendEvent("onJsPrompt")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.JS_PROMPT;
                Object[] arrobject = new Object[]{string2, string3, string4, WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
            if (WebPlayerView.this.hasReturnValue("onJsPrompt")) {
                bl = (Boolean)WebPlayerView.this.getReturnValue("onJsPrompt", Boolean.class, true);
            }
            return bl;
        }

        public void onPermissionRequest(PermissionRequest permissionRequest) {
            if (WebPlayerView.this.shouldCallSuper("onPermissionRequest")) {
                super.onPermissionRequest(permissionRequest);
            }
            if (WebPlayerView.this.shouldSendEvent("onPermissionRequest")) {
                String string2 = permissionRequest != null && permissionRequest.getOrigin() != null ? permissionRequest.getOrigin().toString() : "";
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.PERMISSION_REQUEST;
                Object[] arrobject = new Object[]{string2, WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public void onProgressChanged(WebView webView, int n2) {
            if (WebPlayerView.this.shouldCallSuper("onProgressChanged")) {
                super.onProgressChanged(webView, n2);
            }
            if (WebPlayerView.this.shouldSendEvent("onProgressChanged")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.PROGRESS_CHANGED;
                Object[] arrobject = new Object[]{n2, WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public void onReceivedIcon(WebView webView, Bitmap bitmap) {
            if (WebPlayerView.this.shouldCallSuper("onReceivedIcon")) {
                super.onReceivedIcon(webView, bitmap);
            }
            if (WebPlayerView.this.shouldSendEvent("onReceivedIcon")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.RECEIVED_ICON;
                Object[] arrobject = new Object[]{WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public void onReceivedTitle(WebView webView, String string2) {
            if (WebPlayerView.this.shouldCallSuper("onReceivedTitle")) {
                super.onReceivedTitle(webView, string2);
            }
            if (WebPlayerView.this.shouldSendEvent("onReceivedTitle")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.RECEIVED_TITLE;
                Object[] arrobject = new Object[]{string2, WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public void onReceivedTouchIconUrl(WebView webView, String string2, boolean bl) {
            if (WebPlayerView.this.shouldCallSuper("onReceivedTouchIconUrl")) {
                super.onReceivedTouchIconUrl(webView, string2, bl);
            }
            if (WebPlayerView.this.shouldSendEvent("onReceivedTouchIconUrl")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.RECEIVED_TOUCH_ICON_URL;
                Object[] arrobject = new Object[]{string2, bl, WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public void onRequestFocus(WebView webView) {
            if (WebPlayerView.this.shouldCallSuper("onRequestFocus")) {
                super.onRequestFocus(webView);
            }
            if (WebPlayerView.this.shouldSendEvent("onRequestFocus")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.REQUEST_FOCUS;
                Object[] arrobject = new Object[]{WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            if (WebPlayerView.this.shouldCallSuper("onShowCustomView")) {
                super.onShowCustomView(view, customViewCallback);
            }
            if (WebPlayerView.this.shouldSendEvent("onShowCustomView")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.SHOW_CUSTOM_VIEW;
                Object[] arrobject = new Object[]{WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            Boolean bl = false;
            if (WebPlayerView.this.shouldCallSuper("onShowFileChooser")) {
                bl = super.onShowFileChooser(webView, valueCallback, fileChooserParams);
            }
            if (WebPlayerView.this.shouldSendEvent("onShowFileChooser")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.SHOW_FILE_CHOOSER;
                Object[] arrobject = new Object[]{WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
            if (WebPlayerView.this.hasReturnValue("onShowFileChooser") && (bl = (Boolean)WebPlayerView.this.getReturnValue("onShowFileChooser", Boolean.class, true)).booleanValue()) {
                valueCallback.onReceiveValue(null);
            }
            return bl;
        }
    }

    private class WebPlayerClient
    extends WebViewClient {
        private WebPlayerClient() {
        }

        public void onFormResubmission(WebView webView, Message message, Message message2) {
            if (WebPlayerView.this.shouldCallSuper("onFormResubmission")) {
                super.onFormResubmission(webView, message, message2);
            }
            if (WebPlayerView.this.shouldSendEvent("onFormResubmission")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.FORM_RESUBMISSION;
                Object[] arrobject = new Object[]{WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public void onLoadResource(WebView webView, String string2) {
            Logger.d((String)"UnityAds|SafeDK: Execution> Lcom/unity3d/services/ads/webplayer/WebPlayerView$WebPlayerClient;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onResourceLoaded((String)"com.unity3d.ads", (WebView)webView, (String)string2);
            this.safedk_WebPlayerView$WebPlayerClient_onLoadResource_c4fe3602f021c627f8c57c5e2adbd3a7(webView, string2);
        }

        public void onPageCommitVisible(WebView webView, String string2) {
            if (WebPlayerView.this.shouldCallSuper("onPageCommitVisible")) {
                super.onPageCommitVisible(webView, string2);
            }
            if (WebPlayerView.this.shouldSendEvent("onPageCommitVisible")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.PAGE_COMMIT_VISIBLE;
                Object[] arrobject = new Object[]{string2, WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public void onPageFinished(WebView webView, String string2) {
            Logger.d((String)"UnityAds|SafeDK: Execution> Lcom/unity3d/services/ads/webplayer/WebPlayerView$WebPlayerClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished((String)"com.unity3d.ads", (WebView)webView, (String)string2);
            this.safedk_WebPlayerView$WebPlayerClient_onPageFinished_c59735a76fabe1c64458e189501a2757(webView, string2);
        }

        public void onPageStarted(WebView webView, String string2, Bitmap bitmap) {
            if (WebPlayerView.this.shouldCallSuper("onPageStarted")) {
                super.onPageStarted(webView, string2, bitmap);
            }
            if (WebPlayerView.this.shouldSendEvent("onPageStarted")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.PAGE_STARTED;
                Object[] arrobject = new Object[]{string2, WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
            if (WebPlayerView.this.shouldCallSuper("onReceivedClientCertRequest")) {
                super.onReceivedClientCertRequest(webView, clientCertRequest);
            }
            if (WebPlayerView.this.shouldSendEvent("onReceivedClientCertRequest")) {
                String string2;
                int n2;
                if (clientCertRequest != null) {
                    string2 = clientCertRequest.getHost();
                    n2 = clientCertRequest.getPort();
                } else {
                    string2 = "";
                    n2 = -1;
                }
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.CLIENT_CERT_REQUEST;
                Object[] arrobject = new Object[]{string2, n2, WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public void onReceivedError(WebView webView, int n2, String string2, String string3) {
            if (WebPlayerView.this.shouldCallSuper("onReceivedError")) {
                super.onReceivedError(webView, n2, string2, string3);
            }
            if (WebPlayerView.this.shouldSendEvent("onReceivedError")) {
                WebPlayerEventBridge.error(WebPlayerView.this.viewId, string3, string2);
            }
        }

        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            if (WebPlayerView.this.shouldCallSuper("onReceivedError")) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
            }
            if (WebPlayerView.this.shouldSendEvent("onReceivedError")) {
                String string2 = "";
                String string3 = webResourceError != null && webResourceError.getDescription() != null ? webResourceError.getDescription().toString() : string2;
                if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                    string2 = webResourceRequest.getUrl().toString();
                }
                WebPlayerEventBridge.error(WebPlayerView.this.viewId, string2, string3);
            }
        }

        public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String string2, String string3) {
            if (WebPlayerView.this.shouldCallSuper("onReceivedHttpAuthRequest")) {
                super.onReceivedHttpAuthRequest(webView, httpAuthHandler, string2, string3);
            }
            if (WebPlayerView.this.shouldSendEvent("onReceivedHttpAuthRequest")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.HTTP_AUTH_REQUEST;
                Object[] arrobject = new Object[]{string2, string3, WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            if (WebPlayerView.this.shouldCallSuper("onReceivedHttpError")) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }
            if (WebPlayerView.this.shouldSendEvent("onReceivedHttpError")) {
                String string2 = "";
                String string3 = webResourceRequest != null && webResourceRequest.getUrl() != null ? webResourceRequest.getUrl().toString() : string2;
                int n2 = -1;
                if (webResourceResponse != null) {
                    n2 = webResourceResponse.getStatusCode();
                    string2 = webResourceResponse.getReasonPhrase();
                }
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.HTTP_ERROR;
                Object[] arrobject = new Object[]{string3, string2, n2, WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public void onReceivedLoginRequest(WebView webView, String string2, String string3, String string4) {
            if (WebPlayerView.this.shouldCallSuper("onReceivedLoginRequest")) {
                super.onReceivedLoginRequest(webView, string2, string3, string4);
            }
            if (WebPlayerView.this.shouldSendEvent("onReceivedLoginRequest")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.LOGIN_REQUEST;
                Object[] arrobject = new Object[]{string2, string3, string4, WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            if (sslError != null) {
                Object[] arrobject = new Object[]{sslError.getUrl(), sslError.toString()};
                DeviceLog.error("Received SSL error for '%s': %s", arrobject);
            } else {
                DeviceLog.error("Received unknown SSL error: SslError was null");
            }
            if (WebPlayerView.this.shouldSendEvent("onReceivedSslError")) {
                String string2 = sslError != null ? sslError.getUrl() : "";
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.SSL_ERROR;
                Object[] arrobject = new Object[]{string2, WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public boolean onRenderProcessGone(final WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Utilities.runOnUiThread(new Runnable(){

                public void run() {
                    ViewUtilities.removeViewFromParent((View)webView);
                    webView.destroy();
                }
            });
            String string2 = WebPlayerView.this.viewId;
            String string3 = WebPlayerView.this.getUrl();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("UnityAds Sdk WebPlayer onRenderProcessGone : ");
            stringBuilder.append(renderProcessGoneDetail.toString());
            WebPlayerEventBridge.error(string2, string3, stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UnityAds Sdk WebPlayer onRenderProcessGone : ");
            stringBuilder2.append(renderProcessGoneDetail.toString());
            DeviceLog.error(stringBuilder2.toString());
            return true;
        }

        public void onScaleChanged(WebView webView, float f2, float f3) {
            if (WebPlayerView.this.shouldCallSuper("onScaleChanged")) {
                super.onScaleChanged(webView, f2, f3);
            }
            if (WebPlayerView.this.shouldSendEvent("onScaleChanged")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.SCALE_CHANGED;
                Object[] arrobject = new Object[]{Float.valueOf((float)f2), Float.valueOf((float)f3), WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
            if (WebPlayerView.this.shouldCallSuper("onUnhandledKeyEvent")) {
                super.onUnhandledKeyEvent(webView, keyEvent);
            }
            if (WebPlayerView.this.shouldSendEvent("onUnhandledKeyEvent")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.UNHANDLED_KEY_EVENT;
                Object[] arrobject = new Object[]{keyEvent.getKeyCode(), keyEvent.getAction(), WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public void safedk_WebPlayerView$WebPlayerClient_onLoadResource_c4fe3602f021c627f8c57c5e2adbd3a7(WebView webView, String string2) {
            if (WebPlayerView.this.shouldCallSuper("onLoadResource")) {
                super.onLoadResource(webView, string2);
            }
            if (WebPlayerView.this.shouldSendEvent("onLoadResource")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.LOAD_RESOUCE;
                Object[] arrobject = new Object[]{string2, WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public void safedk_WebPlayerView$WebPlayerClient_onPageFinished_c59735a76fabe1c64458e189501a2757(WebView webView, String string2) {
            if (WebPlayerView.this.shouldCallSuper("onPageFinished")) {
                super.onPageFinished(webView, string2);
            }
            if (WebPlayerView.this.shouldSendEvent("onPageFinished")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.PAGE_FINISHED;
                Object[] arrobject = new Object[]{string2, WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }

        public WebResourceResponse safedk_WebPlayerView$WebPlayerClient_shouldInterceptRequest_539503f2798469eea07660120840200b(WebView webView, WebResourceRequest webResourceRequest) {
            WebResourceResponse webResourceResponse = WebPlayerView.this.shouldCallSuper("shouldInterceptRequest") ? super.shouldInterceptRequest(webView, webResourceRequest) : null;
            if (WebPlayerView.this.shouldSendEvent("shouldInterceptRequest")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.SHOULD_INTERCEPT_REQUEST;
                Object[] arrobject = new Object[]{webResourceRequest.getUrl().toString(), WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
            return webResourceResponse;
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            Logger.d((String)"UnityAds|SafeDK: Execution> Lcom/unity3d/services/ads/webplayer/WebPlayerView$WebPlayerClient;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.unity3d.ads", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)this.safedk_WebPlayerView$WebPlayerClient_shouldInterceptRequest_539503f2798469eea07660120840200b(webView, webResourceRequest));
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
            return CreativeInfoManager.onWebViewResponse((String)"com.unity3d.ads", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
        }

        public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
            Boolean bl = false;
            if (WebPlayerView.this.shouldCallSuper("shouldOverrideKeyEvent")) {
                bl = super.shouldOverrideKeyEvent(webView, keyEvent);
            }
            if (WebPlayerView.this.shouldSendEvent("shouldOverrideKeyEvent")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.SHOULD_OVERRIDE_KEY_EVENT;
                Object[] arrobject = new Object[]{keyEvent.getKeyCode(), keyEvent.getAction(), WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
            if (WebPlayerView.this.hasReturnValue("shouldOverrideKeyEvent")) {
                bl = (Boolean)WebPlayerView.this.getReturnValue("shouldOverrideKeyEvent", Boolean.class, true);
            }
            return bl;
        }

        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            Boolean bl = false;
            if (WebPlayerView.this.shouldCallSuper("shouldOverrideUrlLoading")) {
                bl = super.shouldOverrideUrlLoading(webView, webResourceRequest);
            }
            if (WebPlayerView.this.shouldSendEvent("shouldOverrideUrlLoading")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.SHOULD_OVERRIDE_URL_LOADING;
                Object[] arrobject = new Object[]{webResourceRequest.getUrl().toString(), webResourceRequest.getMethod(), WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
            if (WebPlayerView.this.hasReturnValue("shouldOverrideUrlLoading")) {
                bl = (Boolean)WebPlayerView.this.getReturnValue("shouldOverrideUrlLoading", Boolean.class, true);
            }
            return bl;
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String string2) {
            Boolean bl = false;
            if (WebPlayerView.this.shouldCallSuper("shouldOverrideUrlLoading")) {
                bl = super.shouldOverrideUrlLoading(webView, string2);
            }
            if (WebPlayerView.this.shouldSendEvent("shouldOverrideUrlLoading")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.SHOULD_OVERRIDE_URL_LOADING;
                Object[] arrobject = new Object[]{string2, WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
            if (WebPlayerView.this.hasReturnValue("shouldOverrideUrlLoading")) {
                bl = (Boolean)WebPlayerView.this.getReturnValue("shouldOverrideUrlLoading", Boolean.class, true);
            }
            return bl;
        }

    }

    private class WebPlayerDownloadListener
    implements DownloadListener {
        private WebPlayerDownloadListener() {
        }

        public void onDownloadStart(String string2, String string3, String string4, String string5, long l2) {
            if (WebPlayerView.this.shouldSendEvent("onDownloadStart")) {
                WebViewApp webViewApp = WebViewApp.getCurrentApp();
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
                WebPlayerEvent webPlayerEvent = WebPlayerEvent.DOWNLOAD_START;
                Object[] arrobject = new Object[]{string2, string3, string4, string5, l2, WebPlayerView.this.viewId};
                webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
            }
        }
    }

}

