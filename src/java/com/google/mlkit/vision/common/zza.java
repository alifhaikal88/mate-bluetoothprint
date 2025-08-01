/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.google.mlkit.vision.common;

import com.google.mlkit.vision.common.PointF3D;

final class zza
extends PointF3D {
    private final float zza;
    private final float zzb;
    private final float zzc;

    zza(float f2, float f3, float f4) {
        this.zza = f2;
        this.zzb = f3;
        this.zzc = f4;
    }

    public final boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof PointF3D) {
            PointF3D pointF3D = (PointF3D)object;
            if (Float.floatToIntBits((float)this.zza) == Float.floatToIntBits((float)pointF3D.getX()) && Float.floatToIntBits((float)this.zzb) == Float.floatToIntBits((float)pointF3D.getY()) && Float.floatToIntBits((float)this.zzc) == Float.floatToIntBits((float)pointF3D.getZ())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final float getX() {
        return this.zza;
    }

    @Override
    public final float getY() {
        return this.zzb;
    }

    @Override
    public final float getZ() {
        return this.zzc;
    }

    public final int hashCode() {
        int n2 = 1000003 ^ Float.floatToIntBits((float)this.zza);
        int n3 = Float.floatToIntBits((float)this.zzb) ^ n2 * 1000003;
        return Float.floatToIntBits((float)this.zzc) ^ n3 * 1000003;
    }

    public final String toString() {
        float f2 = this.zza;
        float f3 = this.zzb;
        float f4 = this.zzc;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PointF3D{x=");
        stringBuilder.append(f2);
        stringBuilder.append(", y=");
        stringBuilder.append(f3);
        stringBuilder.append(", z=");
        stringBuilder.append(f4);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}

