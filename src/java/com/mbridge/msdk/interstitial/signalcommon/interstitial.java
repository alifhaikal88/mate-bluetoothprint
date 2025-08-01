/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.util.Base64
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.mbridge.msdk.interstitial.signalcommon;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.mbridge.msdk.click.b;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.k;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.interstitial.b.a;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.mbsignalcommon.windvane.AbsFeedBackForH5;
import com.mbridge.msdk.mbsignalcommon.windvane.g;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class interstitial
extends AbsFeedBackForH5 {
    private static final String d = "com.mbridge.msdk.interstitial.signalcommon.interstitial";
    private Object e;

    private int a(Context context) {
        if (context != null && context instanceof MBInterstitialActivity) {
            return 1;
        }
        return -1;
    }

    private String a(List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    JSONArray jSONArray = CampaignEx.parseCamplistToJson(list);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("campaignList", (Object)jSONArray);
                    String string2 = jSONObject.toString();
                    if (!TextUtils.isEmpty((CharSequence)string2)) {
                        String string3 = Base64.encodeToString((byte[])string2.getBytes(), (int)2);
                        return string3;
                    }
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return "";
    }

    private List<CampaignEx> a(String string2) {
        try {
            if (!TextUtils.isEmpty((CharSequence)string2) && a.a() != null) {
                List<CampaignEx> list = a.a().a(string2, 1);
                return list;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return null;
    }

    private void a() {
        try {
            g.a().a(this.e, "");
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private String b() {
        block7 : {
            if (this.a != null) break block7;
            return null;
        }
        int n2 = this.a(this.a);
        if (n2 != 1) return null;
        if (this.a == null) return null;
        if (!(this.a instanceof MBInterstitialActivity)) return null;
        MBInterstitialActivity mBInterstitialActivity = (MBInterstitialActivity)this.a;
        if (mBInterstitialActivity == null) return null;
        try {
            return mBInterstitialActivity.mUnitid;
        }
        catch (Exception exception) {
            try {
                exception.printStackTrace();
                return null;
            }
            catch (Exception exception2) {
                exception2.printStackTrace();
            }
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List<String> getExcludeIdList(String string2) {
        ArrayList arrayList;
        Exception exception;
        block7 : {
            int n2;
            JSONArray jSONArray;
            try {
                if (TextUtils.isEmpty((CharSequence)string2)) {
                    return null;
                }
                String string3 = new JSONObject(string2).optString(d.c);
                boolean bl = TextUtils.isEmpty((CharSequence)string3);
                ArrayList arrayList2 = null;
                if (bl) return arrayList2;
                jSONArray = new JSONArray(string3);
                int n3 = jSONArray.length();
                arrayList2 = null;
                if (n3 <= 0) return arrayList2;
                arrayList = new ArrayList();
                n2 = 0;
            }
            catch (Exception exception2) {
                exception = exception2;
                arrayList = null;
                break block7;
            }
            try {
                while (n2 < jSONArray.length()) {
                    if (!TextUtils.isEmpty((CharSequence)jSONArray.optString(n2))) {
                        arrayList.add((Object)jSONArray.optString(n2));
                    }
                    ++n2;
                }
                return arrayList;
            }
            catch (Exception exception3) {}
        }
        exception.printStackTrace();
        return arrayList;
    }

    /*
     * Exception decompiling
     */
    public void getInfo(Object var1_1, String var2_2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [12[TRYBLOCK]], but top level block is 19[CATCHBLOCK]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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

    public void install(Object object, String string2) {
        try {
            if (this.a == null) {
                return;
            }
            if (this.a instanceof MBInterstitialActivity) {
                ((MBInterstitialActivity)this.a).clickTracking();
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void openURL(Object object, String string2) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            int n2;
            String string3;
            block7 : {
                JSONObject jSONObject = new JSONObject(string2);
                string3 = jSONObject.optString("url");
                n2 = jSONObject.optInt("type");
                if (n2 != 1) break block7;
                try {
                    b.a(this.a, string3);
                    return;
                }
                catch (Throwable throwable) {
                    aa.d(d, throwable.getMessage());
                    return;
                }
                catch (JSONException jSONException) {
                    aa.d(d, jSONException.getMessage());
                }
            }
            if (n2 == 2) {
                b.b(this.a, string3);
                return;
            }
        }
    }

}

