/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.mediation.nativeAds;

import android.view.View;

public class MaxNativeAdViewBinder {
    protected final int advertiserTextViewId;
    protected final int bodyTextViewId;
    protected final int callToActionButtonId;
    protected final int iconContentViewId;
    protected final int iconImageViewId;
    protected final int layoutResourceId;
    protected final View mainView;
    protected final int mediaContentFrameLayoutId;
    protected final int mediaContentViewGroupId;
    protected final int optionsContentFrameLayoutId;
    protected final int optionsContentViewGroupId;
    protected final int starRatingContentViewGroupId;
    protected final String templateType;
    protected final int titleTextViewId;

    private MaxNativeAdViewBinder(View view, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, int n11, int n12, String string2) {
        this.mainView = view;
        this.layoutResourceId = n;
        this.titleTextViewId = n2;
        this.advertiserTextViewId = n3;
        this.bodyTextViewId = n4;
        this.iconImageViewId = n5;
        this.iconContentViewId = n6;
        this.starRatingContentViewGroupId = n7;
        this.optionsContentViewGroupId = n8;
        this.optionsContentFrameLayoutId = n9;
        this.mediaContentViewGroupId = n10;
        this.mediaContentFrameLayoutId = n11;
        this.callToActionButtonId = n12;
        this.templateType = string2;
    }

    public static class Builder {
        private final View a;
        private final int b;
        private int c = -1;
        private int d = -1;
        private int e = -1;
        private int f = -1;
        private int g = -1;
        private int h = -1;
        private int i = -1;
        private int j = -1;
        private int k = -1;
        private int l = -1;
        private int m = -1;
        private String n;

        public Builder(int n) {
            this(n, null);
        }

        private Builder(int n, View view) {
            this.b = n;
            this.a = view;
        }

        public Builder(View view) {
            this(-1, view);
        }

        public MaxNativeAdViewBinder build() {
            MaxNativeAdViewBinder maxNativeAdViewBinder = new MaxNativeAdViewBinder(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.j, this.h, this.i, this.k, this.l, this.m, this.n);
            return maxNativeAdViewBinder;
        }

        public Builder setAdvertiserTextViewId(int n) {
            this.d = n;
            return this;
        }

        public Builder setBodyTextViewId(int n) {
            this.e = n;
            return this;
        }

        public Builder setCallToActionButtonId(int n) {
            this.m = n;
            return this;
        }

        @Deprecated
        protected Builder setIconContentViewId(int n) {
            this.g = n;
            return this;
        }

        public Builder setIconImageViewId(int n) {
            this.f = n;
            return this;
        }

        @Deprecated
        protected Builder setMediaContentFrameLayoutId(int n) {
            this.l = n;
            return this;
        }

        public Builder setMediaContentViewGroupId(int n) {
            this.k = n;
            return this;
        }

        @Deprecated
        protected Builder setOptionsContentFrameLayoutId(int n) {
            this.i = n;
            return this;
        }

        public Builder setOptionsContentViewGroupId(int n) {
            this.h = n;
            return this;
        }

        public Builder setStarRatingContentViewGroupId(int n) {
            this.j = n;
            return this;
        }

        protected Builder setTemplateType(String string2) {
            this.n = string2;
            return this;
        }

        public Builder setTitleTextViewId(int n) {
            this.c = n;
            return this;
        }
    }

}

