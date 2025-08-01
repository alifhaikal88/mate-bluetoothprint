/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.nativeexpress.a;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.a;
import com.bytedance.sdk.openadsdk.core.model.c;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.r;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class b {
    private static String a(q.a a2) {
        if (a2 != null) {
            return a2.i();
        }
        return "";
    }

    public static String a(q q2, String string) {
        if (q2 == null) {
            return null;
        }
        List<n> list = q2.Q();
        if (list != null) {
            if (list.size() <= 0) {
                return null;
            }
            for (n n2 : list) {
                if (n2 == null || !TextUtils.equals((CharSequence)string, (CharSequence)n2.a())) continue;
                return n2.g();
            }
        }
        return null;
    }

    public static Map<String, String> a(q q2) {
        if (q2 == null) {
            return null;
        }
        List<n> list = q2.Q();
        HashMap hashMap = null;
        if (list != null) {
            if (list.size() <= 0) {
                return null;
            }
            hashMap = new HashMap();
            for (n n2 : list) {
                if (n2 == null) continue;
                hashMap.put((Object)n2.a(), (Object)n2.g());
            }
        }
        return hashMap;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static JSONObject a(float f2, float f3, boolean bl, q q2) {
        Iterator iterator;
        JSONArray jSONArray;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2;
            JSONObject jSONObject3;
            jSONObject.put("platform", (Object)"android");
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("width", (double)f2);
            jSONObject4.put("height", (double)f3);
            if (bl) {
                jSONObject4.put("isLandscape", true);
            }
            jSONObject.put("AdSize", (Object)jSONObject4);
            boolean bl2 = q2 instanceof r;
            if (bl2 && ((r)q2).bw()) {
                jSONObject2 = new JSONObject();
                jSONObject.put("choose_ui_data", (Object)jSONObject2);
                a.a a2 = ((r)q2).bx();
                jSONObject3 = a2.b();
                if (TextUtils.isEmpty((CharSequence)a2.h())) {
                    jSONObject3.put("data", (Object)b.b(a2));
                }
            } else {
                jSONObject.put("creative", (Object)b.a(false, q2));
                jSONObject.put("template_Plugin", (Object)b.b(q2.I()));
                jSONObject.put("diff_template_Plugin", (Object)b.a(q2.I()));
                return jSONObject;
            }
            jSONObject2.put("tpl_info", (Object)jSONObject3);
            jSONArray = new JSONArray();
            jSONObject.put("creatives", (Object)jSONArray);
            iterator = ((r)q2).by().iterator();
        }
        catch (Exception exception) {
            return null;
        }
        while (iterator.hasNext()) {
            q q3 = (q)iterator.next();
            JSONObject jSONObject5 = b.a(false, q3);
            if (jSONObject5 == null) continue;
            jSONObject5.put("template_Plugin", (Object)b.b(q3.I()));
            jSONObject5.put("diff_template_Plugin", (Object)b.a(q3.I()));
            jSONArray.put((Object)jSONObject5);
        }
        return jSONObject;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static JSONObject a(boolean var0, q var1_1) {
        var2_2 = new JSONObject();
        try {
            var2_2.put("button_text", (Object)var1_1.X());
            if (var1_1.N() != null) {
                var37_3 = var1_1.N();
                if (var37_3 != null && !TextUtils.isEmpty((CharSequence)var1_1.N().a())) {
                    var2_2.put("icon", (Object)var1_1.N().a());
                } else {
                    var2_2.put("icon", (Object)"");
                }
            }
            var4_4 = new JSONArray();
            if (var1_1.Q() != null) {
                for (var5_5 = 0; var5_5 < var1_1.Q().size(); ++var5_5) {
                    var31_7 = (n)var1_1.Q().get(var5_5);
                    var32_6 = new JSONObject();
                    var32_6.put("height", var31_7.c());
                    var32_6.put("width", var31_7.b());
                    var32_6.put("url", (Object)var31_7.a());
                    var4_4.put((Object)var32_6);
                }
            }
            var2_2.put("image", (Object)var4_4);
            var2_2.put("image_mode", var1_1.ad());
            var2_2.put("interaction_type", var1_1.M());
            var2_2.put("interaction_method", var1_1.p());
            var2_2.put("is_compliance_template", b.a());
            var2_2.put("title", (Object)var1_1.V());
            var2_2.put("description", (Object)var1_1.W());
            var2_2.put("source", (Object)var1_1.L());
            if (var1_1.aa() != null) {
                var2_2.put("comment_num", var1_1.aa().e());
                var2_2.put("score", var1_1.aa().d());
                var2_2.put("app_size", var1_1.aa().f());
                var2_2.put("app", (Object)var1_1.aa().g());
            }
            if ((var14_8 = var1_1.K()) == null) ** GOTO lbl45
            var15_9 = var14_8.r();
            var16_10 = var14_8.f();
            var18_11 = var14_8.w();
        }
        catch (Exception v0) {
            return null;
        }
        var19_12 = var18_11;
        Double.isNaN((double)var19_12);
        var22_13 = var16_10 * var19_12;
        var15_9.put("video_duration", var22_13);
        var2_2.put("video", (Object)var15_9);
lbl45: // 2 sources:
        if (var1_1.I() == null) return var2_2;
        var2_2.put("dynamic_creative", (Object)var1_1.I().j());
        return var2_2;
    }

    public static boolean a() {
        return true;
    }

    private static String b(q.a a2) {
        String string;
        if (a2 != null) {
            string = a2.h();
            if (TextUtils.isEmpty((CharSequence)string) && com.bytedance.sdk.component.adexpress.a.b.a.c(a2.e()) != null) {
                return com.bytedance.sdk.component.adexpress.a.b.a.c(a2.e()).e();
            }
        } else {
            string = "";
        }
        return string;
    }
}

