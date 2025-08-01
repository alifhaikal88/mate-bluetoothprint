/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.net.Uri
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.db.g
 *  com.mbridge.msdk.foundation.db.h
 *  com.mbridge.msdk.foundation.db.k
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.CampaignUnit
 *  com.mbridge.msdk.foundation.entity.e
 *  com.mbridge.msdk.foundation.same.b.e
 *  com.mbridge.msdk.foundation.same.report.m
 *  com.mbridge.msdk.foundation.same.report.q
 *  com.mbridge.msdk.mbbanner.common.a.b
 *  com.mbridge.msdk.mbbanner.common.a.c
 *  com.mbridge.msdk.mbbanner.common.a.d
 *  com.mbridge.msdk.mbbanner.common.f.a
 *  com.mbridge.msdk.mbbanner.common.util.a
 *  com.mbridge.msdk.videocommon.download.g
 *  com.mbridge.msdk.videocommon.download.g$a
 *  com.safedk.android.internal.partials.MintegralFilesBridge
 *  java.io.File
 *  java.io.FileOutputStream
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.Timer
 *  java.util.TimerTask
 */
package com.mbridge.msdk.mbbanner.common.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.k;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.e;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.foundation.tools.al;
import com.mbridge.msdk.mbbanner.common.a.c;
import com.mbridge.msdk.mbbanner.common.a.d;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import com.mbridge.msdk.videocommon.download.g;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

public class b {
    private static final String a = "b";
    private Context b;
    private int c = 0;
    private c d;
    private com.mbridge.msdk.mbbanner.common.util.a e;
    private com.mbridge.msdk.mbbanner.common.b.b f;
    private com.mbridge.msdk.mbbanner.common.b.d g;
    private volatile boolean h = false;
    private Timer i = new Timer();
    private volatile List<String> j = new ArrayList();
    private volatile boolean k = false;
    private volatile boolean l = false;
    private volatile boolean m = false;

