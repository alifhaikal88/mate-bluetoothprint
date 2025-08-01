/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.c.f
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.videocommon.d.b
 *  com.mbridge.msdk.videocommon.d.c
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.CopyOnWriteArrayList
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.LinkedBlockingDeque
 *  java.util.concurrent.RejectedExecutionHandler
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.ThreadPoolExecutor$DiscardPolicy
 *  java.util.concurrent.TimeUnit
 */
package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.videocommon.d.b;
import com.mbridge.msdk.videocommon.download.a;
import com.mbridge.msdk.videocommon.download.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class c {
    private static volatile c a;
    private ThreadPoolExecutor b;
    private boolean c = false;
    private ConcurrentHashMap<String, n> d = new ConcurrentHashMap();
    private ConcurrentHashMap<String, CopyOnWriteArrayList<Map<String, a>>> e;
    private ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> f;
    private ConcurrentHashMap<String, CopyOnWriteArrayList<a>> g;

    private c() {
        ThreadPoolExecutor threadPoolExecutor;
        this.b = threadPoolExecutor = new ThreadPoolExecutor(5, 15, 15L, TimeUnit.SECONDS, (BlockingQueue)new LinkedBlockingDeque(), (RejectedExecutionHandler)new ThreadPoolExecutor.DiscardPolicy());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static c getInstance() {
        if (a != null) return a;
        Class<c> class_ = c.class;
        synchronized (c.class) {
            if (a != null) return a;
            a = new c();
            // ** MonitorExit[var1] (shouldn't be in output)
            return a;
        }
    }

    public final a a(String string2, String string3) {
        n n2 = this.c(string2);
        if (n2 != null) {
            return n2.a(string3);
        }
        return null;
    }

    public final CopyOnWriteArrayList<CampaignEx> a(String string2) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> concurrentHashMap = this.f;
        if (concurrentHashMap != null && concurrentHashMap.containsKey((Object)string2)) {
            return (CopyOnWriteArrayList)this.f.get((Object)string2);
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a() {
        ConcurrentHashMap<String, n> concurrentHashMap = this.d;
        if (concurrentHashMap != null) {
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                n n2 = (n)entry.getValue();
                String string2 = (String)entry.getKey();
                try {
                    Class.forName((String)"com.mbridge.msdk.videocommon.d.a");
                    com.mbridge.msdk.videocommon.d.c c2 = b.a().a(com.mbridge.msdk.foundation.controller.b.d().h(), string2);
                    if (c2 == null) continue;
                    if (c2.w() == 2) {
                        n2.b();
                        continue;
                    }
                    n2.a();
                }
                catch (Exception exception) {
                    aa.d("DownLoadManager", exception.getMessage());
                    try {
                        if (TextUtils.isEmpty((CharSequence)string2)) continue;
                        f f2 = d.a().e(com.mbridge.msdk.foundation.controller.b.d().h(), string2);
                        if (f2 == null) {
                            f2 = f.e((String)string2);
                        }
                        if (f2.k() == 2) {
                            n2.b();
                            continue;
                        }
                        n2.a();
                    }
                    catch (Exception exception2) {
                        aa.d("DownLoadManager", exception2.getMessage());
                    }
                }
            }
        }
    }

    public final void a(boolean bl) {
        this.c = bl;
        ConcurrentHashMap<String, n> concurrentHashMap = this.d;
        if (concurrentHashMap != null) {
            Iterator iterator = concurrentHashMap.entrySet().iterator();
            while (iterator.hasNext()) {
                n n2 = (n)((Map.Entry)iterator.next()).getValue();
                if (n2 == null) continue;
                n2.b();
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean a(int n2, String string2, boolean bl) {
        n n3 = this.c(string2);
        if (n3 == null) return false;
        try {
            a a2 = n3.a(n2, bl);
            return a2 != null;
        }
        catch (Exception exception) {
            if (!MBridgeConstans.DEBUG) return false;
            exception.printStackTrace();
        }
        return false;
    }

    public final boolean a(int n2, String string2, boolean bl, int n3, boolean bl2, int n4, List<CampaignEx> list) {
        return this.a(n2, string2, bl, n3, bl2, n4, list, false);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final boolean a(int var1_1, String var2_2, boolean var3_3, int var4_4, boolean var5_5, int var6_6, List<CampaignEx> var7_7, boolean var8_8) {
        block26 : {
            block29 : {
                block28 : {
                    block30 : {
                        block27 : {
                            var9_9 = false;
                            if (var7_7 == null) return var9_9;
                            if (var7_7.size() == 0) {
                                return false;
                            }
                            var11_10 = this.c(var2_2);
                            var9_9 = false;
                            if (var11_10 == null) return var9_9;
                            var12_11 = var11_10.a(var2_2, var1_1, var3_3, var7_7, var8_8);
                            var9_9 = false;
                            if (var12_11 == null) break block26;
                            if (var12_11.size() == 0) {
                                var9_9 = false;
                                break block26;
                            }
                            var9_9 = false;
                            if (!var5_5) break block27;
                            var37_12 = var7_7.size();
                            var9_9 = false;
                            if (var37_12 <= 0) ** GOTO lbl-1000
                            var38_13 = (CampaignEx)var7_7.get(0);
                            var9_9 = false;
                            if (var38_13 == null) ** GOTO lbl-1000
                            var39_14 = var38_13.getRsIgnoreCheckRule();
                            var9_9 = false;
                            if (var39_14 == null) ** GOTO lbl-1000
                            var40_15 = var38_13.getRsIgnoreCheckRule().size();
                            var9_9 = false;
                            if (var40_15 > 0 && var38_13.getRsIgnoreCheckRule().contains((Object)0)) {
                                aa.b("DownLoadManager", "Is not check video download status with TPL");
                                var41_16 = true;
                            } else lbl-1000: // 4 sources:
                            {
                                var41_16 = false;
                            }
                            if (var6_6 != 0) ** GOTO lbl44
                            try {
                                var49_17 = new ArrayList();
                                for (a var51_19 : var12_11) {
                                    for (CampaignEx var53_21 : var7_7) {
                                        if (var51_19 == null || var51_19.k() == null || var53_21 == null || !var53_21.getId().equals((Object)var51_19.k().getId()) || !var53_21.getRequestId().equals((Object)var51_19.k().getRequestId())) continue;
                                        var49_17.add((Object)var51_19);
                                    }
                                }
                                if (var49_17.size() <= 0) break block28;
                                break block29;
lbl44: // 1 sources:
                                var42_22 = new ArrayList();
                                for (a var45_24 : var12_11) {
                                    for (CampaignEx var47_26 : var7_7) {
                                        if (var45_24 == null || var45_24.k() == null || var47_26 == null || !var47_26.getId().equals((Object)var45_24.k().getId()) || !var47_26.getRequestId().equals((Object)var45_24.k().getRequestId())) continue;
                                        var42_22.add((Object)var45_24);
                                    }
                                }
                                var44_27 = var42_22.size();
                                var9_9 = false;
                                if (var44_27 < var4_4) break block26;
                                break block29;
                            }
                            catch (Exception var10_28) {
                                var9_9 = var41_16;
                                break block30;
                            }
                        }
                        try {
                            var55_31 = new ArrayList();
                            var56_32 = var12_11.iterator();
                            block9 : do {
                                var57_33 = var56_32.hasNext();
                                var9_9 = false;
                                if (!var57_33) break;
                                var58_34 = (a)var56_32.next();
                                var59_35 = var7_7.iterator();
                                do {
                                    var60_36 = var59_35.hasNext();
                                    var9_9 = false;
                                    if (!var60_36) continue block9;
                                    var61_37 = (CampaignEx)var59_35.next();
                                    var9_9 = false;
                                    if (var58_34 == null || var58_34.k() == null) continue;
                                    var9_9 = false;
                                    if (var61_37 == null) continue;
                                    var62_38 = var61_37.getId().equals((Object)var58_34.k().getId());
                                    var9_9 = false;
                                    if (!var62_38) continue;
                                    var63_39 = var61_37.getRequestId().equals((Object)var58_34.k().getRequestId());
                                    var9_9 = false;
                                    if (!var63_39) continue;
                                    var55_31.add((Object)var58_34);
                                } while (true);
                                break;
                            } while (true);
                            var65_40 = var55_31.size();
                            var9_9 = false;
                            if (var65_40 <= 0) break block26;
                            break block29;
                        }
                        catch (Exception var10_29) {
                            // empty catch block
                        }
                    }
                    if (MBridgeConstans.DEBUG == false) return var9_9;
                    var10_30.printStackTrace();
                    return var9_9;
                }
                var9_9 = var41_16;
                break block26;
            }
            var9_9 = true;
        }
        if (var9_9 == false) return var9_9;
        var13_41 = this.e;
        if (var13_41 == null) {
            this.e = new ConcurrentHashMap();
        } else if (var13_41.containsKey((Object)var2_2)) {
            this.e.remove((Object)var2_2);
        }
        var14_42 = this.g;
        if (var14_42 == null) {
            this.g = new ConcurrentHashMap();
        } else if (var14_42.containsKey((Object)var2_2)) {
            this.g.remove((Object)var2_2);
        }
        var15_43 = this.f;
        if (var15_43 == null) {
            this.f = new ConcurrentHashMap();
        } else if (var15_43.containsKey((Object)var2_2)) {
            this.f.remove((Object)var2_2);
        }
        if (var12_11 == null) return var9_9;
        if (var12_11.size() <= 0) return var9_9;
        var16_44 = new CopyOnWriteArrayList();
        var17_45 = new CopyOnWriteArrayList();
        var18_46 = new CopyOnWriteArrayList();
        var19_47 = var12_11.iterator();
        do {
            if (!var19_47.hasNext()) {
                this.e.put((Object)var2_2, (Object)var16_44);
                this.f.put((Object)var2_2, (Object)var17_45);
                this.g.put((Object)var2_2, (Object)var18_46);
                return var9_9;
            }
            var23_48 = (a)var19_47.next();
            var24_49 = new ConcurrentHashMap();
            var25_50 = var23_48.k();
            var26_51 = new StringBuilder();
            var26_51.append(var25_50.getId());
            var26_51.append(var25_50.getVideoUrlEncode());
            var26_51.append(var25_50.getBidToken());
            var24_49.put((Object)var26_51.toString(), (Object)var23_48);
            var16_44.add((Object)var24_49);
            var17_45.add((Object)var25_50);
            var18_46.add((Object)var23_48);
        } while (true);
    }

    public final int b(String string2, String string3) {
        ConcurrentHashMap<String, n> concurrentHashMap = this.d;
        if (concurrentHashMap != null) {
            Iterator iterator = concurrentHashMap.entrySet().iterator();
            while (iterator.hasNext()) {
                CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList;
                n n2 = (n)((Map.Entry)iterator.next()).getValue();
                if (n2 == null || (copyOnWriteArrayList = n2.c()) == null) continue;
                int n3 = copyOnWriteArrayList.size();
                for (int i2 = 0; i2 < n3; ++i2) {
                    CampaignEx campaignEx;
                    a a2;
                    Iterator iterator2;
                    Map map = (Map)copyOnWriteArrayList.get(i2);
                    if (map == null || !(iterator2 = map.entrySet().iterator()).hasNext() || (a2 = (a)((Map.Entry)iterator2.next()).getValue()) == null || (campaignEx = a2.k()) == null) continue;
                    String string4 = campaignEx.getVideoUrlEncode();
                    if (TextUtils.isEmpty((CharSequence)string3) || TextUtils.isEmpty((CharSequence)string4) || !string3.equals((Object)string4)) continue;
                    return a2.j();
                }
            }
        }
        return 0;
    }

    public final CopyOnWriteArrayList<a> b(String string2) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<a>> concurrentHashMap = this.g;
        if (concurrentHashMap != null && concurrentHashMap.containsKey((Object)string2)) {
            return (CopyOnWriteArrayList)this.g.get((Object)string2);
        }
        return null;
    }

    public final void b(boolean bl) {
        ConcurrentHashMap<String, n> concurrentHashMap;
        if (bl) {
            if (this.c) {
                return;
            }
        } else {
            this.c = false;
        }
        if ((concurrentHashMap = this.d) != null) {
            Iterator iterator = concurrentHashMap.entrySet().iterator();
            while (iterator.hasNext()) {
                ((n)((Map.Entry)iterator.next()).getValue()).a();
            }
        }
    }

    public final n c(String string2) {
        ConcurrentHashMap<String, n> concurrentHashMap = this.d;
        if (concurrentHashMap != null && concurrentHashMap.containsKey((Object)string2)) {
            return (n)this.d.get((Object)string2);
        }
        return null;
    }

    public n createUnitCache(Context context, String string2, CampaignEx campaignEx, int n2, com.mbridge.msdk.videocommon.listener.a a2) {
        if (!TextUtils.isEmpty((CharSequence)string2) && campaignEx != null) {
            if (this.d.containsKey((Object)string2)) {
                n n3 = (n)this.d.get((Object)string2);
                if (n2 != 94 && n2 != 287) {
                    n3.a(a2);
                } else {
                    n3.a(campaignEx.getRequestId(), a2);
                }
                n3.a(campaignEx);
                return n3;
            }
            n n4 = new n(context, campaignEx, (ExecutorService)this.b, string2, n2);
            if (a2 != null) {
                n4.a(a2);
            }
            this.d.put((Object)string2, (Object)n4);
            return n4;
        }
        return null;
    }

    public n createUnitCache(Context context, String string2, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, int n2, com.mbridge.msdk.videocommon.listener.a a2) {
        if (!TextUtils.isEmpty((CharSequence)string2) && copyOnWriteArrayList != null && copyOnWriteArrayList.size() != 0) {
            if (this.d.containsKey((Object)string2)) {
                n n3 = (n)this.d.get((Object)string2);
                if (n2 != 94 && n2 != 287) {
                    n3.a(a2);
                } else {
                    n3.a(((CampaignEx)copyOnWriteArrayList.get(0)).getRequestId(), a2);
                }
                n3.a((List<CampaignEx>)copyOnWriteArrayList);
                return n3;
            }
            n n4 = new n(context, (List<CampaignEx>)copyOnWriteArrayList, (ExecutorService)this.b, string2, n2);
            if (a2 != null) {
                n4.a(a2);
            }
            this.d.put((Object)string2, (Object)n4);
            return n4;
        }
        return null;
    }

    public void load(String string2) {
        n n2 = this.c(string2);
        if (n2 != null) {
            n2.a();
        }
    }
}

