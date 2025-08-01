/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  com.ironsource.environment.c.a
 *  com.ironsource.environment.h
 *  com.ironsource.mediationsdk.ISBannerSize
 *  com.ironsource.mediationsdk.IronSource
 *  com.ironsource.mediationsdk.IronSource$AD_UNIT
 *  com.ironsource.mediationsdk.IronSourceBannerLayout
 *  com.ironsource.mediationsdk.P
 *  com.ironsource.mediationsdk.adunit.c.b
 *  com.ironsource.mediationsdk.adunit.c.f
 *  com.ironsource.mediationsdk.adunit.c.h
 *  com.ironsource.mediationsdk.c
 *  com.ironsource.mediationsdk.d.c
 *  com.ironsource.mediationsdk.events.i
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.Placement
 *  com.ironsource.mediationsdk.sdk.LevelPlayBannerListener
 *  com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener
 *  com.ironsource.mediationsdk.sdk.c
 *  com.ironsource.mediationsdk.utils.IronSourceUtils
 *  com.ironsource.mediationsdk.z
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.ConcurrentHashMap
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.testSuite;

import android.app.Activity;
import android.content.Context;
import com.ironsource.environment.c.a;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.P;
import com.ironsource.mediationsdk.adunit.c.b;
import com.ironsource.mediationsdk.adunit.c.f;
import com.ironsource.mediationsdk.adunit.c.h;
import com.ironsource.mediationsdk.c;
import com.ironsource.mediationsdk.events.i;
import com.ironsource.mediationsdk.l;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.LevelPlayBannerListener;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.ironsource.mediationsdk.u;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.z;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1={"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ \u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011J\u0010\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u001b\u001a\u00020\u0011J\u0006\u0010\u001c\u001a\u00020\u0004J\u0006\u0010\u001d\u001a\u00020\u0004J\u000e\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 J\u0018\u0010!\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060#0\"J\u0010\u0010$\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010&J\u000e\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020)J\u0016\u0010*\u001a\u00020 2\u0006\u0010(\u001a\u00020)2\u0006\u0010+\u001a\u00020,J\u0006\u0010-\u001a\u00020 J\u0006\u0010.\u001a\u00020 J\u0010\u0010/\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\tJ\u0006\u00100\u001a\u00020\u0014J\u0006\u00101\u001a\u00020\u0014J\u000e\u00102\u001a\u00020\u00142\u0006\u00103\u001a\u00020\u0006J\u0016\u00104\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u0004J\u0006\u00107\u001a\u00020\u0014J\u0016\u00108\u001a\u00020\u00142\u0006\u0010+\u001a\u00020,2\u0006\u00109\u001a\u00020:J\u0010\u0010;\u001a\u00020\u00142\b\u0010<\u001a\u0004\u0018\u00010=J\u0010\u0010>\u001a\u00020\u00142\b\u0010<\u001a\u0004\u0018\u00010?J\u0010\u0010@\u001a\u00020\u00142\b\u0010<\u001a\u0004\u0018\u00010AJ\u0010\u0010B\u001a\u00020\u00142\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010C\u001a\u00020\u00142\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a8\u0006D"}, d2={"Lcom/ironsource/mediationsdk/testSuite/TestSuiteMediationSdkProxy;", "", "()V", "createAdapterJson", "Lorg/json/JSONObject;", "adapterVersion", "", "sdkVersion", "createBanner", "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;", "activity", "Landroid/app/Activity;", "size", "Lcom/ironsource/mediationsdk/ISBannerSize;", "createISBannerSize", "description", "width", "", "height", "destroyBanner", "", "banner", "getAppName", "context", "Landroid/content/Context;", "getAppVersion", "getBundleId", "getDeviceDisplayHeight", "getGeneralProperties", "getInstalledAdaptersData", "getMediationAdditionalData", "isDemandOnlyMode", "", "getMetaDataJson", "Ljava/util/concurrent/ConcurrentHashMap;", "", "getPlacementName", "placement", "Lcom/ironsource/mediationsdk/model/Placement;", "getProviderDefaultInstance", "networkSettings", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", "isBidder", "adUnit", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "isInterstitialReady", "isRewardedVideoReady", "loadBanner", "loadInterstitial", "loadRewardedVideo", "logInternalError", "message", "logMediaitonEvent", "eventId", "data", "onTestSuiteClosed", "setTestSuiteAdLoadConfig", "loadAdConfig", "Lcom/ironsource/mediationsdk/testSuite/TestSuiteLoadAdConfig;", "setTestSuiteBannerLevelPlayListener", "listener", "Lcom/ironsource/mediationsdk/sdk/LevelPlayBannerListener;", "setTestSuiteInterstitialLevelPlayListener", "Lcom/ironsource/mediationsdk/sdk/LevelPlayInterstitialListener;", "setTestSuiteRewardedVideoLevelPlayListener", "Lcom/ironsource/mediationsdk/sdk/LevelPlayRewardedVideoBaseListener;", "showInterstitial", "showRewardedVideoAd", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class d {
    public static final d a = new d();

    private d() {
    }

    public static ISBannerSize a(String string2, int n2, int n3) {
        return new ISBannerSize(string2, n2, n3);
    }

    public static IronSourceBannerLayout a(Activity activity, ISBannerSize iSBannerSize) {
        Intrinsics.checkNotNullParameter((Object)activity, (String)"activity");
        Intrinsics.checkNotNullParameter((Object)iSBannerSize, (String)"size");
        IronSourceBannerLayout ironSourceBannerLayout = z.a().a(activity, iSBannerSize);
        Intrinsics.checkNotNullExpressionValue((Object)ironSourceBannerLayout, (String)"getInstance().createBanner(activity, size)");
        return ironSourceBannerLayout;
    }

    public static String a(Context context) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        return context.getPackageName();
    }

    public static String a(NetworkSettings networkSettings) {
        Intrinsics.checkNotNullParameter((Object)networkSettings, (String)"networkSettings");
        String string2 = networkSettings.getProviderDefaultInstance();
        if (string2 == null) {
            string2 = new String();
        }
        return string2;
    }

    public static String a(Placement placement) {
        String string2;
        if (placement == null || (string2 = placement.getPlacementName()) == null) {
            string2 = new String();
        }
        return string2;
    }

    public static JSONObject a() {
        JSONObject jSONObject = com.ironsource.mediationsdk.sdk.c.a().b();
        Intrinsics.checkNotNullExpressionValue((Object)jSONObject, (String)"getProperties().toJSON()");
        return jSONObject;
    }

    public static JSONObject a(boolean bl) {
        JSONObject jSONObject = IronSourceUtils.getMediationAdditionalData((boolean)false);
        Intrinsics.checkNotNullExpressionValue((Object)jSONObject, (String)"getMediationAdditionalData(isDemandOnlyMode)");
        return jSONObject;
    }

    public static void a(int n2, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter((Object)jSONObject, (String)"data");
        i.d().a(new a(n2, jSONObject));
    }

    public static void a(Activity activity) {
        if (activity != null) {
            IronSource.showInterstitial((Activity)activity);
            return;
        }
        IronSource.showInterstitial();
    }

    public static void a(IronSource.AD_UNIT aD_UNIT, com.ironsource.mediationsdk.testSuite.c c2) {
        Intrinsics.checkNotNullParameter((Object)aD_UNIT, (String)"adUnit");
        Intrinsics.checkNotNullParameter((Object)c2, (String)"loadAdConfig");
        z z2 = z.a();
        if (z2.O) {
            if (aD_UNIT == IronSource.AD_UNIT.INTERSTITIAL && z2.A != null) {
                z2.A.a(c2);
            }
            if (aD_UNIT == IronSource.AD_UNIT.REWARDED_VIDEO && z2.B != null) {
                z2.B.a(c2);
            }
            if (aD_UNIT == IronSource.AD_UNIT.BANNER && z2.C != null) {
                z2.C.a(c2);
            }
        }
    }

    public static void a(IronSourceBannerLayout ironSourceBannerLayout) {
        IronSource.loadBanner((IronSourceBannerLayout)ironSourceBannerLayout);
    }

    public static void a(LevelPlayBannerListener levelPlayBannerListener) {
        l.a().c = levelPlayBannerListener;
    }

    public static void a(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        u.a().b(levelPlayInterstitialListener);
    }

    public static void a(LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener) {
        P.a().c = levelPlayRewardedVideoBaseListener;
    }

    public static void a(String string2) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"message");
        IronLog.INTERNAL.error(string2);
    }

    public static boolean a(NetworkSettings networkSettings, IronSource.AD_UNIT aD_UNIT) {
        Intrinsics.checkNotNullParameter((Object)networkSettings, (String)"networkSettings");
        Intrinsics.checkNotNullParameter((Object)aD_UNIT, (String)"adUnit");
        return networkSettings.isBidder(aD_UNIT);
    }

    public static ConcurrentHashMap<String, List<String>> b() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.putAll((Map)c.a().d);
        concurrentHashMap.putAll((Map)com.ironsource.mediationsdk.d.c.a().c());
        return concurrentHashMap;
    }

    public static void b(Activity activity) {
        if (activity != null) {
            IronSource.showRewardedVideo((Activity)activity);
            return;
        }
        IronSource.showRewardedVideo();
    }

    public static void b(IronSourceBannerLayout ironSourceBannerLayout) {
        IronSource.destroyBanner((IronSourceBannerLayout)ironSourceBannerLayout);
    }

    /*
     * Exception decompiling
     */
    public static JSONObject c() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl74.1 : ALOAD_0 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

    public static int d() {
        return com.ironsource.environment.h.l();
    }

    public static void e() {
        z z2 = z.a();
        if (z2.A != null) {
            z2.A.a(null);
        }
        if (z2.B != null) {
            z2.B.a(null);
        }
        if (z2.C != null) {
            z2.C.a(null);
        }
        z2.O = false;
    }

    public static void f() {
        IronSource.loadInterstitial();
    }

    public static boolean g() {
        return IronSource.isInterstitialReady();
    }

    public static void h() {
        IronSource.loadRewardedVideo();
    }

    public static boolean i() {
        return IronSource.isRewardedVideoAvailable();
    }
}

