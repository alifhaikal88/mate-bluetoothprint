/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.ironsource.environment.a
 *  com.ironsource.environment.a$1
 *  com.ironsource.sdk.c.e
 *  com.ironsource.sdk.c.e$1
 *  com.ironsource.sdk.c.f
 *  com.ironsource.sdk.utils.IronSourceStorageUtils
 *  com.ironsource.sdk.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.ironsource.sdk.controller;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.environment.a;
import com.ironsource.sdk.c.d;
import com.ironsource.sdk.c.e;
import com.ironsource.sdk.c.f;
import com.ironsource.sdk.controller.A;
import com.ironsource.sdk.controller.C;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import java.util.Map;
import org.json.JSONObject;

public final class a
implements com.ironsource.sdk.b.a {
    C a;
    private e b = e.a();
    private Context c;

    public a(Context context) {
        this.c = context;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final void a(String string, A.d$a d$a2) {
        JSONObject jSONObject = new JSONObject(string);
        a a2 = new a(0);
        a2.a = jSONObject.optString("functionName");
        a2.b = jSONObject.optJSONObject("functionParams");
        a2.c = jSONObject.optString("success");
        a2.d = jSONObject.optString("fail");
        com.ironsource.sdk.g.f f2 = new com.ironsource.sdk.g.f();
        try {
            String string2 = a2.a;
            int n2 = -1;
            switch (string2.hashCode()) {
                case 1491535759: {
                    if (!string2.equals((Object)"webviewAction")) break;
                    n2 = 4;
                    break;
                }
                case 1182065477: {
                    if (!string2.equals((Object)"handleGetViewVisibility")) break;
                    n2 = 3;
                    break;
                }
                case 842351363: {
                    if (!string2.equals((Object)"loadWithUrl")) break;
                    n2 = 0;
                    break;
                }
                case 691453791: {
                    if (!string2.equals((Object)"sendMessage")) break;
                    n2 = 1;
                    break;
                }
                case -1384357108: {
                    boolean bl = string2.equals((Object)"removeAdView");
                    if (!bl) break;
                    n2 = 2;
                    break;
                }
                default: {
                    break;
                }
            }
            if (n2 != 0) {
                if (n2 != 1) {
                    if (n2 != 2) {
                        if (n2 != 3) {
                            if (n2 != 4) {
                                Object[] arrobject = new Object[]{a2.a};
                                throw new IllegalArgumentException(String.format((String)"%s | unsupported AdViews API", (Object[])arrobject));
                            }
                            e e2 = this.b;
                            JSONObject jSONObject2 = a2.b;
                            String string3 = a2.c;
                            String string4 = a2.d;
                            String string5 = jSONObject2.getString("adViewId");
                            if (string5.isEmpty()) {
                                Logger.i((String)e.a, (String)"performWebViewAction fail - adViewId is empty");
                                throw new Exception("adViewId is empty");
                            }
                            if (!e2.b.containsKey((Object)string5)) {
                                Logger.i((String)e.a, (String)"performWebViewAction fail - collection does not contain adViewId");
                                throw new Exception("collection does not contain adViewId");
                            }
                            f f3 = (f)e2.b.get((Object)string5);
                            String string6 = jSONObject2.getString("actionName");
                            if (f3 == null) return;
                            {
                                f3.a(string6, string3, string4);
                                return;
                            }
                        } else {
                            e e3 = this.b;
                            JSONObject jSONObject3 = a2.b;
                            String string7 = a2.c;
                            String string8 = a2.d;
                            String string9 = jSONObject3.getString("adViewId");
                            if (string9.isEmpty()) {
                                Logger.i((String)e.a, (String)"removeAdView fail - adViewId is empty");
                                throw new Exception("adViewId is empty");
                            }
                            if (!e3.b.containsKey((Object)string9)) {
                                Logger.i((String)e.a, (String)"removeAdView fail - collection does not contain adViewId");
                                throw new Exception("collection does not contain adViewId");
                            }
                            f f4 = (f)e3.b.get((Object)string9);
                            if (f4 == null) return;
                            {
                                f4.a(jSONObject3, string7, string8);
                                return;
                            }
                        }
                    } else {
                        e e4 = this.b;
                        JSONObject jSONObject4 = a2.b;
                        String string10 = a2.c;
                        String string11 = a2.d;
                        String string12 = jSONObject4.getString("adViewId");
                        if (string12.isEmpty()) {
                            Logger.i((String)e.a, (String)"removeAdView fail - adViewId is empty");
                            throw new Exception("adViewId is empty");
                        }
                        if (!e4.b.containsKey((Object)string12)) {
                            Logger.i((String)e.a, (String)"removeAdView fail - collection does not contain adViewId");
                            throw new Exception("collection does not contain adViewId");
                        }
                        f f5 = (f)e4.b.get((Object)string12);
                        e4.b.remove((Object)string12);
                        if (f5 == null) return;
                        {
                            f5.a(string10, string11);
                            return;
                        }
                    }
                } else {
                    e e5 = this.b;
                    JSONObject jSONObject5 = a2.b;
                    String string13 = a2.c;
                    String string14 = a2.d;
                    String string15 = new JSONObject(jSONObject5.getString("params")).getString("adViewId");
                    if (string15.isEmpty()) {
                        Logger.i((String)e.a, (String)"sendMessageToAd fail - adViewId is empty");
                        throw new Exception("adViewId is empty");
                    }
                    if (!e5.b.containsKey((Object)string15)) {
                        Logger.i((String)e.a, (String)"sendMessageToAd fail - collection does not contain adViewId");
                        throw new Exception("collection does not contain adViewId");
                    }
                    f f6 = (f)e5.b.get((Object)string15);
                    if (f6 == null) return;
                    {
                        f6.b(jSONObject5, string13, string14);
                        return;
                    }
                }
            }
            e e6 = this.b;
            JSONObject jSONObject6 = a2.b;
            Context context = this.c;
            String string16 = a2.c;
            String string17 = a2.d;
            String string18 = jSONObject6.getString("adViewId");
            if (string18.isEmpty()) {
                Logger.i((String)e.a, (String)"loadWithUrl fail - adViewId is empty");
                throw new Exception("adViewId is empty");
            }
            com.ironsource.sdk.a a3 = e6.c(jSONObject6);
            if (e6.b.containsKey((Object)string18)) {
                Logger.i((String)e.a, (String)"sendMessageToAd fail - collection already contain adViewId");
                throw new Exception("collection already contain adViewId");
            }
            d d2 = new d(this, context, string18, a3);
            d2.a = IronSourceStorageUtils.getNetworkStorageDir((Context)context);
            com.ironsource.environment.thread.a.a.a(new Runnable(d2, string17, jSONObject6, string16){
                private /* synthetic */ String a;
                private /* synthetic */ JSONObject b;
                private /* synthetic */ String c;
                private /* synthetic */ d d;
                {
                    this.d = d2;
                    this.a = string;
                    this.b = jSONObject;
                    this.c = string2;
                }

                public final void run() {
                    if (this.d.b != null) {
                        com.ironsource.sdk.a.f.a((com.ironsource.sdk.a.h$a)com.ironsource.sdk.a.h.q, (Map)new com.ironsource.sdk.a.a().a((String)"callfailreason", (Object)"loadWithUrl | webView is not null").a);
                    }
                    try {
                        d.a(this.d, this.a);
                        String string = d.b(this.d, this.b.getString("urlForWebView"));
                        com.safedk.android.internal.partials.IronSourceNetworkBridge.webviewLoadUrl((android.webkit.WebView)this.d.b, (String)string);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("adViewId", (Object)this.d.f);
                        this.d.c.a(this.c, jSONObject);
                        return;
                    }
                    catch (Exception exception) {
                        this.d.b(this.a, exception.getMessage());
                        com.ironsource.sdk.a.f.a((com.ironsource.sdk.a.h$a)com.ironsource.sdk.a.h.q, (Map)new com.ironsource.sdk.a.a().a((String)"callfailreason", (Object)exception.getMessage()).a);
                        return;
                    }
                }
            });
            if (e.b((JSONObject)jSONObject6)) {
                com.ironsource.environment.thread.a.a.a((Runnable)new e.1(e6, d2, context, string18));
                return;
            }
            e6.b.put((Object)string18, (Object)d2);
            return;
        }
        catch (Exception exception) {
            f2.a("errMsg", exception.getMessage());
            String string19 = e.a((JSONObject)a2.b);
            if (!TextUtils.isEmpty((CharSequence)string19)) {
                f2.a("adViewId", string19);
            }
            d$a2.a(false, a2.d, f2);
        }
    }

    @Override
    public final void a(String string, String string2, String string3) {
        this.a(string, a.1.b((String)string2, (String)string3));
    }

    @Override
    public final void a(String string, JSONObject jSONObject) {
        if (this.a != null && !TextUtils.isEmpty((CharSequence)string)) {
            this.a.a(string, jSONObject);
        }
    }

    static final class a {
        String a;
        JSONObject b;
        String c;
        String d;

        private a() {
        }

        /* synthetic */ a(byte by) {
            this();
        }
    }

}

