/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.util.Base64
 *  android.view.ViewGroup
 *  android.webkit.WebView
 *  com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.a;
import com.mbridge.msdk.mbsignalcommon.windvane.g;
import com.mbridge.msdk.mbsignalcommon.windvane.h;
import org.json.JSONArray;
import org.json.JSONObject;

public abstract class AbsFeedBackForH5
extends h {
    private static int e = 0;
    private static int f = 1;
    private String d = "AbsFeedBackForH5";

    public void callbackExcep(Object object, String string) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f);
            jSONObject.put("message", (Object)string);
            jSONObject.put("data", (Object)new JSONObject());
            g.a().a(object, Base64.encodeToString((byte[])jSONObject.toString().getBytes(), (int)2));
            return;
        }
        catch (Exception exception) {
            aa.a(this.d, exception.getMessage());
            return;
        }
    }

    public void callbackSuccess(Object object) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", e);
            jSONObject.put("message", (Object)"");
            jSONObject.put("data", (Object)new JSONObject());
            g.a().a(object, Base64.encodeToString((byte[])jSONObject.toString().getBytes(), (int)2));
            return;
        }
        catch (Exception exception) {
            this.callbackExcep(object, exception.getMessage());
            aa.a(this.d, exception.getMessage());
            return;
        }
    }

    public void callbackSuccessWithData(Object object, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", e);
            jSONObject2.put("message", (Object)"");
            jSONObject2.put("data", (Object)jSONObject);
            g.a().a(object, Base64.encodeToString((byte[])jSONObject2.toString().getBytes(), (int)2));
            return;
        }
        catch (Exception exception) {
            this.callbackExcep(object, exception.getMessage());
            aa.a(this.d, exception.getMessage());
            return;
        }
    }

    public void feedbackLayoutOperate(Object object, String string) {
        try {
            if (!TextUtils.isEmpty((CharSequence)string)) {
                (a)object;
                JSONObject jSONObject = new JSONObject(string);
                int n2 = jSONObject.optInt("width", -1);
                int n3 = jSONObject.optInt("height", -1);
                int n4 = jSONObject.optInt("left", -1);
                int n5 = jSONObject.optInt("top", -1);
                double d2 = jSONObject.optDouble("opacity", 1.0);
                int n6 = jSONObject.optInt("radius", 20);
                String string2 = jSONObject.optString("fontColor", "");
                String string3 = jSONObject.optString("bgColor", "");
                String string4 = jSONObject.optString("key", "");
                double d3 = jSONObject.optDouble("fontSize", -1.0);
                JSONArray jSONArray = jSONObject.optJSONArray("padding");
                com.mbridge.msdk.foundation.c.b.a().a(string4, n2, n3, n6, n4, n5, (float)d2, string2, string3, (float)d3, jSONArray);
            }
            this.callbackSuccess(object);
            return;
        }
        catch (Throwable throwable) {
            this.callbackExcep(object, throwable.getMessage());
            throwable.printStackTrace();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void feedbackOperate(Object object, String string) {
        block3 : {
            String string2;
            com.mbridge.msdk.foundation.c.b b2;
            a a2;
            int n2;
            try {
                if (!TextUtils.isEmpty((CharSequence)string)) {
                    a2 = (a)object;
                    JSONObject jSONObject = new JSONObject(string);
                    int n3 = jSONObject.optInt("view_visible", 1);
                    string2 = jSONObject.optString("key", "");
                    b2 = com.mbridge.msdk.foundation.c.b.a();
                    n2 = n3 == 1 ? 8 : 0;
                }
                break block3;
            }
            catch (Throwable throwable) {
                this.callbackExcep(object, throwable.getMessage());
                throwable.printStackTrace();
                return;
            }
            b2.a(string2, n2, (ViewGroup)a2.a);
        }
        this.callbackSuccess(object);
    }

    public void feedbackPopupOperate(Object object, String string) {
        try {
            if (!TextUtils.isEmpty((CharSequence)string)) {
                a a2 = (a)object;
                JSONObject jSONObject = new JSONObject(string);
                int n2 = jSONObject.optInt("view_visible", 1);
                String string2 = jSONObject.optString("key", "");
                com.mbridge.msdk.foundation.c.a a3 = new com.mbridge.msdk.foundation.c.a(a2.a){
                    final /* synthetic */ WindVaneWebView a;
                    {
                        this.a = windVaneWebView;
                    }

                    @Override
                    public final void a() {
                        String string;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (b.d().g() != null) {
                                jSONObject.put("status", 1);
                            }
                            string = jSONObject.toString();
                        }
                        catch (Throwable throwable) {
                            aa.b(AbsFeedBackForH5.this.d, throwable.getMessage(), throwable);
                            string = "";
                        }
                        String string2 = Base64.encodeToString((byte[])string.getBytes(), (int)2);
                        g.a().a((WebView)this.a, "onFeedbackAlertStatusNotify", string2);
                    }

                    @Override
                    public final void a(String string) {
                        String string2;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (b.d().g() != null) {
                                jSONObject.put("status", 2);
                            }
                            string2 = jSONObject.toString();
                        }
                        catch (Throwable throwable) {
                            aa.b(AbsFeedBackForH5.this.d, throwable.getMessage(), throwable);
                            string2 = "";
                        }
                        String string3 = Base64.encodeToString((byte[])string2.getBytes(), (int)2);
                        g.a().a((WebView)this.a, "onFeedbackAlertStatusNotify", string3);
                    }

                    @Override
                    public final void b() {
                        String string;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (b.d().g() != null) {
                                jSONObject.put("status", 2);
                            }
                            string = jSONObject.toString();
                        }
                        catch (Throwable throwable) {
                            aa.b(AbsFeedBackForH5.this.d, throwable.getMessage(), throwable);
                            string = "";
                        }
                        String string2 = Base64.encodeToString((byte[])string.getBytes(), (int)2);
                        g.a().a((WebView)this.a, "onFeedbackAlertStatusNotify", string2);
                    }
                };
                com.mbridge.msdk.foundation.c.b.a().a(string2, n2, a3);
            }
            this.callbackSuccess(object);
            return;
        }
        catch (Throwable throwable) {
            this.callbackExcep(object, throwable.getMessage());
            throwable.printStackTrace();
            return;
        }
    }

}

