/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.CampaignEx$c
 *  com.mbridge.msdk.videocommon.d.b
 *  com.mbridge.msdk.videocommon.d.c
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.CopyOnWriteArrayList
 */
package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.utils.Utils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.videocommon.d.b;
import com.mbridge.msdk.videocommon.d.c;
import com.mbridge.msdk.videocommon.download.d;
import com.mbridge.msdk.videocommon.download.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public final class m {
    private com.mbridge.msdk.videocommon.listener.a a;
    private ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> b;
    private final Context c;
    private final String d;
    private c e;
    private final int f;
    private final CopyOnWriteArrayList<CampaignEx> g;
    private final ConcurrentHashMap<String, com.mbridge.msdk.videocommon.download.a> h;

    public m(CampaignEx campaignEx, String string2, int n2) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        this.g = copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.h = new ConcurrentHashMap();
        this.c = com.mbridge.msdk.foundation.controller.b.d().g();
        this.d = string2;
        this.f = n2;
        if (campaignEx != null) {
            copyOnWriteArrayList.add((Object)campaignEx);
        }
    }

    public m(List<CampaignEx> list, String string2, int n2) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        this.g = copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.h = new ConcurrentHashMap();
        this.c = com.mbridge.msdk.foundation.controller.b.d().g();
        this.d = string2;
        this.f = n2;
        if (list != null) {
            copyOnWriteArrayList.addAll(list);
        }
    }

    private com.mbridge.msdk.videocommon.download.a a(CampaignEx campaignEx, String string2, com.mbridge.msdk.videocommon.download.a a2) {
        if (a2 == null) {
            a2 = this.c(campaignEx);
            a2.m();
            this.h.put((Object)string2, (Object)a2);
        }
        return a2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(String string2, CampaignEx campaignEx, com.mbridge.msdk.videocommon.download.a a2) {
        if (campaignEx == null) return false;
        if (a2 == null) {
            return false;
        }
        try {
            if (a2.b()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.d);
                stringBuilder.append(" checkEndCardZipOrSourceDownLoad endCard download success");
                aa.a("RewardVideoRefactorManager", stringBuilder.toString());
                return true;
            }
            if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains((Object)2)) {
                return true;
            }
            if (campaignEx.isDynamicView() && !af.j(string2)) {
                return true;
            }
            if (ak.a(string2)) {
                return true;
            }
        }
        catch (Throwable throwable) {
            if (!MBridgeConstans.DEBUG) return false;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.d);
            stringBuilder.append(" checkEndCardDownload error ");
            stringBuilder.append(throwable.getMessage());
            aa.a("RewardVideoRefactorManager", stringBuilder.toString());
            return false;
        }
        if (campaignEx == null) {
            return false;
        }
        if (campaignEx.isMraid()) return true;
        if (TextUtils.isEmpty((CharSequence)string2) || campaignEx.getLoadTimeoutState() == 1 && !this.e(campaignEx) || campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains((Object)2) || ak.b(j.a(string2))) {
            return true;
        }
        boolean bl = ak.b(j.b(string2));
        if (!bl) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private String b(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return "";
        }
        CampaignEx.c c2 = campaignEx.getRewardTemplateMode();
        if (c2 == null) return "";
        try {
            return c2.e();
        }
        catch (Exception exception) {
            if (!MBridgeConstans.DEBUG) return "";
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.d);
            stringBuilder.append(" getVideoTemplateUrl error");
            aa.b("RewardVideoRefactorManager", stringBuilder.toString(), exception);
        }
        return "";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private c c(String string2) {
        try {
            if (this.e != null) return this.e;
            b b2 = b.a();
            String string3 = com.mbridge.msdk.foundation.controller.b.d().h();
            boolean bl = this.f == 287;
            this.e = b2.a(string3, string2, bl);
            return this.e;
        }
        catch (Exception exception) {
            if (!MBridgeConstans.DEBUG) return this.e;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.d);
            stringBuilder.append(" getRewardUnitSetting error ");
            stringBuilder.append(exception.getMessage());
            aa.a("RewardVideoRefactorManager", stringBuilder.toString());
        }
        return this.e;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private com.mbridge.msdk.videocommon.download.a c(CampaignEx campaignEx) {
        com.mbridge.msdk.videocommon.download.a a2;
        void var4_6;
        block4 : {
            a2 = null;
            com.mbridge.msdk.videocommon.download.a a3 = new com.mbridge.msdk.videocommon.download.a(this.c, campaignEx, this.d, this.f());
            try {
                a3.a(campaignEx);
                a3.d(this.f);
                a3.c(this.f(campaignEx));
                a3.b(this.e());
                a3.e(this.d(campaignEx));
                a3.a((d)null);
                a3.a(new a(this.d, this.b, this.a));
                return a3;
            }
            catch (Exception exception) {
                a2 = a3;
            }
            break block4;
            catch (Exception exception) {
                // empty catch block
            }
        }
        if (!MBridgeConstans.DEBUG) return a2;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.d);
        stringBuilder.append(" createAndStartCampaignDownloadTask error ");
        stringBuilder.append(var4_6.getMessage());
        aa.a("RewardVideoRefactorManager", stringBuilder.toString());
        return a2;
    }

    private int d(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return 1;
        }
        try {
            int n2 = campaignEx.getVideoCtnType();
            return n2;
        }
        catch (Exception exception) {
            if (MBridgeConstans.DEBUG) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.d);
                stringBuilder.append(" getVideoCtnType error ");
                stringBuilder.append(exception.getMessage());
                aa.a("RewardVideoRefactorManager", stringBuilder.toString());
            }
            return 1;
        }
    }

    private int e() {
        block3 : {
            c c2 = this.c(this.d);
            if (c2 != null) {
                try {
                    int n2 = c2.s();
                    return n2;
                }
                catch (Exception exception) {
                    if (!MBridgeConstans.DEBUG) break block3;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.d);
                    stringBuilder.append(" getCDRate error ");
                    stringBuilder.append(exception.getMessage());
                    aa.a("RewardVideoRefactorManager", stringBuilder.toString());
                }
            }
        }
        return 0;
    }

    private boolean e(CampaignEx campaignEx) {
        block4 : {
            if (campaignEx != null) {
                try {
                    int n2 = campaignEx.getPlayable_ads_without_video();
                    if (n2 == 2) {
                        return true;
                    }
                }
                catch (Throwable throwable) {
                    if (!MBridgeConstans.DEBUG) break block4;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.d);
                    stringBuilder.append(" isPlayerAbleAds error:");
                    stringBuilder.append(throwable.getMessage());
                    aa.a("RewardVideoRefactorManager", stringBuilder.toString());
                }
            }
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private int f() {
        if (TextUtils.isEmpty((CharSequence)this.d)) {
            return 1;
        }
        c c2 = this.c(this.d);
        if (c2 == null) return 1;
        try {
            return c2.w();
        }
        catch (Exception exception) {
            if (!MBridgeConstans.DEBUG) return 1;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.d);
            stringBuilder.append(" getDlnet error ");
            stringBuilder.append(exception.getMessage());
            aa.a("RewardVideoRefactorManager", stringBuilder.toString());
        }
        return 1;
    }

    private int f(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return -1;
        }
        if (campaignEx.getReady_rate() != -1) {
            return campaignEx.getReady_rate();
        }
        return this.g();
    }

    private int g() {
        try {
            int n2 = this.c(this.d).r();
            return n2;
        }
        catch (Throwable throwable) {
            if (MBridgeConstans.DEBUG) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.d);
                stringBuilder.append(" getRewardReadyRate error:");
                stringBuilder.append(throwable.getMessage());
                aa.a("RewardVideoRefactorManager", stringBuilder.toString());
            }
            return 100;
        }
    }

    public final com.mbridge.msdk.videocommon.download.a a(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return null;
        }
        if (this.h.containsKey((Object)string2)) {
            return (com.mbridge.msdk.videocommon.download.a)this.h.get((Object)string2);
        }
        return null;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final List<com.mbridge.msdk.videocommon.download.a> a(List<CampaignEx> var1_1, boolean var2_2) {
        var3_3 = new ArrayList();
        if (var1_1 == null || var1_1.size() == 0) {
            var4_47 = new StringBuilder();
            var4_47.append(this.d);
            var4_47.append(" isReady campaignExes is null");
            aa.a("RewardVideoRefactorManager", var4_47.toString());
            return var3_3;
        }
        var7_4 = var1_1.size();
        var8_5 = var1_1.iterator();
        while (var8_5.hasNext() != false) {
            block39 : {
                block35 : {
                    block34 : {
                        block33 : {
                            block38 : {
                                block37 : {
                                    block29 : {
                                        block36 : {
                                            block32 : {
                                                block31 : {
                                                    block30 : {
                                                        var9_6 = (CampaignEx)var8_5.next();
                                                        if (var9_6 == null) continue;
                                                        var10_8 = new StringBuilder();
                                                        var10_8.append(var9_6.getRequestId());
                                                        var10_8.append(var9_6.getId());
                                                        var10_8.append(var9_6.getVideoUrlEncode());
                                                        var18_12 = var10_8.toString();
                                                        var19_13 = this.a(var9_6, var18_12, (com.mbridge.msdk.videocommon.download.a)this.h.get((Object)var18_12));
                                                        if (var9_6 == null || var19_13 == null) continue;
                                                        var20_14 = false;
                                                        var21_15 = 1;
                                                        var88_23 = var9_6.getLoadTimeoutState();
                                                        if (var19_13.d()) ** GOTO lbl-1000
                                                        var94_32 = this.f(var9_6);
                                                        var95_34 = this.f();
                                                        if (var19_13 == null || var9_6 == null) ** GOTO lbl-1000
                                                        if (var19_13.d() || this.e(var9_6) || TextUtils.isEmpty((CharSequence)var19_13.e()) || var95_34 == 3) break block29;
                                                        var96_35 = var9_6.getRsIgnoreCheckRule();
                                                        if (var96_35 == null) break block30;
                                                        try {
                                                            var107_44 = var9_6.getRsIgnoreCheckRule().size();
                                                            var20_14 = false;
                                                            if (var107_44 > 0 && (var108_45 = var9_6.getRsIgnoreCheckRule().contains((Object)0))) break block29;
                                                        }
                                                        catch (Exception var22_19) {}
                                                    }
                                                    var97_36 = var9_6.getIsTimeoutCheckVideoStatus();
                                                    if (var97_36 != var21_15) break block31;
                                                    var106_43 = var9_6.getVideoCheckType();
                                                    if (var106_43 == var21_15) break block29;
                                                }
                                                var98_37 = var19_13.l();
                                                var100_38 = var19_13.i();
                                                if (!var2_2 || var9_6.getVideoCheckType() != var21_15) break block32;
                                                if (var94_32 == 0) break block29;
                                                if (var100_38 == 0L && var98_37 == 0L) break block32;
                                                var102_39 = var94_32 / 100;
                                                var103_40 = var94_32;
                                                if (var98_37 < var100_38 * (long)var102_39) break block36;
                                                try {
                                                    var9_6.setIsTimeoutCheckVideoStatus(1);
                                                    ** GOTO lbl-1000
                                                }
                                                catch (Exception var22_20) {
                                                    var20_14 = false;
                                                }
                                                break block37;
                                            }
                                            var103_40 = var94_32;
                                        }
                                        if (var19_13 != null && !TextUtils.isEmpty((CharSequence)var19_13.e())) {
                                            if (var103_40 == 0) {
                                                var104_41 = var19_13.k() != null && TextUtils.isEmpty((CharSequence)var19_13.k().getVideoUrlEncode()) == false ? 1 : 0;
                                            }
                                            var105_42 = Utils.getDownloadRate(var19_13.i(), var19_13.l());
                                            ** if (var105_42 >= var103_40) goto lbl-1000
                                        }
                                        ** GOTO lbl-1000
lbl-1000: // 2 sources:
                                        {
                                            var21_15 = 0;
                                            ** GOTO lbl74
                                        }
lbl-1000: // 3 sources:
                                        {
                                            var21_15 = 1;
                                        }
                                        break block29;
                                        var21_15 = var104_41;
                                    }
                                    if (var21_15 == 0) {
                                        var20_14 = false;
                                    } else lbl-1000: // 2 sources:
                                    {
                                        var20_14 = true;
                                    }
                                    var19_13.d(var20_14);
                                    var23_21 = var19_13.b() || (var90_26 = this.a(var89_24 = var9_6 == null ? "" : var9_6.getendcard_url(), var9_6, var19_13));
                                    if (var88_23 != 0 || !var23_21) ** GOTO lbl85
                                    var19_13.b(true);
lbl85: // 2 sources:
                                    if (var19_13.c()) ** GOTO lbl-1000
                                    var91_27 = this.b(var9_6);
                                    var92_29 = TextUtils.isEmpty((CharSequence)var91_27) || var19_13 != null && var19_13.c() || var9_6.isDynamicView() || var9_6.getRsIgnoreCheckRule() != null && var9_6.getRsIgnoreCheckRule().size() > 0 && var9_6.getRsIgnoreCheckRule().contains((Object)1) || var9_6.getLoadTimeoutState() != 0 || (var93_30 = j.a(var91_27)) != null;
                                    if (!var92_29) {
                                        var24_22 = false;
                                    } else lbl-1000: // 2 sources:
                                    {
                                        var24_22 = true;
                                    }
                                    if (var88_23 != 0 || !var24_22) ** GOTO lbl112
                                    try {
                                        var19_13.c(true);
                                        ** GOTO lbl112
                                    }
                                    catch (Exception var22_17) {
                                        break block33;
                                    }
                                    {
                                    }
                                    catch (Exception var22_18) {}
                                    break block38;
                                }
                                var23_21 = false;
                            }
                            var24_22 = false;
                        }
                        try {
                            if (MBridgeConstans.DEBUG) {
                                var25_25 = new StringBuilder();
                                var25_25.append(this.d);
                                var25_25.append(" checkResourceReadyState error");
                                aa.b("RewardVideoRefactorManager", var25_25.toString(), (Throwable)var22_16);
                            }
lbl112: // 5 sources:
                            if (!var19_13.a() && (!var20_14 || !var23_21 || !var24_22)) break block34;
                            break block35;
                        }
                        catch (Exception var11_10) {
                            if (!MBridgeConstans.DEBUG) continue;
                            var12_11 = new StringBuilder();
                            var12_11.append(this.d);
                            var12_11.append(" isReady error");
                            aa.b("RewardVideoRefactorManager", var12_11.toString(), var11_10);
                        }
                    }
                    var28_28 = false;
                    break block39;
                }
                var28_28 = true;
            }
            var19_13.a(var28_28);
            if (var28_28) {
                var3_3.add((Object)var19_13);
            }
            if (!MBridgeConstans.DEBUG) continue;
            var30_31 = var9_6.getRsIgnoreCheckRule();
            if (var30_31 == null) {
                var30_31 = new ArrayList();
            }
            var31_33 = new StringBuilder();
            var31_33.append(this.d);
            var31_33.append("  campaign name = ");
            var31_33.append(var9_6.getAppName());
            var31_33.append("\n\t\tcampaign id = ");
            var31_33.append(var9_6.getId());
            var31_33.append("\n\t\trequest id = ");
            var31_33.append(var9_6.getRequestId());
            var31_33.append("\n\t\tadType = ");
            var31_33.append(this.f);
            var31_33.append("\n\t\tunitID = ");
            var31_33.append(this.d);
            var31_33.append("\n\t\tisReady = ");
            var31_33.append(var28_28);
            var31_33.append("\n\t\tisDynamicView = ");
            var31_33.append(var9_6.isDynamicView());
            var31_33.append("\n\t\tisTPL = ");
            var48_46 = TextUtils.isEmpty((CharSequence)var9_6.getCMPTEntryUrl()) == false;
            var31_33.append(var48_46);
            var31_33.append("\n\t\tcurrentSuccessSize = ");
            var31_33.append(var3_3.size());
            var31_33.append("\n\t\tisReadyCheckSize = ");
            var31_33.append(var7_4);
            var31_33.append("\n\t\ttotalCampaignSize = ");
            var31_33.append(this.g.size());
            var31_33.append("\n\t\tlinkType = ");
            var31_33.append(var9_6.getLinkType());
            var31_33.append("\n\t\tloadTimeoutState = ");
            var31_33.append(var9_6.getLoadTimeoutState());
            var31_33.append("\n\t\tisVideoReady = ");
            var31_33.append(var20_14);
            var31_33.append("\n\t\t\tisIgnore = ");
            var31_33.append(var30_31.contains((Object)0));
            var31_33.append("\n\t\t\treadyRate == ");
            var31_33.append(this.f(var9_6));
            var31_33.append("\n\t\t\tCDRate = ");
            var31_33.append(this.e());
            var31_33.append("\n\t\t\tdlnet = ");
            var31_33.append(this.f());
            var31_33.append("\n\t\t\tctn = ");
            var31_33.append(this.d(var9_6));
            var31_33.append("\n\t\t\tdownloadState = ");
            var73_7 = var19_13.j();
            var74_9 = var73_7 != 0 ? (var73_7 != 1 ? (var73_7 != 2 ? (var73_7 != 4 ? (var73_7 != 5 ? "Unknown" : "DOWNLOAD_DONE") : "DOWNLOAD_STOP") : "DOWNLOAD_PAUSE") : "DOWNLOAD_RUN") : "DOWNLOAD_READY";
            var31_33.append(var74_9);
            var31_33.append("\n\t\tisTemplateReady = ");
            var31_33.append(var24_22);
            var31_33.append("\n\t\t\tisIgnore = ");
            var31_33.append(var30_31.contains((Object)1));
            var31_33.append("\n\t\tisEndCardReady = ");
            var31_33.append(var23_21);
            var31_33.append("\n\t\t\tisIgnore = ");
            var31_33.append(var30_31.contains((Object)2));
            var31_33.append("\n\t\t\tisOnlyPlayable = ");
            var31_33.append(this.e(var9_6));
            var31_33.append("\n\t\t\tisPlayableEndCard(dynamicView) = ");
            var31_33.append(af.j(var9_6.getendcard_url()));
            aa.d("RewardVideoRefactorManager", var31_33.toString());
        }
        return var3_3;
    }

    public final void a() {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.g;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() != 0) {
            for (CampaignEx campaignEx : copyOnWriteArrayList) {
                if (campaignEx == null || campaignEx == null) continue;
                try {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(campaignEx.getRequestId());
                    stringBuilder.append(campaignEx.getId());
                    stringBuilder.append(campaignEx.getVideoUrlEncode());
                    String string2 = stringBuilder.toString();
                    if (this.h.containsKey((Object)string2)) continue;
                    this.a(campaignEx, string2, null);
                }
                catch (Exception exception) {
                    if (!MBridgeConstans.DEBUG) continue;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.d);
                    stringBuilder.append(" handlerCampaignLoadEvent error");
                    aa.b("RewardVideoRefactorManager", stringBuilder.toString(), exception);
                }
            }
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.d);
            stringBuilder.append(" load campaignExes is null");
            aa.a("RewardVideoRefactorManager", stringBuilder.toString());
        }
    }

    public final void a(CampaignEx campaignEx) {
        block3 : {
            if (campaignEx != null) {
                try {
                    this.g.add((Object)campaignEx);
                    return;
                }
                catch (Exception exception) {
                    if (!MBridgeConstans.DEBUG) break block3;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.d);
                    stringBuilder.append(" update error");
                    aa.b("RewardVideoRefactorManager", stringBuilder.toString(), exception);
                }
            }
        }
    }

    public final void a(com.mbridge.msdk.videocommon.listener.a a2) {
        this.a = a2;
    }

    public final void a(String string2, com.mbridge.msdk.videocommon.listener.a a2) {
        if (this.b == null) {
            this.b = new ConcurrentHashMap();
        }
        if (a2 != null && !TextUtils.isEmpty((CharSequence)string2)) {
            this.b.put((Object)string2, (Object)a2);
        }
    }

    public final void a(List<CampaignEx> list) {
        block3 : {
            if (list != null) {
                try {
                    this.g.addAll(list);
                    return;
                }
                catch (Exception exception) {
                    if (!MBridgeConstans.DEBUG) break block3;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.d);
                    stringBuilder.append(" update error");
                    aa.b("RewardVideoRefactorManager", stringBuilder.toString(), exception);
                }
            }
        }
    }

    public final com.mbridge.msdk.videocommon.download.a b() {
        List<com.mbridge.msdk.videocommon.download.a> list;
        if (this.g.size() == 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.d);
            stringBuilder.append(" isReady campaignExes is null");
            aa.a("RewardVideoRefactorManager", stringBuilder.toString());
            return null;
        }
        try {
            list = this.a((List<CampaignEx>)this.g, false);
        }
        catch (Exception exception) {
            if (MBridgeConstans.DEBUG) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.d);
                stringBuilder.append(" isReady error");
                aa.b("RewardVideoRefactorManager", stringBuilder.toString(), exception);
            }
            list = null;
        }
        if (list != null && list.size() > 0) {
            return (com.mbridge.msdk.videocommon.download.a)list.get(0);
        }
        return null;
    }

    public final void b(String string2) {
        block9 : {
            CampaignEx campaignEx;
            block8 : {
                com.mbridge.msdk.videocommon.download.a a2;
                block7 : {
                    if (TextUtils.isEmpty((CharSequence)string2)) {
                        return;
                    }
                    if (!this.h.containsKey((Object)string2)) {
                        return;
                    }
                    a2 = (com.mbridge.msdk.videocommon.download.a)this.h.remove((Object)string2);
                    if (a2 != null) break block7;
                    return;
                }
                campaignEx = a2.k();
                if (campaignEx != null) break block8;
                return;
            }
            try {
                this.g.remove((Object)campaignEx);
                if (MBridgeConstans.DEBUG) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.d);
                    stringBuilder.append(" removeCampaignDownloadTask campaign name: ");
                    stringBuilder.append(campaignEx.getAppName());
                    aa.a("RewardVideoRefactorManager", stringBuilder.toString());
                    return;
                }
            }
            catch (Exception exception) {
                if (!MBridgeConstans.DEBUG) break block9;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.d);
                stringBuilder.append(" removeCampaignDownloadTask error:");
                stringBuilder.append(exception.getMessage());
                aa.d("RewardVideoRefactorManager", stringBuilder.toString());
            }
        }
    }

    public final com.mbridge.msdk.videocommon.download.a c() {
        try {
            com.mbridge.msdk.videocommon.download.a a2 = this.b();
            return a2;
        }
        catch (Throwable throwable) {
            if (MBridgeConstans.DEBUG) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.d);
                stringBuilder.append(" getCampaignDownLoadTask error:");
                stringBuilder.append(throwable.getMessage());
                aa.d("RewardVideoRefactorManager", stringBuilder.toString());
            }
            return null;
        }
    }

    public final CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> d() {
        try {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            copyOnWriteArrayList.add(this.h);
            return copyOnWriteArrayList;
        }
        catch (Exception exception) {
            if (MBridgeConstans.DEBUG) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.d);
                stringBuilder.append(" getCampaignDownLoadTaskList error:");
                stringBuilder.append(exception.getMessage());
                aa.d("RewardVideoRefactorManager", stringBuilder.toString());
            }
            return null;
        }
    }

    private static final class a
    implements com.mbridge.msdk.videocommon.listener.a {
        private final String a;
        private final ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> b;
        private final com.mbridge.msdk.videocommon.listener.a c;

        public a(String string2, ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> concurrentHashMap, com.mbridge.msdk.videocommon.listener.a a2) {
            this.a = string2;
            this.b = concurrentHashMap;
            this.c = a2;
        }

        @Override
        public final void a(String string2) {
            ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> concurrentHashMap;
            block7 : {
                com.mbridge.msdk.videocommon.listener.a a2 = this.c;
                if (a2 != null) {
                    try {
                        a2.a(string2);
                    }
                    catch (Exception exception) {
                        if (!MBridgeConstans.DEBUG) break block7;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(this.a);
                        stringBuilder.append(" videoDownloadListener onDownLoadDone error: ");
                        stringBuilder.append(exception.getMessage());
                        aa.d("RewardVideoRefactorManager", stringBuilder.toString());
                    }
                }
            }
            if ((concurrentHashMap = this.b) != null) {
                for (com.mbridge.msdk.videocommon.listener.a a3 : concurrentHashMap.values()) {
                    try {
                        a3.a(string2);
                    }
                    catch (Exception exception) {
                        if (!MBridgeConstans.DEBUG) continue;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(this.a);
                        stringBuilder.append(" videoDownloadListener onDownLoadDone error: ");
                        stringBuilder.append(exception.getMessage());
                        aa.d("RewardVideoRefactorManager", stringBuilder.toString());
                    }
                }
            }
        }

        @Override
        public final void a(String string2, String string3) {
            ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> concurrentHashMap;
            block7 : {
                com.mbridge.msdk.videocommon.listener.a a2 = this.c;
                if (a2 != null) {
                    try {
                        a2.a(string2, string3);
                    }
                    catch (Exception exception) {
                        if (!MBridgeConstans.DEBUG) break block7;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(this.a);
                        stringBuilder.append(" videoDownloadListener onDownLoadFailed error: ");
                        stringBuilder.append(exception.getMessage());
                        aa.d("RewardVideoRefactorManager", stringBuilder.toString());
                    }
                }
            }
            if ((concurrentHashMap = this.b) != null) {
                for (com.mbridge.msdk.videocommon.listener.a a3 : concurrentHashMap.values()) {
                    try {
                        a3.a(string2, string3);
                    }
                    catch (Exception exception) {
                        if (!MBridgeConstans.DEBUG) continue;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(this.a);
                        stringBuilder.append(" videoDownloadListener onDownLoadFailed error: ");
                        stringBuilder.append(exception.getMessage());
                        aa.d("RewardVideoRefactorManager", stringBuilder.toString());
                    }
                }
            }
        }
    }

}

