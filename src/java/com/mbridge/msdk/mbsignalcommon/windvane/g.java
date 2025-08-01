/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  android.util.Base64
 *  android.webkit.WebView
 *  com.mbridge.msdk.mbsignalcommon.base.e
 *  com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView
 *  com.safedk.android.internal.partials.MintegralNetworkBridge
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  org.json.JSONObject
 */
package com.mbridge.msdk.mbsignalcommon.windvane;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.mbridge.msdk.mbsignalcommon.base.e;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.a;
import com.mbridge.msdk.mbsignalcommon.windvane.j;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import org.json.JSONObject;

public final class g {
    private static g a = new g();

    private g() {
    }

    public static g a() {
        return a;
    }

    public final void a(WebView webView) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("api_version", (Object)"1.0.0");
            String string = Base64.encodeToString((byte[])jSONObject.toString().getBytes(), (int)2);
            a.a(webView, e.j, string);
            return;
        }
        catch (Exception exception) {}
        finally {
            a.a(webView, e.j, "");
            return;
        }
    }

    public final void a(WebView webView, String string, String string2) {
        String string3 = TextUtils.isEmpty((CharSequence)string2) ? String.format((String)"javascript:window.WindVane.fireEvent('%s', '');", (Object[])new Object[]{string}) : String.format((String)"javascript:window.WindVane.fireEvent('%s','%s');", (Object[])new Object[]{string, j.c(string2)});
        if (webView != null) {
            if (webView instanceof WindVaneWebView && ((WindVaneWebView)webView).isDestoryed()) {
                return;
            }
            try {
                MintegralNetworkBridge.webviewLoadUrl((WebView)webView, (String)string3);
                return;
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public final void a(Object object, String string) {
        if (object instanceof a) {
            String string2;
            a a2 = (a)object;
            if (TextUtils.isEmpty((CharSequence)string)) {
                Object[] arrobject = new Object[]{a2.g};
                string2 = String.format((String)"javascript:window.WindVane.onSuccess(%s,'');", (Object[])arrobject);
            } else {
                String string3 = j.c(string);
                Object[] arrobject = new Object[]{a2.g, string3};
                string2 = String.format((String)"javascript:window.WindVane.onSuccess(%s,'%s');", (Object[])arrobject);
            }
            if (a2.a != null && !a2.a.isDestoryed()) {
                try {
                    MintegralNetworkBridge.webviewLoadUrl((WebView)a2.a, (String)string2);
                    return;
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                    return;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
    }

    public final void a(Object object, String string, String string2) {
        if (object instanceof a) {
            a a2 = (a)object;
            String string3 = TextUtils.isEmpty((CharSequence)string2) ? String.format((String)"javascript:window.WindVane.fireEvent('%s', '');", (Object[])new Object[]{string}) : String.format((String)"javascript:window.WindVane.fireEvent('%s','%s');", (Object[])new Object[]{string, j.c(string2)});
            if (a2.a != null && !a2.a.isDestoryed()) {
                try {
                    MintegralNetworkBridge.webviewLoadUrl((WebView)a2.a, (String)string3);
                    return;
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                    return;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
    }

    public final void b(Object object, String string) {
        if (object instanceof a) {
            a a2 = (a)object;
            if (TextUtils.isEmpty((CharSequence)string)) {
                Object[] arrobject = new Object[]{a2.g};
                String.format((String)"javascript:window.WindVane.onFailure(%s,'');", (Object[])arrobject);
            } else {
                string = j.c(string);
            }
            Object[] arrobject = new Object[]{a2.g, string};
            String string2 = String.format((String)"javascript:window.WindVane.onFailure(%s,'%s');", (Object[])arrobject);
            if (a2.a != null && !a2.a.isDestoryed()) {
                try {
                    MintegralNetworkBridge.webviewLoadUrl((WebView)a2.a, (String)string2);
                    return;
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                    return;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
    }
}

