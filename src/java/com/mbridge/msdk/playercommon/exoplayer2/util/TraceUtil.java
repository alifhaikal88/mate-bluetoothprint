/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Trace
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.os.Trace;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

public final class TraceUtil {
    private TraceUtil() {
    }

    public static void beginSection(String string) {
        if (Util.SDK_INT >= 18) {
            TraceUtil.beginSectionV18(string);
        }
    }

    private static void beginSectionV18(String string) {
        Trace.beginSection((String)string);
    }

    public static void endSection() {
        if (Util.SDK_INT >= 18) {
            TraceUtil.endSectionV18();
        }
    }

    private static void endSectionV18() {
        Trace.endSection();
    }
}

