/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.AttributeSet
 *  android.view.View
 *  android.widget.FrameLayout
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.LinkedHashMap
 *  java.util.Map
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.ironsource.mediationsdk.ads.nativead;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u000b"}, d2={"Lcom/ironsource/mediationsdk/ads/nativead/LevelPlayMediaView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class LevelPlayMediaView
extends FrameLayout {
    public Map<Integer, View> _$_findViewCache;

    public LevelPlayMediaView(Context context) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        this._$_findViewCache = (Map)new LinkedHashMap();
        super(context);
    }

    public LevelPlayMediaView(Context context, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        this._$_findViewCache = (Map)new LinkedHashMap();
        super(context, attributeSet);
    }

    public LevelPlayMediaView(Context context, AttributeSet attributeSet, int n2) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        this._$_findViewCache = (Map)new LinkedHashMap();
        super(context, attributeSet, n2);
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
}

