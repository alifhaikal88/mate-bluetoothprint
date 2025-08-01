/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.util.Log
 *  com.applovin.impl.sdk.w
 *  com.applovin.sdk.AppLovinSdk
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$raw
 *  com.iab.omid.library.applovin.Omid
 *  com.iab.omid.library.applovin.ScriptInjector
 *  com.iab.omid.library.applovin.adsession.Partner
 *  java.io.BufferedReader
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.Reader
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 */
package com.applovin.impl.sdk.a;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.w;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import com.iab.omid.library.applovin.Omid;
import com.iab.omid.library.applovin.ScriptInjector;
import com.iab.omid.library.applovin.adsession.Partner;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

public class f {
    private final n a;
    private final Context b;
    private String c;

    public f(n n2) {
        this.a = n2;
        this.b = n2.L();
    }

    public String a(String string) {
        try {
            String string2 = ScriptInjector.injectScriptContentIntoHtml((String)this.c, (String)string);
            return string2;
        }
        catch (Throwable throwable) {
            if (w.a()) {
                this.a.A().b("OpenMeasurementService", "Failed to inject JavaScript SDK into HTML", throwable);
            }
            return string;
        }
    }

    public void a() {
        if (this.a.a(b.ap).booleanValue()) {
            if (w.a()) {
                w w2 = this.a.A();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Initializing Open Measurement SDK v");
                stringBuilder.append(this.c());
                stringBuilder.append("...");
                w2.b("OpenMeasurementService", stringBuilder.toString());
            }
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                /*
                 * Loose catch block
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 * Lifted jumps to return sites
                 */
                public void run() {
                    String string;
                    long l2 = System.currentTimeMillis();
                    Omid.activate((Context)f.this.b);
                    if (w.a()) {
                        w w2 = f.this.a.A();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Init ");
                        String string2 = f.this.b() ? "succeeded" : "failed";
                        stringBuilder.append(string2);
                        stringBuilder.append(" and took ");
                        stringBuilder.append(System.currentTimeMillis() - l2);
                        stringBuilder.append("ms");
                        w2.b("OpenMeasurementService", stringBuilder.toString());
                    }
                    BufferedReader bufferedReader = new BufferedReader((Reader)new InputStreamReader(f.this.b.getResources().openRawResource(R.raw.omsdk_v_1_0)));
                    StringBuilder stringBuilder = new StringBuilder();
                    while ((string = bufferedReader.readLine()) != null) {
                        stringBuilder.append(string);
                    }
                    f.this.c = stringBuilder.toString();
                    bufferedReader.close();
                    return;
                    {
                        catch (IOException iOException) {
                            Log.e((String)"OpenMeasurementService", (String)"Failed to close the BufferReader for reading JavaScript Open Measurement SDK", (Throwable)iOException);
                            return;
                        }
                    }
                    catch (Throwable throwable) {
                        try {
                            Log.e((String)"OpenMeasurementService", (String)"Failed to load JavaScript Open Measurement SDK", (Throwable)throwable);
                        }
                        catch (Throwable throwable2) {
                            try {
                                bufferedReader.close();
                                throw throwable2;
                            }
                            catch (IOException iOException) {
                                Log.e((String)"OpenMeasurementService", (String)"Failed to close the BufferReader for reading JavaScript Open Measurement SDK", (Throwable)iOException);
                            }
                            throw throwable2;
                        }
                        bufferedReader.close();
                        return;
                    }
                    catch (Throwable throwable) {
                        if (!w.a()) return;
                        f.this.a.A().b("OpenMeasurementService", "Failed to retrieve resource omskd_v_1_0.js", throwable);
                        return;
                    }
                }
            });
        }
    }

    public boolean b() {
        return Omid.isActive();
    }

    public String c() {
        return Omid.getVersion();
    }

    public Partner d() {
        return Partner.createPartner((String)this.a.a(b.aq), (String)AppLovinSdk.VERSION);
    }

    public String e() {
        return this.c;
    }

}

