/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.CampaignEx$c
 *  com.mbridge.msdk.foundation.entity.CampaignEx$c$a
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.CopyOnWriteArrayList
 */
package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.c.b;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public final class i {
    private static ConcurrentHashMap<String, Boolean> b = new ConcurrentHashMap();
    private ConcurrentHashMap<String, Boolean> a = new ConcurrentHashMap();
    private ConcurrentHashMap<String, Boolean> c = new ConcurrentHashMap();
    private ConcurrentHashMap<String, Boolean> d = new ConcurrentHashMap();
    private ConcurrentHashMap<String, Boolean> e = new ConcurrentHashMap();

    private i() {
    }

    public static i a() {
        return a.a;
    }

    public final void a(String string2, boolean bl) {
        if (this.a == null) {
            this.a = new ConcurrentHashMap();
        }
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            this.a.put((Object)string2, (Object)bl);
        }
    }

    public final void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        if (copyOnWriteArrayList != null) {
            if (copyOnWriteArrayList.size() == 0) {
                return;
            }
            for (CampaignEx campaignEx : copyOnWriteArrayList) {
                if (campaignEx == null) continue;
                if (campaignEx != null) {
                    ConcurrentHashMap<String, Boolean> concurrentHashMap;
                    List list;
                    String string2;
                    CampaignEx.c c2;
                    ConcurrentHashMap<String, Boolean> concurrentHashMap2;
                    String string3 = campaignEx.getVideoUrlEncode();
                    if (!TextUtils.isEmpty((CharSequence)string3) && (concurrentHashMap = this.a) != null && !concurrentHashMap.containsKey((Object)string3)) {
                        this.a.put((Object)string3, (Object)false);
                    }
                    if (!TextUtils.isEmpty((CharSequence)(string2 = campaignEx.getendcard_url())) && (concurrentHashMap2 = this.c) != null && !concurrentHashMap2.containsKey((Object)string2)) {
                        this.c.put((Object)string2, (Object)false);
                    }
                    if ((c2 = campaignEx.getRewardTemplateMode()) != null && (list = c2.f()) != null) {
                        for (CampaignEx.c.a a2 : list) {
                            List list2;
                            if (a2 == null || (list2 = a2.b) == null || list2.size() == 0) continue;
                            for (String string4 : list2) {
                                ConcurrentHashMap<String, Boolean> concurrentHashMap3;
                                if (TextUtils.isEmpty((CharSequence)string4) || (concurrentHashMap3 = b) == null || concurrentHashMap3.containsKey((Object)string4)) continue;
                                boolean bl = b.a(com.mbridge.msdk.foundation.controller.b.d().g()).b(string4);
                                b.put((Object)string4, (Object)bl);
                            }
                        }
                    }
                }
                String string5 = campaignEx.getId();
                if (this.d == null) {
                    this.d = new ConcurrentHashMap();
                }
                if (TextUtils.isEmpty((CharSequence)string5)) continue;
                this.d.put((Object)string5, (Object)false);
            }
        }
    }

    public final boolean a(String string2) {
        if (this.a != null && !TextUtils.isEmpty((CharSequence)string2) && this.a.containsKey((Object)string2)) {
            return (Boolean)this.a.get((Object)string2);
        }
        return false;
    }

    public final void b(String string2, boolean bl) {
        if (this.c == null) {
            this.c = new ConcurrentHashMap();
        }
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            this.c.put((Object)string2, (Object)bl);
        }
    }

    public final boolean b(String string2) {
        if (this.c != null && !TextUtils.isEmpty((CharSequence)string2) && this.c.containsKey((Object)string2)) {
            return (Boolean)this.c.get((Object)string2);
        }
        return false;
    }

    public final void c(String string2, boolean bl) {
        if (b == null) {
            b = new ConcurrentHashMap();
        }
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            b.put((Object)string2, (Object)bl);
        }
    }

    public final boolean c(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return false;
        }
        if (this.e.containsKey((Object)string2)) {
            return (Boolean)this.e.get((Object)string2);
        }
        return false;
    }

    public final void d(String string2, boolean bl) {
        if (this.e == null) {
            this.e = new ConcurrentHashMap();
        }
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            this.e.put((Object)string2, (Object)bl);
        }
    }

    private static final class a {
        public static i a = new i();
    }

}

