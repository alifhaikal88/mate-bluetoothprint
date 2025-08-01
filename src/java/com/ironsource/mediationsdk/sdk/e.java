/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  android.text.TextUtils
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.model.Placement
 *  com.ironsource.mediationsdk.sdk.OfferwallListener
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.util.Date
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.sdk;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.ironsource.mediationsdk.events.i;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.InterstitialListener;
import com.ironsource.mediationsdk.sdk.OfferwallListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoListener;
import com.ironsource.mediationsdk.sdk.SegmentListener;
import com.ironsource.mediationsdk.sdk.d;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

public final class e
implements InterstitialListener,
RewardedVideoListener,
SegmentListener,
d {
    public RewardedVideoListener a;
    public InterstitialListener b;
    public OfferwallListener c;
    public SegmentListener d;
    private a e;
    private InterstitialPlacement f = null;
    private String g = null;
    private long h;

    public e() {
        a a2;
        this.e = a2 = new a(this, 0);
        a2.start();
        this.h = new Date().getTime();
    }

    private void a(Runnable runnable) {
        a a2 = this.e;
        if (a2 == null) {
            return;
        }
        Handler handler = a2.a;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    private boolean a(Object object) {
        return object != null && this.e != null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void a(boolean bl, IronSourceError ironSourceError) {
        StringBuilder stringBuilder = new StringBuilder("onOfferwallAvailable(isAvailable: ");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        String string2 = stringBuilder.toString();
        if (ironSourceError != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(string2);
            stringBuilder2.append(", error: ");
            stringBuilder2.append(ironSourceError.getErrorMessage());
            string2 = stringBuilder2.toString();
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, string2, 1);
        JSONObject jSONObject = IronSourceUtils.getMediationAdditionalData(false);
        try {
            jSONObject.put("status", (Object)String.valueOf((boolean)bl));
            if (ironSourceError != null) {
                jSONObject.put("errorCode", ironSourceError.getErrorCode());
                jSONObject.put("reason", (Object)ironSourceError.getErrorMessage());
            }
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(302, jSONObject);
        i.d().a(a2);
        if (this.a((Object)this.c)) {
            this.a(new Runnable(this, bl){
                private /* synthetic */ boolean a;
                private /* synthetic */ e b;
                {
                    this.b = e2;
                    this.a = bl;
                }

                public final void run() {
                    this.b.c.onOfferwallAvailable(this.a);
                }
            });
        }
    }

    public final void onGetOfferwallCreditsFailed(IronSourceError ironSourceError) {
        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("onGetOfferwallCreditsFailed(");
        stringBuilder.append((Object)ironSourceError);
        stringBuilder.append(")");
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
        if (this.a((Object)this.c)) {
            this.a(new Runnable(this, ironSourceError){
                private /* synthetic */ IronSourceError a;
                private /* synthetic */ e b;
                {
                    this.b = e2;
                    this.a = ironSourceError;
                }

                public final void run() {
                    this.b.c.onGetOfferwallCreditsFailed(this.a);
                }
            });
        }
    }

    @Override
    public final void onInterstitialAdClicked() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onInterstitialAdClicked()", 1);
        if (this.a(this.b)) {
            this.a(new Runnable(this){
                private /* synthetic */ e a;
                {
                    this.a = e2;
                }

                public final void run() {
                    this.a.b.onInterstitialAdClicked();
                }
            });
        }
    }

    @Override
    public final void onInterstitialAdClosed() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onInterstitialAdClosed()", 1);
        if (this.a(this.b)) {
            this.a(new Runnable(this){
                private /* synthetic */ e a;
                {
                    this.a = e2;
                }

                public final void run() {
                    this.a.b.onInterstitialAdClosed();
                }
            });
        }
    }

    @Override
    public final void onInterstitialAdLoadFailed(IronSourceError ironSourceError) {
        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("onInterstitialAdLoadFailed(");
        stringBuilder.append((Object)ironSourceError);
        stringBuilder.append(")");
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
        if (this.a(this.b)) {
            this.a(new Runnable(this, ironSourceError){
                private /* synthetic */ IronSourceError a;
                private /* synthetic */ e b;
                {
                    this.b = e2;
                    this.a = ironSourceError;
                }

                public final void run() {
                    this.b.b.onInterstitialAdLoadFailed(this.a);
                }
            });
        }
    }

    @Override
    public final void onInterstitialAdOpened() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onInterstitialAdOpened()", 1);
        if (this.a(this.b)) {
            this.a(new Runnable(this){
                private /* synthetic */ e a;
                {
                    this.a = e2;
                }

                public final void run() {
                    this.a.b.onInterstitialAdOpened();
                }
            });
        }
    }

    @Override
    public final void onInterstitialAdReady() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onInterstitialAdReady()", 1);
        if (this.a(this.b)) {
            this.a(new Runnable(this){
                private /* synthetic */ e a;
                {
                    this.a = e2;
                }

                public final void run() {
                    this.a.b.onInterstitialAdReady();
                }
            });
        }
    }

    @Override
    public final void onInterstitialAdShowFailed(IronSourceError ironSourceError) {
        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("onInterstitialAdShowFailed(");
        stringBuilder.append((Object)ironSourceError);
        stringBuilder.append(")");
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
        JSONObject jSONObject = IronSourceUtils.getMediationAdditionalData(false);
        try {
            jSONObject.put("errorCode", ironSourceError.getErrorCode());
            if (ironSourceError.getErrorMessage() != null) {
                jSONObject.put("reason", (Object)ironSourceError.getErrorMessage());
            }
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(2111, jSONObject);
        com.ironsource.mediationsdk.events.e.d().a(a2);
        if (this.a(this.b)) {
            this.a(new Runnable(this, ironSourceError){
                private /* synthetic */ IronSourceError a;
                private /* synthetic */ e b;
                {
                    this.b = e2;
                    this.a = ironSourceError;
                }

                public final void run() {
                    this.b.b.onInterstitialAdShowFailed(this.a);
                }
            });
        }
    }

    @Override
    public final void onInterstitialAdShowSucceeded() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onInterstitialAdShowSucceeded()", 1);
        if (this.a(this.b)) {
            this.a(new Runnable(this){
                private /* synthetic */ e a;
                {
                    this.a = e2;
                }

                public final void run() {
                    this.a.b.onInterstitialAdShowSucceeded();
                }
            });
        }
    }

    public final boolean onOfferwallAdCredited(int n2, int n3, boolean bl) {
        OfferwallListener offerwallListener = this.c;
        boolean bl2 = offerwallListener != null ? offerwallListener.onOfferwallAdCredited(n2, n3, bl) : false;
        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("onOfferwallAdCredited(credits:");
        stringBuilder.append(n2);
        stringBuilder.append(", totalCredits:");
        stringBuilder.append(n3);
        stringBuilder.append(", totalCreditsFlag:");
        stringBuilder.append(bl);
        stringBuilder.append("):");
        stringBuilder.append(bl2);
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
        return bl2;
    }

    public final void onOfferwallAvailable(boolean bl) {
        this.a(bl, null);
    }

    public final void onOfferwallClosed() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onOfferwallClosed()", 1);
        if (this.a((Object)this.c)) {
            this.a(new Runnable(this){
                private /* synthetic */ e a;
                {
                    this.a = e2;
                }

                public final void run() {
                    this.a.c.onOfferwallClosed();
                }
            });
        }
    }

    public final void onOfferwallOpened() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onOfferwallOpened()", 1);
        if (this.a((Object)this.c)) {
            this.a(new Runnable(this){
                private /* synthetic */ e a;
                {
                    this.a = e2;
                }

                public final void run() {
                    this.a.c.onOfferwallOpened();
                }
            });
        }
    }

    public final void onOfferwallShowFailed(IronSourceError ironSourceError) {
        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("onOfferwallShowFailed(");
        stringBuilder.append((Object)ironSourceError);
        stringBuilder.append(")");
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
        if (this.a((Object)this.c)) {
            this.a(new Runnable(this, ironSourceError){
                private /* synthetic */ IronSourceError a;
                private /* synthetic */ e b;
                {
                    this.b = e2;
                    this.a = ironSourceError;
                }

                public final void run() {
                    this.b.c.onOfferwallShowFailed(this.a);
                }
            });
        }
    }

    @Override
    public final void onRewardedVideoAdClicked(Placement placement) {
        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("onRewardedVideoAdClicked(");
        stringBuilder.append(placement.getPlacementName());
        stringBuilder.append(")");
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
        if (this.a(this.a)) {
            this.a(new Runnable(this, placement){
                private /* synthetic */ Placement a;
                private /* synthetic */ e b;
                {
                    this.b = e2;
                    this.a = placement;
                }

                public final void run() {
                    this.b.a.onRewardedVideoAdClicked(this.a);
                }
            });
        }
    }

    @Override
    public final void onRewardedVideoAdClosed() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onRewardedVideoAdClosed()", 1);
        if (this.a(this.a)) {
            this.a(new Runnable(this){
                private /* synthetic */ e a;
                {
                    this.a = e2;
                }

                public final void run() {
                    this.a.a.onRewardedVideoAdClosed();
                }
            });
        }
    }

    @Override
    public final void onRewardedVideoAdEnded() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onRewardedVideoAdEnded()", 1);
        if (this.a(this.a)) {
            this.a(new Runnable(this){
                private /* synthetic */ e a;
                {
                    this.a = e2;
                }

                public final void run() {
                    this.a.a.onRewardedVideoAdEnded();
                }
            });
        }
    }

    @Override
    public final void onRewardedVideoAdOpened() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onRewardedVideoAdOpened()", 1);
        if (this.a(this.a)) {
            this.a(new Runnable(this){
                private /* synthetic */ e a;
                {
                    this.a = e2;
                }

                public final void run() {
                    this.a.a.onRewardedVideoAdOpened();
                }
            });
        }
    }

    @Override
    public final void onRewardedVideoAdRewarded(Placement placement) {
        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("onRewardedVideoAdRewarded(");
        stringBuilder.append(placement.toString());
        stringBuilder.append(")");
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
        if (this.a(this.a)) {
            this.a(new Runnable(this, placement){
                private /* synthetic */ Placement a;
                private /* synthetic */ e b;
                {
                    this.b = e2;
                    this.a = placement;
                }

                public final void run() {
                    this.b.a.onRewardedVideoAdRewarded(this.a);
                }
            });
        }
    }

    @Override
    public final void onRewardedVideoAdShowFailed(IronSourceError ironSourceError) {
        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("onRewardedVideoAdShowFailed(");
        stringBuilder.append(ironSourceError.toString());
        stringBuilder.append(")");
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
        JSONObject jSONObject = IronSourceUtils.getMediationAdditionalData(false);
        try {
            jSONObject.put("errorCode", ironSourceError.getErrorCode());
            jSONObject.put("reason", (Object)ironSourceError.getErrorMessage());
            if (!TextUtils.isEmpty(null)) {
                jSONObject.put("placement", null);
            }
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(1113, jSONObject);
        i.d().a(a2);
        if (this.a(this.a)) {
            this.a(new Runnable(this, ironSourceError){
                private /* synthetic */ IronSourceError a;
                private /* synthetic */ e b;
                {
                    this.b = e2;
                    this.a = ironSourceError;
                }

                public final void run() {
                    this.b.a.onRewardedVideoAdShowFailed(this.a);
                }
            });
        }
    }

    @Override
    public final void onRewardedVideoAdStarted() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onRewardedVideoAdStarted()", 1);
        if (this.a(this.a)) {
            this.a(new Runnable(this){
                private /* synthetic */ e a;
                {
                    this.a = e2;
                }

                public final void run() {
                    this.a.a.onRewardedVideoAdStarted();
                }
            });
        }
    }

    @Override
    public final void onRewardedVideoAvailabilityChanged(boolean bl) {
        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("onRewardedVideoAvailabilityChanged(available:");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
        long l2 = new Date().getTime() - this.h;
        this.h = new Date().getTime();
        JSONObject jSONObject = IronSourceUtils.getMediationAdditionalData(false);
        try {
            jSONObject.put("duration", l2);
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        int n2 = bl ? 1111 : 1112;
        com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(n2, jSONObject);
        i.d().a(a2);
        if (this.a(this.a)) {
            this.a(new Runnable(this, bl){
                private /* synthetic */ boolean a;
                private /* synthetic */ e b;
                {
                    this.b = e2;
                    this.a = bl;
                }

                public final void run() {
                    this.b.a.onRewardedVideoAvailabilityChanged(this.a);
                }
            });
        }
    }

    @Override
    public final void onSegmentReceived(String string2) {
        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("onSegmentReceived(");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
        if (this.a(this.d)) {
            this.a(new Runnable(this, string2){
                private /* synthetic */ String a;
                private /* synthetic */ e b;
                {
                    this.b = e2;
                    this.a = string2;
                }

                public final void run() {
                    if (!TextUtils.isEmpty((CharSequence)this.a)) {
                        this.b.d.onSegmentReceived(this.a);
                    }
                }
            });
        }
    }

    final class a
    extends Thread {
        Handler a;
        private /* synthetic */ e b;

        private a(e e2) {
            this.b = e2;
        }

        /* synthetic */ a(e e2, byte by) {
            this(e2);
        }

        public final void run() {
            Looper.prepare();
            this.a = new Handler();
            Looper.loop();
        }
    }

}

