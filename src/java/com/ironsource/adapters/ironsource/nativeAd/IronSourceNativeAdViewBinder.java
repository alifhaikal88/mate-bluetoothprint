/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.webkit.WebView
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.ironsource.mediationsdk.ads.nativead.LevelPlayMediaView
 *  com.ironsource.mediationsdk.ads.nativead.internal.NativeAdViewHolder
 *  com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder
 *  com.ironsource.mediationsdk.adunit.adapter.utility.AdOptionsPosition
 *  com.ironsource.mediationsdk.adunit.adapter.utility.NativeAdProperties
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.sdk.k.b
 *  com.ironsource.sdk.k.c
 *  com.ironsource.sdk.k.d
 *  com.ironsource.sdk.k.e
 *  com.ironsource.sdk.mediation.R
 *  com.ironsource.sdk.mediation.R$id
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.jvm.internal.Intrinsics
 */
package com.ironsource.adapters.ironsource.nativeAd;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayMediaView;
import com.ironsource.mediationsdk.ads.nativead.internal.NativeAdViewHolder;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdOptionsPosition;
import com.ironsource.mediationsdk.adunit.adapter.utility.NativeAdProperties;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.k.b;
import com.ironsource.sdk.k.c;
import com.ironsource.sdk.k.d;
import com.ironsource.sdk.k.e;
import com.ironsource.sdk.mediation.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\f\u001a\u00020\rH\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b@RX\u0096\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0012"}, d2={"Lcom/ironsource/adapters/ironsource/nativeAd/IronSourceNativeAdViewBinder;", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "nativeAd", "Lcom/ironsource/sdk/nativeAd/ISNNativeAdInterface;", "nativeAdProperties", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/NativeAdProperties;", "(Lcom/ironsource/sdk/nativeAd/ISNNativeAdInterface;Lcom/ironsource/mediationsdk/adunit/adapter/utility/NativeAdProperties;)V", "<set-?>", "Lcom/ironsource/sdk/nativeAd/ISNNativeAdContainer;", "networkNativeAdView", "getNetworkNativeAdView", "()Lcom/ironsource/sdk/nativeAd/ISNNativeAdContainer;", "getPrivacyIconLayoutParams", "Landroid/widget/FrameLayout$LayoutParams;", "setNativeAdView", "", "nativeAdView", "Landroid/view/View;", "ironsourceadapter_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class IronSourceNativeAdViewBinder
extends AdapterNativeAdViewBinder {
    private final d nativeAd;
    private final NativeAdProperties nativeAdProperties;
    private b networkNativeAdView;

    public IronSourceNativeAdViewBinder(d d2, NativeAdProperties nativeAdProperties) {
        Intrinsics.checkNotNullParameter((Object)d2, (String)"nativeAd");
        Intrinsics.checkNotNullParameter((Object)nativeAdProperties, (String)"nativeAdProperties");
        this.nativeAd = d2;
        this.nativeAdProperties = nativeAdProperties;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final FrameLayout.LayoutParams getPrivacyIconLayoutParams() {
        int n2;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        AdOptionsPosition adOptionsPosition = this.nativeAdProperties.getAdOptionsPosition();
        int n3 = WhenMappings.$EnumSwitchMapping$0[adOptionsPosition.ordinal()];
        if (n3 != 1) {
            if (n3 != 2) {
                if (n3 != 3) {
                    if (n3 != 4) throw new NoWhenBranchMatchedException();
                    n2 = 85;
                } else {
                    n2 = 83;
                }
            } else {
                n2 = 53;
            }
        } else {
            n2 = 51;
        }
        layoutParams.gravity = n2;
        return layoutParams;
    }

    public final b getNetworkNativeAdView() {
        return this.networkNativeAdView;
    }

    public final void setNativeAdView(View view) {
        if (view == null) {
            IronLog.INTERNAL.error("nativeAdView is null");
            return;
        }
        if (this.nativeAd.a() == null) {
            IronLog.INTERNAL.error("nativeAd.adData is null");
            return;
        }
        LevelPlayMediaView levelPlayMediaView = this.getNativeAdViewHolder().getMediaView();
        if (levelPlayMediaView != null) {
            c c2 = this.nativeAd.a();
            Intrinsics.checkNotNull((Object)c2);
            WebView webView = c2.f;
            if (webView != null) {
                levelPlayMediaView.addView((View)webView, new ViewGroup.LayoutParams(-1, -1));
            }
        }
        c c3 = this.nativeAd.a();
        Intrinsics.checkNotNull((Object)c3);
        View view2 = c3.g;
        view2.setId(R.id.privacy_icon_button);
        view2.setLayoutParams((ViewGroup.LayoutParams)this.getPrivacyIconLayoutParams());
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue((Object)context, (String)"context");
        b b2 = new b(context);
        b2.addView(view);
        b2.addView(view2);
        this.networkNativeAdView = b2;
        b b3 = this.getNetworkNativeAdView();
        Intrinsics.checkNotNull((Object)b3);
        e e2 = new e(b3, this.getNativeAdViewHolder().getTitleView(), this.getNativeAdViewHolder().getAdvertiserView(), this.getNativeAdViewHolder().getIconView(), this.getNativeAdViewHolder().getBodyView(), (View)this.getNativeAdViewHolder().getMediaView(), this.getNativeAdViewHolder().getCallToActionView(), view2);
        this.nativeAd.a(e2);
    }

    @Metadata(k=3, mv={1, 7, 1}, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] arrn = new int[AdOptionsPosition.values().length];
            arrn[AdOptionsPosition.TOP_LEFT.ordinal()] = 1;
            arrn[AdOptionsPosition.TOP_RIGHT.ordinal()] = 2;
            arrn[AdOptionsPosition.BOTTOM_LEFT.ordinal()] = 3;
            arrn[AdOptionsPosition.BOTTOM_RIGHT.ordinal()] = 4;
            $EnumSwitchMapping$0 = arrn;
        }
    }

}

