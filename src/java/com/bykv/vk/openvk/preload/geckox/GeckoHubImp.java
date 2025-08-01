/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.webkit.WebResourceResponse
 *  com.bykv.vk.openvk.preload.falconx.loader.a
 *  com.bykv.vk.openvk.preload.geckox.c
 *  com.bykv.vk.openvk.preload.geckox.net.INetWork
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Set
 *  java.util.concurrent.ThreadPoolExecutor
 */
package com.bykv.vk.openvk.preload.geckox;

import android.content.Context;
import android.webkit.WebResourceResponse;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.b;
import com.bykv.vk.openvk.preload.geckox.c;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;

public class GeckoHubImp {
    private GeckoHubImp() {
    }

    public static GeckoHubImp inst(Context context) {
        c.a((Context)context);
        return a.a;
    }

    public static void setRandomHost(String string2) {
        c.a((String)string2);
    }

    public static void setThreadPoolExecutor(ThreadPoolExecutor threadPoolExecutor) {
        b.a(threadPoolExecutor);
    }

    public WebResourceResponse findRes(ILoader iLoader, String string2, String string3) {
        return c.a().a(iLoader, string2, string3).getWebResourceResponse();
    }

    public WebResourceResponseModel findResAndMsg(ILoader iLoader, String string2, String string3) {
        return c.a().a(iLoader, string2, string3);
    }

    public com.bykv.vk.openvk.preload.falconx.loader.a getGeckoResLoader() {
        c.a();
        return c.b();
    }

    public int getResCount(ILoader iLoader, String string2) {
        c.a();
        return c.a((ILoader)iLoader, (String)string2);
    }

    public void preload(String string2, IStatisticMonitor iStatisticMonitor, Set<String> set, INetWork iNetWork) {
        c.a();
        c.a((String)string2, (IStatisticMonitor)iStatisticMonitor, set, (INetWork)iNetWork);
    }

    public void releaseGeckoResLoader(ILoader iLoader) {
        c.a();
        c.a((ILoader)iLoader);
    }

    static final class a {
        private static GeckoHubImp a = new GeckoHubImp();
    }

}

