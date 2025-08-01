/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bykv.vk.openvk.preload.falconx.loader.a
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.security.SecureRandom
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Set
 *  java.util.concurrent.ThreadPoolExecutor
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.d;

import android.text.TextUtils;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.GeckoHubImp;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.core.j;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import java.security.SecureRandom;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

public class b {
    private static final String[] a = new String[]{"gecko-pangle-sg.byteoversea.com"};

    private b() {
        try {
            GeckoHubImp.inst(o.a());
            return;
        }
        catch (Throwable throwable) {
            l.c("GeckoHub", "GeckoHubImp init error", throwable);
            return;
        }
    }

    public static b a() {
        return a.a;
    }

    public static void a(ThreadPoolExecutor threadPoolExecutor) {
        try {
            GeckoHubImp.setThreadPoolExecutor(threadPoolExecutor);
            return;
        }
        catch (Throwable throwable) {
            l.c("GeckoHub", "setThreadPoolExecutor error", throwable);
            return;
        }
    }

    private static void b(Map<String, q> map, JSONObject jSONObject, String string2) {
        block5 : {
            JSONObject jSONObject2 = new JSONObject();
            if (jSONObject != null) break block5;
            jSONObject2.put("success", false);
            jSONObject2.put("msg", (Object)string2);
            jSONObject2.put("code", 1);
            jSONObject = jSONObject2;
        }
        try {
            Iterator iterator = map.values().iterator();
            while (iterator.hasNext()) {
                c.a.a((q)iterator.next(), jSONObject);
            }
        }
        catch (Throwable throwable) {
            l.c("GeckoHub", "upLoadStateEvent error", throwable);
        }
    }

    private static String c() {
        String string2;
        String[] arrstring = o.d().aa();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GeckoLog:get gecko hosts from settings ");
        int n2 = arrstring == null ? 0 : arrstring.length;
        stringBuilder.append(n2);
        l.b("GeckoHub", stringBuilder.toString());
        if (arrstring == null) {
            arrstring = a;
        }
        if (TextUtils.isEmpty((CharSequence)(string2 = arrstring[new SecureRandom().nextInt(arrstring.length)]))) {
            SecureRandom secureRandom = new SecureRandom();
            String[] arrstring2 = a;
            string2 = arrstring2[secureRandom.nextInt(arrstring2.length)];
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("GeckoLog:random host ");
        stringBuilder2.append(string2);
        l.b("GeckoHub", stringBuilder2.toString());
        return string2;
    }

    public int a(ILoader iLoader, String string2) {
        try {
            int n2 = GeckoHubImp.inst(o.a()).getResCount(iLoader, string2);
            return n2;
        }
        catch (Throwable throwable) {
            l.c("GeckoHub", "getResCount error", throwable);
            return 0;
        }
    }

    public WebResourceResponseModel a(ILoader iLoader, String string2, String string3) {
        if (iLoader != null) {
            try {
                WebResourceResponseModel webResourceResponseModel = GeckoHubImp.inst(o.a()).findResAndMsg(iLoader, string2, string3);
                return webResourceResponseModel;
            }
            catch (Throwable throwable) {
                l.c("GeckoHub", "findRes error", throwable);
            }
        }
        return null;
    }

    public void a(ILoader iLoader) {
        if (iLoader != null) {
            try {
                GeckoHubImp.inst(o.a()).releaseGeckoResLoader(iLoader);
                return;
            }
            catch (Throwable throwable) {
                l.c("GeckoHub", "releaseGeckoResLoader error", throwable);
            }
        }
    }

    public void a(final Map<String, q> map) {
        try {
            String string2 = j.a(o.a());
            if (TextUtils.isEmpty((CharSequence)string2)) {
                l.b("GeckoHub", "no did so don't preload");
                return;
            }
            Iterator iterator = map.values().iterator();
            while (iterator.hasNext()) {
                c.a.a((q)iterator.next());
            }
            GeckoHubImp.setRandomHost(b.c());
            GeckoHubImp.inst(o.a()).preload(string2, new IStatisticMonitor(){

                @Override
                public void upload(String string2, JSONObject jSONObject) {
                    if ("geckosdk_update_stats".equals((Object)string2)) {
                        String string3 = jSONObject.optString("channel");
                        q q2 = (q)map.get((Object)string3);
                        if (q2 != null) {
                            c.a.a(string2, jSONObject, q2);
                            return;
                        }
                    } else if ("download_gecko_end".equals((Object)string2)) {
                        b.b((Map<String, q>)map, jSONObject, "");
                    }
                }
            }, (Set<String>)map.keySet(), new com.bytedance.sdk.openadsdk.d.a());
            return;
        }
        catch (Throwable throwable) {
            b.b(map, null, throwable.toString());
            l.c("GeckoHub", "releaseGeckoResLoader error", throwable);
            return;
        }
    }

    public ILoader b() {
        try {
            com.bykv.vk.openvk.preload.falconx.loader.a a2 = GeckoHubImp.inst(o.a()).getGeckoResLoader();
            return a2;
        }
        catch (Throwable throwable) {
            l.c("GeckoHub", "getGeckoResLoader error", throwable);
            return null;
        }
    }

    private static class a {
        private static final b a = new b();
    }

}

