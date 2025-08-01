/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.graphics.drawable.Drawable
 *  android.net.Uri
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.view.ViewTreeObserver
 *  android.view.ViewTreeObserver$OnPreDrawListener
 *  android.widget.Button
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.TextView
 *  java.lang.CharSequence
 *  java.lang.Deprecated
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.ref.WeakReference
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.mediation.nativeAds;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.applovin.impl.mediation.a.d;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.mediation.ads.b;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.w;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.R;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

public class MaxNativeAdView
extends FrameLayout {
    private final View a;
    private final TextView b;
    private final TextView c;
    private final TextView d;
    private final ImageView e;
    private final FrameLayout f;
    private final ViewGroup g;
    private final FrameLayout h;
    private final ViewGroup i;
    private final FrameLayout j;
    private final Button k;
    private b l;

    public MaxNativeAdView(MaxNativeAd maxNativeAd, Activity activity) {
        this(maxNativeAd, (String)null, activity);
    }

    /*
     * Enabled aggressive block sorting
     */
    public MaxNativeAdView(MaxNativeAd maxNativeAd, MaxNativeAdViewBinder maxNativeAdViewBinder, Context context) {
        View view;
        super(context);
        boolean bl = maxNativeAdViewBinder.templateType != null;
        MaxAdFormat maxAdFormat = maxNativeAd != null ? maxNativeAd.getFormat() : MaxAdFormat.NATIVE;
        if (maxNativeAdViewBinder.mainView != null) {
            view = maxNativeAdViewBinder.mainView;
        } else {
            int n2 = bl ? this.a(maxNativeAdViewBinder.templateType, maxAdFormat) : maxNativeAdViewBinder.layoutResourceId;
            view = LayoutInflater.from((Context)context).inflate(n2, (ViewGroup)this, false);
        }
        this.a = view;
        this.addView(this.a);
        this.b = (TextView)this.findViewById(maxNativeAdViewBinder.titleTextViewId);
        this.c = (TextView)this.findViewById(maxNativeAdViewBinder.advertiserTextViewId);
        this.d = (TextView)this.findViewById(maxNativeAdViewBinder.bodyTextViewId);
        this.e = (ImageView)this.findViewById(maxNativeAdViewBinder.iconImageViewId);
        this.f = (FrameLayout)this.findViewById(maxNativeAdViewBinder.iconContentViewId);
        this.g = (ViewGroup)this.findViewById(maxNativeAdViewBinder.optionsContentViewGroupId);
        this.h = (FrameLayout)this.findViewById(maxNativeAdViewBinder.optionsContentFrameLayoutId);
        this.i = (ViewGroup)this.findViewById(maxNativeAdViewBinder.mediaContentViewGroupId);
        this.j = (FrameLayout)this.findViewById(maxNativeAdViewBinder.mediaContentFrameLayoutId);
        this.k = (Button)this.findViewById(maxNativeAdViewBinder.callToActionButtonId);
        if (maxNativeAd != null) {
            this.a(maxNativeAd);
        }
    }

    @Deprecated
    public MaxNativeAdView(MaxNativeAd maxNativeAd, String string2, Activity activity) {
        this(maxNativeAd, string2, activity.getApplicationContext());
    }

    public MaxNativeAdView(MaxNativeAd maxNativeAd, String string2, Context context) {
        this(maxNativeAd, new MaxNativeAdViewBinder.Builder(-1).setTemplateType(string2).setTitleTextViewId(R.id.native_title_text_view).setAdvertiserTextViewId(R.id.native_advertiser_text_view).setBodyTextViewId(R.id.native_body_text_view).setIconImageViewId(R.id.native_icon_image_view).setIconContentViewId(R.id.native_icon_view).setOptionsContentViewGroupId(R.id.options_view).setOptionsContentFrameLayoutId(R.id.options_view).setMediaContentViewGroupId(R.id.native_media_content_view).setMediaContentFrameLayoutId(R.id.native_media_content_view).setCallToActionButtonId(R.id.native_cta_button).build(), context);
    }

    public MaxNativeAdView(MaxNativeAdViewBinder maxNativeAdViewBinder, Context context) {
        this(null, maxNativeAdViewBinder, context);
    }

    public MaxNativeAdView(String string2, Context context) {
        this(null, string2, context);
    }

    private int a(String string2, MaxAdFormat maxAdFormat) {
        if (maxAdFormat == MaxAdFormat.NATIVE) {
            if ("small_template_1".equalsIgnoreCase(string2)) {
                return R.layout.max_native_ad_small_template_1;
            }
            if ("medium_template_1".equalsIgnoreCase(string2)) {
                return R.layout.max_native_ad_medium_template_1;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Attempting to render MAX native ad with invalid format: ");
            stringBuilder.append(string2);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        if (maxAdFormat == MaxAdFormat.BANNER) {
            if ("vertical_banner_template".equals((Object)string2)) {
                return R.layout.max_native_ad_vertical_banner_view;
            }
            if (!"media_banner_template".equals((Object)string2) && !"no_body_banner_template".equals((Object)string2)) {
                if ("vertical_media_banner_template".equals((Object)string2)) {
                    return R.layout.max_native_ad_vertical_media_banner_view;
                }
                return R.layout.max_native_ad_banner_view;
            }
            return R.layout.max_native_ad_media_banner_view;
        }
        if (maxAdFormat == MaxAdFormat.LEADER) {
            if ("vertical_leader_template".equals((Object)string2)) {
                return R.layout.max_native_ad_vertical_leader_view;
            }
            return R.layout.max_native_ad_leader_view;
        }
        if (maxAdFormat == MaxAdFormat.MREC) {
            return R.layout.max_native_ad_mrec_view;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unsupported ad format: ");
        stringBuilder.append((Object)maxAdFormat);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    private void a() {
        ViewGroup viewGroup = (ViewGroup)this.findViewById(R.id.inner_parent_layout);
        if (viewGroup == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = this.getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return;
        }
        viewTreeObserver.addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener(new WeakReference((Object)viewTreeObserver), viewGroup){
            final /* synthetic */ WeakReference a;
            final /* synthetic */ ViewGroup b;
            {
                this.a = weakReference;
                this.b = viewGroup;
            }

            public boolean onPreDraw() {
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver)this.a.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener)this);
                } else {
                    n n2 = AppLovinSdk.getInstance((Context)MaxNativeAdView.this.getContext()).coreSdk;
                    if (w.a()) {
                        n2.A().d("MaxNativeAdView", "Failed to remove onPreDrawListener since the view tree observer is not alive.");
                    }
                }
                this.a.clear();
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams)this.b.getLayoutParams();
                layoutParams.height = ((View)this.b.getParent()).getWidth();
                this.b.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
                return true;
            }
        });
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private void a(MaxNativeAd var1_1) {
        block18 : {
            block19 : {
                block20 : {
                    this.b.setText((CharSequence)var1_1.getTitle());
                    if (this.c != null) {
                        if (StringUtils.isValidString(var1_1.getAdvertiser())) {
                            this.c.setText((CharSequence)var1_1.getAdvertiser());
                        } else {
                            this.c.setVisibility(8);
                        }
                    }
                    if (this.d != null) {
                        if (StringUtils.isValidString(var1_1.getBody())) {
                            this.d.setText((CharSequence)var1_1.getBody());
                        } else {
                            this.d.setVisibility(4);
                        }
                    }
                    if (this.k != null) {
                        if (StringUtils.isValidString(var1_1.getCallToAction())) {
                            this.k.setText((CharSequence)var1_1.getCallToAction());
                        } else {
                            this.k.setVisibility(4);
                        }
                    }
                    var2_2 = var1_1.getIcon();
                    var3_3 = var1_1.getIconView();
                    if (this.f == null) break block18;
                    if (var2_2 == null || this.e == null) break block19;
                    if (var2_2.getDrawable() == null) break block20;
                    this.e.setImageDrawable(var2_2.getDrawable());
                    break block18;
                }
                if (var2_2.getUri() == null || !StringUtils.isValidString(var2_2.getUri().toString())) ** GOTO lbl-1000
                this.e.setImageURI(var2_2.getUri());
                break block18;
            }
            if (var3_3 != null) {
                var3_3.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
                this.f.removeAllViews();
                this.f.addView(var3_3);
            } else lbl-1000: // 2 sources:
            {
                this.f.setVisibility(8);
            }
        }
        var4_4 = var1_1.getOptionsView();
        if (this.h != null && var4_4 != null) {
            var4_4.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
            this.h.addView(var4_4);
        } else {
            var5_5 = this.h;
            if (var5_5 != null) {
                var5_5.setVisibility(8);
            }
        }
        var6_6 = var1_1.getMediaView();
        if (this.j != null) {
            if (var6_6 != null) {
                var6_6.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
                this.j.addView(var6_6);
            } else if (var1_1.getFormat() == MaxAdFormat.LEADER) {
                this.j.setVisibility(8);
            }
        }
        this.a();
        this.postDelayed(new Runnable(){

            public void run() {
                MaxNativeAdView.this.setSelected(true);
            }
        }, 2000L);
    }

    private void b(MaxNativeAd maxNativeAd) {
        if (this.b != null) {
            if (StringUtils.isValidString(maxNativeAd.getTitle())) {
                this.b.setText((CharSequence)maxNativeAd.getTitle());
            } else {
                this.b.setText(null);
            }
        }
        String string2 = maxNativeAd.getBody();
        if (this.d != null) {
            if (StringUtils.isValidString(string2)) {
                this.d.setText((CharSequence)string2);
            } else {
                this.d.setText(null);
            }
        }
        String string3 = maxNativeAd.getAdvertiser();
        if (this.c != null) {
            if (StringUtils.isValidString(string3)) {
                this.c.setText((CharSequence)string3);
            } else {
                this.c.setText(null);
            }
        }
        String string4 = maxNativeAd.getCallToAction();
        if (this.k != null) {
            if (StringUtils.isValidString(string4)) {
                this.k.setText((CharSequence)string4);
            } else {
                this.k.setText(null);
            }
        }
        MaxNativeAd.MaxNativeAdImage maxNativeAdImage = maxNativeAd.getIcon();
        ImageView imageView = this.e;
        if (imageView != null) {
            if (maxNativeAdImage != null) {
                if (maxNativeAdImage.getDrawable() != null) {
                    this.e.setImageDrawable(maxNativeAdImage.getDrawable());
                } else if (maxNativeAdImage.getUri() != null) {
                    this.e.setImageURI(maxNativeAdImage.getUri());
                } else {
                    this.e.setImageDrawable(null);
                }
            } else {
                imageView.setImageDrawable(null);
            }
        }
        View view = maxNativeAd.getMediaView();
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            if (view != null) {
                ViewParent viewParent = view.getParent();
                if (viewParent != null) {
                    ((ViewGroup)viewParent).removeAllViews();
                }
                view.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
                this.i.addView(view);
            }
        }
        View view2 = maxNativeAd.getOptionsView();
        ViewGroup viewGroup2 = this.g;
        if (viewGroup2 != null) {
            viewGroup2.removeAllViews();
            if (view2 != null) {
                ViewParent viewParent = view2.getParent();
                if (viewParent != null) {
                    ((ViewGroup)viewParent).removeAllViews();
                }
                view2.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
                this.g.addView(view2);
            }
        }
    }

    public b getAdViewTracker() {
        return this.l;
    }

    public TextView getAdvertiserTextView() {
        return this.c;
    }

    public TextView getBodyTextView() {
        return this.d;
    }

    public Button getCallToActionButton() {
        return this.k;
    }

    @Deprecated
    public FrameLayout getIconContentView() {
        return this.f;
    }

    public ImageView getIconImageView() {
        return this.e;
    }

    public View getMainView() {
        return this.a;
    }

    @Deprecated
    public FrameLayout getMediaContentView() {
        return this.j;
    }

    public ViewGroup getMediaContentViewGroup() {
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            return viewGroup;
        }
        return this.j;
    }

    @Deprecated
    public FrameLayout getOptionsContentView() {
        return this.h;
    }

    public ViewGroup getOptionsContentViewGroup() {
        ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            return viewGroup;
        }
        return this.h;
    }

    public TextView getTitleTextView() {
        return this.b;
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        b b2 = this.l;
        if (b2 != null) {
            b2.b();
        }
        if (!this.isHardwareAccelerated() && w.a()) {
            w.h("MaxNativeAdView", "Attached to non-hardware accelerated window: some native ad views require hardware accelerated Activities to render properly.");
        }
    }

    public void recycle() {
        View view;
        b b2 = this.l;
        if (b2 != null) {
            b2.a();
            this.l = null;
        }
        if ((view = this.a) != null && view.getParent() != this) {
            ViewGroup viewGroup = (ViewGroup)this.a.getParent();
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                this.removeView((View)viewGroup);
            }
            this.addView(this.a);
        }
    }

    public void render(d d2, a.a a2, n n2) {
        this.recycle();
        if (!d2.y().get() || !d2.x().get()) {
            this.l = new b(d2, a2, n2);
        }
        MaxNativeAd maxNativeAd = d2.getNativeAd();
        if (StringUtils.isValidString(d2.v())) {
            this.a(maxNativeAd);
            return;
        }
        this.b(maxNativeAd);
    }

}

