/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.CampaignUnit
 *  com.mbridge.msdk.foundation.entity.j
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.u
 *  com.mbridge.msdk.out.Campaign
 *  com.mbridge.msdk.system.NoProGuard
 *  java.io.Serializable
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.URLEncoder
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.entity;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.j;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.u;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.system.NoProGuard;
import java.io.Serializable;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class DomainCampaignEx
extends Campaign
implements NoProGuard,
Serializable {
    private static final String JSON_KEY_AD_TRACKING_DLE = "D+S8+FxXJFPsYFc3+F5/Hv==";
    private static final String JSON_KEY_AD_TRACKING_DLS = "D+S8+FxXJFPsYFc3+bfTD+zT";
    private static final String JSON_KEY_AD_TRACKING_I = "D+S8+FQ/hbxtY7M=";
    public static final String KEY_BIND_ID = "bind_id";
    public static final String KEY_GH_ID = "gh_id";
    public static final String KEY_GH_PATH = "gh_path";
    private static String TAG = "DomainCampaignEx";
    private String bindId;
    private String ghId;
    private String ghPath;

    public static JSONObject campaignToJsonObject(JSONObject jSONObject, CampaignEx campaignEx) throws JSONException {
        return jSONObject;
    }

    /*
     * Exception decompiling
     */
    public static JSONObject object2TrackingStr(JSONObject var0, j var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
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

    public static CampaignEx parseCampaign(JSONObject jSONObject, CampaignEx campaignEx) {
        String string2 = jSONObject.optString(KEY_GH_ID);
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            campaignEx.setGhId(string2);
            String string3 = jSONObject.optString(KEY_GH_PATH);
            if (!TextUtils.isEmpty((CharSequence)string3)) {
                campaignEx.setGhPath(u.b((String)string3));
            }
            campaignEx.setBindId(jSONObject.optString(KEY_BIND_ID));
        }
        return campaignEx;
    }

    public static CampaignEx parseCampaignWithBackData(JSONObject jSONObject, CampaignEx campaignEx) {
        String string2 = jSONObject.optString(KEY_GH_ID);
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            campaignEx.setGhId(string2);
            String string3 = jSONObject.optString(KEY_GH_PATH);
            if (!TextUtils.isEmpty((CharSequence)string3)) {
                campaignEx.setGhPath(u.b((String)string3));
            }
            campaignEx.setBindId(jSONObject.optString(KEY_BIND_ID));
        }
        return campaignEx;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected static String replaceValueByKey(CampaignUnit campaignUnit, CampaignEx campaignEx, String string2) {
        if (campaignUnit == null || TextUtils.isEmpty((CharSequence)string2)) return string2;
        {
            if (campaignEx == null) {
                return string2;
            }
            try {
                HashMap hashMap;
                HashMap hashMap2;
                HashMap hashMap3 = campaignUnit.getRks();
                if (hashMap3 != null) {
                    hashMap3.entrySet().iterator();
                    for (Map.Entry entry : hashMap3.entrySet()) {
                        String string3 = (String)entry.getKey();
                        String string4 = (String)entry.getValue();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("\\{");
                        stringBuilder.append(string3);
                        stringBuilder.append("\\}");
                        string2 = string2.replaceAll(stringBuilder.toString(), string4);
                    }
                }
                if ((hashMap = campaignEx.getAks()) != null) {
                    hashMap.entrySet().iterator();
                    for (Map.Entry entry : hashMap.entrySet()) {
                        String string5 = (String)entry.getKey();
                        String string6 = (String)entry.getValue();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("\\{");
                        stringBuilder.append(string5);
                        stringBuilder.append("\\}");
                        string2 = string2.replaceAll(stringBuilder.toString(), string6);
                    }
                }
                if ((hashMap2 = campaignUnit.getEpMap()) != null) {
                    for (Map.Entry entry : hashMap2.entrySet()) {
                        String string7 = (String)entry.getKey();
                        String string8 = (String)entry.getValue();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("\\{");
                        stringBuilder.append(string7);
                        stringBuilder.append("\\}");
                        string2 = string2.replaceAll(stringBuilder.toString(), string8);
                    }
                }
                string2 = string2.replaceAll("\\{c\\}", URLEncoder.encode((String)campaignUnit.assembCParams(), (String)"utf-8"));
                Matcher matcher = Pattern.compile((String)"=\\{.*?\\}").matcher((CharSequence)string2);
                while (matcher.find()) {
                    string2 = string2.replace((CharSequence)matcher.group(0), (CharSequence)"=");
                }
                return string2;
            }
            catch (Throwable throwable) {
                aa.b((String)TAG, (String)throwable.getMessage(), (Throwable)throwable);
            }
        }
        return string2;
    }

    public static j trackingStr2Object(JSONObject jSONObject, j j2) {
        if (jSONObject != null && j2 != null) {
            try {
                j2.t(CampaignEx.processNativeVideoTrackingArray((JSONArray)jSONObject.optJSONArray(u.b((String)JSON_KEY_AD_TRACKING_DLS))));
                j2.u(CampaignEx.processNativeVideoTrackingArray((JSONArray)jSONObject.optJSONArray(u.b((String)JSON_KEY_AD_TRACKING_DLE))));
                j2.v(CampaignEx.processNativeVideoTrackingArray((JSONArray)jSONObject.optJSONArray(u.b((String)JSON_KEY_AD_TRACKING_I))));
            }
            catch (Exception exception) {}
            return j2;
        }
        return null;
    }

    public String getBindId() {
        return this.bindId;
    }

    public String getGhId() {
        return this.ghId;
    }

    public String getGhPath() {
        return this.ghPath;
    }

    public boolean needShowIDialog(CampaignEx campaignEx) {
        return false;
    }

    public void setBindId(String string2) {
        this.bindId = string2;
    }

    public void setGhId(String string2) {
        this.ghId = string2;
    }

    public void setGhPath(String string2) {
        this.ghPath = string2;
    }
}

