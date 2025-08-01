/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.util.Base64
 *  android.webkit.WebView
 *  com.mbridge.msdk.mbsignalcommon.communication.b
 *  com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.mbridge.msdk.mbsignalcommon.communication;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.mbsignalcommon.communication.b;
import com.mbridge.msdk.mbsignalcommon.communication.c;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.g;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class a
implements c {
    public static final String a = "a";

    @Override
    public void a(Object object, String string) {
        String string2 = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("init: ");
        stringBuilder.append(string);
        aa.a(string2, stringBuilder.toString());
    }

    @Override
    public void b(Object object, String string) {
        String string2 = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("click: ");
        stringBuilder.append(string);
        aa.a(string2, stringBuilder.toString());
    }

    @Override
    public void c(Object object, String string) {
        String string2 = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("readyStatus: ");
        stringBuilder.append(string);
        aa.a(string2, stringBuilder.toString());
    }

    @Override
    public void d(Object object, String string) {
        String string2 = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("toggleCloseBtn: ");
        stringBuilder.append(string);
        aa.a(string2, stringBuilder.toString());
    }

    @Override
    public void e(Object object, String string) {
        String string2 = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("triggerCloseBtn: ");
        stringBuilder.append(string);
        aa.a(string2, stringBuilder.toString());
    }

    @Override
    public void f(Object object, String string) {
        try {
            if (object instanceof com.mbridge.msdk.mbsignalcommon.windvane.a) {
                g.a().a((WebView)((com.mbridge.msdk.mbsignalcommon.windvane.a)object).a);
                return;
            }
        }
        catch (Throwable throwable) {
            aa.b(a, "onSignalCommunication", throwable);
        }
    }

    @Override
    public void g(Object object, String string) {
        String string2 = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("install: ");
        stringBuilder.append(string);
        aa.a(string2, stringBuilder.toString());
    }

    @Override
    public void h(Object object, String string) {
        String string2 = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("resetCountdown: ");
        stringBuilder.append(string);
        aa.a(string2, stringBuilder.toString());
    }

    @Override
    public void i(Object object, String string) {
        String string2 = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("sendImpressions: ");
        stringBuilder.append(string);
        aa.a(string2, stringBuilder.toString());
    }

    @Override
    public void j(Object object, String string) {
        String string2 = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("getFileInfo:");
        stringBuilder.append(string);
        aa.a(string2, stringBuilder.toString());
    }

    @Override
    public void k(Object object, String string) {
        String string2 = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("reportUrls:");
        stringBuilder.append(string);
        aa.a(string2, stringBuilder.toString());
    }

    @Override
    public final void l(Object object, String string) {
        String string2 = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("increaseOfferFrequence:");
        stringBuilder.append(string);
        aa.a(string2, stringBuilder.toString());
        if (TextUtils.isEmpty((CharSequence)string)) {
            b.a((Object)object, (String)"params is null");
            return;
        }
        if (!TextUtils.isEmpty((CharSequence)string)) {
            try {
                b.a((Object)object, (JSONObject)new JSONObject(string));
                return;
            }
            catch (Throwable throwable) {
                aa.b(a, "increaseOfferFrequence", throwable);
            }
        }
    }

    @Override
    public final void m(Object object, String string) {
        String string2 = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("handlerH5Exception: ");
        stringBuilder.append(string);
        aa.a(string2, stringBuilder.toString());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void n(Object object, String string) {
        String string2 = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("openURL:");
        stringBuilder.append(string);
        aa.d(string2, stringBuilder.toString());
        if (TextUtils.isEmpty((CharSequence)string)) {
            b.a((Object)object, (String)"params is null");
            return;
        }
        Context context = com.mbridge.msdk.foundation.controller.b.d().g();
        if (TextUtils.isEmpty((CharSequence)string)) return;
        if (context == null) {
            try {
                WindVaneWebView windVaneWebView;
                if (object instanceof com.mbridge.msdk.mbsignalcommon.windvane.a && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a)object).a) != null) {
                    Context context2;
                    context = context2 = windVaneWebView.getContext();
                }
            }
            catch (Exception exception) {
                aa.d(a, exception.getMessage());
            }
        }
        if (context == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            String string3 = jSONObject.optString("url");
            int n2 = jSONObject.optInt("type");
            if (n2 == 1) {
                com.mbridge.msdk.click.b.a(context, string3);
                return;
            }
            if (n2 != 2) return;
            com.mbridge.msdk.click.b.b(context, string3);
            return;
        }
        catch (Throwable throwable) {
            aa.d(a, throwable.getMessage());
            return;
        }
        catch (JSONException jSONException) {
            aa.d(a, jSONException.getMessage());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void o(Object object, String string) {
        String string2 = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("getNetstat:");
        stringBuilder.append(string);
        aa.d(string2, stringBuilder.toString());
        if (TextUtils.isEmpty((CharSequence)string)) {
            b.a((Object)object, (String)"params is null");
            return;
        }
        Context context = com.mbridge.msdk.foundation.controller.b.d().g();
        if (!TextUtils.isEmpty((CharSequence)string)) {
            if (context == null) {
                try {
                    WindVaneWebView windVaneWebView;
                    if (object instanceof com.mbridge.msdk.mbsignalcommon.windvane.a && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a)object).a) != null) {
                        Context context2;
                        context = context2 = windVaneWebView.getContext();
                    }
                }
                catch (Exception exception) {
                    aa.d(a, exception.getMessage());
                }
            }
            if (context == null) {
                g.a().a(object, b.a((int)1));
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("netstat", w.r(context));
                String string3 = jSONObject.toString();
                if (!TextUtils.isEmpty((CharSequence)string3)) {
                    string3 = Base64.encodeToString((byte[])string3.getBytes(), (int)2);
                }
                g.a().a(object, string3);
                return;
            }
            catch (Throwable throwable) {
                aa.d(a, throwable.getMessage());
                g.a().a(object, b.a((int)1));
            }
        }
    }
}

