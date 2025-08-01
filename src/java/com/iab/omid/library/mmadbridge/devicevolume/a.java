/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.iab.omid.library.mmadbridge.devicevolume;

public class a {
    public float a(int n, int n2) {
        if (n2 > 0 && n > 0) {
            float f2 = (float)n / (float)n2;
            if (f2 > 1.0f) {
                f2 = 1.0f;
            }
            return f2;
        }
        return 0.0f;
    }
}

