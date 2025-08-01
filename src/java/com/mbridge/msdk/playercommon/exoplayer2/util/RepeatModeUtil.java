/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.annotation.Annotation
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import java.lang.annotation.Annotation;

public final class RepeatModeUtil {
    public static final int REPEAT_TOGGLE_MODE_ALL = 2;
    public static final int REPEAT_TOGGLE_MODE_NONE = 0;
    public static final int REPEAT_TOGGLE_MODE_ONE = 1;

    private RepeatModeUtil() {
    }

    public static int getNextRepeatMode(int n2, int n3) {
        for (int i2 = 1; i2 <= 2; ++i2) {
            int n4 = (n2 + i2) % 3;
            if (!RepeatModeUtil.isRepeatModeEnabled(n4, n3)) continue;
            return n4;
        }
        return n2;
    }

    public static boolean isRepeatModeEnabled(int n2, int n3) {
        int n4 = 1;
        if (n2 != 0) {
            if (n2 != n4) {
                if (n2 != 2) {
                    return false;
                }
                if ((n3 & 2) != 0) {
                    return n4;
                }
                return false;
            }
            if ((n3 & 1) != 0) {
                return n4;
            }
            n4 = 0;
        }
        return n4;
    }

    public static @interface RepeatToggleModes {
    }

}

