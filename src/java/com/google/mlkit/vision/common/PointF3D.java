/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.google.mlkit.vision.common;

import com.google.mlkit.vision.common.zza;

public abstract class PointF3D {
    public static PointF3D from(float f2, float f3, float f4) {
        return new zza(f2, f3, f4);
    }

    public abstract float getX();

    public abstract float getY();

    public abstract float getZ();
}