    public b(Context context, c c2, com.mbridge.msdk.mbbanner.common.b.b b2, com.mbridge.msdk.mbbanner.common.util.a a2) {
        this.b = context.getApplicationContext();
        this.d = c2;
        this.f = b2;
        this.e = a2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private String a(String var1_1, String var2_2, CampaignEx var3_3) {
        block14 : {
            block15 : {
                var4_4 = TextUtils.isEmpty((CharSequence)var2_2);
                var5_5 = "";
                if (var4_4 != false) return var5_5;
                var6_6 = null;
                var13_7 = com.mbridge.msdk.foundation.same.b.e.b((com.mbridge.msdk.foundation.same.b.c)com.mbridge.msdk.foundation.same.b.c.g);
                var14_8 = SameMD5.getMD5(al.a(var2_2));
                var15_9 = TextUtils.isEmpty((CharSequence)var14_8);
                var6_6 = null;
                if (var15_9) {
                    var14_8 = String.valueOf((long)System.currentTimeMillis());
                }
                var16_10 = new File(var13_7, var14_8.concat(".html"));
                Uri.parse((String)var2_2).getPath();
                var18_11 = MintegralFilesBridge.fileOutputStreamCtor((File)var16_10);
                var18_11.write(var2_2.getBytes());
                var18_11.flush();
                var5_5 = var16_10.getAbsolutePath();
                var18_11.close();
                catch (Throwable var19_13) {
                    var11_14 = var19_13;
                    var6_6 = var18_11;
                    break block14;
                }
                catch (Exception var7_15) {
                    var6_6 = var18_11;
                    ** GOTO lbl-1000
                }
                catch (Exception var9_12) {
                    var9_12.printStackTrace();
                }
                break block15;
                catch (Throwable var10_18) {
                    var11_14 = var10_18;
                    break block14;
                }
                catch (Exception var7_16) {
                    // empty catch block
                }
lbl-1000: // 2 sources:
                {
                    var7_17.printStackTrace();
                    if (var6_6 == null) break block15;
                }
                {
                    var6_6.close();
                }
            }
            if ((var8_19 = new File(var5_5)).exists() && var8_19.isFile() && var8_19.canRead()) {
                this.a(var1_1, 2, var2_2, true, var3_3);
                return var5_5;
            }
            this.a(var1_1, 2, var2_2, false, var3_3);
            return var5_5;
        }
        if (var6_6 == null) throw var11_14;
        try {
            var6_6.close();
            throw var11_14;
        }
        catch (Exception var12_20) {
            var12_20.printStackTrace();
        }
        throw var11_14;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List<CampaignEx> a(String string, CampaignUnit campaignUnit) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        if (campaignUnit == null) return arrayList2;
        try {
            if (campaignUnit.getAds() == null || campaignUnit.getAds().size() <= 0) return arrayList2;
            arrayList = campaignUnit.getAds();
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return arrayList2;
        }
        for (int i2 = 0; i2 < arrayList.size(); ++i2) {
            CampaignEx campaignEx = (CampaignEx)arrayList.get(i2);
            if (campaignEx == null || campaignEx.getOfferType() == 99 || TextUtils.isEmpty((CharSequence)campaignEx.getBannerUrl()) && TextUtils.isEmpty((CharSequence)campaignEx.getBannerHtml()) && TextUtils.isEmpty((CharSequence)campaignEx.getImageUrl())) continue;
            if (af.b(campaignEx)) {
                int n2 = af.c(this.b, campaignEx.getPackageName()) ? 1 : 2;
                campaignEx.setRtinsType(n2);
            }
            if (campaignEx.getWtick() != 1 && af.c(this.b, campaignEx.getPackageName())) {
                if (af.b(campaignEx)) {
                    arrayList2.add((Object)campaignEx);
                    continue;
                }
                af.a(string, campaignEx, com.mbridge.msdk.foundation.same.a.w);
                continue;
            }
            arrayList2.add((Object)campaignEx);
        }
        return arrayList2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    static /* synthetic */ void a(b var0, final String var1_1, final CampaignUnit var2_2) {
        block21 : {
            if (var2_2 == null) {
                var3_3 = new e(3, "campaignUnit is NULL!");
                var0.e.a(var0.f, var3_3, var1_1, null);
                var0.g.a(var1_1);
                return;
            }
            var4_4 = var0.a(var1_1, var2_2);
            new Thread(new Runnable(){

                public final void run() {
                    k.a((com.mbridge.msdk.foundation.db.g)h.a((Context)b.this.b)).b();
                    CampaignUnit campaignUnit = var2_2;
                    if (campaignUnit != null && campaignUnit.getAds() != null && var2_2.getAds().size() > 0) {
                        BannerUtils.uisList(b.this.b, (List<CampaignEx>)var2_2.getAds());
                    }
                }
            }).start();
            if (var4_4 == null || var4_4.size() == 0) break block21;
            var13_5 = (CampaignEx)var4_4.get(0);
            var14_6 = new TimerTask(){

                public final void run() {
                    if (!b.this.h) {
                        b.this.h = true;
                        b.this.a(var1_1, -1, "", false, var13_5);
                    }
                }
            };
            var0.i.schedule(var14_6, (long)60000);
            var15_7 = var2_2.getSessionId();
            var0.d.a(var15_7);
            var16_8 = var0.c;
            if (var4_4 == null) ** GOTO lbl19
            try {
                if (var4_4.size() > 0) {
                    var16_8 += var4_4.size();
                }
lbl19: // 4 sources:
                if (var16_8 > var0.d.c()) {
                    var16_8 = 0;
                }
                if (ak.b(var1_1)) {
                    var0.d.a(var16_8);
                }
            }
            catch (Exception var17_9) {
                var17_9.printStackTrace();
            }
            if (!TextUtils.isEmpty((CharSequence)(var18_10 = var13_5.getBannerUrl().trim()))) {
                if (!TextUtils.isEmpty((CharSequence)var18_10)) {
                    var23_11 = new com.mbridge.msdk.mbbanner.common.b.e(var0, var1_1, var13_5);
                    g.a().a(var18_10, (g.a)var23_11);
                }
                if (var4_4 != null) {
                    var24_12 = var4_4.size();
                    if (var24_12 > 0) {
                        for (var25_13 = 0; var25_13 < var4_4.size(); ++var25_13) {
                            ((CampaignEx)var4_4.get(var25_13)).setBannerUrl(var13_5.getBannerUrl());
                            ((CampaignEx)var4_4.get(var25_13)).setHasMBTplMark(true);
                        }
                    }
                }
            } else {
                var19_14 = var13_5.getBannerHtml().trim();
                if (!TextUtils.isEmpty((CharSequence)var19_14)) {
                    var20_15 = var0.a(var1_1, var19_14, var13_5);
                    if (var4_4 != null) {
                        var21_16 = var4_4.size();
                        if (var21_16 > 0) {
                            for (var22_17 = 0; var22_17 < var4_4.size(); ++var22_17) {
                                ((CampaignEx)var4_4.get(var22_17)).setBannerHtml(var20_15);
                                ((CampaignEx)var4_4.get(var22_17)).setHasMBTplMark(var19_14.contains((CharSequence)"<MBTPLMARK>"));
                            }
                        }
                    }
                } else {
                    var0.l = true;
                    var0.k = true;
                }
            }
            var0.a(var1_1, var4_4);
            return;
        }
        var5_18 = new e(11, "Need show campaign list is NULL!");
        var6_19 = var0.e;
        var7_20 = var0.f;
        var8_21 = var2_2.getAds();
        var9_22 = null;
        if (var8_21 != null) {
            var9_22 = var2_2.getAds().size() == 0 ? null : (CampaignEx)var2_2.getAds().get(0);
        }
        var6_19.a(var7_20, var5_18, var1_1, var9_22);
        var0.g.a(var1_1);
        try {
            var11_23 = var0.e;
            var12_24 = false;
            if (var11_23 != null) {
                var12_24 = var11_23.a();
            }
            q.a((Context)com.mbridge.msdk.foundation.controller.b.d().g(), (e)var5_18, (String)var1_1, (boolean)var12_24, (CampaignUnit)var2_2);
            return;
        }
        catch (Exception var10_25) {
            if (MBridgeConstans.DEBUG == false) return;
            var10_25.printStackTrace();
            return;
        }
    }

    private void a(String string) {
        if (!this.m && (this.k || this.l) && this.j.size() == 0) {
            this.h = true;
            this.m = true;
            this.i.cancel();
            this.e.a(this.f, string);
            this.g.a(string);
        }
    }

    private void a(String string, List<CampaignEx> list) {
        if (list != null && list.size() > 0) {
            for (CampaignEx campaignEx : list) {
                if (TextUtils.isEmpty((CharSequence)campaignEx.getImageUrl())) continue;
                this.j.add((Object)campaignEx.getImageUrl());
                a a2 = new a(this, string, campaignEx);
                com.mbridge.msdk.foundation.same.c.b.a(this.b).a(campaignEx.getImageUrl(), a2);
            }
        }
    }

    private int b(String string) {
        try {
            int n2 = this.d.b();
            int n3 = this.d.c();
            if (n2 > n3) {
                return 0;
            }
            return n2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return 0;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String string, int n2, String string2, boolean bl, CampaignEx campaignEx) {
        if (!bl) {
            this.i.cancel();
            this.h = true;
            this.e.a(this.f, string, campaignEx);
            this.g.a(string);
            return;
        }
        if (n2 == 1) {
            b b2 = this;
            synchronized (b2) {
                this.j.remove((Object)string2);
                if (this.j.size() == 0) {
                    this.a(string);
                }
                return;
            }
        }
        if (n2 == 2) {
            this.l = true;
            this.a(string);
            return;
        }
        if (n2 == 3) {
            this.k = true;
            this.a(string);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final void a(String var1_1, String var2_2, final com.mbridge.msdk.mbbanner.common.a.b var3_3, com.mbridge.msdk.mbbanner.common.b.d var4_4) {
        this.g = var4_4;
        var7_5 = new com.mbridge.msdk.mbbanner.common.f.a(){

            public final void a(int n2, String string) {
                try {
                    String string2 = var3_3.e();
                    new HashMap().put((Object)"result", (Object)"2");
                    m.a().a("2000126", string2, (Map)new HashMap());
                }
                catch (Exception exception) {}
                e e2 = new e(3, string);
                b.this.e.a(b.this.f, e2, this.unitId, null);
                b.this.g.a(this.unitId);
            }

            /*
             * Unable to fully structure code
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Lifted jumps to return sites
             */
            public final void a(CampaignUnit var1_1) {
                try {
                    var2_2 = new HashMap();
                    var2_2.put((Object)"result", (Object)"1");
                    var1_1.setLocalRequestId(var3_3.e());
                    m.a().a("2000126", (List)var1_1.getAds(), (Map)var2_2);
                    ** GOTO lbl-1000
                }
                catch (Exception v0) {
                    try lbl-1000: // 2 sources:
                    {
                        b.c(b.this).a(b.b(b.this), var1_1, this.unitId);
                        b.a(b.this, this.unitId, var1_1);
                        return;
                    }
                    catch (Exception var4_3) {
                        var5_4 = new e(3, var4_3.getMessage());
                        var6_5 = b.c(b.this);
                        var7_6 = b.b(b.this);
                        var8_7 = this.unitId;
                        var9_8 = var1_1 != null && var1_1.getAds() != null && var1_1.getAds().size() != 0 ? (CampaignEx)var1_1.ads.get(0) : null;
                        var6_5.a(var7_6, var5_4, var8_7, var9_8);
                        b.d(b.this).a(this.unitId);
                        return;
                    }
                }
            }
        };
        var7_5.setUnitId(var2_2);
        var7_5.setPlacementId(var1_1);
        var7_5.setAdType(296);
        var8_6 = new com.mbridge.msdk.mbbanner.common.e.a(this.b);
        this.c = this.b(var2_2);
        var9_7 = d.a((boolean)false, (Context)this.b, (String)var2_2, (String)this.d.a(), (int)this.c, (com.mbridge.msdk.mbbanner.common.a.b)var3_3);
        var10_8 = af.h(var2_2);
        if (!TextUtils.isEmpty((CharSequence)var10_8)) {
            var9_7.a("j", var10_8);
        }
        if (!TextUtils.isEmpty((CharSequence)(var11_9 = var3_3.c()))) {
            var7_5.a(var11_9);
            var12_10 = true;
        } else {
            var12_10 = false;
        }
        this.e.a(var12_10);
        {
            catch (Exception var5_14) {
                var5_14.printStackTrace();
                var6_15 = new e(1, var5_14.getMessage());
                this.e.a(this.f, var6_15, var2_2, null);
                this.g.a(var2_2);
                return;
            }
        }
        try {
            var13_11 = new HashMap();
            var14_12 = 2;
            if (var3_3.f()) {
                var14_12 = 1;
            }
            var16_13 = new StringBuilder();
            var16_13.append(var14_12);
            var16_13.append("");
            var13_11.put((Object)"auto_load", (Object)var16_13.toString());
            m.a().a("2000125", var3_3.e(), (Map)var13_11);
            ** GOTO lbl-1000
        }
        catch (Exception v0) {
            var8_6.choiceV3OrV5BySetting(1, var9_7, (com.mbridge.msdk.foundation.same.net.e)var7_5, var11_9);
            return;
        }
    }

    private static final class a
    implements com.mbridge.msdk.foundation.same.c.c {
        private b a;
        private String b;
        private CampaignEx c;

        public a(b b2, String string, CampaignEx campaignEx) {
            this.a = b2;
            this.b = string;
            this.c = campaignEx;
        }

        @Override
        public final void onFailedLoad(String string, String string2) {
            b b2;
            if (MBridgeConstans.DEBUG) {
                aa.b(a, "DownloadImageListener campaign image fail");
            }
            if ((b2 = this.a) != null) {
                b2.a(this.b, 1, string2, false, this.c);
            }
        }

        @Override
        public final void onSuccessLoad(Bitmap bitmap, String string) {
            b b2;
            if (MBridgeConstans.DEBUG) {
                aa.b(a, "DownloadImageListener campaign image success");
            }
            if ((b2 = this.a) != null) {
                b2.a(this.b, 1, string, true, this.c);
            }
        }
    }

}

