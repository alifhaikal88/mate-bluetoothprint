/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.util.Log
 *  android.webkit.ValueCallback
 *  android.webkit.WebView
 *  com.safedk.android.internal.partials.IronSourceNetworkBridge
 *  java.lang.Boolean
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashMap
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.sdk.b;

import android.os.Build;
import android.util.Log;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.ironsource.sdk.b.a;
import com.ironsource.sdk.b.d;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

public class b {
    public a a;
    public d b = new d();
    public WebView c;
    public String d;
    public String e = "b";
    private String[] f = new String[]{"handleGetViewVisibility"};
    private final String[] g = new String[]{"loadWithUrl", "updateAd", "isExternalAdViewInitiated", "handleGetViewVisibility", "sendMessage"};

    private static String d(String string2) {
        return String.format((String)"window.ssa.onMessageReceived(%1$s)", (Object[])new Object[]{string2});
    }

    private void e(String string2) {
        StringBuilder stringBuilder = new StringBuilder("javascript:try{");
        stringBuilder.append(string2);
        stringBuilder.append("}catch(e){console.log(\"JS exception: \" + JSON.stringify(e));}");
        String string3 = stringBuilder.toString();
        com.ironsource.environment.thread.a.a.a(new Runnable(this, string3, string2){
            private /* synthetic */ String a;
            private /* synthetic */ String b;
            private /* synthetic */ b c;
            {
                this.c = b2;
                this.a = string2;
                this.b = string3;
            }

            public final void run() {
                try {
                    if (Build.VERSION.SDK_INT >= 19) {
                        this.c.c.evaluateJavascript(this.a, null);
                        return;
                    }
                    IronSourceNetworkBridge.webviewLoadUrl((WebView)this.c.c, (String)this.a);
                    return;
                }
                catch (Throwable throwable) {
                    String string2 = this.c.e;
                    StringBuilder stringBuilder = new StringBuilder("injectJavaScriptIntoWebView | Error while trying inject JS into external adUnit: ");
                    stringBuilder.append(this.b);
                    stringBuilder.append("Android API level: ");
                    stringBuilder.append(Build.VERSION.SDK_INT);
                    Log.e((String)string2, (String)stringBuilder.toString());
                    return;
                }
            }
        });
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("visibilityParams", (Object)this.b.a());
            jSONObject.put("configs", (Object)jSONObject2);
            jSONObject.put("adViewId", (Object)this.d);
            return jSONObject;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
            return new JSONObject();
        }
    }

    public JSONObject a(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("id", (Object)jSONObject.getString("id"));
            jSONObject2.put("data", (Object)this.b.a());
            return jSONObject2;
        }
        catch (Exception exception) {
            String string2 = this.e;
            StringBuilder stringBuilder = new StringBuilder("Error while trying execute method buildVisibilityMessageForAdUnit | params: ");
            stringBuilder.append((Object)jSONObject);
            Log.e((String)string2, (String)stringBuilder.toString());
            exception.printStackTrace();
            return jSONObject2;
        }
    }

    public final void a(String string2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adViewId", (Object)this.d);
            this.a(string2, jSONObject);
            return;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
            return;
        }
    }

    public final void a(String string2, int n2, boolean bl) {
        d d2 = this.b;
        boolean bl2 = d2.a.containsKey((Object)string2);
        boolean bl3 = true;
        if (bl2) {
            HashMap<String, Boolean> hashMap = d2.a;
            boolean bl4 = n2 == 0;
            hashMap.put((Object)string2, (Object)bl4);
        }
        d2.a.put((Object)"isShown", (Object)bl);
        if (!((Boolean)d2.a.get((Object)"isWindowVisible")).booleanValue() && !((Boolean)d2.a.get((Object)"isVisible")).booleanValue() || !((Boolean)d2.a.get((Object)"isShown")).booleanValue()) {
            bl3 = false;
        }
        d2.a.put((Object)"isViewVisible", (Object)bl3);
        boolean bl5 = Build.VERSION.SDK_INT <= 22 ? string2.equalsIgnoreCase("isWindowVisible") : string2.equalsIgnoreCase("isVisible");
        if (bl5 && this.a != null) {
            if (this.b == null) {
                return;
            }
            this.a("containerIsVisible", this.a());
        }
    }

    public final void a(String string2, String string3) {
        a a2 = this.a;
        if (a2 != null) {
            a2.a(string2, string3, this.d);
        }
    }

    /*
     * Exception decompiling
     */
    public final void a(String var1, String var2, String var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl51 : ALOAD_0 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public final void a(String string2, JSONObject jSONObject) {
        a a2 = this.a;
        if (a2 != null) {
            a2.a(string2, jSONObject);
        }
    }

    public final void b(String string2) {
        JSONObject jSONObject = this.b.a();
        jSONObject.put("adViewId", (Object)this.d);
        this.a(string2, jSONObject);
    }

    public boolean c(String string2) {
        String[] arrstring = this.f;
        int n2 = arrstring.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!arrstring[i2].equalsIgnoreCase(string2)) continue;
            return true;
        }
        return false;
    }

}

