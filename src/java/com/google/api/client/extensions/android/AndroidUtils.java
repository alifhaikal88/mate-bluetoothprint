/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  com.google.api.client.util.Preconditions
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.client.extensions.android;

import android.os.Build;
import com.google.api.client.util.Preconditions;

public class AndroidUtils {
    private AndroidUtils() {
    }

    public static void checkMinimumSdkLevel(int n2) {
        boolean bl = AndroidUtils.isMinimumSdkLevel(n2);
        Object[] arrobject = new Object[]{Build.VERSION.SDK_INT, n2};
        Preconditions.checkArgument((boolean)bl, (String)"running on Android SDK level %s but requires minimum %s", (Object[])arrobject);
    }

    public static boolean isMinimumSdkLevel(int n2) {
        return Build.VERSION.SDK_INT >= n2;
    }
}

