/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.api.nativeAd;

import android.view.View;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;

public interface PAGNativeAdData {
    public View getAdChoicesView();

    public View getAdLogoView();

    public String getButtonText();

    public String getDescription();

    public PAGImageItem getIcon();

    public PAGNativeMediaType getMediaType();

    public PAGMediaView getMediaView();

    public String getTitle();

    public static final class PAGNativeMediaType
    extends Enum<PAGNativeMediaType> {
        public static final /* enum */ PAGNativeMediaType PAGNativeMediaTypeImage;
        public static final /* enum */ PAGNativeMediaType PAGNativeMediaTypeVideo;
        private static final /* synthetic */ PAGNativeMediaType[] a;

        static {
            PAGNativeMediaType pAGNativeMediaType;
            PAGNativeMediaType pAGNativeMediaType2;
            PAGNativeMediaTypeImage = pAGNativeMediaType2 = new PAGNativeMediaType();
            PAGNativeMediaTypeVideo = pAGNativeMediaType = new PAGNativeMediaType();
            a = new PAGNativeMediaType[]{pAGNativeMediaType2, pAGNativeMediaType};
        }

        public static PAGNativeMediaType valueOf(String string) {
            return (PAGNativeMediaType)Enum.valueOf(PAGNativeMediaType.class, (String)string);
        }

        public static PAGNativeMediaType[] values() {
            return (PAGNativeMediaType[])a.clone();
        }
    }

}

