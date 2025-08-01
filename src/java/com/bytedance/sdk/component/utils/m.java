/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Environment
 *  android.os.StatFs
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.component.utils;

import android.os.Environment;
import android.os.StatFs;

public class m {
    public static long a() {
        int n2;
        long l2;
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            l2 = statFs.getBlockSize();
            n2 = statFs.getAvailableBlocks();
        }
        catch (Throwable throwable) {
            return 0L;
        }
        return l2 * (long)n2;
    }
}

