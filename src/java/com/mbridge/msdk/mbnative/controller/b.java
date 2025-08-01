/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  android.text.TextUtils
 *  android.util.Log
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.c.e
 *  com.mbridge.msdk.c.f
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.same.a.d
 *  com.mbridge.msdk.out.Campaign
 *  com.mbridge.msdk.out.Frame
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.reflect.Method
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Queue
 *  java.util.concurrent.CopyOnWriteArrayList
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.mbridge.msdk.mbnative.controller;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.e;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.k;
import com.mbridge.msdk.foundation.same.net.f.d;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.u;
import com.mbridge.msdk.mbnative.a.c;
import com.mbridge.msdk.mbnative.controller.NativeController;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.OnImageLoadListener;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class b {
    private static final String d = "b";
    private static Map<String, Map<Long, Object>> e = new HashMap();
    private static Map<String, Boolean> f = new HashMap();
    private static Map<String, k> g = new HashMap();
    private static Map<String, Integer> h = new HashMap();
    private static Map<String, Integer> i = new HashMap();
    private static b j = null;
    private static int u = -1;
    private static int v = -2;
    Queue<Integer> a = null;
    Queue<Long> b = null;
    protected List<Integer> c;
    private e k;
    private com.mbridge.msdk.click.a l;
    private com.mbridge.msdk.c.f m;
    private String n;
    private Handler o;
    private int p = 0;
    private Map<String, Object> q;
    private List<Integer> r;
    private List<Integer> s;
    private boolean t;
    private boolean w;
    private int x;
    private int y;
    private com.mbridge.msdk.foundation.same.e.b z = new com.mbridge.msdk.foundation.same.e.b(com.mbridge.msdk.foundation.controller.b.d().g());

    public b() {
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        this.o = new Handler(){

            public final void handleMessage(Message message) {
            }
        };
    }

    private int a(String string2) {
        block5 : {
            int n2;
            JSONArray jSONArray;
            if (string2 == null) {
                return 0;
            }
            try {
                jSONArray = new JSONArray(string2);
                if (jSONArray.length() <= 0) break block5;
                n2 = 0;
            }
            catch (Exception exception) {
                aa.d(d, com.mbridge.msdk.mbnative.b.a.a(exception));
            }
            do {
                block6 : {
                    if (n2 >= jSONArray.length()) break block5;
                    JSONObject jSONObject = (JSONObject)jSONArray.opt(n2);
                    if (2 != jSONObject.optInt("id", 0)) break block6;
                    int n3 = jSONObject.optInt("ad_num");
                    return n3;
                }
                ++n2;
            } while (true);
        }
        return 0;
    }

    public static Map<String, Map<Long, Object>> a() {
        return e;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void a(int var1_1, long var2_2, int var4_3, com.mbridge.msdk.c.f var5_4, String var6_5, String var7_6, com.mbridge.msdk.b.a.a var8_7, boolean var9_8) {
        block59 : {
            block58 : {
                block57 : {
                    block46 : {
                        block45 : {
                            try {
                                block51 : {
                                    block44 : {
                                        block43 : {
                                            block47 : {
                                                block42 : {
                                                    block56 : {
                                                        block55 : {
                                                            block54 : {
                                                                block52 : {
                                                                    block53 : {
                                                                        f.a(h.a(com.mbridge.msdk.foundation.controller.b.d().g())).a();
                                                                        var12_9 = this.m.p();
                                                                        var13_10 = this.m.q();
                                                                        var14_11 = new com.mbridge.msdk.mbnative.e.a.a(com.mbridge.msdk.foundation.controller.b.d().g());
                                                                        var15_12 = new com.mbridge.msdk.foundation.same.net.g.d();
                                                                        var16_13 = com.mbridge.msdk.foundation.controller.b.d().h();
                                                                        var17_14 = com.mbridge.msdk.foundation.controller.b.d().j();
                                                                        var18_15 = this.q;
                                                                        if (var18_15 != null && var18_15.containsKey((Object)"app_id") && this.q.containsKey((Object)"app_key") && this.q.containsKey((Object)"key_word") && this.q.get((Object)"key_word") != null) {
                                                                            if (this.q.get((Object)"app_id") instanceof String) {
                                                                                var16_13 = (String)this.q.get((Object)"app_id");
                                                                            }
                                                                            if (this.q.get((Object)"app_key") instanceof String) {
                                                                                var17_14 = (String)this.q.get((Object)"app_key");
                                                                            }
                                                                            if (!TextUtils.isEmpty(var88_16 = this.q.get((Object)"key_word") instanceof String != false ? (String)this.q.get((Object)"key_word") : null)) {
                                                                                var15_12.a("smart", u.a(var88_16));
                                                                            }
                                                                        }
                                                                        var19_17 = var16_13;
                                                                        var20_18 = var17_14;
                                                                        var15_12.a("app_id", var19_17);
                                                                        var15_12.a("unit_id", var6_5);
                                                                        var15_12.a("req_type", "1");
                                                                        if (!TextUtils.isEmpty((CharSequence)this.n)) {
                                                                            var15_12.a("category", this.n);
                                                                        }
                                                                        if (!TextUtils.isEmpty((CharSequence)var7_6)) {
                                                                            var15_12.a(MBridgeConstans.PLACEMENT_ID, var7_6);
                                                                        }
                                                                        var21_19 = new StringBuilder();
                                                                        var21_19.append(var19_17);
                                                                        var21_19.append(var20_18);
                                                                        var15_12.a("sign", SameMD5.getMD5(var21_19.toString()));
                                                                        var15_12.a("only_impression", "1");
                                                                        var24_20 = af.h(var6_5);
                                                                        if (!TextUtils.isEmpty((CharSequence)var24_20)) {
                                                                            var15_12.a("j", var24_20);
                                                                        }
                                                                        var25_21 = (Integer)b.h.get((Object)var6_5);
                                                                        if (var12_9 == b.u || var12_9 == 0 || var25_21 == 0) break block52;
                                                                        if (var4_3 == 0) {
                                                                            var26_22 = c.a(var1_1);
                                                                            if (var9_8) {
                                                                                if (var26_22 != null && (var87_23 = var26_22.b(var6_5, var25_21)) != null && var87_23.size() > 0) {
                                                                                    this.a(true, var8_7, null);
                                                                                    return;
                                                                                }
                                                                                if (this.w == false) return;
                                                                                this.a("", var4_3, var6_5, var7_6, var8_7);
                                                                                return;
                                                                            }
                                                                            if (var1_1 != 1 && var26_22 != null && (var86_24 = var26_22.b(var6_5, var25_21)) != null && var86_24.size() > 0) {
                                                                                this.a(true, var8_7, null);
                                                                                return;
                                                                            }
                                                                        }
                                                                        if (var25_21 != 0) {
                                                                            var83_25 = new StringBuilder();
                                                                            var83_25.append(var25_21);
                                                                            var83_25.append("");
                                                                            var15_12.a("ad_num", var83_25.toString());
                                                                        }
                                                                        if (this.p != 0) {
                                                                            var27_26 = new StringBuilder();
                                                                            var27_26.append(this.p);
                                                                            var27_26.append("");
                                                                            var15_12.a("frame_num", var27_26.toString());
                                                                        }
                                                                        if (!this.q.containsKey((Object)"native_info")) break block53;
                                                                        var64_27 = (String)this.q.get((Object)"native_info");
                                                                        if (!TextUtils.isEmpty((CharSequence)var64_27)) {
                                                                            var65_28 = b.d;
                                                                            var66_29 = new StringBuilder();
                                                                            var66_29.append("nativeinfo");
                                                                            var66_29.append(var64_27);
                                                                            aa.d(var65_28, var66_29.toString());
                                                                            try {
                                                                                var69_30 = new JSONArray(var64_27);
                                                                                var74_31 = var69_30.length();
                                                                                if (var74_31 > 0) {
                                                                                    var71_32 = var64_27;
                                                                                    var75_33 = 0;
                                                                                    var32_34 = 0;
                                                                                    var72_35 = 0;
                                                                                    break block42;
                                                                                }
                                                                                var30_39 = var25_21;
                                                                                var71_32 = var64_27;
                                                                                var31_46 = 0;
                                                                                var32_34 = 0;
                                                                                break block43;
                                                                            }
                                                                            catch (JSONException var70_44) {
                                                                                var30_39 = var25_21;
                                                                                var71_32 = var64_27;
                                                                                var32_34 = 0;
                                                                                var72_35 = 0;
                                                                                break block44;
                                                                            }
                                                                        }
                                                                        break block54;
                                                                    }
                                                                    var30_39 = var25_21;
                                                                    if (var12_9 == b.v || var12_9 == 0) break block55;
                                                                    break block56;
                                                                }
                                                                this.a("The request was refused", var4_3, var6_5, var7_6, var8_7);
                                                                return;
                                                            }
                                                            var30_39 = var25_21;
                                                            var31_46 = 0;
                                                            var32_34 = 0;
                                                            break block45;
                                                        }
                                                        var12_9 = var30_39;
                                                    }
                                                    var31_46 = 0;
                                                    var32_34 = 0;
                                                    break block46;
                                                }
                                                do lbl-1000: // 2 sources:
                                                {
                                                    if (var75_33 >= var69_30.length()) break block47;
                                                    var78_36 = (JSONObject)var69_30.opt(var75_33);
                                                    var79_37 = var32_34;
                                                    var30_39 = var25_21;
                                                    var80_38 = var78_36.optInt("id", 0);
                                                    if (2 != var80_38) break block48;
                                                    var32_34 = var78_36.optInt("ad_num");
                                                    if (var12_9 <= 0) break block49;
                                                    break;
                                                } while (true);
                                                catch (JSONException var70_41) {
                                                    var32_34 = var79_37;
                                                    break block44;
                                                }
                                                {
                                                    block49 : {
                                                        block50 : {
                                                            block48 : {
                                                                try {
                                                                    var78_36.put("ad_num", var12_9);
                                                                    break block49;
                                                                }
                                                                catch (JSONException var70_40) {
                                                                    break block44;
                                                                }
                                                            }
                                                            if (3 == var80_38) {
                                                                var72_35 = var78_36.optInt("ad_num");
                                                                if (var12_9 <= 0) break block50;
                                                                var78_36.put("ad_num", var12_9);
                                                            }
                                                        }
                                                        var32_34 = var79_37;
                                                    }
                                                    ++var75_33;
                                                    var25_21 = var30_39;
                                                    ** while (true)
                                                }
                                            }
                                            var30_39 = var25_21;
                                            var31_46 = var72_35;
                                            break block43;
                                            catch (JSONException var70_42) {
                                                var30_39 = var25_21;
                                                break block44;
                                            }
                                        }
                                        try {
                                            this.x = Math.max((int)var32_34, (int)var31_46);
                                            var73_47 = var69_30.toString();
                                            break block51;
                                        }
                                        catch (JSONException var70_43) {
                                            var72_35 = var31_46;
                                        }
                                    }
                                    aa.d(b.d, com.mbridge.msdk.mbnative.b.a.a((Exception)var70_45));
                                    var31_46 = var72_35;
                                    var73_47 = var71_32;
                                }
                                var15_12.a("native_info", var73_47);
                            }
                            catch (Exception var10_63) {
                                var11_64 = b.d;
                                aa.d(var11_64, com.mbridge.msdk.mbnative.b.a.a(var10_63));
                                aa.d(var11_64, var10_63.getMessage());
                                return;
                            }
                        }
                        var12_9 = var30_39;
                    }
                    var33_48 = new StringBuilder();
                    var33_48.append(var12_9);
                    var33_48.append("");
                    var15_12.a("ad_num", var33_48.toString());
                    var15_12.a("ping_mode", "1");
                    if (com.mbridge.msdk.c.d.a().b(com.mbridge.msdk.foundation.controller.b.d().h()) == null) {
                        com.mbridge.msdk.c.d.a().b();
                    }
                    if (!NativeController.a(this.q) && (var62_49 = af.a(com.mbridge.msdk.foundation.controller.b.d().g(), var6_5)).length() > 0) {
                        var15_12.a(com.mbridge.msdk.foundation.same.net.g.d.c, af.a(var62_49));
                    }
                    var36_51 = b.g.containsKey((Object)var6_5) && (var61_50 = (k)b.g.get((Object)var6_5)) != null ? (var1_1 != 1 ? (var1_1 != 2 ? var61_50.b() : var61_50.a()) : var61_50.b()) : 0;
                    var37_52 = this.q.containsKey((Object)"native_info");
                    if (!var37_52) break block57;
                    var38_53 = 1;
                    if (var1_1 != var38_53) break block58;
                    var58_54 = new StringBuilder();
                    var58_54.append(this.x);
                    var58_54.append("");
                    var15_12.a("tnum", var58_54.toString());
                    break block59;
                }
                var38_53 = 1;
            }
            if (var1_1 == var38_53) {
                var39_55 = new StringBuilder();
                var39_55.append(this.y);
                var39_55.append("");
                var15_12.a("tnum", var39_55.toString());
            }
        }
        var42_56 = new StringBuilder();
        var42_56.append(var36_51);
        var42_56.append("");
        var15_12.a("offset", var42_56.toString());
        var15_12.a("ad_type", "42");
        var45_57 = new StringBuilder();
        var45_57.append(var1_1);
        var45_57.append("");
        var15_12.a("ad_source_id", var45_57.toString());
        var48_58 = com.mbridge.msdk.foundation.same.a.d.a((String)var6_5, (String)"native");
        if (!TextUtils.isEmpty((CharSequence)var48_58)) {
            var15_12.a(com.mbridge.msdk.foundation.same.net.g.d.b, var48_58);
        }
        if (Build.VERSION.SDK_INT >= 14) {
            if (this.q.containsKey((Object)"native_video_width") && this.q.get((Object)"native_video_width") instanceof Integer) {
                var55_59 = new StringBuilder();
                var55_59.append(((Integer)this.q.get((Object)"native_video_width")).intValue());
                var55_59.append("");
                var15_12.a("video_width", var55_59.toString());
            }
            if (this.q.containsKey((Object)"native_video_height") && this.q.get((Object)"native_video_height") instanceof Integer) {
                var52_60 = new StringBuilder();
                var52_60.append(((Integer)this.q.get((Object)"native_video_height")).intValue());
                var52_60.append("");
                var15_12.a("video_height", var52_60.toString());
            }
            var15_12.a("video_version", "2.0");
        }
        var49_61 = new a(var1_1);
        var49_61.setUnitId(var6_5);
        var49_61.setPlacementId(var7_6);
        var49_61.setAdType(42);
        var49_61.d(var30_39);
        var49_61.b(var32_34);
        var49_61.c(var31_46);
        var49_61.a(var13_10);
        var49_61.a(var8_7);
        if (var1_1 != 1 || var9_8) {
            var49_61.b(true);
        }
        var49_61.a(NativeController.b(this.q));
        var50_62 = new b(1, var49_61, var4_3, var6_5, var7_6);
        var49_61.a(var50_62);
        var49_61.e(var4_3);
        var50_62.a(var8_7);
        var50_62.a(var9_8);
        var50_62.a(var6_5);
        if (var4_3 == 0) {
            var14_11.choiceV3OrV5BySetting(1, var15_12, var49_61, "");
        } else if (var4_3 == 1) {
            var14_11.getLoadOrSetting(1, d.a().u, var15_12, var49_61);
        }
        this.o.postDelayed((Runnable)var50_62, var2_2);
    }

    private void a(int n2, long l2, String string2, String string3, Map<String, Object> map, int n3, com.mbridge.msdk.c.f f2, com.mbridge.msdk.b.a.a a2) {
        com.mbridge.msdk.mbnative.a.b<String, List<Campaign>> b2;
        List<Campaign> list;
        if (n2 != 1 && (b2 = c.a(n2)) != null && (list = b2.b(string2, this.y)) != null && list.size() > 0) {
            this.a(true, a2, null);
            return;
        }
        if (n2 != 1) {
            if (n2 != 2) {
                this.a(n2, l2, n3, f2, string2, string3, a2, false);
                return;
            }
            this.a(2, l2, n3, f2, string2, string3, a2, false);
            return;
        }
        this.a(n2, l2, n3, f2, string2, string3, a2, true);
    }

    /*
     * Exception decompiling
     */
    private void a(int var1, com.mbridge.msdk.c.f var2, String var3, String var4, com.mbridge.msdk.b.a.a var5) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl65 : RETURN : trying to set 0 previously set to 1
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

    public static void a(int n2, String string2) {
        k k2 = g.containsKey((Object)string2) ? (k)g.get((Object)string2) : new k();
        int n3 = (Integer)h.get((Object)string2);
        int n4 = i.containsKey((Object)string2) ? (Integer)i.get((Object)string2) : 1;
        if (n2 != 1) {
            if (n2 == 2) {
                int n5 = n3 + k2.a();
                int n6 = n5 > n4 ? 0 : n5;
                k2.a(n6);
            }
        } else {
            int n7 = n3 + k2.b();
            int n8 = n7 > n4 ? 0 : n7;
            k2.b(n8);
        }
        g.put((Object)string2, (Object)k2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    static /* synthetic */ void a(b b2, List list, String string2) {
        if (list == null) return;
        int n2 = list.size();
        if (n2 <= 0) return;
        Class.forName((String)"com.mbridge.msdk.nativex.view.MBMediaView");
        Class.forName((String)"com.mbridge.msdk.videocommon.download.c");
        Class class_ = Class.forName((String)"com.mbridge.msdk.videocommon.download.c");
        Object object = class_.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        if (object == null) return;
        try {
            Class class_2 = Class.forName((String)"com.mbridge.msdk.videocommon.listener.a");
            Class[] arrclass = new Class[]{Context.class, String.class, CopyOnWriteArrayList.class, Integer.TYPE, class_2};
            Method method = class_.getMethod("createUnitCache", arrclass);
            Object[] arrobject = new Object[]{com.mbridge.msdk.foundation.controller.b.d().g(), string2, new CopyOnWriteArrayList((Collection)list), 1, null};
            method.invoke(object, arrobject);
            class_.getMethod("load", new Class[]{String.class}).invoke(object, new Object[]{string2});
            return;
        }
        catch (Exception exception) {
            try {
                aa.d(d, "please import the videocommon aar");
                return;
            }
            catch (Exception exception2) {
                aa.d(d, com.mbridge.msdk.mbnative.b.a.a(exception2));
            }
        }
    }

    public static Map<String, Boolean> b() {
        return f;
    }

    public static void b(int n2, String string2) {
        if (g.containsKey((Object)string2)) {
            k k2 = (k)g.get((Object)string2);
            if (n2 != 1) {
                if (n2 == 2) {
                    k2.a(0);
                }
            } else {
                k2.b(0);
            }
            g.put((Object)string2, (Object)k2);
        }
    }

    public static Map<String, k> c() {
        return g;
    }

    public static Map<String, Integer> d() {
        return h;
    }

    public static Map<String, Integer> e() {
        return i;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String string2, int n2, String string3, String string4, com.mbridge.msdk.b.a.a a2) {
        Log.e((String)d, (String)string2);
        try {
            Queue<Integer> queue = this.a;
            if ((queue == null || queue.size() > 0) && this.a != null) {
                this.a(n2, this.m, string3, string4, a2);
                return;
            }
            this.a(false, a2, string2);
            return;
        }
        catch (Exception exception) {
            if (MBridgeConstans.DEBUG) {
                exception.printStackTrace();
            }
            return;
        }
    }

    public final void a(Thread thread) {
        if (!MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD) {
            thread.run();
            return;
        }
        thread.start();
    }

    /*
     * Exception decompiling
     */
    public final void a(Map<String, Object> var1, int var2) {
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

    public final void a(boolean bl, com.mbridge.msdk.b.a.a a2, String string2) {
        if (bl) {
            if (a2 != null && !a2.a()) {
                a2.a(true);
                a2.onPreloadSucceed();
                return;
            }
        } else if (a2 != null && !a2.a()) {
            a2.a(true);
            a2.onPreloadFaild(string2);
        }
    }

    public final void a(boolean bl, Campaign campaign) {
        if (campaign == null) {
            return;
        }
        if (bl && campaign.getIconDrawable() == null) {
            campaign.loadIconUrlAsyncWithBlock(null);
        }
        if (bl && campaign.getBigDrawable() == null) {
            campaign.loadImageUrlAsyncWithBlock(null);
        }
    }

    public final class a
    extends com.mbridge.msdk.mbnative.e.a.b
    implements com.mbridge.msdk.foundation.same.e.d {
        private int b;
        private int c;
        private int d;
        private int e;
        private int f;
        private List<String> g = null;
        private boolean h = false;
        private Runnable i;
        private boolean j = true;
        private com.mbridge.msdk.b.a.a k;

        public a(int n2) {
            this.b = n2;
        }

        public final void a(int n2) {
            this.f = n2;
        }

        @Override
        public final void a(final int n2, final String string2) {
            Thread thread = new Thread(new Runnable(){

                public final void run() {
                    boolean bl;
                    if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                        Looper.prepare();
                        bl = true;
                    } else {
                        bl = false;
                    }
                    if (!a.this.h) {
                        if (a.this.i != null) {
                            b.this.o.removeCallbacks(a.this.i);
                        }
                        if (a.this.b() == 1 || a.this.j) {
                            b.this.a(string2, a.this.b(), a.this.unitId, a.this.placementId, a.this.k);
                        }
                    } else if (a.this.j) {
                        b.this.a(string2, a.this.b(), a.this.unitId, a.this.placementId, a.this.k);
                    }
                    if (n2 == -1) {
                        b.b(a.this.b, a.this.unitId);
                    }
                    if (Looper.myLooper() != null && bl) {
                        Looper.loop();
                    }
                }
            });
            b.this.a(thread);
        }

        public final void a(com.mbridge.msdk.b.a.a a2) {
            this.k = a2;
        }

        public final void a(Runnable runnable) {
            this.i = runnable;
        }

        public final void a(List<String> list) {
            this.g = list;
        }

        @Override
        public final void a(List<com.mbridge.msdk.foundation.same.net.c.b> list, final CampaignUnit campaignUnit) {
            b.this.w = true;
            b.this.a(true, this.k, null);
            Thread thread = new Thread(new Runnable(){

                public final void run() {
                    boolean bl;
                    com.mbridge.msdk.mbnative.a.b<String, List<Campaign>> b2;
                    boolean bl2 = MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD;
                    int n2 = 1;
                    if (bl2 && Looper.myLooper() == null) {
                        Looper.prepare();
                        bl = true;
                    } else {
                        bl = false;
                    }
                    if (a.this.i != null) {
                        b.this.o.removeCallbacks(a.this.i);
                    }
                    Map map = e;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("0_");
                    stringBuilder.append(a.this.unitId);
                    if (map.containsKey((Object)stringBuilder.toString())) {
                        Map map2 = e;
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("0_");
                        stringBuilder2.append(a.this.unitId);
                        map2.remove((Object)stringBuilder2.toString());
                    }
                    if (a.this.f > 0) {
                        if (campaignUnit.ads.size() > a.this.f) {
                            a a2 = a.this;
                            a2.c = a2.f;
                        } else {
                            a.this.c = campaignUnit.ads.size();
                        }
                    } else if (a.this.f == -1) {
                        a.this.c = 0;
                    } else if (a.this.f == -3) {
                        a.this.c = campaignUnit.ads.size();
                    } else if (a.this.f == -2) {
                        if (campaignUnit.getTemplate() == 3) {
                            if (a.this.e != 0) {
                                a a3 = a.this;
                                a3.c = a3.e;
                            }
                        } else if (a.this.d != 0) {
                            a a4 = a.this;
                            a4.c = a4.d;
                        }
                        if (a.this.c <= 0) {
                            int n3 = (Integer)h.get((Object)a.this.unitId);
                            a.this.c = n3;
                        }
                    }
                    if (campaignUnit.ads.size() < a.this.c) {
                        a.this.c = campaignUnit.ads.size();
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < campaignUnit.ads.size(); ++i2) {
                        CampaignEx campaignEx = (CampaignEx)campaignUnit.ads.get(i2);
                        campaignEx.setCampaignUnitId(a.this.unitId);
                        if (arrayList.size() < a.this.c && campaignEx.getOfferType() != 99) {
                            arrayList.add((Object)campaignEx);
                            if (!TextUtils.isEmpty((CharSequence)campaignEx.getVideoUrlEncode())) {
                                arrayList2.add((Object)campaignEx);
                            }
                        }
                        b.this.a(b.this.t, (Campaign)campaignEx);
                    }
                    b.a(b.this, (List)arrayList2, a.this.unitId);
                    if (campaignUnit.getAds().get(0) != null) {
                        n2 = ((CampaignEx)campaignUnit.getAds().get(0)).getType();
                    }
                    if ((b2 = c.a(n2)) != null) {
                        b2.a(a.this.unitId, (List<Campaign>)arrayList);
                    }
                    b.a(a.this.b, a.this.unitId);
                    if (Looper.myLooper() != null && bl) {
                        Looper.loop();
                    }
                    if (campaignUnit.getAds().get(0) != null) {
                        com.mbridge.msdk.click.b.a(com.mbridge.msdk.foundation.controller.b.d().g(), ((CampaignEx)campaignUnit.getAds().get(0)).getMaitve(), ((CampaignEx)campaignUnit.getAds().get(0)).getMaitve_src());
                    }
                }
            });
            b.this.a(thread);
        }

        @Override
        public final void a(boolean bl) {
            this.h = bl;
        }

        public final void b(int n2) {
            this.d = n2;
        }

        @Override
        public final void b(final List<Frame> list) {
            Thread thread = new Thread(new Runnable(){

                public final void run() {
                    boolean bl;
                    List list2;
                    if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                        Looper.prepare();
                        bl = true;
                    } else {
                        bl = false;
                    }
                    if (!a.this.h && a.this.i != null) {
                        b.this.o.removeCallbacks(a.this.i);
                    }
                    if ((list2 = list) != null && list2.size() > 0) {
                        Iterator iterator = list.iterator();
                        while (iterator.hasNext()) {
                            for (Campaign campaign : ((Frame)iterator.next()).getCampaigns()) {
                                b.this.a(b.this.t, campaign);
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put((Object)System.currentTimeMillis(), (Object)list);
                        Map map = e;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("1_");
                        stringBuilder.append(a.this.unitId);
                        if (map.containsKey((Object)stringBuilder.toString())) {
                            Map map2 = e;
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("1_");
                            stringBuilder2.append(a.this.unitId);
                            map2.remove((Object)stringBuilder2.toString());
                        }
                        Map map3 = e;
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("1_");
                        stringBuilder3.append(a.this.unitId);
                        map3.put((Object)stringBuilder3.toString(), (Object)hashMap);
                    }
                    if (Looper.myLooper() != null && bl) {
                        Looper.loop();
                    }
                }
            });
            b.this.a(thread);
        }

        public final void b(boolean bl) {
            this.j = bl;
        }

        public final void c(int n2) {
            this.e = n2;
        }

        public final void d(int n2) {
            this.c = n2;
        }

    }

    public final class b
    implements Runnable {
        private int b;
        private com.mbridge.msdk.foundation.same.e.d c;
        private int d;
        private String e;
        private String f;
        private com.mbridge.msdk.b.a.a g;
        private boolean h = false;

        public b(int n2, com.mbridge.msdk.foundation.same.e.d d2, int n3, String string2, String string3) {
            this.b = n2;
            this.c = d2;
            this.d = n3;
            this.e = string2;
            this.f = string3;
        }

        public final void a(com.mbridge.msdk.b.a.a a2) {
            this.g = a2;
        }

        public final void a(String string2) {
            this.e = string2;
        }

        public final void a(boolean bl) {
            this.h = bl;
        }

        public final void run() {
            this.c.a(true);
            int n2 = this.b;
            if (n2 != 1) {
                if (n2 != 2) {
                    return;
                }
                b.this.a("REQUEST_TIMEOUT", this.d, this.e, this.f, this.g);
                return;
            }
            b.this.w = true;
            if (this.h || this.d == 1) {
                b.this.a("REQUEST_TIMEOUT", this.d, this.e, this.f, this.g);
            }
        }
    }

}

