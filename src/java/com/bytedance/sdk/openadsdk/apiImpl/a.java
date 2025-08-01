/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.Map
 */
package com.bytedance.sdk.openadsdk.apiImpl;

import android.text.TextUtils;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGLoadListener;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.core.settings.k;
import com.bytedance.sdk.openadsdk.utils.aa;
import java.util.Map;

public class a {
    public static void a(final h h2, final PAGLoadListener pAGLoadListener, final AdSlot adSlot) {
        Runnable runnable = new Runnable(){

            public void run() {
                if (!l.e()) {
                    com.bytedance.sdk.component.utils.l.e("AdLoadBaseManager", "please exec TTAdSdk.init before load ad");
                    PAGLoadListener pAGLoadListener2 = pAGLoadListener;
                    if (pAGLoadListener2 != null) {
                        pAGLoadListener2.onError(10000, "Please exec TTAdSdk.init before load ad");
                    }
                    return;
                }
                aa.d(h2);
                c.a(adSlot);
            }
        };
        if (l.e()) {
            runnable.run();
            return;
        }
        l.b().post(runnable);
    }

    public static void a(AdSlot.Builder builder, PAGRequest pAGRequest) {
        Map<String, Object> map;
        if (!l.e()) {
            return;
        }
        if (pAGRequest != null && builder != null && (map = pAGRequest.getExtraInfo()) != null) {
            if (map.containsKey((Object)"ad_id") && map.get((Object)"ad_id") != null) {
                builder.setAdId(map.get((Object)"ad_id").toString());
            }
            if (map.containsKey((Object)"creative_id") && map.get((Object)"creative_id") != null) {
                builder.setCreativeId(map.get((Object)"creative_id").toString());
            }
            if (map.containsKey((Object)"ext") && map.get((Object)"ext") != null) {
                builder.setExt(map.get((Object)"ext").toString());
            }
            if (map.containsKey((Object)"media_extra") && map.get((Object)"media_extra") != null) {
                builder.setMediaExtra(map.get((Object)"media_extra").toString());
            }
        }
    }

    public static boolean a(PAGLoadListener pAGLoadListener) {
        if (!k.a()) {
            if (pAGLoadListener != null) {
                pAGLoadListener.onError(1000, "Ad request is temporarily paused, Please contact your Pangle AM");
            }
            return true;
        }
        return false;
    }

    public static boolean a(String string2, PAGRequest pAGRequest, PAGLoadListener pAGLoadListener) {
        if (TextUtils.isEmpty((CharSequence)string2) && pAGLoadListener != null) {
            pAGLoadListener.onError(1, "slot id param should not be null");
            return true;
        }
        if (pAGRequest == null && pAGLoadListener != null) {
            pAGLoadListener.onError(2, "request param should not be null");
            return true;
        }
        return false;
    }

}

