/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.h.a;

import com.bytedance.sdk.component.a.f;
import com.bytedance.sdk.component.a.r;
import com.bytedance.sdk.openadsdk.core.x;
import org.json.JSONObject;

public class e
extends com.bytedance.sdk.component.a.e<JSONObject, JSONObject> {
    private final String a;
    private final x b;

    public e(String string, x x2) {
        this.b = x2;
        this.a = string;
    }

    public static void a(r r2, x x2) {
        r2.a("appInfo", new e("appInfo", x2));
        r2.a("adInfo", new e("adInfo", x2));
        r2.a("sendLog", new e("sendLog", x2));
        r2.a("playable_style", new e("playable_style", x2));
        r2.a("getTemplateInfo", new e("getTemplateInfo", x2));
        r2.a("getTeMaiAds", new e("getTeMaiAds", x2));
        r2.a("isViewable", new e("isViewable", x2));
        r2.a("getScreenSize", new e("getScreenSize", x2));
        r2.a("getCloseButtonInfo", new e("getCloseButtonInfo", x2));
        r2.a("getVolume", new e("getVolume", x2));
        r2.a("removeLoading", new e("removeLoading", x2));
        r2.a("sendReward", new e("sendReward", x2));
        r2.a("subscribe_app_ad", new e("subscribe_app_ad", x2));
        r2.a("download_app_ad", new e("download_app_ad", x2));
        r2.a("cancel_download_app_ad", new e("cancel_download_app_ad", x2));
        r2.a("unsubscribe_app_ad", new e("unsubscribe_app_ad", x2));
        r2.a("landscape_click", new e("landscape_click", x2));
        r2.a("clickEvent", new e("clickEvent", x2));
        r2.a("renderDidFinish", new e("renderDidFinish", x2));
        r2.a("dynamicTrack", new e("dynamicTrack", x2));
        r2.a("skipVideo", new e("skipVideo", x2));
        r2.a("muteVideo", new e("muteVideo", x2));
        r2.a("changeVideoState", new e("changeVideoState", x2));
        r2.a("getCurrentVideoState", new e("getCurrentVideoState", x2));
        r2.a("send_temai_product_ids", new e("send_temai_product_ids", x2));
        r2.a("getMaterialMeta", new e("getMaterialMeta", x2));
        r2.a("endcard_load", new e("endcard_load", x2));
        r2.a("pauseWebView", new e("pauseWebView", x2));
        r2.a("pauseWebViewTimers", new e("pauseWebViewTimers", x2));
        r2.a("webview_time_track", new e("webview_time_track", x2));
        r2.a("openPrivacy", new e("openPrivacy", x2));
        r2.a("openAdLandPageLinks", new e("openAdLandPageLinks", x2));
        r2.a("getNativeSiteCustomData", new e("getNativeSiteCustomData", x2));
        r2.a("close", new e("close", x2));
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public JSONObject a(JSONObject var1_1, f var2_2) throws Exception {
        block12 : do {
            var3_3 = 94;
            var4_4 = 125;
            do {
                switch (var3_3) {
                    default: {
                        continue block12;
                    }
                    case 95: {
                        switch (var4_4) {
                            default: {
                                break;
                            }
                            case 95: {
                                var5_5 = new x.b();
                                var5_5.a = "call";
                                var5_5.c = this.a;
                                var5_5.d = var1_1;
                                return this.b.a(var5_5, 3);
                            }
                        }
                    }
                    case 96: {
                        switch (var4_4) {
                            case 55: 
                            case 56: 
                            case 57: {
                                continue block12;
                            }
                        }
                        break;
                        {
                            ** case 94:
                            ** case 96:
                        }
                    }
lbl24: // 2 sources:
                    case 94: 
                }
                var3_3 = 95;
                var4_4 = 95;
            } while (true);
            break;
        } while (true);
    }
}

