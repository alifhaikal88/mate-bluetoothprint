/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Handler
 *  android.os.Looper
 *  android.text.TextUtils
 *  com.mbridge.msdk.MBridgeConstans
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.click.CommonJumpLoader
 *  com.mbridge.msdk.click.CommonJumpLoader$JumpLoaderResult
 *  com.mbridge.msdk.click.d
 *  com.mbridge.msdk.click.e
 *  com.mbridge.msdk.click.g
 *  com.mbridge.msdk.foundation.db.d
 *  com.mbridge.msdk.foundation.db.g
 *  com.mbridge.msdk.foundation.db.h
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.d
 *  com.mbridge.msdk.foundation.same.report.k
 *  com.mbridge.msdk.foundation.same.report.m
 *  com.mbridge.msdk.foundation.same.report.p
 *  com.mbridge.msdk.foundation.same.report.q
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.ak
 *  com.mbridge.msdk.out.Campaign
 *  com.mbridge.msdk.out.Frame
 *  com.mbridge.msdk.out.LoadingActivity
 *  com.mbridge.msdk.out.NativeListener
 *  com.mbridge.msdk.out.NativeListener$NativeAdListener
 *  com.mbridge.msdk.out.NativeListener$NativeTrackingListener
 *  com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.lang.reflect.Field
 *  java.lang.reflect.Method
 *  java.net.URLEncoder
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 */
package com.mbridge.msdk.click;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.c;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.click.CommonJumpLoader;
import com.mbridge.msdk.click.e;
import com.mbridge.msdk.click.g;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.p;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ae;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.out.BaseTrackingListener;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.LoadingActivity;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.scheme.applet.AppletSchemeCallBack;
import com.mbridge.msdk.scheme.applet.AppletsModel;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class a {
    public static boolean a;
    public static Map<String, Long> b;
    public static Set<String> c;
    private String d;
    private long e;
    private h f = null;
    private Context g = null;
    private CommonJumpLoader h;
    private NativeListener.NativeTrackingListener i = null;
    private p j;
    private c k;
    private boolean l;
    private boolean m = false;
    private boolean n = true;
    private boolean o;
    private g p;

    static {
        b = new HashMap();
        c = new HashSet();
    }

    public a(Context context, String string) {
        c c2;
        Context context2;
        this.k = c2 = d.a().b(string);
        if (c2 == null) {
            this.k = d.a().b();
        }
        this.l = this.k.T();
        this.g = context2 = context.getApplicationContext();
        this.d = string;
        if (this.f == null) {
            this.f = h.a((Context)context2);
        }
        this.j = new p(this.g);
    }

    private AppletSchemeCallBack a(NativeListener.NativeTrackingListener nativeTrackingListener, CampaignEx campaignEx, AppletsModel appletsModel, a a2) {
        return new e(nativeTrackingListener, campaignEx, appletsModel, a2);
    }

    static /* synthetic */ String a(int n2) {
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    if (n2 != 4) {
                        return "";
                    }
                    return "2000138";
                }
                return "2000139";
            }
            return "2000137";
        }
        return "2000136";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(int n2, String string, CampaignEx campaignEx, NativeListener.NativeTrackingListener nativeTrackingListener) {
        try {
            if (TextUtils.isEmpty((CharSequence)string)) return;
            if (n2 == 2) {
                ae.a(this.g, string, campaignEx, nativeTrackingListener);
                return;
            }
            ae.a(this.g, string, (BaseTrackingListener)nativeTrackingListener, campaignEx.getCurrentLRid());
            return;
        }
        catch (Throwable throwable) {
            aa.b((String)"MBridge SDK M", (String)throwable.getMessage(), (Throwable)throwable);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Context context, CampaignEx campaignEx) {
        String string;
        String string2;
        String string3;
        String string4;
        block6 : {
            if (context == null) {
                q.a((Context)b.d().g(), (CampaignEx)campaignEx, (int)2, (String)"context is null", (String)this.d);
                return;
            }
            boolean bl = w.g() == 1;
            boolean bl2 = w.f(context) == 1;
            if (bl && bl2) {
                string3 = campaignEx.getGhId();
                string = campaignEx.getGhPath();
                string2 = campaignEx.getBindId();
                string4 = b.d().i();
                if (TextUtils.isEmpty((CharSequence)string3)) {
                    this.c(campaignEx);
                    q.a((Context)context, (CampaignEx)campaignEx, (int)2, (String)"ghid is empty", (String)this.d);
                    return;
                }
                try {
                    if (TextUtils.isEmpty((CharSequence)string4)) {
                    }
                    break block6;
                }
                catch (Throwable throwable) {
                    q.a((Context)context, (CampaignEx)campaignEx, (int)2, (String)throwable.getMessage(), (String)this.d);
                    this.c(campaignEx);
                    return;
                }
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("integrated:");
            stringBuilder.append(bl);
            stringBuilder.append("-hasWx:");
            stringBuilder.append(bl2);
            q.a((Context)context, (CampaignEx)campaignEx, (int)2, (String)stringBuilder.toString(), (String)this.d);
            this.c(campaignEx);
            return;
        }
        string2 = string4;
        Object object = w.b(string2);
        Class class_ = Class.forName((String)"com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram$Req");
        Object object2 = class_.newInstance();
        class_.getField("userName").set(object2, (Object)string3);
        class_.getField("path").set(object2, (Object)string);
        class_.getField("miniprogramType").set(object2, class_.getField("MINIPTOGRAM_TYPE_RELEASE").get(null));
        Class class_2 = Class.forName((String)"com.tencent.mm.opensdk.openapi.IWXAPI");
        Class[] arrclass = new Class[]{Class.forName((String)"com.tencent.mm.opensdk.modelbase.BaseReq")};
        class_2.getMethod("sendReq", arrclass).invoke(object, new Object[]{object2});
        q.a((Context)context, (CampaignEx)campaignEx, (int)1, (String)"", (String)this.d);
    }

    public static void a(Context context, CampaignEx campaignEx, String string, String string2, boolean bl, boolean bl2) {
        if (context == null) {
            return;
        }
        new CommonJumpLoader(context.getApplicationContext()).a(string, campaignEx, null, string2, bl, bl2, com.mbridge.msdk.click.a.a.f);
    }

    public static void a(Context context, final CampaignEx campaignEx, String string, String string2, boolean bl, boolean bl2, final int n2) {
        if (context == null) {
            return;
        }
        new CommonJumpLoader(context.getApplicationContext()).a(string, campaignEx, new com.mbridge.msdk.click.d(){

            public final void a(Object object) {
            }

            public final void a(Object object, String string) {
                try {
                    String string2 = a.a(n2);
                    HashMap hashMap = new HashMap();
                    hashMap.put((Object)"result", (Object)"2");
                    hashMap.put((Object)"code", (Object)"");
                    hashMap.put((Object)"reason", (Object)string);
                    hashMap.put((Object)"failing", (Object)"");
                    hashMap.put((Object)"update", (Object)"1");
                    m.a().a(string2, campaignEx, (Map)hashMap);
                    return;
                }
                catch (Exception exception) {
                    aa.d((String)"MBridge SDK M", (String)exception.getMessage());
                    return;
                }
            }

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public final void b(Object object) {
                try {
                    HashMap hashMap = new HashMap();
                    hashMap.put((Object)"result", (Object)"2");
                    if (object != null && object instanceof CommonJumpLoader.JumpLoaderResult) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(((CommonJumpLoader.JumpLoaderResult)object).getStatusCode());
                        stringBuilder.append("");
                        if (stringBuilder.toString().startsWith("2")) {
                            hashMap.put((Object)"result", (Object)"1");
                        }
                    }
                    String string = a.a(n2);
                    hashMap.put((Object)"update", (Object)"1");
                    m.a().a(string, campaignEx, (Map)hashMap);
                    return;
                }
                catch (Exception exception) {
                    aa.d((String)"MBridge SDK M", (String)exception.getMessage());
                    return;
                }
            }
        }, string2, bl, bl2, n2);
    }

    public static void a(Context context, CampaignEx campaignEx, String string, String[] arrstring, boolean bl, boolean bl2) {
        if (context != null && campaignEx != null && !TextUtils.isEmpty((CharSequence)string)) {
            if (arrstring == null) {
                return;
            }
            CommonJumpLoader commonJumpLoader = new CommonJumpLoader(context.getApplicationContext());
            for (String string2 : arrstring) {
                commonJumpLoader.a(string, campaignEx, new com.mbridge.msdk.click.d(){

                    public final void a(Object object) {
                    }

                    public final void a(Object object, String string) {
                    }

                    public final void b(Object object) {
                    }
                }, string2, bl, bl2, com.mbridge.msdk.click.a.a.f);
            }
        }
    }

    private void a(CommonJumpLoader.JumpLoaderResult jumpLoaderResult, CampaignEx campaignEx, boolean bl) {
        this.a(jumpLoaderResult, campaignEx, 1, bl);
    }

    static /* synthetic */ void a(a a2, CampaignEx campaignEx) {
        try {
            Intent intent = new Intent(a2.g, LoadingActivity.class);
            intent.setFlags(268435456);
            intent.putExtra("icon_url", campaignEx.getIconUrl());
            a.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(a2.g, intent);
            return;
        }
        catch (Exception exception) {
            aa.b((String)"MBridge SDK M", (String)"Exception", (Throwable)exception);
            return;
        }
    }

    static /* synthetic */ void a(a a2, final boolean bl, final Campaign campaign) {
        new Handler(Looper.getMainLooper()).post(new Runnable(){

            public final void run() {
                if (bl && !a.a && MBridgeConstans.NATIVE_SHOW_LOADINGPAGER) {
                    a.f(a.this);
                }
                if (a.this.i != null && !a.a && MBridgeConstans.NATIVE_SHOW_LOADINGPAGER) {
                    a.this.i.onDismissLoading(campaign);
                }
            }
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(CampaignEx campaignEx, CommonJumpLoader.JumpLoaderResult jumpLoaderResult, boolean bl, boolean bl2) {
        block26 : {
            block31 : {
                int n2;
                block27 : {
                    NativeListener.NativeTrackingListener nativeTrackingListener;
                    block29 : {
                        int n3;
                        block30 : {
                            block28 : {
                                try {
                                    if (!this.n) {
                                        return;
                                    }
                                }
                                catch (Exception exception) {
                                    exception.printStackTrace();
                                    return;
                                }
                                if (campaignEx == null || jumpLoaderResult == null) break block26;
                                n3 = this.b();
                                n2 = jumpLoaderResult.getCode();
                                if (TextUtils.isEmpty((CharSequence)jumpLoaderResult.getUrl()) && bl) {
                                    int n4 = campaignEx.getLinkType();
                                    if (n4 == 2) {
                                        this.a(campaignEx, jumpLoaderResult, bl, this.b());
                                        return;
                                    }
                                    if (n4 == 3) {
                                        this.a(campaignEx, jumpLoaderResult, bl);
                                        return;
                                    }
                                    ae.a(this.g, campaignEx.getClickURL(), (BaseTrackingListener)this.i, campaignEx.getCurrentLRid());
                                    this.a(jumpLoaderResult, campaignEx, true);
                                    NativeListener.NativeTrackingListener nativeTrackingListener2 = this.i;
                                    if (nativeTrackingListener2 == null) return;
                                    {
                                        nativeTrackingListener2.onFinishRedirection((Campaign)campaignEx, jumpLoaderResult.getUrl());
                                        return;
                                    }
                                }
                                if (n2 != 1) break block27;
                                if (TextUtils.isEmpty((CharSequence)campaignEx.getPackageName()) || TextUtils.isEmpty((CharSequence)jumpLoaderResult.getUrl()) || !jumpLoaderResult.getUrl().contains((CharSequence)campaignEx.getPackageName()) || !bl) break block28;
                                if (ae.a.a(this.g, jumpLoaderResult.getUrl(), this.i)) break block29;
                                break block30;
                            }
                            if (!bl) break block29;
                            if (TextUtils.isEmpty((CharSequence)campaignEx.getPackageName())) break block30;
                            Context context = this.g;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("market://details?id=");
                            stringBuilder.append(campaignEx.getPackageName());
                            if (ae.a.a(context, stringBuilder.toString(), this.i)) break block29;
                        }
                        this.a(n3, jumpLoaderResult.getUrl(), campaignEx, this.i);
                    }
                    if ((nativeTrackingListener = this.i) != null && bl) {
                        nativeTrackingListener.onFinishRedirection((Campaign)campaignEx, jumpLoaderResult.getUrl());
                    }
                    break block31;
                }
                if (n2 == 3) {
                    NativeListener.NativeTrackingListener nativeTrackingListener;
                    if (bl) {
                        ae.a(this.g, jumpLoaderResult.getUrl(), (BaseTrackingListener)this.i, campaignEx.getCurrentLRid());
                    }
                    if ((nativeTrackingListener = this.i) != null && bl) {
                        nativeTrackingListener.onFinishRedirection((Campaign)campaignEx, jumpLoaderResult.getUrl());
                    }
                } else if (bl) {
                    if (3 == campaignEx.getLinkType()) {
                        this.a(campaignEx, jumpLoaderResult, bl);
                        return;
                    }
                    if (2 == campaignEx.getLinkType()) {
                        this.a(campaignEx, jumpLoaderResult, bl, this.b());
                        return;
                    }
                    ae.a(this.g, jumpLoaderResult.getUrl(), (BaseTrackingListener)this.i, campaignEx.getCurrentLRid());
                    NativeListener.NativeTrackingListener nativeTrackingListener = this.i;
                    if (nativeTrackingListener != null) {
                        nativeTrackingListener.onFinishRedirection((Campaign)campaignEx, jumpLoaderResult.getUrl());
                    }
                }
            }
            if (this.a(campaignEx.getLinkType(), jumpLoaderResult.getUrl())) {
                this.a(jumpLoaderResult, campaignEx, false);
            } else {
                this.a(jumpLoaderResult, campaignEx, true);
            }
            NativeListener.NativeTrackingListener nativeTrackingListener = this.i;
            if (nativeTrackingListener == null || bl || !bl2) return;
            {
                nativeTrackingListener.onFinishRedirection((Campaign)campaignEx, jumpLoaderResult.getUrl());
                return;
            }
        }
        if (!bl) return;
        {
            this.a(jumpLoaderResult, campaignEx, true);
            NativeListener.NativeTrackingListener nativeTrackingListener = this.i;
            if (nativeTrackingListener == null) return;
            {
                nativeTrackingListener.onRedirectionFailed(null, null);
            }
        }
    }

    private void a(CampaignEx campaignEx, String string) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            a.a(this.g, campaignEx, this.d, string, true, false, com.mbridge.msdk.click.a.a.i);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void a(final CampaignEx var1_1, final boolean var2_2) {
        block16 : {
            block15 : {
                block14 : {
                    block13 : {
                        try {
                            this.e = System.currentTimeMillis();
                            var4_3 = this.i;
                            if (var4_3 != null && !var2_2) {
                                var4_3.onStartRedirection((Campaign)var1_1, var1_1.getClickURL());
                                var5_4 = true ^ this.i.onInterceptDefaultLoadingDialog();
                            } else {
                                var5_4 = true;
                            }
                            var6_5 = false;
                            this.o = false;
                            if (var1_1.getJumpResult() == null) break block13;
                            if (!var2_2) {
                                this.a(var1_1, var1_1.getJumpResult(), true, this.m);
                            }
                            this.o = true;
                            this.m = false;
                            var7_6 = false;
                            break block14;
                        }
                        catch (Exception var3_17) {
                            var3_17.printStackTrace();
                        }
                        return;
                    }
                    var7_6 = true;
                }
                if (com.mbridge.msdk.foundation.db.d.a((com.mbridge.msdk.foundation.db.g)this.f).a(var1_1.getId(), this.d)) {
                    if (var1_1.getJumpResult() != null) return;
                }
                var8_7 = com.mbridge.msdk.foundation.db.d.a((com.mbridge.msdk.foundation.db.g)this.f);
                var8_7.a();
                var9_8 = var8_7.b(var1_1.getId(), this.d);
                if (var9_8 == null || var2_2) break block15;
                var1_1.setJumpResult(var9_8);
                if (!var7_6) ** GOTO lbl-1000
                this.a(var1_1, var9_8, var7_6, this.m);
                this.o = true;
                this.m = false;
                var6_5 = false;
                break block16;
            }
            if (var1_1.getClick_mode().equals((Object)"6") && !var1_1.getPackageName().isEmpty() && var1_1.getLinkType() == 2 && !var2_2) {
                var17_9 = this.g;
                var18_10 = new StringBuilder();
                var18_10.append("market://details?id=");
                var18_10.append(var1_1.getPackageName());
                ae.a.a(var17_9, var18_10.toString(), this.i);
                var22_11 = this.i;
                if (var22_11 != null && var7_6) {
                    var22_11.onDismissLoading((Campaign)var1_1);
                    this.i.onFinishRedirection((Campaign)var1_1, null);
                }
                this.o = true;
                var7_6 = false;
            }
            if (var2_2) {
                this.o = true;
                this.m = false;
            } else lbl-1000: // 2 sources:
            {
                var6_5 = var7_6;
            }
        }
        new Handler(Looper.getMainLooper()).post(new Runnable(){

            public final void run() {
                if (var5_4 && !a.a && !a.this.o && MBridgeConstans.NATIVE_SHOW_LOADINGPAGER && !var2_2) {
                    a.a(a.this, var1_1);
                }
                if (!var5_4 && a.this.i != null && !a.a && !a.this.o && MBridgeConstans.NATIVE_SHOW_LOADINGPAGER) {
                    a.this.i.onShowLoading((Campaign)var1_1);
                }
            }
        });
        var11_12 = this.h;
        if (var11_12 != null) {
            var11_12.a();
        }
        if ((var12_13 = a.c) != null && var12_13.contains((Object)var1_1.getId())) {
            var16_14 = this.i;
            if (var16_14 == null) return;
            var16_14.onDismissLoading((Campaign)var1_1);
            this.i.onFinishRedirection((Campaign)var1_1, var1_1.getClickURL());
            return;
        }
        var13_15 = a.c;
        if (var13_15 != null) {
            var13_15.add((Object)var1_1.getId());
        }
        this.h = var15_16 = new CommonJumpLoader(this.g);
        var15_16.a(this.d, var1_1, new com.mbridge.msdk.click.d(){

            public final void a(Object object) {
            }

            public final void a(Object object, String string) {
                if (a.c != null) {
                    a.c.remove((Object)var1_1.getId());
                }
                if (object instanceof CommonJumpLoader.JumpLoaderResult) {
                    a.this.a((CommonJumpLoader.JumpLoaderResult)object, var1_1, true);
                }
                if (a.this.i != null) {
                    a.this.i.onRedirectionFailed((Campaign)var1_1, string);
                }
                a.a(a.this, var5_4, (Campaign)var1_1);
                try {
                    HashMap hashMap = new HashMap();
                    hashMap.put((Object)"result", (Object)"2");
                    hashMap.put((Object)"update", (Object)"1");
                    m.a().a("2000138", var1_1, (Map)hashMap);
                    return;
                }
                catch (Throwable throwable) {
                    aa.d((String)"MBridge SDK M", (String)throwable.getMessage());
                    return;
                }
            }

            public final void b(Object object) {
                if (a.c != null) {
                    a.c.remove((Object)var1_1.getId());
                }
                if (object instanceof CommonJumpLoader.JumpLoaderResult) {
                    CommonJumpLoader.JumpLoaderResult jumpLoaderResult = (CommonJumpLoader.JumpLoaderResult)object;
                    var1_1.setJumpResult(jumpLoaderResult);
                    a a2 = a.this;
                    a2.a(var1_1, jumpLoaderResult, var6_5, a2.m);
                    if (jumpLoaderResult.isjumpDone()) {
                        com.mbridge.msdk.foundation.db.d.a((com.mbridge.msdk.foundation.db.g)a.this.f).a(var1_1, a.this.d);
                    }
                    a.a(a.this, var5_4, (Campaign)var1_1);
                }
                try {
                    HashMap hashMap = new HashMap();
                    hashMap.put((Object)"result", (Object)"1");
                    hashMap.put((Object)"update", (Object)"1");
                    m.a().a("2000138", var1_1, (Map)hashMap);
                    return;
                }
                catch (Throwable throwable) {
                    aa.d((String)"MBridge SDK M", (String)throwable.getMessage());
                    return;
                }
            }
        });
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private boolean a(int var1_1, String var2_2) {
        var3_3 = true;
        if (var1_1 != 2) ** GOTO lbl6
        try {
            if (ae.a.a(var2_2) == false) return false;
            return var3_3;
lbl6: // 1 sources:
            var5_4 = TextUtils.isEmpty((CharSequence)var2_2);
            if (var5_4 != false) return false;
            return var3_3;
        }
        catch (Exception var4_5) {
            var4_5.printStackTrace();
            return false;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean a(CampaignEx campaignEx, CommonJumpLoader.JumpLoaderResult jumpLoaderResult, boolean bl) {
        boolean bl2;
        block8 : {
            bl2 = false;
            if (bl) {
                ae.a(this.g, campaignEx.getClickURL(), (BaseTrackingListener)this.i, campaignEx.getCurrentLRid());
                bl2 = true;
            }
            this.a(jumpLoaderResult, campaignEx, true);
            if (!bl2) break block8;
            NativeListener.NativeTrackingListener nativeTrackingListener = this.i;
            if (nativeTrackingListener == null) return bl2;
            nativeTrackingListener.onFinishRedirection((Campaign)campaignEx, jumpLoaderResult.getUrl());
            return bl2;
        }
        NativeListener.NativeTrackingListener nativeTrackingListener = this.i;
        if (nativeTrackingListener == null) return bl2;
        try {
            nativeTrackingListener.onRedirectionFailed((Campaign)campaignEx, jumpLoaderResult.getUrl());
            return bl2;
        }
        catch (Throwable throwable) {
            aa.b((String)"MBridge SDK M", (String)throwable.getMessage(), (Throwable)throwable);
        }
        return bl2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private boolean a(CampaignEx var1_1, CommonJumpLoader.JumpLoaderResult var2_2, boolean var3_3, int var4_4) {
        var5_5 = false;
        if (!var3_3) ** GOTO lbl32
        try {
            block7 : {
                block4 : {
                    block6 : {
                        block5 : {
                            block3 : {
                                var9_6 = Integer.parseInt((String)var1_1.getLandingType());
                                var5_5 = false;
                                if (var9_6 != 1) break block3;
                                ae.a(this.g, var2_2.getUrl(), (BaseTrackingListener)this.i, var1_1.getCurrentLRid());
                                break block4;
                            }
                            var5_5 = false;
                            if (var9_6 != 2) break block5;
                            ae.a(this.g, var2_2.getUrl(), var1_1, this.i);
                            break block4;
                        }
                        var10_7 = var1_1.getPackageName();
                        var5_5 = false;
                        if (var10_7 == null) break block6;
                        var11_8 = this.g;
                        var12_9 = new StringBuilder();
                        var12_9.append("market://details?id=");
                        var12_9.append(var1_1.getPackageName());
                        if (ae.a.a(var11_8, var12_9.toString(), this.i)) break block4;
                        this.a(var4_4, var2_2.getUrl(), var1_1, this.i);
                        var5_5 = false;
                        break block7;
                    }
                    this.a(var4_4, var2_2.getUrl(), var1_1, this.i);
                    var5_5 = false;
                    break block7;
                }
                var5_5 = true;
            }
            if (var5_5) {
                this.a(var2_2, var1_1, true);
                var6_10 = this.i;
                if (var6_10 == null) return var5_5;
                var6_10.onFinishRedirection((Campaign)var1_1, var2_2.getUrl());
                return var5_5;
            }
            this.a(var2_2, var1_1, true);
            var8_11 = this.i;
            if (var8_11 == null) return var5_5;
            if (var3_3 == false) return var5_5;
            var8_11.onRedirectionFailed((Campaign)var1_1, var2_2.getUrl());
            return var5_5;
        }
        catch (Throwable var7_12) {}
        aa.b((String)"MBridge SDK M", (String)var7_12.getMessage(), (Throwable)var7_12);
        return var5_5;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private int b() {
        c c2 = this.k;
        if (c2 == null) return 1;
        try {
            return c2.O();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return 1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(CampaignEx campaignEx) {
        if (campaignEx == null) return true;
        try {
            Long l2;
            if (2 != campaignEx.getLinkType()) {
                if (3 != campaignEx.getLinkType()) return true;
            }
            String string = campaignEx.getId();
            Map<String, Long> map = b;
            if (map == null) return true;
            if (map.containsKey((Object)string) && (l2 = (Long)b.get((Object)string)) != null) {
                long l3 = System.currentTimeMillis();
                if (l2 > l3) return false;
                if (c.contains((Object)campaignEx.getId())) {
                    return false;
                }
            }
            int n2 = 1000 * campaignEx.getClickTimeOutInterval();
            b.put((Object)campaignEx.getId(), (Object)(System.currentTimeMillis() + (long)n2));
            return true;
        }
        catch (Exception exception) {
            if (!MBridgeConstans.DEBUG) return true;
            exception.printStackTrace();
        }
        return true;
    }

    private void c(CampaignEx campaignEx) {
        if (this.b() == 2) {
            ae.a(this.g, campaignEx.getClickURL(), campaignEx, this.i);
            return;
        }
        ae.a(this.g, campaignEx.getClickURL(), (BaseTrackingListener)this.i, campaignEx.getCurrentLRid());
    }

    static /* synthetic */ void f(a a2) {
        try {
            Intent intent = new Intent();
            intent.setAction("ExitApp");
            a2.g.sendBroadcast(intent);
            return;
        }
        catch (Exception exception) {
            aa.b((String)"MBridge SDK M", (String)"Exception", (Throwable)exception);
            return;
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.mintegral.msdk");
        context.startActivity(intent);
    }

    public final void a() {
        try {
            this.i = null;
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(CommonJumpLoader.JumpLoaderResult jumpLoaderResult, CampaignEx campaignEx, int n2, boolean bl) {
        if (campaignEx == null) return;
        if (jumpLoaderResult == null) {
            return;
        }
        try {
            long l2 = System.currentTimeMillis() - this.e;
            com.mbridge.msdk.foundation.entity.d d2 = new com.mbridge.msdk.foundation.entity.d();
            int n3 = w.r(this.g);
            d2.a(n3);
            d2.a(w.a(this.g, n3));
            d2.j(campaignEx.getRequestId());
            d2.k(campaignEx.getRequestIdNotice());
            d2.d(n2);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(l2);
            stringBuilder.append("");
            d2.i(stringBuilder.toString());
            d2.h(campaignEx.getId());
            d2.f(jumpLoaderResult.getType());
            boolean bl2 = TextUtils.isEmpty((CharSequence)jumpLoaderResult.getUrl());
            if (!bl2) {
                d2.g(URLEncoder.encode((String)jumpLoaderResult.getUrl(), (String)"utf-8"));
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(this.e / 1000L);
            stringBuilder2.append("");
            d2.c(stringBuilder2.toString());
            d2.b(Integer.parseInt((String)campaignEx.getLandingType()));
            d2.c(campaignEx.getLinkType());
            d2.b(this.d);
            d2.f(jumpLoaderResult.getType());
            if (!TextUtils.isEmpty((CharSequence)jumpLoaderResult.getUrl())) {
                d2.g(URLEncoder.encode((String)jumpLoaderResult.getUrl(), (String)"utf-8"));
            }
            if (this.l) {
                d2.e(jumpLoaderResult.getStatusCode());
                if (!TextUtils.isEmpty((CharSequence)jumpLoaderResult.getHeader())) {
                    d2.e(URLEncoder.encode((String)jumpLoaderResult.getHeader(), (String)"utf-8"));
                }
                if (!TextUtils.isEmpty((CharSequence)jumpLoaderResult.getContent())) {
                    d2.f(URLEncoder.encode((String)jumpLoaderResult.getContent(), (String)"UTF-8"));
                }
                if (!TextUtils.isEmpty((CharSequence)jumpLoaderResult.getExceptionMsg())) {
                    d2.d(URLEncoder.encode((String)jumpLoaderResult.getExceptionMsg(), (String)"utf-8"));
                }
            }
            if (bl) {
                this.j.a("click_jump_error", d2, this.d);
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add((Object)d2);
            String string = com.mbridge.msdk.foundation.entity.d.a((List)arrayList);
            if (!ak.b((String)string)) return;
            if (k.a().c()) {
                k.a().a(string);
                return;
            }
            new p(this.g, 0).a("click_jump_success", string, null, null);
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public final void a(g g2) {
        this.p = g2;
    }

    /*
     * Exception decompiling
     */
    public final void a(CampaignEx var1) {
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

    public final void a(CampaignEx campaignEx, NativeListener.NativeAdListener nativeAdListener) {
        if (nativeAdListener != null && campaignEx != null) {
            nativeAdListener.onAdClick((Campaign)campaignEx);
        }
        this.a(campaignEx);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(Campaign campaign, String string) {
        try {
            if (TextUtils.isEmpty((CharSequence)string)) return;
            if (campaign == null) {
                return;
            }
            boolean bl = campaign instanceof CampaignEx;
            CampaignEx campaignEx = null;
            if (bl) {
                campaignEx = (CampaignEx)campaign;
            }
            if (!string.startsWith("market://")) {
                if (!string.startsWith("https://play.google.com/")) return;
            }
            if (ae.a.a(this.g, string, this.i)) return;
            if (campaignEx == null) return;
            if (!TextUtils.isEmpty((CharSequence)campaignEx.getPackageName())) {
                Context context = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("market://details?id=");
                stringBuilder.append(campaignEx.getPackageName());
                ae.a.a(context, stringBuilder.toString(), this.i);
                return;
            }
            if (this.b() == 2) {
                ae.a(this.g, campaignEx.getClickURL(), campaignEx, this.i);
                return;
            }
            ae.a(this.g, campaignEx.getClickURL(), (BaseTrackingListener)this.i, campaignEx.getCurrentLRid());
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final void a(NativeListener.NativeTrackingListener nativeTrackingListener) {
        this.i = nativeTrackingListener;
    }

    public final void a(String string) {
        this.d = string;
    }

    public final void a(boolean bl) {
        this.n = bl;
    }

}

