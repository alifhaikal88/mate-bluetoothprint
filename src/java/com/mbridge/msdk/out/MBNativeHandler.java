/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.text.TextUtils
 *  android.view.View
 *  com.mbridge.msdk.out.Campaign
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.mbridge.msdk.out;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ae;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.mbnative.e.a;
import com.mbridge.msdk.out.BaseExtraInterfaceForHandler;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBCommonHandler;
import com.mbridge.msdk.out.NativeListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class MBNativeHandler
extends MBCommonHandler
implements BaseExtraInterfaceForHandler {
    private static final String TAG = "com.mbridge.msdk.out.MBNativeHandler";
    public static final String TEMPLATE_ID = "id";
    public static final String TEMPLATE_NUM = "ad_num";
    private static String mUnitID;
    private com.mbridge.msdk.mbnative.c.a adListener = new com.mbridge.msdk.mbnative.c.a();
    private com.mbridge.msdk.click.a clickControler;
    private Context context;
    private Map<String, Object> map;
    private a nativeProvider;
    private List<NativeListener.Template> templateList;
    private NativeListener.NativeTrackingListener trackingListener;

    public MBNativeHandler(Context context) {
        String string2;
        Map<String, Object> map;
        this.context = context;
        if (b.d().g() == null && context != null) {
            b.d().b(context);
        }
        if ((map = this.map) != null && map.containsKey((Object)"unit_id") && !TextUtils.isEmpty((CharSequence)(string2 = (String)this.map.get((Object)"unit_id")))) {
            String string3;
            com.mbridge.msdk.mbnative.c.a a2 = this.adListener;
            if (a2 != null) {
                a2.a(string2);
            }
            if (!TextUtils.isEmpty((CharSequence)(string3 = af.g(string2)))) {
                af.a(string2, string3);
            }
        }
    }

    public MBNativeHandler(Map<String, Object> map, Context context) {
        String string2;
        super(map, context);
        this.context = context;
        this.map = map;
        if (b.d().g() == null && context != null) {
            b.d().b(context);
        }
        if (map != null) {
            try {
                if (map.containsKey((Object)"unit_id") && map.get((Object)"unit_id") != null && map.get((Object)"unit_id") instanceof String && map.containsKey((Object)"native_video_width") && map.get((Object)"native_video_width") != null && map.get((Object)"native_video_width") instanceof Integer && map.containsKey((Object)"native_video_height") && map.get((Object)"native_video_height") != null) {
                    map.get((Object)"native_video_height") instanceof Integer;
                }
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        if (map != null && map.containsKey((Object)"unit_id") && !TextUtils.isEmpty((CharSequence)(string2 = (String)map.get((Object)"unit_id")))) {
            String string3;
            com.mbridge.msdk.mbnative.c.a a2 = this.adListener;
            if (a2 != null) {
                a2.a(string2);
            }
            if (!TextUtils.isEmpty((CharSequence)(string3 = af.g(string2)))) {
                af.a(string2, string3);
            }
        }
    }

    public static Map<String, Object> getNativeProperties(String string2, String string3) {
        HashMap hashMap = new HashMap();
        mUnitID = string3;
        hashMap.put((Object)"unit_id", (Object)string3);
        String string4 = MBridgeConstans.PLACEMENT_ID;
        if (TextUtils.isEmpty((CharSequence)string2)) {
            string2 = "";
        }
        hashMap.put((Object)string4, (Object)string2);
        hashMap.put((Object)"plugin_name", (Object)new String[]{"MVNativePlugin"});
        hashMap.put((Object)"layout_type", (Object)0);
        return hashMap;
    }

    /*
     * Exception decompiling
     */
    public static String getTemplateString(List<NativeListener.Template> var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl79.1 : ACONST_NULL : trying to set 1 previously set to 0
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

    /*
     * Exception decompiling
     */
    private boolean loadMB() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl30 : FAKE_TRY : trying to set 1 previously set to 0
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

    /*
     * Exception decompiling
     */
    private boolean loadMBFrame() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl22 : FAKE_TRY : trying to set 1 previously set to 0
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

    public void addTemplate(NativeListener.Template template) {
        if (template != null) {
            if (this.templateList == null) {
                this.templateList = new ArrayList();
            }
            this.templateList.add((Object)template);
        }
    }

    /*
     * Exception decompiling
     */
    public String buildTemplateString() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl83.1 : ACONST_NULL : trying to set 1 previously set to 0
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

    public void clearCacheByUnitid(String string2) {
        try {
            if (ak.a(string2)) {
                return;
            }
            f.a(h.a(b.d().g())).c(string2);
            b.d().a(string2);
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
    public void clearVideoCache() {
        a a2 = this.nativeProvider;
        if (a2 == null) return;
        try {
            a2.c();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public com.mbridge.msdk.mbnative.c.a getAdListener() {
        return this.adListener;
    }

    public String getRequestId() {
        a a2 = this.nativeProvider;
        if (a2 != null) {
            return a2.e();
        }
        return "";
    }

    public NativeListener.NativeTrackingListener getTrackingListener() {
        return this.trackingListener;
    }

    public void handleResult(Campaign campaign, String string2) {
        if (this.clickControler == null) {
            Map<String, Object> map = this.map;
            String string3 = null;
            if (map != null) {
                string3 = (String)map.get((Object)"unit_id");
            }
            this.clickControler = new com.mbridge.msdk.click.a(this.context, string3);
        }
        this.clickControler.a(campaign, string2);
    }

    @Override
    public boolean load() {
        if (this.properties != null && this.properties.containsKey((Object)"unit_id")) {
            this.loadMB();
        } else {
            aa.c(TAG, "no unit id.");
        }
        return true;
    }

    public boolean loadFrame() {
        if (this.properties != null && this.properties.containsKey((Object)"unit_id")) {
            this.loadMBFrame();
        } else {
            aa.c(TAG, "no unit id.");
        }
        return true;
    }

    public void registerView(View view, Campaign campaign) {
        if (this.nativeProvider == null) {
            this.nativeProvider = new a(this.adListener, this.trackingListener);
            if (this.properties != null) {
                this.properties.put((Object)"handler_controller", (Object)this);
            }
            this.nativeProvider.a(this.context, null, (Map<String, Object>)this.properties);
        }
        this.nativeProvider.a(view, campaign);
    }

    public void registerView(View view, List<View> list, Campaign campaign) {
        if (this.nativeProvider == null) {
            this.nativeProvider = new a(this.adListener, this.trackingListener);
            if (this.properties != null) {
                this.properties.put((Object)"handler_controller", (Object)this);
            }
            this.nativeProvider.a(this.context, null, (Map<String, Object>)this.properties);
        }
        this.nativeProvider.a(view, list, campaign);
    }

    @Override
    public void release() {
        a a2 = this.nativeProvider;
        if (a2 != null) {
            a2.d();
        }
        this.trackingListener = null;
        b.d().a(mUnitID);
    }

    public void setAdListener(NativeListener.NativeAdListener nativeAdListener) {
        com.mbridge.msdk.mbnative.c.a a2;
        this.adListener = a2 = new com.mbridge.msdk.mbnative.c.a(nativeAdListener);
        a2.a(mUnitID);
        a a3 = this.nativeProvider;
        if (a3 != null) {
            a3.a(this.adListener);
        }
    }

    @Override
    public void setExtraInfo(JSONObject jSONObject) {
        b.d().a(mUnitID, jSONObject);
    }

    public void setMustBrowser(boolean bl) {
        ae.a = bl;
    }

    public void setTrackingListener(NativeListener.NativeTrackingListener nativeTrackingListener) {
        this.trackingListener = nativeTrackingListener;
        a a2 = this.nativeProvider;
        if (a2 != null) {
            a2.a(nativeTrackingListener);
        }
    }

    public void unregisterView(View view, Campaign campaign) {
        if (this.nativeProvider == null) {
            this.nativeProvider = new a(this.adListener, this.trackingListener);
            if (this.properties != null) {
                this.properties.put((Object)"handler_controller", (Object)this);
            }
            this.nativeProvider.a(this.context, null, (Map<String, Object>)this.properties);
        }
        this.nativeProvider.b(view, campaign);
        b.d().a(mUnitID);
    }

    public void unregisterView(View view, List<View> list, Campaign campaign) {
        if (this.nativeProvider == null) {
            this.nativeProvider = new a(this.adListener, this.trackingListener);
            if (this.properties != null) {
                this.properties.put((Object)"handler_controller", (Object)this);
            }
            this.nativeProvider.a(this.context, null, (Map<String, Object>)this.properties);
        }
        this.nativeProvider.b(view, list, campaign);
        b.d().a(mUnitID);
    }

    public static class KeyWordInfo {
        String keyWordPN;
        String keyWorkVN;

        public KeyWordInfo(String string2, String string3) {
            this.keyWordPN = string2;
            this.keyWorkVN = string3;
        }

        public String getKeyWordPN() {
            return this.keyWordPN;
        }

        public String getKeyWorkVN() {
            return this.keyWorkVN;
        }

        public void setKeyWordPN(String string2) {
            this.keyWordPN = string2;
        }

        public void setKeyWorkVN(String string2) {
            this.keyWorkVN = string2;
        }
    }

}

