/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.banners.view;

import android.view.ViewGroup;
import android.widget.RelativeLayout;

public final class BannerPosition
extends Enum<BannerPosition> {
    private static final /* synthetic */ BannerPosition[] $VALUES;
    public static final /* enum */ BannerPosition BOTTOM_CENTER;
    public static final /* enum */ BannerPosition BOTTOM_LEFT;
    public static final /* enum */ BannerPosition BOTTOM_RIGHT;
    public static final /* enum */ BannerPosition CENTER;
    public static final /* enum */ BannerPosition NONE;
    public static final /* enum */ BannerPosition TOP_CENTER;
    public static final /* enum */ BannerPosition TOP_LEFT;
    public static final /* enum */ BannerPosition TOP_RIGHT;
    private int _gravity;
    private final int[] _rules;

    static {
        BannerPosition bannerPosition;
        BannerPosition bannerPosition2;
        BannerPosition bannerPosition3;
        BannerPosition bannerPosition4;
        BannerPosition bannerPosition5;
        BannerPosition bannerPosition6;
        BannerPosition bannerPosition7;
        BannerPosition bannerPosition8;
        TOP_LEFT = bannerPosition2 = new BannerPosition(new int[]{10, 9}, 51);
        TOP_CENTER = bannerPosition4 = new BannerPosition(new int[]{10, 14}, 49);
        TOP_RIGHT = bannerPosition8 = new BannerPosition(new int[]{10, 11}, 53);
        BOTTOM_LEFT = bannerPosition3 = new BannerPosition(new int[]{12, 9}, 83);
        BOTTOM_CENTER = bannerPosition5 = new BannerPosition(new int[]{12, 14}, 81);
        BOTTOM_RIGHT = bannerPosition7 = new BannerPosition(new int[]{12, 11}, 85);
        CENTER = bannerPosition = new BannerPosition(new int[]{13}, 17);
        NONE = bannerPosition6 = new BannerPosition(new int[0], 0);
        $VALUES = new BannerPosition[]{bannerPosition2, bannerPosition4, bannerPosition8, bannerPosition3, bannerPosition5, bannerPosition7, bannerPosition, bannerPosition6};
    }

    private BannerPosition(int[] arrn, int n2) {
        this._rules = arrn;
        this._gravity = n2;
    }

    public static BannerPosition fromString(String string) {
        if (string != null && !string.equals((Object)"none")) {
            if (string.equals((Object)"topleft")) {
                return TOP_LEFT;
            }
            if (string.equals((Object)"topright")) {
                return TOP_RIGHT;
            }
            if (string.equals((Object)"topcenter")) {
                return TOP_CENTER;
            }
            if (string.equals((Object)"bottomleft")) {
                return BOTTOM_LEFT;
            }
            if (string.equals((Object)"bottomright")) {
                return BOTTOM_RIGHT;
            }
            if (string.equals((Object)"bottomcenter")) {
                return BOTTOM_CENTER;
            }
            if (string.equals((Object)"center")) {
                return CENTER;
            }
            return NONE;
        }
        return NONE;
    }

    public static BannerPosition valueOf(String string) {
        return (BannerPosition)Enum.valueOf(BannerPosition.class, (String)string);
    }

    public static BannerPosition[] values() {
        return (BannerPosition[])$VALUES.clone();
    }

    public ViewGroup.LayoutParams addLayoutRules(RelativeLayout.LayoutParams layoutParams) {
        int[] arrn = this._rules;
        int n = arrn.length;
        for (int i = 0; i < n; ++i) {
            layoutParams.addRule(arrn[i]);
        }
        return layoutParams;
    }

    public int getGravity() {
        return this._gravity;
    }
}

