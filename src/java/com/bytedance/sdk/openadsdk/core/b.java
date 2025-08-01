/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.util.Pair
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.openadsdk.FilterWord
 *  com.bytedance.sdk.openadsdk.core.g.b.c
 *  com.bytedance.sdk.openadsdk.j.a
 *  com.bytedance.sdk.openadsdk.j.b
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.g.a.a.e;
import com.bytedance.sdk.openadsdk.core.g.a.b;
import com.bytedance.sdk.openadsdk.core.model.a;
import com.bytedance.sdk.openadsdk.core.model.c;
import com.bytedance.sdk.openadsdk.core.model.d;
import com.bytedance.sdk.openadsdk.core.model.h;
import com.bytedance.sdk.openadsdk.core.model.j;
import com.bytedance.sdk.openadsdk.core.model.k;
import com.bytedance.sdk.openadsdk.core.model.l;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.p;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.s;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class b {
    private static int a(com.bykv.vk.openvk.component.video.api.c.b b2, boolean bl) {
        if (b2 == null) {
            return 413;
        }
        if (TextUtils.isEmpty((CharSequence)b2.k())) {
            return 414;
        }
        if (!bl && TextUtils.isEmpty((CharSequence)b2.j())) {
            return 415;
        }
        return 200;
    }

    private static int a(c c2) {
        if (c2 == null) {
            return 407;
        }
        if (TextUtils.isEmpty((CharSequence)c2.a())) {
            return 408;
        }
        return 200;
    }

    private static int a(j j2) {
        if (j2 == null) {
            return 200;
        }
        if (TextUtils.isEmpty((CharSequence)j2.a())) {
            return 403;
        }
        if (TextUtils.isEmpty((CharSequence)j2.b())) {
            return 404;
        }
        if (j2.c() != 1 && j2.c() != 2) {
            return 405;
        }
        return 200;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private static int a(q var0) {
        if (var0 == null) {
            return 401;
        }
        if (TextUtils.isEmpty((CharSequence)var0.Y()) != false) return 402;
        if (var0.Y().length() <= 1) {
            return 402;
        }
        if (var0.be() == 0) {
            var1_1 = b.a(var0.ab());
            if (var1_1 != 200) {
                return var1_1;
            }
        } else {
            var1_1 = 200;
        }
        if (var0.av()) {
            var4_2 = var0.aT();
            if (var4_2 < 0) {
                var4_2 = var0.D() != null ? var0.D().getDurationSlotType() : var0.aS();
            }
            var5_3 = ac.c(var4_2);
            if (var0.bd()) {
                var5_3 = "fullscreen_interstitial_ad";
            }
            if (TextUtils.isEmpty((CharSequence)var0.aw())) {
                com.bytedance.sdk.openadsdk.b.c.b(var0, var5_3, "load_html_fail", null);
                return 401;
            }
            com.bytedance.sdk.openadsdk.b.c.b(var0, var5_3, "load_html_success", null);
        }
        if ((var2_4 = var0.M()) != 2 && var2_4 != 3) {
            if (var2_4 == 4 && (var1_1 = b.a(var0.aa())) != 200) {
                return var1_1;
            }
        } else if (b.b(var0) && TextUtils.isEmpty((CharSequence)var0.P())) {
            return 406;
        }
        if (var0.at() != false) return var1_1;
        var3_5 = var0.ad();
        if (var3_5 != 2 && var3_5 != 3 && var3_5 != 4) {
            if (var3_5 != 5 && var3_5 != 15) {
                if (var3_5 != 16) {
                    if (var3_5 != 50) {
                        return var1_1;
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000: // 3 sources:
            {
                if ((var1_1 = b.a(var0.K(), var0.at())) == 200) return var1_1;
                return var1_1;
            }
        }
        if ((var1_1 = b.a(var0.Q())) == 200) return var1_1;
        return var1_1;
    }

    private static int a(List<n> list) {
        if (list == null) {
            return 409;
        }
        if (list.size() <= 0) {
            return 410;
        }
        for (n n2 : list) {
            if (n2 == null) {
                return 411;
            }
            if (!TextUtils.isEmpty((CharSequence)n2.a())) continue;
            return 412;
        }
        return 200;
    }

    private static Pair<com.bytedance.sdk.openadsdk.core.g.a, b.a> a(String string, int n2, int n3) {
        int n4;
        if (TextUtils.isEmpty((CharSequence)string)) {
            return null;
        }
        int n5 = 0;
        if (n3 != 1 && n3 != 5) {
            n5 = ad.c(o.a());
            n4 = ad.d(o.a());
            if (n2 == 2) {
                int n6 = n5;
                n5 = n4;
                n4 = n6;
            }
        } else {
            n4 = 0;
        }
        e e2 = new e(o.a(), n5, n4);
        return new Pair((Object)((com.bytedance.sdk.openadsdk.core.g.a.b)e2).a(string, (List<com.bytedance.sdk.openadsdk.core.g.b.c>)new ArrayList()), (Object)e2.f);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Pair<a, ArrayList<Integer>> a(JSONObject jSONObject, AdSlot adSlot, s s2, com.bytedance.sdk.openadsdk.core.model.b b2) {
        int n2;
        a a2;
        ArrayList arrayList;
        block8 : {
            String string;
            String string2;
            int n3;
            JSONArray jSONArray;
            if (jSONObject == null) {
                return null;
            }
            try {
                a2 = new a();
                a2.a(jSONObject.optString("request_id"));
                a2.a(jSONObject.optInt("ret"));
                a2.b(jSONObject.optString("message"));
                string = jSONObject.optString("gdid_encrypted");
                if (jSONObject.has("choose_ui_data")) {
                    a2.a(jSONObject.optJSONObject("choose_ui_data"));
                    a2.a(true);
                }
                string2 = jSONObject.optString("auction_price");
                if (a2.b() != 0) {
                    return null;
                }
                jSONArray = jSONObject.optJSONArray("creatives");
                arrayList = new ArrayList();
                if (jSONArray == null) break block8;
                n3 = jSONArray.length();
            }
            catch (Throwable throwable) {
                com.bytedance.sdk.component.utils.l.e("AdInfoFactory", throwable.getMessage());
                return null;
            }
            for (n2 = 0; n2 < jSONArray.length(); ++n2) {
                q q2 = b.a(jSONArray.optJSONObject(n2), adSlot, s2);
                int n4 = b.a(q2);
                if (n4 != 200) {
                    arrayList.add((Object)n4);
                    continue;
                }
                q2.i(string2);
                if (!TextUtils.isEmpty((CharSequence)string)) {
                    q2.y(string);
                }
                a2.a(q2);
            }
            n2 = n3;
        }
        b.a(n2, a2, (ArrayList<Integer>)arrayList, b2);
        return new Pair((Object)a2, (Object)arrayList);
    }

    private static com.bykv.vk.openvk.component.video.api.c.b a(JSONObject jSONObject, q q2) {
        if (jSONObject == null) {
            return null;
        }
        com.bykv.vk.openvk.component.video.api.c.b b2 = new com.bykv.vk.openvk.component.video.api.c.b();
        b2.b(jSONObject.optInt("cover_height"));
        b2.c(jSONObject.optInt("cover_width"));
        b2.a(jSONObject.optString("resolution"));
        b2.a(jSONObject.optLong("size"));
        double d2 = jSONObject.optDouble("video_duration", 0.0);
        b2.a(d2);
        int n2 = 1;
        int n3 = jSONObject.optInt("replay_time", n2);
        if (d2 > 15.0 || q2.u() == n2 || !q.c(q2)) {
            n3 = 1;
        }
        b2.j(n3);
        b2.b(jSONObject.optString("cover_url"));
        b2.c(jSONObject.optString("video_url"));
        b2.d(jSONObject.optString("endcard"));
        b2.e(jSONObject.optString("playable_download_url"));
        b2.f(jSONObject.optString("file_hash"));
        b2.h(jSONObject.optInt("if_playable_loading_show", 0));
        b2.i(jSONObject.optInt("remove_loading_page_type", 0));
        b2.a(jSONObject.optInt("fallback_endcard_judge", 0));
        b2.e(jSONObject.optInt("video_preload_size", 307200));
        b2.f(jSONObject.optInt("reward_video_cached_type", 0));
        b2.g(jSONObject.optInt("execute_cached_type", 0));
        if (jSONObject.optDouble("endcard_render", 0.0) != 1.0) {
            n2 = 0;
        }
        b2.d(n2);
        return b2;
    }

    public static q a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return b.a(jSONObject, null, null);
    }

    private static q a(JSONObject jSONObject, AdSlot adSlot, s s2) {
        JSONObject jSONObject2;
        q q2;
        int n2;
        String string;
        block66 : {
            int n3;
            block65 : {
                com.bykv.vk.openvk.component.video.api.c.b b2;
                com.bykv.vk.openvk.component.video.api.c.b b3;
                block63 : {
                    String string2;
                    block64 : {
                        block62 : {
                            JSONObject jSONObject3;
                            JSONArray jSONArray;
                            JSONArray jSONArray2;
                            JSONArray jSONArray3;
                            JSONObject jSONObject4;
                            JSONObject jSONObject5;
                            JSONArray jSONArray4;
                            JSONObject jSONObject6;
                            JSONObject jSONObject7;
                            if (jSONObject == null) {
                                return null;
                            }
                            q2 = q.b();
                            q2.r(jSONObject.optInt("interaction_type"));
                            q2.l(jSONObject.optString("target_url"));
                            q2.q(jSONObject.optString("ad_id"));
                            q2.r(jSONObject.optString("app_log_url"));
                            q2.k(jSONObject.optString("source"));
                            q2.v(jSONObject.optInt("dislike_control", 0));
                            q2.m(jSONObject.optInt("play_bar_show_time", -200));
                            q2.t(jSONObject.optString("gecko_id"));
                            if (jSONObject.has("set_click_type")) {
                                JSONObject jSONObject8 = jSONObject.optJSONObject("set_click_type");
                                q2.b(jSONObject8.optDouble("cta", 2.0));
                                q2.a(jSONObject8.optDouble("other", 1.0));
                            }
                            q2.d(jSONObject.optJSONObject("extension"));
                            JSONObject jSONObject9 = jSONObject.optJSONObject("icon");
                            q2.d(jSONObject.optBoolean("screenshot", false));
                            q2.k(jSONObject.optInt("play_bar_style", 0));
                            q2.u(jSONObject.optString("market_url", ""));
                            q2.i(jSONObject.optInt("video_adaptation", 0));
                            q2.f(jSONObject.optInt("feed_video_opentype", 0));
                            q2.b(jSONObject.optJSONObject("session_params"));
                            q2.i(jSONObject.optString("auction_price", ""));
                            q2.A(jSONObject.optInt("mrc_report", 0));
                            if (jSONObject.optBoolean("isMrcReportFinish", false)) {
                                q2.aA();
                            }
                            if ((jSONObject7 = jSONObject.optJSONObject("render")) != null) {
                                q2.g(jSONObject7.optInt("render_sequence", 0));
                                q2.h(jSONObject7.optInt("backup_render_control", 1));
                                q2.B(jSONObject7.optInt("reserve_time", 100));
                                q2.C(jSONObject7.optInt("render_thread", 0));
                            }
                            int n4 = s2 != null ? s2.f : 1;
                            q2.d(jSONObject.optInt("render_control", n4));
                            if (jSONObject9 != null) {
                                n n5 = new n();
                                n5.a(jSONObject9.optString("url"));
                                n5.b(jSONObject9.optInt("height"));
                                n5.a(jSONObject9.optInt("width"));
                                q2.a(n5);
                            }
                            if ((jSONObject5 = jSONObject.optJSONObject("reward_data")) != null) {
                                q2.c(jSONObject5.optInt("reward_amount", 0));
                                q2.g(jSONObject5.optString("reward_name", ""));
                            }
                            if ((jSONObject6 = jSONObject.optJSONObject("cover_image")) != null) {
                                n n6 = new n();
                                n6.a(jSONObject6.optString("url"));
                                n6.b(jSONObject6.optInt("height"));
                                n6.a(jSONObject6.optInt("width"));
                                q2.b(n6);
                            }
                            if ((jSONArray = jSONObject.optJSONArray("image")) != null) {
                                for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                                    n n7 = new n();
                                    JSONObject jSONObject10 = jSONArray.optJSONObject(i2);
                                    n7.a(jSONObject10.optString("url"));
                                    n7.b(jSONObject10.optInt("height"));
                                    n7.a(jSONObject10.optInt("width"));
                                    n7.a(jSONObject10.optBoolean("image_preview"));
                                    n7.b(jSONObject10.optString("image_key"));
                                    q2.c(n7);
                                }
                            }
                            if ((jSONArray4 = jSONObject.optJSONArray("show_url")) != null) {
                                for (int i3 = 0; i3 < jSONArray4.length(); ++i3) {
                                    q2.S().add((Object)jSONArray4.optString(i3));
                                }
                            }
                            if ((jSONArray3 = jSONObject.optJSONArray("click_url")) != null) {
                                for (int i4 = 0; i4 < jSONArray3.length(); ++i4) {
                                    q2.T().add((Object)jSONArray3.optString(i4));
                                }
                            }
                            if ((jSONArray2 = jSONObject.optJSONArray("play_start")) != null) {
                                for (int i5 = 0; i5 < jSONArray2.length(); ++i5) {
                                    q2.U().add((Object)jSONArray2.optString(i5));
                                }
                            }
                            if ((jSONObject3 = jSONObject.optJSONObject("click_area")) != null) {
                                h h2 = new h();
                                h2.a = jSONObject3.optBoolean("click_upper_content_area", true);
                                h2.b = jSONObject3.optBoolean("click_upper_non_content_area", true);
                                h2.c = jSONObject3.optBoolean("click_lower_content_area", true);
                                h2.d = jSONObject3.optBoolean("click_lower_non_content_area", true);
                                h2.e = jSONObject3.optBoolean("click_button_area", true);
                                h2.f = jSONObject3.optBoolean("click_video_area", true);
                                q2.a(h2);
                            }
                            if ((jSONObject4 = jSONObject.optJSONObject("adslot")) != null) {
                                q2.a(b.c(jSONObject4));
                            } else {
                                q2.a(adSlot);
                            }
                            if (adSlot == null) break block62;
                            Map<String, Object> map = adSlot.getRequestExtraMap();
                            if (map == null || !map.containsKey((Object)"admob_watermark")) break block63;
                            string2 = String.valueOf((Object)map.get((Object)"admob_watermark"));
                            break block64;
                        }
                        string2 = jSONObject.optString("identificationOverlayContent");
                    }
                    q2.z(string2);
                }
                q2.l(jSONObject.optInt("intercept_flag", 0));
                q2.m(jSONObject.optString("phone_num"));
                q2.n(jSONObject.optString("title"));
                q2.o(jSONObject.optString("description"));
                q2.p(jSONObject.optString("button_text"));
                q2.j(jSONObject.optInt("ad_logo", 1));
                q2.s(jSONObject.optString("ext"));
                q2.p(jSONObject.optInt("cover_click_area", 0));
                q2.s(jSONObject.optInt("image_mode"));
                q2.u(jSONObject.optInt("orientation", 1));
                q2.a((float)jSONObject.optDouble("aspect_ratio", 100.0));
                q2.p(jSONObject.optInt("cover_click_area", 0));
                JSONObject jSONObject11 = jSONObject.optJSONObject("app");
                JSONObject jSONObject12 = jSONObject.optJSONObject("deep_link");
                q2.a(b.e(jSONObject11));
                q2.a(b.f(jSONObject.optJSONObject("interaction_method_params")));
                q2.a(b.h(jSONObject12));
                q2.a(new t(jSONObject));
                JSONArray jSONArray = jSONObject.optJSONArray("filter_words");
                if (jSONArray != null) {
                    for (int i6 = 0; i6 < jSONArray.length(); ++i6) {
                        FilterWord filterWord = b.d(jSONArray.optJSONObject(i6));
                        if (filterWord == null || !filterWord.isValid()) continue;
                        q2.a(filterWord);
                    }
                }
                q2.t(jSONObject.optInt("count_down"));
                q2.b(jSONObject.optLong("expiration_time"));
                q2.G(jSONObject.optInt("video_encode_type", 0));
                q2.F(0);
                JSONObject jSONObject13 = jSONObject.optJSONObject("video");
                if (jSONObject13 != null) {
                    b2 = b.a(jSONObject13, q2);
                    q2.b(b2);
                } else {
                    b2 = null;
                }
                JSONObject jSONObject14 = jSONObject.optJSONObject("h265_video");
                if (jSONObject14 != null) {
                    b3 = b.a(jSONObject14, q2);
                    q2.c(b3);
                } else {
                    b3 = null;
                }
                if (Build.VERSION.SDK_INT >= 26 && q2.aL() != 0) {
                    if (b3 != null && b2 != null) {
                        if (TextUtils.isEmpty((CharSequence)b3.l())) {
                            b3.d(b2.l());
                        }
                        if (TextUtils.isEmpty((CharSequence)b3.m())) {
                            b3.e(b2.m());
                        }
                        b3.d(b2.d());
                    }
                    if (b3 != null) {
                        q2.a(b3);
                    } else {
                        q2.a(b2);
                    }
                } else {
                    q2.a(b2);
                    q2.G(0);
                }
                JSONObject jSONObject15 = jSONObject.optJSONObject("download_conf");
                if (jSONObject15 != null) {
                    q2.a(b.g(jSONObject15));
                }
                q2.a(b.i(jSONObject.optJSONObject("media_ext")));
                JSONObject jSONObject16 = jSONObject.optJSONObject("tpl_info");
                if (jSONObject16 != null) {
                    ArrayList arrayList;
                    q.a a2;
                    block61 : {
                        a2 = new q.a();
                        a2.b(jSONObject16.optString("id"));
                        a2.c(jSONObject16.optString("md5"));
                        a2.d(jSONObject16.optString("url"));
                        a2.e(jSONObject16.optString("data"));
                        a2.f(jSONObject16.optString("diff_data"));
                        String string3 = jSONObject16.optString("dynamic_creative");
                        a2.g(string3);
                        a2.a(jSONObject16.optString("version"));
                        a2.h(jSONObject16.optString("media_view"));
                        arrayList = new ArrayList();
                        JSONArray jSONArray5 = new JSONObject(string3).optJSONArray("tag_ids");
                        if (jSONArray5 == null) break block61;
                        int n8 = 0;
                        do {
                            if (n8 >= jSONArray5.length()) break;
                            arrayList.add((Object)jSONArray5.optInt(n8));
                            ++n8;
                        } while (true);
                    }
                    try {
                        a2.a((List<Integer>)arrayList);
                    }
                    catch (JSONException jSONException) {
                        com.bytedance.sdk.component.utils.l.e("AdInfoFactory", jSONException.getMessage());
                    }
                    q2.a(a2);
                }
                q2.j(jSONObject.optString("creative_extra"));
                q2.e(jSONObject.optInt("if_block_lp", 0));
                q2.n(jSONObject.optInt("cache_sort", 1));
                q2.o(jSONObject.optInt("if_sp_cache", 0));
                JSONObject jSONObject17 = jSONObject.optJSONObject("splash_control");
                if (jSONObject17 != null) {
                    q2.a(b.b(jSONObject17));
                }
                q2.w(jSONObject.optInt("is_package_open", 1));
                q2.h(jSONObject.optString("ad_info", null));
                n2 = 2;
                q2.q(jSONObject.optInt("ua_policy", n2));
                q2.x(jSONObject.optInt("playable_duration_time", 20));
                q2.y(jSONObject.optInt("playable_endcard_close_time", -1));
                q2.z(jSONObject.optInt("endcard_close_time", -1));
                q2.a(jSONObject.optInt("interaction_method"));
                q2.v(jSONObject.optString("dsp_html"));
                JSONObject jSONObject18 = jSONObject.optJSONObject("loading_page");
                if (jSONObject18 != null) {
                    q2.D(jSONObject18.optInt("loading_landingpage_type", 0));
                    JSONArray jSONArray6 = jSONObject18.optJSONArray("landingpage_text");
                    if (jSONArray6 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i7 = 0; i7 < jSONArray6.length(); ++i7) {
                            String string4 = jSONArray6.optString(i7);
                            if (TextUtils.isEmpty((CharSequence)string4)) continue;
                            arrayList.add((Object)string4);
                        }
                        q2.a((String[])arrayList.toArray((Object[])new String[arrayList.size()]));
                    }
                }
                if ((n3 = jSONObject.optInt("dsp_material_type", 0)) < 0 || n3 > 3) {
                    n3 = 0;
                }
                if (n3 != 0) break block65;
                if (jSONObject.optBoolean("is_vast", false)) {
                    n3 = 1;
                }
                if (jSONObject.optBoolean("is_html", false)) break block66;
            }
            n2 = n3;
        }
        q2.I(n2);
        if (n2 == 1 || n2 == 3) {
            com.bytedance.sdk.openadsdk.core.g.a a3;
            int n9 = q2.aT();
            if (n9 < 0) {
                n9 = q2.D() != null ? q2.D().getDurationSlotType() : q2.aS();
            }
            String string5 = ac.c(n9);
            if (jSONObject.has("vast_json")) {
                a3 = com.bytedance.sdk.openadsdk.core.g.a.a(jSONObject.optJSONObject("vast_json"));
            } else {
                b.a a4;
                String string6 = jSONObject.optString("dsp_vast");
                if (TextUtils.isEmpty((CharSequence)string6)) {
                    b.a(q2, string5);
                    return null;
                }
                long l2 = System.currentTimeMillis();
                Pair<com.bytedance.sdk.openadsdk.core.g.a, b.a> pair = b.a(string6, q2.ak(), n9);
                if (pair != null) {
                    com.bytedance.sdk.openadsdk.core.g.a a5 = (com.bytedance.sdk.openadsdk.core.g.a)pair.first;
                    a4 = (b.a)pair.second;
                    a3 = a5;
                } else {
                    a3 = null;
                    a4 = null;
                }
                b.a(q2, string5, a3, l2, a4);
            }
            if (a3 != null) {
                a3.f(string5);
            }
            if (a3 == null) {
                return null;
            }
            b.a(a3, q2);
        }
        q2.w(jSONObject.optString("deep_link_appname", ""));
        q2.H(jSONObject.optInt("landing_page_download_clicktype", 1));
        JSONObject jSONObject19 = jSONObject.optJSONObject("dsp_style");
        if (jSONObject19 != null) {
            q2.a(new l(jSONObject19));
        }
        if ((jSONObject2 = jSONObject.optJSONObject("dsp_adchoices")) != null) {
            q2.e(jSONObject2.optString("adchoices_icon", ""));
            q2.f(jSONObject2.optString("adchoices_url", ""));
        }
        if (!TextUtils.isEmpty((CharSequence)(string = jSONObject.optString("gdid_encrypted")))) {
            q2.y(string);
        }
        int n10 = jSONObject.optInt("jump_probability", 0);
        int n11 = 0;
        if (n10 >= 0) {
            n11 = n10 > 100 ? 0 : n10;
        }
        q2.J(n11);
        q2.bt();
        return q2;
    }

    private static void a(int n2, final a a2, final ArrayList<Integer> arrayList, final com.bytedance.sdk.openadsdk.core.model.b b2) {
        if (a2 != null) {
            if (n2 < 2) {
                return;
            }
            int n3 = a2.c() != null ? a2.c().size() : 0;
            final int n4 = n2 - n3;
            final boolean bl = a2.g() && a2.h() == null;
            if (n4 > 0 || bl) {
                com.bytedance.sdk.openadsdk.j.b.a();
                com.bytedance.sdk.openadsdk.j.a a3 = new com.bytedance.sdk.openadsdk.j.a(){

                    public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                        com.bytedance.sdk.openadsdk.core.model.b b22;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("req_id", (Object)a2.a());
                        jSONObject.put("material_error", n4);
                        jSONObject.put("choose_ui_error", (int)bl);
                        ArrayList arrayList2 = arrayList;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            jSONObject.put("mate_unavailable_code_list", (Object)new JSONArray((Collection)arrayList).toString());
                        }
                        if ((b22 = b2) != null) {
                            jSONObject.put("server_res_str", (Object)b22.a());
                        }
                        return com.bytedance.sdk.openadsdk.j.a.b.b().a("choose_ad_parsing_error").b(jSONObject.toString());
                    }
                };
                com.bytedance.sdk.openadsdk.j.b.a((String)"choose_ad_parsing_error", (boolean)false, (com.bytedance.sdk.openadsdk.j.a)a3);
            }
        }
    }

    private static void a(com.bytedance.sdk.openadsdk.core.g.a a2, q q2) {
        a2.a(q2);
        int n2 = q2.M();
        if (n2 != 2 && n2 != 3) {
            q2.r(2);
        }
        q2.d(1);
        q2.a(a2);
        if (!TextUtils.isEmpty((CharSequence)a2.d())) {
            q2.n(a2.d());
        }
        if (!TextUtils.isEmpty((CharSequence)a2.e())) {
            q2.o(a2.e());
        }
        q2.l(a2.f());
        q2.a((c)null);
        com.bykv.vk.openvk.component.video.api.c.b b2 = q2.K();
        if (b2 == null) {
            b2 = new com.bykv.vk.openvk.component.video.api.c.b();
        }
        b2.c(a2.g());
        b2.a(a2.h());
        b2.f(null);
        b2.b(null);
        b2.d(null);
        q2.a(b2);
        if (a2.b() != null && !TextUtils.isEmpty((CharSequence)a2.b().e())) {
            n n3 = new n();
            n3.a(a2.b().e());
            n3.a(a2.b().b());
            n3.b(a2.b().c());
            q2.a(n3);
            return;
        }
        if (q2.N() == null) {
            n n4 = new n();
            n4.a("https://sf16-fe-tos-sg.i18n-pglstatp.com/obj/ad-pattern-sg/static/images/2023620white.jpeg");
            n4.a(98);
            n4.b(98);
            q2.a(n4);
        }
    }

    private static void a(q q2, String string) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reason_code", -1);
            jSONObject.put("error_code", -1);
            com.bytedance.sdk.openadsdk.b.c.b(q2, string, "load_vast_fail", jSONObject);
        }
        catch (Exception exception) {}
    }

    private static void a(final q q2, final String string, final com.bytedance.sdk.openadsdk.core.g.a a2, final long l2, final b.a a3) {
        com.bytedance.sdk.component.g.h h2 = new com.bytedance.sdk.component.g.h("vast_parser"){

            /*
             * Exception decompiling
             */
            public void run() {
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
                // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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
        };
        com.bytedance.sdk.openadsdk.b.c.a(h2);
    }

    private static d b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int n2 = jSONObject.optInt("splash_clickarea", 2);
        int n3 = jSONObject.optInt("splash_layout_id", 1);
        long l2 = 0L;
        long l3 = jSONObject.optLong("load_wait_time", l2);
        if (l3 >= l2) {
            l2 = l3;
        }
        d d2 = new d();
        d2.a(n2);
        d2.b(n3);
        d2.a(l2);
        return d2;
    }

    private static boolean b(q q2) {
        return !q2.at() && !q2.av();
    }

    private static AdSlot c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String string = jSONObject.optString("mCodeId", "");
        int n2 = jSONObject.optInt("mImgAcceptedWidth", 0);
        int n3 = jSONObject.optInt("mImgAcceptedHeight", 0);
        float f2 = (float)jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0);
        float f3 = (float)jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0);
        int n4 = jSONObject.optInt("mAdCount", 6);
        boolean bl = jSONObject.optBoolean("mSupportDeepLink", true);
        String string2 = jSONObject.optString("mRewardName", "");
        int n5 = jSONObject.optInt("mRewardAmount", 0);
        String string3 = jSONObject.optString("mMediaExtra", "");
        String string4 = jSONObject.optString("mUserID", "");
        jSONObject.optInt("mOrientation", 2);
        int n6 = jSONObject.optInt("mNativeAdType", 0);
        boolean bl2 = jSONObject.optBoolean("mIsAutoPlay", false);
        boolean bl3 = jSONObject.optBoolean("mIsExpressAd", false);
        String string5 = jSONObject.optString("mBidAdm", "");
        int n7 = jSONObject.optInt("mDurationSlotType", 0);
        return new AdSlot.Builder().setCodeId(string).setImageAcceptedSize(n2, n3).setExpressViewAcceptedSize(f2, f3).setAdCount(n4).setSupportDeepLink(bl).setRewardName(string2).setRewardAmount(n5).setMediaExtra(string3).setUserID(string4).setNativeAdType(n6).setIsAutoPlay(bl2).isExpressAd(bl3).withBid(string5).setDurationSlotType(n7).build();
    }

    private static FilterWord d(JSONObject jSONObject) {
        FilterWord filterWord;
        block7 : {
            int n2;
            if (jSONObject == null) {
                return null;
            }
            filterWord = new FilterWord();
            filterWord.setId(jSONObject.optString("id"));
            filterWord.setName(jSONObject.optString("name"));
            filterWord.setIsSelected(jSONObject.optBoolean("is_selected"));
            JSONArray jSONArray = jSONObject.optJSONArray("options");
            if (jSONArray == null) break block7;
            try {
                if (jSONArray.length() <= 0) break block7;
                n2 = 0;
            }
            catch (Throwable throwable) {
                return null;
            }
            do {
                block8 : {
                    if (n2 >= jSONArray.length()) break;
                    FilterWord filterWord2 = b.d(jSONArray.optJSONObject(n2));
                    if (filterWord2 == null) break block8;
                    if (!filterWord2.isValid()) break block8;
                    filterWord.addOption(filterWord2);
                }
                ++n2;
            } while (true);
        }
        return filterWord;
    }

    private static c e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        c c2 = new c();
        c2.b(jSONObject.optString("app_name"));
        c2.c(jSONObject.optString("package_name"));
        c2.a(jSONObject.optString("download_url"));
        c2.a(jSONObject.optDouble("score", -1.0));
        c2.a(jSONObject.optInt("comment_num", -1));
        c2.b(jSONObject.optInt("app_size", 0));
        return c2;
    }

    private static p f(JSONObject jSONObject) {
        p p2 = new p();
        if (jSONObject == null) {
            p2.a(10L);
            p2.b(20L);
            p2.a("");
            return p2;
        }
        p2.a(jSONObject.optLong("onlylp_loading_maxtime", 10L));
        p2.b(jSONObject.optLong("straight_lp_showtime", 20L));
        p2.a(jSONObject.optString("loading_text", ""));
        return p2;
    }

    private static k g(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        k k2 = new k();
        k2.a(jSONObject.optInt("if_send_click", 0));
        return k2;
    }

    private static j h(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        j j2 = new j();
        j2.a(jSONObject.optString("deeplink_url"));
        j2.b(jSONObject.optString("fallback_url"));
        j2.a(jSONObject.optInt("fallback_type"));
        return j2;
    }

    private static Map<String, Object> i(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        Iterator iterator = jSONObject.keys();
        while (iterator.hasNext()) {
            String string = (String)iterator.next();
            if (TextUtils.isEmpty((CharSequence)string)) continue;
            hashMap.put((Object)string, jSONObject.opt(string));
        }
        return hashMap;
    }

}

