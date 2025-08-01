/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Application
 *  android.content.Context
 *  android.util.Log
 *  com.vungle.ads.internal.VungleInternal
 *  com.vungle.ads.internal.network.VungleApiClient
 *  com.vungle.ads.internal.network.VungleApiClient$Companion
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collection
 *  java.util.HashSet
 *  kotlin.Metadata
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 */
package com.vungle.ads;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.internal.VungleInitializer;
import com.vungle.ads.internal.VungleInternal;
import com.vungle.ads.internal.network.VungleApiClient;
import java.util.Collection;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00032\u00020\u0001:\u0002\u0003\u0004B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0005"}, d2={"Lcom/vungle/ads/VungleAds;", "", "()V", "Companion", "WrapperFramework", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class VungleAds {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "VungleAds";
    private static VungleInitializer initializer;
    private static VungleInternal vungleInternal;

    static {
        vungleInternal = new VungleInternal();
        initializer = new VungleInitializer();
    }

    @JvmStatic
    public static final String getBiddingToken(Context context) {
        return Companion.getBiddingToken(context);
    }

    @JvmStatic
    public static final String getSdkVersion() {
        return Companion.getSdkVersion();
    }

    @JvmStatic
    public static final void init(Context context, String string2, InitializationListener initializationListener) {
        Companion.init(context, string2, initializationListener);
    }

    @JvmStatic
    public static final boolean isInitialized() {
        return Companion.isInitialized();
    }

    @JvmStatic
    public static final void setIntegrationName(WrapperFramework wrapperFramework, String string2) {
        Companion.setIntegrationName(wrapperFramework, string2);
    }

    @Metadata(d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\r\u0010\t\u001a\u00020\nH\u0000\u00a2\u0006\u0002\b\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0007J\b\u0010\u000f\u001a\u00020\u0004H\u0007J \u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0007J\u0018\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2={"Lcom/vungle/ads/VungleAds$Companion;", "", "()V", "TAG", "", "initializer", "Lcom/vungle/ads/internal/VungleInitializer;", "vungleInternal", "Lcom/vungle/ads/internal/VungleInternal;", "deInit", "", "deInit$vungle_ads_release", "getBiddingToken", "context", "Landroid/content/Context;", "getSdkVersion", "init", "appId", "callback", "Lcom/vungle/ads/InitializationListener;", "isInitialized", "", "setIntegrationName", "wrapperFramework", "Lcom/vungle/ads/VungleAds$WrapperFramework;", "wrapperFrameworkVersion", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void deInit$vungle_ads_release() {
            initializer.deInit$vungle_ads_release();
        }

        @JvmStatic
        public final String getBiddingToken(Context context) {
            Intrinsics.checkNotNullParameter((Object)context, (String)"context");
            return vungleInternal.getAvailableBidTokens(context);
        }

        @JvmStatic
        public final String getSdkVersion() {
            return vungleInternal.getSdkVersion();
        }

        @JvmStatic
        public final void init(Context context, String string2, InitializationListener initializationListener) {
            Intrinsics.checkNotNullParameter((Object)context, (String)"context");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"appId");
            Intrinsics.checkNotNullParameter((Object)initializationListener, (String)"callback");
            if (!(context instanceof Application)) {
                context = context.getApplicationContext();
            }
            VungleInitializer vungleInitializer = initializer;
            Intrinsics.checkNotNullExpressionValue((Object)context, (String)"appContext");
            vungleInitializer.init(string2, context, initializationListener);
        }

        @JvmStatic
        public final boolean isInitialized() {
            return initializer.isInitialized();
        }

        @JvmStatic
        public final void setIntegrationName(WrapperFramework wrapperFramework, String string2) {
            Intrinsics.checkNotNullParameter((Object)((Object)wrapperFramework), (String)"wrapperFramework");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"wrapperFrameworkVersion");
            if (wrapperFramework != WrapperFramework.none) {
                String string3;
                VungleApiClient.Companion.setWRAPPER_FRAMEWORK_SELECTED$vungle_ads_release(wrapperFramework);
                String string4 = VungleApiClient.Companion.getHeaderUa();
                boolean bl = ((CharSequence)string2).length() > 0;
                if (bl) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("/");
                    stringBuilder.append(string2);
                    string3 = stringBuilder.toString();
                } else {
                    string3 = "";
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((Object)wrapperFramework);
                stringBuilder.append(string3);
                String string5 = stringBuilder.toString();
                if (new HashSet((Collection)StringsKt.split$default((CharSequence)string4, (String[])new String[]{";"}, (boolean)false, (int)0, (int)6, null)).add((Object)string5)) {
                    VungleApiClient.Companion companion = VungleApiClient.Companion;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(string4);
                    stringBuilder2.append(";");
                    stringBuilder2.append(string5);
                    companion.setHeaderUa(stringBuilder2.toString());
                }
            } else {
                Log.e((String)VungleAds.TAG, (String)"Wrapper is null or is none");
            }
            if (this.isInitialized()) {
                Log.w((String)VungleAds.TAG, (String)"VUNGLE WARNING: SDK already initialized, you should've set wrapper info before");
            }
        }
    }

    @Metadata(d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0015\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015\u00a8\u0006\u0016"}, d2={"Lcom/vungle/ads/VungleAds$WrapperFramework;", "", "(Ljava/lang/String;I)V", "admob", "air", "cocos2dx", "corona", "dfp", "heyzap", "marmalade", "mopub", "unity", "fyber", "ironsource", "upsight", "appodeal", "aerserv", "adtoapp", "tapdaq", "vunglehbs", "max", "none", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class WrapperFramework
    extends Enum<WrapperFramework> {
        private static final /* synthetic */ WrapperFramework[] $VALUES;
        public static final /* enum */ WrapperFramework admob = new WrapperFramework();
        public static final /* enum */ WrapperFramework adtoapp;
        public static final /* enum */ WrapperFramework aerserv;
        public static final /* enum */ WrapperFramework air;
        public static final /* enum */ WrapperFramework appodeal;
        public static final /* enum */ WrapperFramework cocos2dx;
        public static final /* enum */ WrapperFramework corona;
        public static final /* enum */ WrapperFramework dfp;
        public static final /* enum */ WrapperFramework fyber;
        public static final /* enum */ WrapperFramework heyzap;
        public static final /* enum */ WrapperFramework ironsource;
        public static final /* enum */ WrapperFramework marmalade;
        public static final /* enum */ WrapperFramework max;
        public static final /* enum */ WrapperFramework mopub;
        public static final /* enum */ WrapperFramework none;
        public static final /* enum */ WrapperFramework tapdaq;
        public static final /* enum */ WrapperFramework unity;
        public static final /* enum */ WrapperFramework upsight;
        public static final /* enum */ WrapperFramework vunglehbs;

        static {
            air = new WrapperFramework();
            cocos2dx = new WrapperFramework();
            corona = new WrapperFramework();
            dfp = new WrapperFramework();
            heyzap = new WrapperFramework();
            marmalade = new WrapperFramework();
            mopub = new WrapperFramework();
            unity = new WrapperFramework();
            fyber = new WrapperFramework();
            ironsource = new WrapperFramework();
            upsight = new WrapperFramework();
            appodeal = new WrapperFramework();
            aerserv = new WrapperFramework();
            adtoapp = new WrapperFramework();
            tapdaq = new WrapperFramework();
            vunglehbs = new WrapperFramework();
            max = new WrapperFramework();
            none = new WrapperFramework();
            $VALUES = arrwrapperFramework = new WrapperFramework[]{WrapperFramework.admob, WrapperFramework.air, WrapperFramework.cocos2dx, WrapperFramework.corona, WrapperFramework.dfp, WrapperFramework.heyzap, WrapperFramework.marmalade, WrapperFramework.mopub, WrapperFramework.unity, WrapperFramework.fyber, WrapperFramework.ironsource, WrapperFramework.upsight, WrapperFramework.appodeal, WrapperFramework.aerserv, WrapperFramework.adtoapp, WrapperFramework.tapdaq, WrapperFramework.vunglehbs, WrapperFramework.max, WrapperFramework.none};
        }

        public static WrapperFramework valueOf(String string2) {
            return (WrapperFramework)Enum.valueOf(WrapperFramework.class, (String)string2);
        }

        public static WrapperFramework[] values() {
            return (WrapperFramework[])$VALUES.clone();
        }
    }

}

