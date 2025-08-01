/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.ViewGroup
 *  android.widget.FrameLayout
 *  com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface
 *  com.ironsource.mediationsdk.ads.nativead.internal.NativeAdViewHolder
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.LinkedHashMap
 *  java.util.List
 *  java.util.Map
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.ironsource.mediationsdk.ads.nativead;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayMediaView;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface;
import com.ironsource.mediationsdk.ads.nativead.internal.NativeAdViewHolder;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\bJ\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0012\u0010\u0013\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0016\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0017\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0018\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u000e\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0012\u0010\u001e\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2={"Lcom/ironsource/mediationsdk/ads/nativead/NativeAdLayout;", "Landroid/widget/FrameLayout;", "Lcom/ironsource/mediationsdk/ads/nativead/interfaces/NativeAdViewBinderInterface;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "mAdViewHolder", "Lcom/ironsource/mediationsdk/ads/nativead/internal/NativeAdViewHolder;", "addAllViews", "", "viewGroup", "Landroid/view/ViewGroup;", "views", "", "Landroid/view/View;", "getAllChildViews", "setAdvertiserView", "view", "setBodyView", "setCallToActionView", "setIconView", "setMediaView", "mediaView", "Lcom/ironsource/mediationsdk/ads/nativead/LevelPlayMediaView;", "setNativeAd", "nativeAd", "Lcom/ironsource/mediationsdk/ads/nativead/LevelPlayNativeAd;", "setTitleView", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class NativeAdLayout
extends FrameLayout
implements NativeAdViewBinderInterface {
    public Map<Integer, View> _$_findViewCache;
    private final NativeAdViewHolder a;

    public NativeAdLayout(Context context) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        this._$_findViewCache = (Map)new LinkedHashMap();
        super(context);
        this.a = new NativeAdViewHolder();
    }

    public NativeAdLayout(Context context, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        this._$_findViewCache = (Map)new LinkedHashMap();
        super(context, attributeSet);
        this.a = new NativeAdViewHolder();
    }

    private static void a(ViewGroup viewGroup, List<? extends View> list) {
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            viewGroup.addView((View)iterator.next());
        }
    }

    public final void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public final View _$_findCachedViewById(int n2) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = (View)map.get((Object)n2);
        if (view == null) {
            View view2 = this.findViewById(n2);
            if (view2 != null) {
                map.put((Object)n2, (Object)view2);
                return view2;
            }
            view = null;
        }
        return view;
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public final void setAdvertiserView(View view) {
        this.a.setAdvertiserView(view);
    }

    public final void setBodyView(View view) {
        this.a.setBodyView(view);
    }

    public final void setCallToActionView(View view) {
        this.a.setCallToActionView(view);
    }

    public final void setIconView(View view) {
        this.a.setIconView(view);
    }

    public final void setMediaView(LevelPlayMediaView levelPlayMediaView) {
        this.a.setMediaView(levelPlayMediaView);
    }

    public final void setNativeAd(LevelPlayNativeAd levelPlayNativeAd) {
        Intrinsics.checkNotNullParameter((Object)levelPlayNativeAd, (String)"nativeAd");
        ViewGroup viewGroup = (ViewGroup)this;
        List list = (List)new ArrayList();
        int n2 = viewGroup.getChildCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            View view = viewGroup.getChildAt(i2);
            Intrinsics.checkNotNullExpressionValue((Object)view, (String)"child");
            list.add((Object)view);
        }
        this.removeAllViews();
        ViewGroup viewGroup2 = (ViewGroup)new FrameLayout(this.getContext());
        NativeAdLayout.a(viewGroup2, (List<? extends View>)list);
        AdapterNativeAdViewBinder adapterNativeAdViewBinder = levelPlayNativeAd.getNativeAdViewBinder();
        if (adapterNativeAdViewBinder != null) {
            adapterNativeAdViewBinder.setBodyView(this.a.getBodyView());
            adapterNativeAdViewBinder.setMediaView(this.a.getMediaView());
            adapterNativeAdViewBinder.setCallToActionView(this.a.getCallToActionView());
            adapterNativeAdViewBinder.setTitleView(this.a.getTitleView());
            adapterNativeAdViewBinder.setIconView(this.a.getIconView());
            adapterNativeAdViewBinder.setAdvertiserView(this.a.getAdvertiserView());
            adapterNativeAdViewBinder.setNativeAdView((View)viewGroup2);
            this.addView((View)adapterNativeAdViewBinder.getNetworkNativeAdView());
        }
    }

    public final void setTitleView(View view) {
        this.a.setTitleView(view);
    }
}

