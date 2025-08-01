/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  com.ironsource.mediationsdk.H
 *  com.ironsource.mediationsdk.I
 *  com.ironsource.mediationsdk.I$2
 *  com.ironsource.mediationsdk.ISBannerSize
 *  com.ironsource.mediationsdk.IronSourceBannerLayout
 *  com.ironsource.mediationsdk.IronSourceSegment
 *  com.ironsource.mediationsdk.L
 *  com.ironsource.mediationsdk.P
 *  com.ironsource.mediationsdk.adquality.AdQualityBridge
 *  com.ironsource.mediationsdk.b.a
 *  com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
 *  com.ironsource.mediationsdk.demandOnly.n
 *  com.ironsource.mediationsdk.events.b
 *  com.ironsource.mediationsdk.impressionData.ImpressionDataListener
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.logger.IronSourceLogger
 *  com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag
 *  com.ironsource.mediationsdk.logger.IronSourceLoggerManager
 *  com.ironsource.mediationsdk.logger.b
 *  com.ironsource.mediationsdk.model.Placement
 *  com.ironsource.mediationsdk.model.f
 *  com.ironsource.mediationsdk.model.k
 *  com.ironsource.mediationsdk.model.l
 *  com.ironsource.mediationsdk.model.s
 *  com.ironsource.mediationsdk.q
 *  com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener
 *  com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener
 *  com.ironsource.mediationsdk.sdk.OfferwallListener
 *  com.ironsource.mediationsdk.sdk.RewardedVideoListener
 *  com.ironsource.mediationsdk.sdk.e
 *  com.ironsource.mediationsdk.sdk.f
 *  com.ironsource.mediationsdk.t
 *  com.ironsource.mediationsdk.utils.ErrorBuilder
 *  com.ironsource.mediationsdk.utils.IronSourceUtils
 *  com.ironsource.mediationsdk.utils.k
 *  com.ironsource.mediationsdk.z
 *  com.ironsource.mediationsdk.z$2
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Deprecated
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.E;
import com.ironsource.mediationsdk.H;
import com.ironsource.mediationsdk.I;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.L;
import com.ironsource.mediationsdk.P;
import com.ironsource.mediationsdk.WaterfallConfiguration;
import com.ironsource.mediationsdk.adquality.AdQualityBridge;
import com.ironsource.mediationsdk.adunit.c.h;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.ironsource.mediationsdk.demandOnly.c;
import com.ironsource.mediationsdk.demandOnly.f;
import com.ironsource.mediationsdk.demandOnly.n;
import com.ironsource.mediationsdk.events.e;
import com.ironsource.mediationsdk.events.i;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.logger.LogListener;
import com.ironsource.mediationsdk.logger.b;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.model.l;
import com.ironsource.mediationsdk.model.s;
import com.ironsource.mediationsdk.q;
import com.ironsource.mediationsdk.sdk.InitializationListener;
import com.ironsource.mediationsdk.sdk.InterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;
import com.ironsource.mediationsdk.sdk.OfferwallListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoManualListener;
import com.ironsource.mediationsdk.sdk.SegmentListener;
import com.ironsource.mediationsdk.t;
import com.ironsource.mediationsdk.testSuite.b.a;
import com.ironsource.mediationsdk.u;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.utils.k;
import com.ironsource.mediationsdk.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public abstract class IronSource {
    public static void addImpressionDataListener(ImpressionDataListener impressionDataListener) {
        z z2 = z.a();
        if (com.ironsource.mediationsdk.d.b.a((Object)impressionDataListener, "addImpressionDataListener - listener is null")) {
            com.ironsource.mediationsdk.d.c.a().a(impressionDataListener);
            if (z2.x != null) {
                z2.x.a(impressionDataListener);
            }
            if (z2.y != null) {
                z2.y.a(impressionDataListener);
            }
            if (z2.z != null) {
                z2.z.a(impressionDataListener);
            }
            IronLog ironLog = IronLog.API;
            StringBuilder stringBuilder = new StringBuilder("add impression data listener to ");
            stringBuilder.append(impressionDataListener.getClass().getSimpleName());
            ironLog.info(stringBuilder.toString());
        }
    }

    public static void clearRewardedVideoServerParameters() {
        z.a().j = null;
    }

    public static IronSourceBannerLayout createBanner(Activity activity, ISBannerSize iSBannerSize) {
        return z.a().a(activity, iSBannerSize);
    }

    public static ISDemandOnlyBannerLayout createBannerForDemandOnly(Activity activity, ISBannerSize iSBannerSize) {
        z z2 = z.a();
        z2.c.log(IronSourceLogger.IronSourceTag.API, "createBannerForDemandOnly()", 1);
        if (activity == null) {
            z2.c.log(IronSourceLogger.IronSourceTag.API, "createBannerForDemandOnly() : Activity cannot be null", 3);
            return null;
        }
        ContextProvider.getInstance().updateActivity(activity);
        return new ISDemandOnlyBannerLayout(activity, iSBannerSize);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void destroyBanner(IronSourceBannerLayout ironSourceBannerLayout) {
        String string;
        I.2 var4_3;
        Object[] arrobject;
        z z2 = z.a();
        z2.c.log(IronSourceLogger.IronSourceTag.API, "destroyBanner()", 1);
        try {
            if (z2.I && z2.C != null) {
                z2.C.a(ironSourceBannerLayout);
                return;
            }
            if (z2.z == null) {
                return;
            }
            I i2 = z2.z;
            IronLog.INTERNAL.verbose();
            var4_3 = new I.2(i2, ironSourceBannerLayout);
            if (ironSourceBannerLayout != null && !ironSourceBannerLayout.isDestroyed()) {
                var4_3.a();
                return;
            }
            arrobject = new Object[1];
            string = ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed";
        }
        catch (Throwable throwable) {
            z2.c.logException(IronSourceLogger.IronSourceTag.API, "destroyBanner()", throwable);
            return;
        }
        arrobject[0] = string;
        var4_3.a(String.format((String)"can't destroy banner - %s", (Object[])arrobject));
    }

    public static void destroyISDemandOnlyBanner(String string) {
        z z2 = z.a();
        z2.c.log(IronSourceLogger.IronSourceTag.API, "destroyBanner()", 1);
        try {
            if (z2.L != null) {
                z2.L.a(string);
            }
            return;
        }
        catch (Throwable throwable) {
            z2.c.logException(IronSourceLogger.IronSourceTag.API, "destroyISDemandOnlyBanner()", throwable);
            return;
        }
    }

    public static String getAdvertiserId(Context context) {
        z.a();
        return z.a((Context)context);
    }

    public static String getISDemandOnlyBiddingData(Context context) {
        Class<IronSource> class_ = IronSource.class;
        synchronized (IronSource.class) {
            String string = z.a().b(context);
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return string;
        }
    }

    public static InterstitialPlacement getInterstitialPlacementInfo(String string) {
        return z.a().i(string);
    }

    @Deprecated
    public static void getOfferwallCredits() {
        z z2 = z.a();
        z2.c.log(IronSourceLogger.IronSourceTag.API, "getOfferwallCredits()", 1);
        try {
            H h2 = z2.b;
            if (h2.a != null) {
                h2.a.getOfferwallCredits();
            }
            return;
        }
        catch (Throwable throwable) {
            z2.c.logException(IronSourceLogger.IronSourceTag.API, "getOfferwallCredits()", throwable);
            return;
        }
    }

    public static Placement getRewardedVideoPlacementInfo(String string) {
        return z.a().j(string);
    }

    public static void init(Context context, String string) {
        IronSource.init(context, string, null);
    }

    public static void init(Context context, String string, InitializationListener initializationListener) {
        IronSource.init(context, string, initializationListener, null);
    }

    public static /* varargs */ void init(Context context, String string, InitializationListener initializationListener, AD_UNIT ... arraD_UNIT) {
        z.a().a(context, string, false, initializationListener, arraD_UNIT);
    }

    public static /* varargs */ void init(Context context, String string, AD_UNIT ... arraD_UNIT) {
        z.a().a(context, string, false, null, arraD_UNIT);
    }

    public static /* varargs */ void initISDemandOnly(Context context, String string, AD_UNIT ... arraD_UNIT) {
        z.a().a(context, string, arraD_UNIT);
    }

    public static boolean isBannerPlacementCapped(String string) {
        return z.a().l(string);
    }

    public static boolean isISDemandOnlyInterstitialReady(String string) {
        return z.a().g(string);
    }

    public static boolean isISDemandOnlyRewardedVideoAvailable(String string) {
        return z.a().f(string);
    }

    public static boolean isInterstitialPlacementCapped(String string) {
        return z.a().k(string);
    }

    public static boolean isInterstitialReady() {
        return z.a().f();
    }

    @Deprecated
    public static boolean isOfferwallAvailable() {
        return z.a().i();
    }

    public static boolean isRewardedVideoAvailable() {
        return z.a().d();
    }

    public static boolean isRewardedVideoPlacementCapped(String string) {
        int n2;
        z z2 = z.a();
        int n3 = z2.m(string);
        boolean bl = n3 != 0 && ((n2 = z.2.c[n3 - 1]) == 1 || n2 == 2 || n2 == 3);
        if (bl) {
            JSONObject jSONObject = IronSourceUtils.getMediationAdditionalData((boolean)z2.r, (boolean)true, (int)z2.J);
            if (string != null) {
                z.a((JSONObject)jSONObject, (Object[][])new Object[][]{{"placement", string}});
            }
            z.a((int)1110, (JSONObject)jSONObject);
        }
        return bl;
    }

    public static void launchTestSuite(Context context) {
        z z2 = z.a();
        a.a.a();
        if (!z2.l) {
            a.a.a(1721);
            IronLog.API.error("TestSuite cannot be launched, SDK not initialized");
            return;
        }
        if (!z.a((k)z2.f)) {
            a.a.a(1722);
            IronLog.API.error("TestSuite cannot be launched, Please contact your account manager to enable it");
            return;
        }
        if (!IronSourceUtils.isNetworkConnected((Context)context)) {
            a.a.a(1725);
            IronLog.API.error("TestSuite cannot be launched, No network connectivity");
            return;
        }
        if (z2.A != null) {
            z2.A.o();
        }
        if (z2.B != null) {
            z2.B.o();
        }
        if (z2.C != null) {
            z2.C.o();
            com.ironsource.mediationsdk.adunit.c.b b2 = z2.C;
            if (b2.a != null) {
                b2.a(b2.a);
            }
        }
        new com.ironsource.mediationsdk.testSuite.b().a(context, z2.g, z2.f.d, IronSourceUtils.getSDKVersion(), z2.f.c.g().a(), z2.w, z2.D);
        z2.O = true;
        a.a.b();
    }

    public static void loadBanner(IronSourceBannerLayout ironSourceBannerLayout) {
        z.a().a(ironSourceBannerLayout, "");
    }

    public static void loadBanner(IronSourceBannerLayout ironSourceBannerLayout, String string) {
        z.a().a(ironSourceBannerLayout, string);
    }

    public static void loadISDemandOnlyBanner(Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String string) {
        z.a().a(activity, iSDemandOnlyBannerLayout, string);
    }

    public static void loadISDemandOnlyBannerWithAdm(Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String string, String string2) {
        z.a().a(activity, iSDemandOnlyBannerLayout, string, string2);
    }

    public static void loadISDemandOnlyInterstitial(Activity activity, String string) {
        z.a().c(activity, string);
    }

    public static void loadISDemandOnlyInterstitialWithAdm(Activity activity, String string, String string2) {
        z.a().c(activity, string, string2);
    }

    public static void loadISDemandOnlyRewardedVideo(Activity activity, String string) {
        z.a().b(activity, string, null);
    }

    public static void loadISDemandOnlyRewardedVideoWithAdm(Activity activity, String string, String string2) {
        z.a().a(activity, string, string2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void loadInterstitial() {
        z z2 = z.a();
        z2.c.log(IronSourceLogger.IronSourceTag.API, "loadInterstitial()", 1);
        try {
            E.a a2;
            boolean bl = z2.s;
            if (bl) {
                z2.c.log(IronSourceLogger.IronSourceTag.API, "Interstitial was initialized in demand only mode. Use loadISDemandOnlyInterstitial instead", 3);
                q.a().a(AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError((String)"Interstitial was initialized in demand only mode. Use loadISDemandOnlyInterstitial instead", (String)"Interstitial"));
                return;
            }
            if (!z2.u) {
                z2.c.log(IronSourceLogger.IronSourceTag.API, "init() must be called before loadInterstitial()", 3);
                q.a().a(AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError((String)"init() must be called before loadInterstitial()", (String)"Interstitial"));
                return;
            }
            E.a a3 = E.a().b();
            if (a3 == (a2 = E.a.c)) {
                z2.c.log(IronSourceLogger.IronSourceTag.API, "init() had failed", 3);
                q.a().a(AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError((String)"init() had failed", (String)"Interstitial"));
                return;
            }
            if (a3 == E.a.b) {
                if (E.a().c()) {
                    z2.c.log(IronSourceLogger.IronSourceTag.API, "init() had failed", 3);
                    q.a().a(AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError((String)"init() had failed", (String)"Interstitial"));
                    return;
                }
                z2.H = true;
                return;
            }
            if (!z2.g()) {
                z2.c.log(IronSourceLogger.IronSourceTag.API, "No interstitial configurations found", 3);
                q.a().a(AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError((String)"the server response does not contain interstitial data", (String)"Interstitial"));
                return;
            }
            if (z2.G) {
                if (z2.A != null) {
                    z2.A.i();
                    return;
                }
            } else if (z2.y != null) {
                z2.y.d();
                return;
            }
            z2.H = true;
            return;
        }
        catch (Throwable throwable) {
            z2.c.logException(IronSourceLogger.IronSourceTag.API, "loadInterstitial()", throwable);
            q.a().a(AD_UNIT.INTERSTITIAL, new IronSourceError(510, throwable.getMessage()));
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void loadRewardedVideo() {
        z z2 = z.a();
        z2.c.log(IronSourceLogger.IronSourceTag.API, "loadRewardedVideo()", 1);
        try {
            E.a a2;
            boolean bl = z2.r;
            if (bl) {
                z2.c.log(IronSourceLogger.IronSourceTag.API, "Rewarded Video was initialized in demand only mode. Use loadISDemandOnlyRewardedVideo instead", 3);
                q.a().a(AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError((String)"Rewarded Video was initialized in demand only mode. Use loadISDemandOnlyRewardedVideo instead", (String)"Rewarded Video"));
                return;
            }
            if (!z2.D && !z2.O) {
                z2.c.log(IronSourceLogger.IronSourceTag.API, "Rewarded Video is not initiated with manual load", 3);
                return;
            }
            if (!z2.t) {
                z2.c.log(IronSourceLogger.IronSourceTag.API, "init() must be called before loadRewardedVideo()", 3);
                q.a().a(AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError((String)"init() must be called before loadRewardedVideo()", (String)"Rewarded Video"));
                return;
            }
            E.a a3 = E.a().b();
            if (a3 == (a2 = E.a.c)) {
                z2.c.log(IronSourceLogger.IronSourceTag.API, "init() had failed", 3);
                q.a().a(AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError((String)"init() had failed", (String)"Rewarded Video"));
                return;
            }
            if (a3 == E.a.b) {
                if (E.a().c()) {
                    z2.c.log(IronSourceLogger.IronSourceTag.API, "init() had failed", 3);
                    q.a().a(AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError((String)"init() had failed", (String)"Rewarded Video"));
                    return;
                }
                z2.E = true;
                return;
            }
            if (!z2.e()) {
                z2.c.log(IronSourceLogger.IronSourceTag.API, "No rewarded video configurations found", 3);
                q.a().a(AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError((String)"the server response does not contain rewarded video data", (String)"Rewarded Video"));
                return;
            }
            if (z2.B == null) {
                z2.E = true;
                return;
            }
            z2.B.i();
            return;
        }
        catch (Throwable throwable) {
            z2.c.logException(IronSourceLogger.IronSourceTag.API, "loadRewardedVideo()", throwable);
            q.a().a(AD_UNIT.REWARDED_VIDEO, new IronSourceError(510, throwable.getMessage()));
            return;
        }
    }

    public static void onPause(Activity activity) {
        z z2 = z.a();
        try {
            z2.c.log(IronSourceLogger.IronSourceTag.API, "onPause()", 1);
            ContextProvider.getInstance().onPause(activity);
            return;
        }
        catch (Throwable throwable) {
            z2.c.logException(IronSourceLogger.IronSourceTag.API, "onPause()", throwable);
            return;
        }
    }

    public static void onResume(Activity activity) {
        z z2 = z.a();
        try {
            z2.c.log(IronSourceLogger.IronSourceTag.API, "onResume()", 1);
            ContextProvider.getInstance().onResume(activity);
            return;
        }
        catch (Throwable throwable) {
            z2.c.logException(IronSourceLogger.IronSourceTag.API, "onResume()", throwable);
            return;
        }
    }

    public static void removeImpressionDataListener(ImpressionDataListener impressionDataListener) {
        z z2 = z.a();
        if (com.ironsource.mediationsdk.d.b.a((Object)impressionDataListener, "removeImpressionDataListener - listener is null")) {
            com.ironsource.mediationsdk.d.c.a().b(impressionDataListener);
            if (z2.x != null) {
                z2.x.b(impressionDataListener);
            }
            if (z2.y != null) {
                z2.y.b(impressionDataListener);
            }
            if (z2.z != null) {
                z2.z.b(impressionDataListener);
            }
            IronLog ironLog = IronLog.API;
            StringBuilder stringBuilder = new StringBuilder("remove impression data listener from ");
            stringBuilder.append(impressionDataListener.getClass().getSimpleName());
            ironLog.info(stringBuilder.toString());
        }
    }

    public static void removeInterstitialListener() {
        z z2 = z.a();
        z2.c.log(IronSourceLogger.IronSourceTag.API, "removeInterstitialListener()", 1);
        z2.d.b = null;
        u.a().a((InterstitialListener)null);
        u.a().a((LevelPlayInterstitialListener)null);
    }

    @Deprecated
    public static void removeOfferwallListener() {
        z z2 = z.a();
        z2.c.log(IronSourceLogger.IronSourceTag.API, "removeOfferwallListener()", 1);
        z2.d.c = null;
    }

    public static void removeRewardedVideoListener() {
        z z2 = z.a();
        z2.c.log(IronSourceLogger.IronSourceTag.API, "removeRewardedVideoListener()", 1);
        z2.d.a = null;
        P.a().a = null;
        P.a().b = null;
    }

    public static void setAdRevenueData(String string, JSONObject jSONObject) {
        z z2 = z.a();
        if (com.ironsource.mediationsdk.d.b.a((Object)jSONObject, "setAdRevenueData - impressionData is null") && com.ironsource.mediationsdk.d.b.a(string, "setAdRevenueData - dataSource is null")) {
            z2.M.a(string, jSONObject);
        }
    }

    public static void setAdaptersDebug(boolean bl) {
        z.a();
        z.a((boolean)bl);
    }

    public static void setConsent(boolean bl) {
        z.a().b(bl);
    }

    public static boolean setDynamicUserId(String string) {
        return z.a().c(string);
    }

    public static void setISDemandOnlyInterstitialListener(ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        z.a().Q.a((Object)iSDemandOnlyInterstitialListener);
    }

    public static void setISDemandOnlyRewardedVideoListener(ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        z.a();
        z.a((ISDemandOnlyRewardedVideoListener)iSDemandOnlyRewardedVideoListener);
    }

    @Deprecated
    public static void setInterstitialListener(InterstitialListener interstitialListener) {
        z z2 = z.a();
        IronSourceLoggerManager ironSourceLoggerManager = z2.c;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        String string = interstitialListener == null ? "setInterstitialListener(ISListener:null)" : "setInterstitialListener(ISListener)";
        ironSourceLoggerManager.log(ironSourceTag, string, 1);
        z2.d.b = interstitialListener;
        u.a().a(interstitialListener);
    }

    public static void setLevelPlayInterstitialListener(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        z.a();
        z.a((LevelPlayInterstitialListener)levelPlayInterstitialListener);
    }

    public static void setLevelPlayRewardedVideoListener(LevelPlayRewardedVideoListener levelPlayRewardedVideoListener) {
        z.a();
        z.a((LevelPlayRewardedVideoListener)levelPlayRewardedVideoListener);
    }

    public static void setLevelPlayRewardedVideoManualListener(LevelPlayRewardedVideoManualListener levelPlayRewardedVideoManualListener) {
        z.a().a(levelPlayRewardedVideoManualListener);
    }

    public static void setLogListener(LogListener logListener) {
        z z2 = z.a();
        if (logListener == null) {
            z2.c.log(IronSourceLogger.IronSourceTag.API, "setLogListener(LogListener:null)", 1);
            return;
        }
        z2.e.c = logListener;
        IronSourceLoggerManager ironSourceLoggerManager = z2.c;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        StringBuilder stringBuilder = new StringBuilder("setLogListener(LogListener:");
        stringBuilder.append(logListener.getClass().getSimpleName());
        stringBuilder.append(")");
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
    }

    public static void setManualLoadRewardedVideo(RewardedVideoManualListener rewardedVideoManualListener) {
        z.a().a(rewardedVideoManualListener);
    }

    public static void setMediationType(String string) {
        z.a().d(string);
    }

    public static void setMetaData(String string, String string2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)string2);
        z.a().a(string, (List)arrayList);
    }

    public static void setMetaData(String string, List<String> list) {
        z.a().a(string, list);
    }

    public static void setNetworkData(String string, JSONObject jSONObject) {
        z.a();
        z.a((String)string, (JSONObject)jSONObject);
    }

    @Deprecated
    public static void setOfferwallListener(OfferwallListener offerwallListener) {
        z z2 = z.a();
        IronSourceLoggerManager ironSourceLoggerManager = z2.c;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        String string = offerwallListener == null ? "setOfferwallListener(OWListener:null)" : "setOfferwallListener(OWListener)";
        ironSourceLoggerManager.log(ironSourceTag, string, 1);
        z2.d.c = offerwallListener;
    }

    @Deprecated
    public static void setRewardedVideoListener(RewardedVideoListener rewardedVideoListener) {
        z z2 = z.a();
        IronSourceLoggerManager ironSourceLoggerManager = z2.c;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        String string = rewardedVideoListener == null ? "setRewardedVideoListener(RVListener:null)" : "setRewardedVideoListener(RVListener)";
        ironSourceLoggerManager.log(ironSourceTag, string, 1);
        z2.d.a = rewardedVideoListener;
        P.a().a = rewardedVideoListener;
    }

    public static void setRewardedVideoServerParameters(Map<String, String> map) {
        z z2 = z.a();
        if (map != null) {
            try {
                if (map.size() == 0) {
                    return;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(z2.a);
                stringBuilder.append(":setRewardedVideoServerParameters(params:");
                stringBuilder.append(map.toString());
                stringBuilder.append(")");
                String string = stringBuilder.toString();
                z2.c.log(IronSourceLogger.IronSourceTag.API, string, 1);
                z2.j = new HashMap(map);
                return;
            }
            catch (Exception exception) {
                IronSourceLoggerManager ironSourceLoggerManager = z2.c;
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(z2.a);
                stringBuilder.append(":setRewardedVideoServerParameters(params:");
                stringBuilder.append(map.toString());
                stringBuilder.append(")");
                ironSourceLoggerManager.logException(ironSourceTag, stringBuilder.toString(), (Throwable)exception);
            }
        }
    }

    public static void setSegment(IronSourceSegment ironSourceSegment) {
        z z2 = z.a();
        z2.p = ironSourceSegment;
        if (z2.B != null) {
            z2.B.a(ironSourceSegment);
        }
        if (z2.x != null) {
            z2.x.a(ironSourceSegment);
        }
        if (z2.A != null) {
            z2.A.a(ironSourceSegment);
        }
        if (z2.y != null) {
            z2.y.a(ironSourceSegment);
        }
        if (z2.z != null) {
            z2.z.a(ironSourceSegment);
        }
        if (z2.C != null) {
            z2.C.a(ironSourceSegment);
        }
        if (z2.P != null) {
            z2.P.setSegment(ironSourceSegment);
        }
        e.d().w = z2.p;
        i.d().w = z2.p;
        com.ironsource.mediationsdk.events.h.x.w = z2.p;
    }

    public static void setSegmentListener(SegmentListener segmentListener) {
        z z2 = z.a();
        if (z2.d != null) {
            z2.d.d = segmentListener;
            E.a().o = z2.d;
        }
    }

    public static void setUserId(String string) {
        z z2 = z.a();
        IronLog ironLog = IronLog.API;
        StringBuilder stringBuilder = new StringBuilder("userId = ");
        stringBuilder.append(string);
        ironLog.verbose(stringBuilder.toString());
        z2.h = string;
        com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(52, IronSourceUtils.getJsonForUserId((boolean)false));
        i.d().a(a2);
        if (z2.P != null) {
            z2.P.changeUserId(string);
        }
    }

    public static void setWaterfallConfiguration(WaterfallConfiguration waterfallConfiguration, AD_UNIT aD_UNIT) {
        z z2 = z.a();
        if (aD_UNIT == null) {
            IronLog.API.error("AdUnit should not be null.");
            return;
        }
        IronLog ironLog = IronLog.API;
        Object[] arrobject = new Object[2];
        arrobject[0] = aD_UNIT.name();
        String string = waterfallConfiguration == null ? "NULL" : waterfallConfiguration.toString();
        arrobject[1] = string;
        ironLog.info(String.format((String)"(%s, %s)", (Object[])arrobject));
        com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(53, IronSourceUtils.getMediationAdditionalData((boolean)false));
        String string2 = waterfallConfiguration == null ? "" : waterfallConfiguration.toJsonString();
        a2.a("ext1", string2);
        i.d().a(a2, aD_UNIT);
        z2.N.a(aD_UNIT, waterfallConfiguration);
    }

    public static void shouldTrackNetworkState(Context context, boolean bl) {
        z z2 = z.a();
        z2.n = context;
        z2.o = bl;
        if (z2.G) {
            if (z2.A != null) {
                z2.A.a(context, bl);
            }
        } else if (z2.y != null) {
            z2.y.a(bl);
        }
        if (z2.F) {
            if (z2.B != null) {
                z2.B.a(context, bl);
                return;
            }
        } else if (z2.x != null) {
            z2.x.a(context, bl);
        }
    }

    public static void showISDemandOnlyInterstitial(String string) {
        z z2 = z.a();
        IronSourceLoggerManager ironSourceLoggerManager = z2.c;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        StringBuilder stringBuilder = new StringBuilder("showISDemandOnlyInterstitial() instanceId=");
        stringBuilder.append(string);
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
        try {
            if (!z2.s) {
                z2.c.log(IronSourceLogger.IronSourceTag.API, "Interstitial was initialized in mediation mode. Use showInterstitial instead", 3);
                return;
            }
            if (z2.K == null) {
                z2.c.log(IronSourceLogger.IronSourceTag.API, "Interstitial video was not initiated", 3);
                ((ISDemandOnlyInterstitialListener)z2.Q.a(string)).onInterstitialAdShowFailed(string, new IronSourceError(508, "Interstitial video was not initiated"));
                return;
            }
            z2.K.a(string);
            return;
        }
        catch (Exception exception) {
            z2.c.logException(IronSourceLogger.IronSourceTag.API, "showISDemandOnlyInterstitial", (Throwable)exception);
            ((ISDemandOnlyInterstitialListener)z2.Q.a(string)).onInterstitialAdShowFailed(string, ErrorBuilder.buildInitFailedError((String)"showISDemandOnlyInterstitial can't be called before the Interstitial ad unit initialization completed successfully", (String)"Interstitial"));
            return;
        }
    }

    public static void showISDemandOnlyRewardedVideo(String string) {
        z.a().e(string);
    }

    public static void showInterstitial() {
        z.a().b(null);
    }

    public static void showInterstitial(Activity activity) {
        z.a().b(activity);
    }

    public static void showInterstitial(Activity activity, String string) {
        z.a().b(activity, string);
    }

    public static void showInterstitial(String string) {
        z.a().b(null, string);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Deprecated
    public static void showOfferwall() {
        l l2;
        z z2 = z.a();
        try {
            z2.c.log(IronSourceLogger.IronSourceTag.API, "showOfferwall()", 1);
            if (!z2.h()) {
                z2.d.onOfferwallShowFailed(ErrorBuilder.buildInitFailedError((String)"showOfferwall can't be called before the Offerwall ad unit initialization completed successfully", (String)"Offerwall"));
                return;
            }
            l2 = z2.f.c.c().a();
            if (l2 == null) return;
        }
        catch (Exception exception) {
            z2.c.logException(IronSourceLogger.IronSourceTag.API, "showOfferwall()", (Throwable)exception);
            z2.d.onOfferwallShowFailed(ErrorBuilder.buildInitFailedError((String)"showOfferwall can't be called before the Offerwall ad unit initialization completed successfully", (String)"Offerwall"));
            return;
        }
        z2.h(l2.getPlacementName());
    }

    @Deprecated
    public static void showOfferwall(String string) {
        z.a().h(string);
    }

    public static void showRewardedVideo() {
        z.a().a(null);
    }

    public static void showRewardedVideo(Activity activity) {
        z.a().a(activity);
    }

    public static void showRewardedVideo(Activity activity, String string) {
        z.a().a(activity, string);
    }

    public static void showRewardedVideo(String string) {
        z.a().a(null, string);
    }

    public static final class AD_UNIT
    extends Enum<AD_UNIT> {
        public static final /* enum */ AD_UNIT BANNER;
        public static final /* enum */ AD_UNIT INTERSTITIAL;
        public static final /* enum */ AD_UNIT NATIVE_AD;
        public static final /* enum */ AD_UNIT OFFERWALL;
        public static final /* enum */ AD_UNIT REWARDED_VIDEO;
        private static final /* synthetic */ AD_UNIT[] b;
        private String a;

        static {
            AD_UNIT aD_UNIT;
            AD_UNIT aD_UNIT2;
            AD_UNIT aD_UNIT3;
            AD_UNIT aD_UNIT4;
            AD_UNIT aD_UNIT5;
            REWARDED_VIDEO = aD_UNIT = new AD_UNIT("rewardedVideo");
            INTERSTITIAL = aD_UNIT2 = new AD_UNIT("interstitial");
            OFFERWALL = aD_UNIT5 = new AD_UNIT("offerwall");
            BANNER = aD_UNIT3 = new AD_UNIT("banner");
            NATIVE_AD = aD_UNIT4 = new AD_UNIT("nativeAd");
            b = new AD_UNIT[]{aD_UNIT, aD_UNIT2, aD_UNIT5, aD_UNIT3, aD_UNIT4};
        }

        private AD_UNIT(String string2) {
            this.a = string2;
        }

        public static AD_UNIT valueOf(String string) {
            return (AD_UNIT)Enum.valueOf(AD_UNIT.class, (String)string);
        }

        public static AD_UNIT[] values() {
            return (AD_UNIT[])b.clone();
        }

        public final String toString() {
            return this.a;
        }
    }

}

