/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.os.Handler
 *  android.text.TextUtils
 *  com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface
 *  com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface$Image
 *  com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.model.Placement
 *  com.ironsource.mediationsdk.model.f
 *  com.ironsource.mediationsdk.model.i
 *  com.ironsource.mediationsdk.model.j
 *  com.ironsource.mediationsdk.model.o
 *  com.ironsource.mediationsdk.utils.k
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.UUID
 *  java.util.concurrent.atomic.AtomicBoolean
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.ironsource.mediationsdk.ads.nativead;

import android.app.Activity;
import android.os.Handler;
import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.E;
import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd$$ExternalSyntheticLambda0;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd$$ExternalSyntheticLambda1;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd$$ExternalSyntheticLambda2;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd$$ExternalSyntheticLambda3;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd$$ExternalSyntheticLambda4;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAdListener;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdInterface;
import com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.adunit.c.g;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.BasePlacement;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.model.f;
import com.ironsource.mediationsdk.model.i;
import com.ironsource.mediationsdk.model.j;
import com.ironsource.mediationsdk.model.o;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.k;
import com.ironsource.mediationsdk.z;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(d1={"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u00017B\u000f\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u0004\u0018\u00010(J\b\u0010)\u001a\u00020&H\u0002J\b\u0010*\u001a\u00020&H\u0002J\b\u0010+\u001a\u00020&H\u0016J\u0012\u0010,\u001a\u00020&2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u0012\u0010/\u001a\u00020&2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u0012\u00100\u001a\u00020&2\b\u00101\u001a\u0004\u0018\u000102H\u0016J\"\u00103\u001a\u00020&2\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u00104\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001fH\u0016J\u0010\u00105\u001a\u00020&2\b\u00106\u001a\u0004\u0018\u00010\u0018R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0016\u0010\r\u001a\u0004\u0018\u00010\b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00108VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010#\u001a\u0004\u0018\u00010\b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b$\u0010\n\u00a8\u00068"}, d2={"Lcom/ironsource/mediationsdk/ads/nativead/LevelPlayNativeAd;", "Lcom/ironsource/mediationsdk/ads/nativead/interfaces/NativeAdInterface;", "Lcom/ironsource/mediationsdk/ads/nativead/interfaces/NativeAdDataInterface;", "Lcom/ironsource/mediationsdk/ads/nativead/internal/InternalNativeAdListener;", "builder", "Lcom/ironsource/mediationsdk/ads/nativead/LevelPlayNativeAd$Builder;", "(Lcom/ironsource/mediationsdk/ads/nativead/LevelPlayNativeAd$Builder;)V", "advertiser", "", "getAdvertiser", "()Ljava/lang/String;", "body", "getBody", "callToAction", "getCallToAction", "icon", "Lcom/ironsource/mediationsdk/ads/nativead/interfaces/NativeAdDataInterface$Image;", "getIcon", "()Lcom/ironsource/mediationsdk/ads/nativead/interfaces/NativeAdDataInterface$Image;", "mAdManager", "Lcom/ironsource/mediationsdk/adunit/manager/NativeAdManager;", "mAdapterNativeAdData", "Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;", "mListener", "Lcom/ironsource/mediationsdk/ads/nativead/LevelPlayNativeAdListener;", "mPlacement", "Lcom/ironsource/mediationsdk/model/Placement;", "mPlacementName", "mWasInitCalled", "Ljava/util/concurrent/atomic/AtomicBoolean;", "<set-?>", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "nativeAdViewBinder", "getNativeAdViewBinder", "()Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "title", "getTitle", "destroyAd", "", "getObjectId", "Ljava/util/UUID;", "handleInitFailedError", "initAdManagerOnceIfNeeded", "loadAd", "onNativeAdClicked", "adInfo", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;", "onNativeAdImpression", "onNativeAdLoadFailed", "error", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "onNativeAdLoaded", "adapterNativeAdData", "setListener", "listener", "Builder", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class LevelPlayNativeAd
implements NativeAdDataInterface,
NativeAdInterface,
InternalNativeAdListener {
    private String a;
    private Placement b;
    private LevelPlayNativeAdListener c;
    private g d;
    private AdapterNativeAdData e;
    private AdapterNativeAdViewBinder f;
    private final AtomicBoolean g = new AtomicBoolean(false);

    public static /* synthetic */ void $r8$lambda$0Mhp1Xy1bgMTuf8FuLRNFH96Xss(LevelPlayNativeAd levelPlayNativeAd, IronSourceError ironSourceError) {
        LevelPlayNativeAd.a(levelPlayNativeAd, ironSourceError);
    }

    public static /* synthetic */ void $r8$lambda$E_fziqaJWTNuWKv3aStXPhO3xas(LevelPlayNativeAd levelPlayNativeAd, AdInfo adInfo) {
        LevelPlayNativeAd.b(levelPlayNativeAd, adInfo);
    }

    public static /* synthetic */ void $r8$lambda$Nl1E8nZ2jNVMgXyYGLYzsx_kD7A(LevelPlayNativeAd levelPlayNativeAd) {
        LevelPlayNativeAd.a(levelPlayNativeAd);
    }

    public static /* synthetic */ void $r8$lambda$ZldErTzY7iwala-I7-NZ74UVFYQ(LevelPlayNativeAd levelPlayNativeAd, AdInfo adInfo) {
        LevelPlayNativeAd.a(levelPlayNativeAd, adInfo);
    }

    public static /* synthetic */ void $r8$lambda$w2xbclROQJaCVyQSH_40mx7gWew(LevelPlayNativeAd levelPlayNativeAd, AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder, AdInfo adInfo) {
        LevelPlayNativeAd.a(levelPlayNativeAd, adapterNativeAdData, adapterNativeAdViewBinder, adInfo);
    }

    private LevelPlayNativeAd(Builder builder) {
        this.a = builder.getMPlacementName$mediationsdk_release();
        this.c = builder.getMListener$mediationsdk_release();
    }

    public /* synthetic */ LevelPlayNativeAd(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    private static final void a(LevelPlayNativeAd levelPlayNativeAd) {
        LevelPlayNativeAdListener levelPlayNativeAdListener;
        Intrinsics.checkNotNullParameter((Object)levelPlayNativeAd, (String)"this$0");
        if (levelPlayNativeAd.g.compareAndSet(false, true)) {
            g g2;
            levelPlayNativeAd.d = g2 = z.a().b();
            if (g2 != null) {
                j j2;
                g2.a(levelPlayNativeAd);
                z z2 = z.a();
                String string = levelPlayNativeAd.a;
                i i2 = z2.f.c.a;
                if (i2 == null) {
                    j2 = null;
                } else if (TextUtils.isEmpty((CharSequence)string) || (j2 = i2.a(string)) == null) {
                    j2 = i2.b();
                }
                Intrinsics.checkNotNullExpressionValue(j2, (String)"getInstance().getNativeAdPlacement(mPlacementName)");
                levelPlayNativeAd.b = new Placement((BasePlacement)j2);
            }
        }
        g g3 = levelPlayNativeAd.d;
        Unit unit = null;
        if (g3 != null) {
            g3.a(levelPlayNativeAd.b);
            unit = Unit.INSTANCE;
        }
        if (unit == null && (levelPlayNativeAdListener = levelPlayNativeAd.c) != null) {
            levelPlayNativeAdListener.onAdLoadFailed(levelPlayNativeAd, ErrorBuilder.buildInitFailedError("init() has failed", "Native Ad"));
        }
    }

    private static final void a(LevelPlayNativeAd levelPlayNativeAd, AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder, AdInfo adInfo) {
        Intrinsics.checkNotNullParameter((Object)levelPlayNativeAd, (String)"this$0");
        Intrinsics.checkNotNullParameter((Object)adapterNativeAdData, (String)"$adapterNativeAdData");
        Intrinsics.checkNotNullParameter((Object)adapterNativeAdViewBinder, (String)"$nativeAdViewBinder");
        levelPlayNativeAd.e = adapterNativeAdData;
        levelPlayNativeAd.f = adapterNativeAdViewBinder;
        LevelPlayNativeAdListener levelPlayNativeAdListener = levelPlayNativeAd.c;
        if (levelPlayNativeAdListener != null) {
            levelPlayNativeAdListener.onAdLoaded(levelPlayNativeAd, adInfo);
        }
    }

    private static final void a(LevelPlayNativeAd levelPlayNativeAd, AdInfo adInfo) {
        Intrinsics.checkNotNullParameter((Object)levelPlayNativeAd, (String)"this$0");
        LevelPlayNativeAdListener levelPlayNativeAdListener = levelPlayNativeAd.c;
        if (levelPlayNativeAdListener != null) {
            levelPlayNativeAdListener.onAdImpression(levelPlayNativeAd, adInfo);
        }
    }

    private static final void a(LevelPlayNativeAd levelPlayNativeAd, IronSourceError ironSourceError) {
        Intrinsics.checkNotNullParameter((Object)levelPlayNativeAd, (String)"this$0");
        LevelPlayNativeAdListener levelPlayNativeAdListener = levelPlayNativeAd.c;
        if (levelPlayNativeAdListener != null) {
            levelPlayNativeAdListener.onAdLoadFailed(levelPlayNativeAd, ironSourceError);
        }
    }

    private static final void b(LevelPlayNativeAd levelPlayNativeAd, AdInfo adInfo) {
        Intrinsics.checkNotNullParameter((Object)levelPlayNativeAd, (String)"this$0");
        LevelPlayNativeAdListener levelPlayNativeAdListener = levelPlayNativeAd.c;
        if (levelPlayNativeAdListener != null) {
            levelPlayNativeAdListener.onAdClicked(levelPlayNativeAd, adInfo);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public final void destroyAd() {
        g g2;
        IronLog.API.info(String.valueOf((Object)this));
        try {
            g2 = this.d;
            if (g2 == null) return;
        }
        catch (Throwable throwable) {
            IronLog.API.error("destroyNativeAd()");
            return;
        }
        g2.h();
    }

    public final String getAdvertiser() {
        AdapterNativeAdData adapterNativeAdData = this.e;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getAdvertiser();
        }
        return null;
    }

    public final String getBody() {
        AdapterNativeAdData adapterNativeAdData = this.e;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getBody();
        }
        return null;
    }

    public final String getCallToAction() {
        AdapterNativeAdData adapterNativeAdData = this.e;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getCallToAction();
        }
        return null;
    }

    public final NativeAdDataInterface.Image getIcon() {
        AdapterNativeAdData adapterNativeAdData = this.e;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getIcon();
        }
        return null;
    }

    public final AdapterNativeAdViewBinder getNativeAdViewBinder() {
        return this.f;
    }

    public final UUID getObjectId() {
        g g2 = this.d;
        if (g2 != null) {
            return g2.a;
        }
        return null;
    }

    public final String getTitle() {
        AdapterNativeAdData adapterNativeAdData = this.e;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getTitle();
        }
        return null;
    }

    @Override
    public final void loadAd() {
        boolean bl;
        IronLog.API.info(String.valueOf((Object)this));
        z z2 = z.a();
        boolean bl2 = z2.v;
        String string = "init() had failed";
        int n2 = 1;
        if (!bl2) {
            string = "init() must be called first";
        } else {
            E e2 = E.a();
            int n3 = z.2.b[e2.b().ordinal()];
            if (n3 != n2) {
                if (n3 != 2) {
                    string = "";
                } else if (!e2.c()) {
                    string = "init() not finished yet";
                }
            }
        }
        boolean bl3 = z2.j() && (bl = z2.f != null && z2.f.a != null && z2.f.a.d != null && !z2.f.a.d.isEmpty());
        if (!bl3 && string.isEmpty()) {
            string = "No Native Ad configurations found";
        }
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"initError");
        if (((CharSequence)string).length() <= 0) {
            n2 = 0;
        }
        if (n2 != 0) {
            LevelPlayNativeAdListener levelPlayNativeAdListener = this.c;
            if (levelPlayNativeAdListener != null) {
                StringBuilder stringBuilder = new StringBuilder("loadAd(): ");
                stringBuilder.append(string);
                levelPlayNativeAdListener.onAdLoadFailed(this, ErrorBuilder.buildInitFailedError(stringBuilder.toString(), "Native Ad"));
            }
            return;
        }
        IronSourceThreadManager.INSTANCE.getInitHandler().post((Runnable)new LevelPlayNativeAd$$ExternalSyntheticLambda0(this));
    }

    @Override
    public final void onNativeAdClicked(AdInfo adInfo) {
        IronLog.CALLBACK.info(String.valueOf((Object)this));
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new LevelPlayNativeAd$$ExternalSyntheticLambda2(this, adInfo), 0L, 2, null);
    }

    @Override
    public final void onNativeAdImpression(AdInfo adInfo) {
        IronLog.CALLBACK.info(String.valueOf((Object)this));
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new LevelPlayNativeAd$$ExternalSyntheticLambda3(this, adInfo), 0L, 2, null);
    }

    @Override
    public final void onNativeAdLoadFailed(IronSourceError ironSourceError) {
        IronLog.CALLBACK.info(String.valueOf((Object)this));
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new LevelPlayNativeAd$$ExternalSyntheticLambda4(this, ironSourceError), 0L, 2, null);
    }

    @Override
    public final void onNativeAdLoaded(AdInfo adInfo, AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        Intrinsics.checkNotNullParameter((Object)adapterNativeAdData, (String)"adapterNativeAdData");
        Intrinsics.checkNotNullParameter((Object)adapterNativeAdViewBinder, (String)"nativeAdViewBinder");
        IronLog.CALLBACK.info(String.valueOf((Object)this));
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new LevelPlayNativeAd$$ExternalSyntheticLambda1(this, adapterNativeAdData, adapterNativeAdViewBinder, adInfo), 0L, 2, null);
    }

    public final void setListener(LevelPlayNativeAdListener levelPlayNativeAdListener) {
        this.c = levelPlayNativeAdListener;
    }

    @Metadata(d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0004J\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\u00a8\u0006\u0018"}, d2={"Lcom/ironsource/mediationsdk/ads/nativead/LevelPlayNativeAd$Builder;", "", "()V", "mListener", "Lcom/ironsource/mediationsdk/ads/nativead/LevelPlayNativeAdListener;", "getMListener$mediationsdk_release", "()Lcom/ironsource/mediationsdk/ads/nativead/LevelPlayNativeAdListener;", "setMListener$mediationsdk_release", "(Lcom/ironsource/mediationsdk/ads/nativead/LevelPlayNativeAdListener;)V", "mPlacementName", "", "getMPlacementName$mediationsdk_release", "()Ljava/lang/String;", "setMPlacementName$mediationsdk_release", "(Ljava/lang/String;)V", "build", "Lcom/ironsource/mediationsdk/ads/nativead/LevelPlayNativeAd;", "withActivity", "activity", "Landroid/app/Activity;", "withListener", "listener", "withPlacementName", "placementName", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class Builder {
        private String a;
        private LevelPlayNativeAdListener b;

        public final LevelPlayNativeAd build() {
            return new LevelPlayNativeAd(this, null);
        }

        public final LevelPlayNativeAdListener getMListener$mediationsdk_release() {
            return this.b;
        }

        public final String getMPlacementName$mediationsdk_release() {
            return this.a;
        }

        public final void setMListener$mediationsdk_release(LevelPlayNativeAdListener levelPlayNativeAdListener) {
            this.b = levelPlayNativeAdListener;
        }

        public final void setMPlacementName$mediationsdk_release(String string) {
            this.a = string;
        }

        public final Builder withActivity(Activity activity) {
            ContextProvider.getInstance().updateActivity(activity);
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("activity is updated to: ");
            int n2 = activity != null ? activity.hashCode() : 0;
            stringBuilder.append(n2);
            ironLog.verbose(stringBuilder.toString());
            return this;
        }

        public final Builder withListener(LevelPlayNativeAdListener levelPlayNativeAdListener) {
            Intrinsics.checkNotNullParameter((Object)levelPlayNativeAdListener, (String)"listener");
            this.b = levelPlayNativeAdListener;
            return this;
        }

        public final Builder withPlacementName(String string) {
            this.a = string;
            return this;
        }
    }

}

