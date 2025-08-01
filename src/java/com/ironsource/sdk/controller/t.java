/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.view.View
 *  android.webkit.WebView
 *  com.ironsource.sdk.c.e
 *  com.ironsource.sdk.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  org.json.JSONObject
 */
package com.ironsource.sdk.controller;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.iab.omid.library.ironsrc.Omid;
import com.iab.omid.library.ironsrc.adsession.AdEvents;
import com.iab.omid.library.ironsrc.adsession.AdSession;
import com.iab.omid.library.ironsrc.adsession.AdSessionConfiguration;
import com.iab.omid.library.ironsrc.adsession.AdSessionContext;
import com.iab.omid.library.ironsrc.adsession.CreativeType;
import com.iab.omid.library.ironsrc.adsession.ImpressionType;
import com.iab.omid.library.ironsrc.adsession.Owner;
import com.iab.omid.library.ironsrc.adsession.Partner;
import com.ironsource.sdk.c.e;
import com.ironsource.sdk.c.f;
import com.ironsource.sdk.controller.A;
import com.ironsource.sdk.e.a.a;
import com.ironsource.sdk.utils.Logger;
import java.util.HashMap;
import org.json.JSONObject;

public class t {
    private static final String a = "t";
    private final Context b;
    private final com.ironsource.sdk.e.a.a c;

    public t(Context context) {
        this.b = context;
        this.c = new com.ironsource.sdk.e.a.a();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final void a(String string2, A.d.a a2) {
        String string3;
        JSONObject jSONObject = new JSONObject(string2);
        a a3 = new a(0);
        a3.a = jSONObject.optString("omidFunction");
        a3.b = jSONObject.optJSONObject("omidParams");
        a3.c = jSONObject.optString("success");
        a3.d = jSONObject.optString("fail");
        com.ironsource.sdk.g.f f2 = new com.ironsource.sdk.g.f();
        if (a3.b != null && !TextUtils.isEmpty((CharSequence)(string3 = a3.b.optString("adViewId", "")))) {
            f2.a("adViewId", string3);
        }
        try {
            block24 : {
                com.ironsource.sdk.e.a.a a4;
                block23 : {
                    block19 : {
                        block20 : {
                            block21 : {
                                block22 : {
                                    String string4 = a3.a;
                                    int n2 = -1;
                                    switch (string4.hashCode()) {
                                        case 1850541012: {
                                            if (!string4.equals((Object)"startSession")) break;
                                            n2 = 1;
                                            break;
                                        }
                                        case 1208109646: {
                                            if (!string4.equals((Object)"impressionOccurred")) break;
                                            n2 = 3;
                                            break;
                                        }
                                        case 70701699: {
                                            if (!string4.equals((Object)"finishSession")) break;
                                            n2 = 2;
                                            break;
                                        }
                                        case -984459207: {
                                            if (!string4.equals((Object)"getOmidData")) break;
                                            n2 = 4;
                                            break;
                                        }
                                        case -1655974669: {
                                            boolean bl = string4.equals((Object)"activate");
                                            if (!bl) break;
                                            n2 = 0;
                                            break;
                                        }
                                        default: {
                                            break;
                                        }
                                    }
                                    if (n2 == 0) break block19;
                                    if (n2 == 1) break block20;
                                    if (n2 == 2) break block21;
                                    if (n2 == 3) break block22;
                                    if (n2 != 4) {
                                        Object[] arrobject = new Object[]{a3.a};
                                        throw new IllegalArgumentException(String.format((String)"%s | unsupported OMID API", (Object[])arrobject));
                                    }
                                    a4 = this.c;
                                    break block23;
                                }
                                com.ironsource.sdk.e.a.a a5 = this.c;
                                JSONObject jSONObject2 = a3.b;
                                a5.a(jSONObject2);
                                AdSession adSession = (AdSession)a5.c.get((Object)jSONObject2.optString("adViewId"));
                                if (adSession == null) {
                                    throw new IllegalStateException("OMID Session has not started");
                                }
                                AdEvents adEvents = AdEvents.createAdEvents(adSession);
                                if (jSONObject2.optBoolean("signalLoaded")) {
                                    adEvents.loaded();
                                }
                                adEvents.impressionOccurred();
                                break block24;
                            }
                            com.ironsource.sdk.e.a.a a6 = this.c;
                            JSONObject jSONObject3 = a3.b;
                            a6.a(jSONObject3);
                            String string5 = jSONObject3.optString("adViewId");
                            AdSession adSession = (AdSession)a6.c.get((Object)string5);
                            if (adSession == null) {
                                throw new IllegalStateException("OMID Session has not started");
                            }
                            adSession.finish();
                            a6.c.remove((Object)string5);
                            break block24;
                        }
                        com.ironsource.sdk.e.a.a a7 = this.c;
                        a.a a8 = a.a.a(a3.b);
                        if (!a7.d) {
                            throw new IllegalStateException("OMID has not been activated");
                        }
                        if (TextUtils.isEmpty((CharSequence)a8.g)) {
                            throw new IllegalStateException("Missing adview id in OMID params");
                        }
                        String string6 = a8.g;
                        if (a7.c.containsKey((Object)string6)) {
                            throw new IllegalStateException("OMID Session has already started");
                        }
                        f f3 = e.a().a(string6);
                        if (f3 == null) {
                            throw new IllegalStateException("No adview found with the provided adViewId");
                        }
                        AdSession adSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(a8.f, a8.e, a8.b, a8.c, a8.a), AdSessionContext.createHtmlAdSessionContext(a7.b, f3.a(), null, a8.d));
                        adSession.registerAdView((View)f3.a());
                        adSession.start();
                        a7.c.put((Object)string6, (Object)adSession);
                        break block24;
                    }
                    com.ironsource.sdk.e.a.a a9 = this.c;
                    Context context = this.b;
                    if (!a9.d) {
                        Omid.activate(context);
                        a9.d = true;
                    }
                    a4 = this.c;
                }
                f2 = a4.a();
            }
            a2.a(true, a3.c, f2);
            return;
        }
        catch (Exception exception) {
            f2.a("errMsg", exception.getMessage());
            String string7 = a;
            StringBuilder stringBuilder = new StringBuilder("OMIDJSAdapter ");
            stringBuilder.append(a3.a);
            stringBuilder.append(" Exception: ");
            stringBuilder.append(exception.getMessage());
            Logger.i((String)string7, (String)stringBuilder.toString());
            a2.a(false, a3.d, f2);
            return;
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

