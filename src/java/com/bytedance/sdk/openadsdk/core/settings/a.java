/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.settings;

import com.bytedance.sdk.openadsdk.core.settings.g;
import com.bytedance.sdk.openadsdk.core.settings.o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class a {
    public int A;
    public boolean B;
    public boolean C;
    public boolean D;
    public int E;
    public int F;
    public boolean G;
    public int H;
    public int I;
    public int J;
    public int K;
    public long L;
    public String M;
    public String N;
    public List<g> O;
    public List<g> P;
    public String a;
    public int b = 1;
    public int c = 1;
    public int d = 2;
    public int e = 1;
    public int f = 100;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean t;
    public int u;
    public List<String> v;
    public int w;
    public int x;
    public int y;
    public int z;

    public a(String string, int n2) {
        this.g = 0;
        this.h = 2;
        this.i = 1;
        this.j = 3;
        this.k = 30;
        this.l = 1;
        this.m = 1;
        this.n = 2;
        this.o = 1500;
        this.p = 2;
        this.q = -1;
        this.r = 0;
        this.s = 5;
        this.t = false;
        this.u = 0;
        this.w = 2;
        this.x = -1;
        this.y = 0;
        this.z = 0;
        this.A = 5;
        this.B = true;
        this.C = false;
        this.D = false;
        this.E = 0;
        this.F = -1;
        this.G = false;
        this.H = 60000;
        this.I = 2;
        this.J = 1000;
        this.K = 1;
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.a = string;
        this.c = n2;
    }

    public a(JSONObject jSONObject) {
        boolean bl;
        int n2;
        int n3;
        int n4;
        int n5;
        String string;
        int n6;
        int n7;
        int n8 = 0;
        this.g = 0;
        this.h = 2;
        this.i = 1;
        this.j = 3;
        this.k = 30;
        this.l = 1;
        this.m = 1;
        this.n = 2;
        this.o = 1500;
        this.p = 2;
        this.q = -1;
        this.r = 0;
        this.s = 5;
        this.t = false;
        this.u = 0;
        this.w = 2;
        this.x = -1;
        this.y = 0;
        this.z = 0;
        this.A = 5;
        this.B = true;
        this.C = false;
        this.D = false;
        this.E = 0;
        this.F = -1;
        this.G = false;
        this.H = 60000;
        this.I = 2;
        this.J = 1000;
        this.K = 1;
        this.O = new ArrayList();
        this.P = new ArrayList();
        if (jSONObject == null) {
            return;
        }
        this.a = jSONObject.optString("code_id");
        this.b = jSONObject.optInt("auto_play", 1);
        this.F = jSONObject.optInt("endcard_close_time", -1);
        this.c = jSONObject.optInt("voice_control", 1);
        this.d = jSONObject.optInt("rv_preload", 2);
        this.e = jSONObject.optInt("nv_preload", 1);
        this.f = jSONObject.optInt("proportion_watching", 100);
        this.g = jSONObject.optInt("skip_time_displayed", 0);
        this.h = jSONObject.optInt("video_skip_result", 2);
        this.i = jSONObject.optInt("reg_creative_control", 1);
        this.j = jSONObject.optInt("play_bar_show_time", 3);
        this.k = n2 = jSONObject.optInt("rv_skip_time", 30);
        if (n2 < 0) {
            this.k = 30;
        }
        this.l = jSONObject.optInt("voice_control", 2);
        this.m = jSONObject.optInt("if_show_win", 1);
        this.n = jSONObject.optInt("sp_preload", 2);
        this.o = jSONObject.optInt("stop_time", 1500);
        this.p = jSONObject.optInt("native_playable_delay", 2);
        this.q = jSONObject.optInt("time_out_control", -1);
        this.x = jSONObject.optInt("playable_close_time", -1);
        this.r = jSONObject.optInt("playable_reward_type", 0);
        this.u = jSONObject.optInt("reward_is_callback", 0);
        this.s = n6 = jSONObject.optInt("iv_skip_time", 5);
        if (n6 < 0) {
            this.s = 5;
        }
        this.a(jSONObject.optJSONArray("parent_tpl_ids"));
        this.w = jSONObject.optInt("slot_type", 2);
        this.t = jSONObject.optBoolean("close_on_click", false);
        this.y = jSONObject.optInt("allow_system_back", 0);
        this.z = jSONObject.optInt("splash_skip_time", 0);
        this.A = jSONObject.optInt("splash_image_count_down_time", 5);
        this.C = jSONObject.optBoolean("splash_count_down_time_off", false);
        this.D = jSONObject.optBoolean("splash_close_on_click", false);
        this.E = n5 = jSONObject.optInt("splash_load_strategy", 0);
        if (n5 < 0 || n5 > 1) {
            this.E = 0;
        }
        this.B = jSONObject.optBoolean("allow_mediaview_click", true);
        this.H = n3 = jSONObject.optInt("total_time_out", 60000);
        if (n3 <= 0 || n3 > 1800000) {
            this.H = 60000;
        }
        this.I = n7 = jSONObject.optInt("req_parallel_num", 2);
        if (n7 < 1 || n7 > 4) {
            this.I = 2;
        }
        this.J = jSONObject.optInt("bidding_token_tmax", 1000);
        this.K = n4 = jSONObject.optInt("ad_load_type", 1);
        if (n4 < 1 || n4 > 2) {
            this.K = 1;
        }
        this.G = bl = jSONObject.optBoolean("is_mediation", false);
        if (bl) {
            o.ai().ad();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            JSONArray jSONArray = jSONObject.optJSONArray("mediation_config");
            while (n8 < jSONArray.length()) {
                JSONObject jSONObject2 = jSONArray.optJSONObject(n8);
                String string2 = jSONObject2.optString("adn_name");
                String string3 = jSONObject2.optString("adn_slot_id");
                int n9 = jSONObject2.optInt("ad_expired_time", 3600000);
                int n10 = jSONObject2.optInt("req_bidding_type", 2);
                String string4 = jSONObject2.optString("rit_cpm");
                int n11 = jSONObject2.optInt("show_sort");
                int n12 = jSONObject2.optInt("layer_time_out", 2000);
                int n13 = n12 > 0 && n12 <= 60000 ? n12 : 2000;
                JSONObject jSONObject3 = jSONObject2.optJSONObject("server_params");
                if (n10 == 2) {
                    String string5 = jSONObject3 == null ? "" : jSONObject3.toString();
                    g g2 = new g(string2, string3, n9, n10, string4, n11, n13, string5);
                    arrayList.add((Object)g2);
                } else if (n10 == 0) {
                    String string6 = jSONObject3 == null ? "" : jSONObject3.toString();
                    g g3 = new g(string2, string3, n9, n10, string4, n11, n13, string6);
                    arrayList2.add((Object)g3);
                }
                ++n8;
            }
            this.O = arrayList;
            this.P = arrayList2;
            Collections.sort((List)arrayList);
            Collections.sort(this.P);
        }
        if (!a.a(this.c)) {
            this.c = 1;
        }
        if (!a.a(this.l)) {
            this.l = 1;
        }
        this.L = jSONObject.optLong("waterfall_id");
        this.M = string = jSONObject.optString("waterfall_version");
        this.N = string;
    }

    private static boolean a(int n2) {
        int n3 = 1;
        if (n2 != n3) {
            if (n2 == 2) {
                return n3;
            }
            n3 = 0;
        }
        return n3;
    }

    /*
     * Exception decompiling
     */
    public void a(JSONArray var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl28.1 : RETURN : trying to set 1 previously set to 0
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
}

