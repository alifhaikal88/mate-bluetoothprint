/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.banners;

public final class BannerErrorCode
extends Enum<BannerErrorCode> {
    private static final /* synthetic */ BannerErrorCode[] $VALUES;
    public static final /* enum */ BannerErrorCode NATIVE_ERROR;
    public static final /* enum */ BannerErrorCode NO_FILL;
    public static final /* enum */ BannerErrorCode UNKNOWN;
    public static final /* enum */ BannerErrorCode WEBVIEW_ERROR;

    static {
        BannerErrorCode bannerErrorCode;
        BannerErrorCode bannerErrorCode2;
        BannerErrorCode bannerErrorCode3;
        BannerErrorCode bannerErrorCode4;
        UNKNOWN = bannerErrorCode2 = new BannerErrorCode();
        NATIVE_ERROR = bannerErrorCode = new BannerErrorCode();
        WEBVIEW_ERROR = bannerErrorCode4 = new BannerErrorCode();
        NO_FILL = bannerErrorCode3 = new BannerErrorCode();
        $VALUES = new BannerErrorCode[]{bannerErrorCode2, bannerErrorCode, bannerErrorCode4, bannerErrorCode3};
    }

    public static BannerErrorCode valueOf(String string2) {
        return (BannerErrorCode)Enum.valueOf(BannerErrorCode.class, (String)string2);
    }

    public static BannerErrorCode[] values() {
        return (BannerErrorCode[])$VALUES.clone();
    }
}

