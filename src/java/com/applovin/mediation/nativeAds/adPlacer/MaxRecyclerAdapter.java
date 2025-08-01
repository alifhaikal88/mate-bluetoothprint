/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  androidx.recyclerview.widget.GridLayoutManager
 *  androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
 *  androidx.recyclerview.widget.RecyclerView
 *  androidx.recyclerview.widget.RecyclerView$Adapter
 *  androidx.recyclerview.widget.RecyclerView$AdapterDataObserver
 *  androidx.recyclerview.widget.RecyclerView$LayoutManager
 *  androidx.recyclerview.widget.RecyclerView$ViewHolder
 *  androidx.recyclerview.widget.StaggeredGridLayoutManager
 *  com.applovin.impl.mediation.nativeAds.a.c
 *  com.applovin.impl.mediation.nativeAds.a.c$a
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer
 *  com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer$Listener
 *  com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacerSettings
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.AppLovinSdkUtils$Size
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$id
 *  com.applovin.sdk.R$layout
 *  java.lang.Enum
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 */
package com.applovin.mediation.nativeAds.adPlacer;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.applovin.impl.mediation.nativeAds.a.c;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacerSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import java.util.Collection;

public class MaxRecyclerAdapter
extends RecyclerView.Adapter<RecyclerView.ViewHolder>
implements MaxAdPlacer.Listener {
    private final MaxAdPlacer a;
    private final RecyclerView.Adapter b;
    private final a c;
    private RecyclerView d;
    private c e;
    private MaxAdPlacer.Listener f;
    private int g;
    private AdPositionBehavior h;

    public MaxRecyclerAdapter(MaxAdPlacerSettings maxAdPlacerSettings, RecyclerView.Adapter adapter, Activity activity) {
        MaxAdPlacer maxAdPlacer;
        a a2;
        this.c = a2 = new a();
        this.g = 8;
        this.h = AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND;
        this.a = maxAdPlacer = new MaxAdPlacer(maxAdPlacerSettings, (Context)activity);
        maxAdPlacer.setListener((MaxAdPlacer.Listener)this);
        super.setHasStableIds(adapter.hasStableIds());
        this.b = adapter;
        adapter.registerAdapterDataObserver((RecyclerView.AdapterDataObserver)a2);
    }

    private int a(int n2) {
        int n3 = AppLovinSdkUtils.pxToDp((Context)this.d.getContext(), (int)this.d.getWidth());
        RecyclerView.LayoutManager layoutManager = this.d.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager)layoutManager;
            int n4 = gridLayoutManager.getSpanCount();
            return gridLayoutManager.getSpanSizeLookup().getSpanSize(n2) * (n3 / n4);
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            n3 /= ((StaggeredGridLayoutManager)layoutManager).getSpanCount();
        }
        return n3;
    }

    /*
     * Exception decompiling
     */
    public void destroy() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl7.1 : ALOAD_0 : trying to set 1 previously set to 0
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

    public MaxAdPlacer getAdPlacer() {
        return this.a;
    }

    public int getAdjustedPosition(int n2) {
        return this.a.getAdjustedPosition(n2);
    }

    public int getItemCount() {
        return this.a.getAdjustedCount(this.b.getItemCount());
    }

    public long getItemId(int n2) {
        if (!this.b.hasStableIds()) {
            return -1L;
        }
        if (this.a.isFilledPosition(n2)) {
            return this.a.getAdItemId(n2);
        }
        return this.b.getItemId(this.a.getOriginalPosition(n2));
    }

    public int getItemViewType(int n2) {
        if (this.a.isAdPosition(n2)) {
            return -42;
        }
        return this.b.getItemViewType(this.a.getOriginalPosition(n2));
    }

    public int getOriginalPosition(int n2) {
        return this.a.getOriginalPosition(n2);
    }

    public void loadAds() {
        this.a.loadAds();
    }

    public void onAdClicked(MaxAd maxAd) {
        MaxAdPlacer.Listener listener = this.f;
        if (listener != null) {
            listener.onAdClicked(maxAd);
        }
    }

    public void onAdLoaded(int n2) {
        this.notifyItemChanged(n2);
        MaxAdPlacer.Listener listener = this.f;
        if (listener != null) {
            listener.onAdLoaded(n2);
        }
    }

    public void onAdRemoved(int n2) {
        MaxAdPlacer.Listener listener = this.f;
        if (listener != null) {
            listener.onAdRemoved(n2);
        }
    }

    public void onAdRevenuePaid(MaxAd maxAd) {
        MaxAdPlacer.Listener listener = this.f;
        if (listener != null) {
            listener.onAdRevenuePaid(maxAd);
        }
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        c c2;
        super.onAttachedToRecyclerView(recyclerView);
        this.d = recyclerView;
        this.e = c2 = new c((View)recyclerView);
        c2.a(new c.a(){

            public void a(int n2, int n3) {
                MaxRecyclerAdapter.this.a.updateFillablePositions(n2, Math.min((int)(n3 + MaxRecyclerAdapter.this.g), (int)(-1 + MaxRecyclerAdapter.this.getItemCount())));
            }
        });
    }

    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int n2) {
        this.e.a(viewHolder.itemView, n2);
        if (this.a.isAdPosition(n2)) {
            AppLovinSdkUtils.Size size = this.a.getAdSize(n2, this.a(n2));
            ViewGroup viewGroup = ((MaxAdRecyclerViewHolder)viewHolder).getContainerView();
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (size != AppLovinSdkUtils.Size.ZERO) {
                int n3 = size.getWidth() < 0 ? size.getWidth() : AppLovinSdkUtils.dpToPx((Context)viewGroup.getContext(), (int)size.getWidth());
                layoutParams.width = n3;
                int n4 = size.getHeight() < 0 ? size.getHeight() : AppLovinSdkUtils.dpToPx((Context)viewGroup.getContext(), (int)size.getHeight());
                layoutParams.height = n4;
                viewGroup.setLayoutParams(layoutParams);
                this.a.renderAd(n2, viewGroup);
                return;
            }
            layoutParams.width = -2;
            layoutParams.height = -2;
            viewGroup.setLayoutParams(layoutParams);
            return;
        }
        this.b.onBindViewHolder(viewHolder, this.a.getOriginalPosition(n2));
    }

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int n2) {
        if (n2 == -42) {
            View view = LayoutInflater.from((Context)viewGroup.getContext()).inflate(R.layout.max_native_ad_recycler_view_item, viewGroup, false);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            RecyclerView.LayoutManager layoutManager = this.d.getLayoutManager();
            if (layoutManager != null && layoutManager.canScrollHorizontally()) {
                layoutParams.width = -2;
                layoutParams.height = -1;
            } else {
                layoutParams.width = -1;
                layoutParams.height = -2;
            }
            view.setLayoutParams(layoutParams);
            return new MaxAdRecyclerViewHolder(view);
        }
        return this.b.onCreateViewHolder(viewGroup, n2);
    }

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        this.d = null;
        c c2 = this.e;
        if (c2 != null) {
            c2.a();
            this.e = null;
        }
    }

    public boolean onFailedToRecycleView(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof MaxAdRecyclerViewHolder) {
            return super.onFailedToRecycleView(viewHolder);
        }
        return this.b.onFailedToRecycleView(viewHolder);
    }

    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof MaxAdRecyclerViewHolder) {
            super.onViewAttachedToWindow(viewHolder);
            return;
        }
        this.b.onViewAttachedToWindow(viewHolder);
    }

    public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof MaxAdRecyclerViewHolder) {
            super.onViewDetachedFromWindow(viewHolder);
            return;
        }
        this.b.onViewDetachedFromWindow(viewHolder);
    }

    public void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        c c2 = this.e;
        if (c2 != null) {
            c2.a(viewHolder.itemView);
        }
        if (viewHolder instanceof MaxAdRecyclerViewHolder) {
            if (this.a.isFilledPosition(viewHolder.getBindingAdapterPosition())) {
                ((MaxAdRecyclerViewHolder)viewHolder).getContainerView().removeAllViews();
            }
            super.onViewRecycled(viewHolder);
            return;
        }
        this.b.onViewRecycled(viewHolder);
    }

    public void setAdPositionBehavior(AdPositionBehavior adPositionBehavior) {
        this.h = adPositionBehavior;
    }

    public void setHasStableIds(boolean bl) {
        super.setHasStableIds(bl);
        this.b.unregisterAdapterDataObserver((RecyclerView.AdapterDataObserver)this.c);
        this.b.setHasStableIds(bl);
        this.b.registerAdapterDataObserver((RecyclerView.AdapterDataObserver)this.c);
    }

    public void setListener(MaxAdPlacer.Listener listener) {
        this.f = listener;
    }

    public void setLookAhead(int n2) {
        this.g = n2;
    }

    public static final class AdPositionBehavior
    extends Enum<AdPositionBehavior> {
        public static final /* enum */ AdPositionBehavior DYNAMIC;
        public static final /* enum */ AdPositionBehavior DYNAMIC_EXCEPT_ON_APPEND;
        public static final /* enum */ AdPositionBehavior FIXED;
        private static final /* synthetic */ AdPositionBehavior[] a;

        static {
            AdPositionBehavior adPositionBehavior;
            AdPositionBehavior adPositionBehavior2;
            AdPositionBehavior adPositionBehavior3;
            DYNAMIC_EXCEPT_ON_APPEND = adPositionBehavior3 = new AdPositionBehavior();
            DYNAMIC = adPositionBehavior = new AdPositionBehavior();
            FIXED = adPositionBehavior2 = new AdPositionBehavior();
            a = new AdPositionBehavior[]{adPositionBehavior3, adPositionBehavior, adPositionBehavior2};
        }

        public static AdPositionBehavior valueOf(String string) {
            return (AdPositionBehavior)Enum.valueOf(AdPositionBehavior.class, (String)string);
        }

        public static AdPositionBehavior[] values() {
            return (AdPositionBehavior[])a.clone();
        }
    }

    public static class MaxAdRecyclerViewHolder
    extends RecyclerView.ViewHolder {
        private final ViewGroup a;

        public MaxAdRecyclerViewHolder(View view) {
            super(view);
            this.a = (ViewGroup)view.findViewById(R.id.applovin_native_ad_view_container);
        }

        public ViewGroup getContainerView() {
            return this.a;
        }
    }

    private class a
    extends RecyclerView.AdapterDataObserver {
        private a() {
        }

        public void onChanged() {
            MaxRecyclerAdapter.this.notifyDataSetChanged();
        }

        public void onItemRangeChanged(int n2, int n3) {
            int n4 = MaxRecyclerAdapter.this.a.getAdjustedPosition(n2);
            int n5 = 1 + (MaxRecyclerAdapter.this.a.getAdjustedPosition(-1 + (n2 + n3)) - n4);
            MaxRecyclerAdapter.this.notifyItemRangeChanged(n4, n5);
        }

        public void onItemRangeInserted(int n2, int n3) {
            int n4 = MaxRecyclerAdapter.this.b.getItemCount();
            int n5 = n2 + n3;
            boolean bl = n5 >= n4;
            if (!(MaxRecyclerAdapter.this.h == AdPositionBehavior.FIXED || MaxRecyclerAdapter.this.h == AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND && bl)) {
                int n6 = MaxRecyclerAdapter.this.a.getAdjustedPosition(n2);
                for (int i2 = 0; i2 < n3; ++i2) {
                    MaxRecyclerAdapter.this.a.insertItem(n6);
                }
                MaxRecyclerAdapter.this.notifyItemRangeInserted(n6, n3);
                return;
            }
            MaxRecyclerAdapter.this.notifyDataSetChanged();
        }

        public void onItemRangeMoved(int n2, int n3, int n4) {
            MaxRecyclerAdapter.this.notifyDataSetChanged();
        }

        public void onItemRangeRemoved(int n2, int n3) {
            int n4 = MaxRecyclerAdapter.this.b.getItemCount();
            int n5 = n2 + n3;
            boolean bl = n5 >= n4;
            if (!(MaxRecyclerAdapter.this.h == AdPositionBehavior.FIXED || MaxRecyclerAdapter.this.h == AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND && bl)) {
                int n6 = MaxRecyclerAdapter.this.a.getAdjustedPosition(n2);
                int n7 = MaxRecyclerAdapter.this.a.getAdjustedCount(n4 + n3);
                for (int i2 = 0; i2 < n3; ++i2) {
                    MaxRecyclerAdapter.this.a.removeItem(n6);
                }
                int n8 = MaxRecyclerAdapter.this.a.getAdjustedCount(n4);
                int n9 = n7 - n8;
                Collection collection = MaxRecyclerAdapter.this.a.clearTrailingAds(n8 - 1);
                if (!collection.isEmpty()) {
                    n9 += collection.size();
                }
                int n10 = n6 - (n9 - n3);
                MaxRecyclerAdapter.this.notifyItemRangeRemoved(n10, n9);
                return;
            }
            MaxRecyclerAdapter.this.notifyDataSetChanged();
        }
    }

}

