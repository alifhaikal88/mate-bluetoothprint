/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.scar.adapter.common.scarads;

public final class UnityAdFormat
extends Enum<UnityAdFormat> {
    private static final /* synthetic */ UnityAdFormat[] $VALUES;
    public static final /* enum */ UnityAdFormat BANNER;
    public static final /* enum */ UnityAdFormat INTERSTITIAL;
    public static final /* enum */ UnityAdFormat REWARDED;

    static {
        UnityAdFormat unityAdFormat;
        UnityAdFormat unityAdFormat2;
        UnityAdFormat unityAdFormat3;
        INTERSTITIAL = unityAdFormat = new UnityAdFormat();
        REWARDED = unityAdFormat3 = new UnityAdFormat();
        BANNER = unityAdFormat2 = new UnityAdFormat();
        $VALUES = new UnityAdFormat[]{unityAdFormat, unityAdFormat3, unityAdFormat2};
    }

    public static UnityAdFormat valueOf(String string) {
        return (UnityAdFormat)Enum.valueOf(UnityAdFormat.class, (String)string);
    }

    public static UnityAdFormat[] values() {
        return (UnityAdFormat[])$VALUES.clone();
    }
}

