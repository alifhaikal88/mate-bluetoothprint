/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.webkit.WebView
 *  com.safedk.android.internal.partials.MintegralNetworkBridge
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Locale
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  org.json.JSONObject
 */
package com.mbridge.msdk.mbsignalcommon.mraid;

import android.webkit.WebView;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

public final class a {
    public static a a() {
        return a.a;
    }

    private void c(WebView webView, String string2) {
        if (webView != null) {
            try {
                MintegralNetworkBridge.webviewLoadUrl((WebView)webView, (String)string2);
                return;
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    public final void a(WebView webView) {
        this.c(webView, "javascript:window.mraidbridge.fireReadyEvent();");
    }

    public final void a(WebView webView, double d2) {
        Locale locale = Locale.CHINA;
        Object[] arrobject = new Object[]{d2};
        this.c(webView, String.format((Locale)locale, (String)"javascript:window.mraidbridge.audioVolumeChange(%s);", (Object[])arrobject));
    }

    public final void a(WebView webView, float f2, float f3) {
        Locale locale = Locale.CHINA;
        Object[] arrobject = new Object[]{Float.valueOf((float)f2), Float.valueOf((float)f3)};
        this.c(webView, String.format((Locale)locale, (String)"javascript:window.mraidbridge.notifySizeChangeEvent(%.1f, %.1f);", (Object[])arrobject));
    }

    public final void a(WebView webView, float f2, float f3, float f4, float f5) {
        Locale locale = Locale.CHINA;
        Object[] arrobject = new Object[]{Float.valueOf((float)f2), Float.valueOf((float)f3), Float.valueOf((float)f4), Float.valueOf((float)f5)};
        this.c(webView, String.format((Locale)locale, (String)"javascript:window.mraidbridge.setDefaultPosition(%.1f, %.1f, %.1f, %.1f);", (Object[])arrobject));
    }

    public final void a(WebView webView, String string2) {
        this.c(webView, String.format((String)"javascript:window.mraidbridge.nativeCallComplete('%s');", (Object[])new Object[]{string2}));
    }

    public final void a(WebView webView, String string2, String string3) {
        this.c(webView, String.format((String)"javascript:window.mraidbridge.fireErrorEvent('%1s', '%2s');", (Object[])new Object[]{string3, string2}));
    }

    public final void a(WebView webView, Map<String, Object> map) {
        if (map != null) {
            if (map.size() == 0) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                try {
                    jSONObject.put((String)entry.getKey(), entry.getValue());
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
            this.c(webView, String.format((String)"javascript:window.mraidbridge.fireChangeEvent(%s);", (Object[])new Object[]{jSONObject.toString()}));
        }
    }

    public final void b(WebView webView, float f2, float f3) {
        Locale locale = Locale.CHINA;
        Object[] arrobject = new Object[]{Float.valueOf((float)f2), Float.valueOf((float)f3)};
        this.c(webView, String.format((Locale)locale, (String)"javascript:window.mraidbridge.setScreenSize(%.1f, %.1f);", (Object[])arrobject));
    }

    public final void b(WebView webView, float f2, float f3, float f4, float f5) {
        Locale locale = Locale.CHINA;
        Object[] arrobject = new Object[]{Float.valueOf((float)f2), Float.valueOf((float)f3), Float.valueOf((float)f4), Float.valueOf((float)f5)};
        this.c(webView, String.format((Locale)locale, (String)"javascript:window.mraidbridge.setCurrentPosition(%.1f, %.1f, %.1f, %.1f);", (Object[])arrobject));
    }

    public final void b(WebView webView, String string2) {
        this.c(webView, String.format((String)"javascript:window.mraidbridge.setIsViewable(%s);", (Object[])new Object[]{string2}));
    }

    public final void c(WebView webView, float f2, float f3) {
        Locale locale = Locale.CHINA;
        Object[] arrobject = new Object[]{Float.valueOf((float)f2), Float.valueOf((float)f3)};
        this.c(webView, String.format((Locale)locale, (String)"javascript:window.mraidbridge.setMaxSize(%.1f, %.1f);", (Object[])arrobject));
    }

    private static final class a {
        private static final a a = new a();
    }

}

