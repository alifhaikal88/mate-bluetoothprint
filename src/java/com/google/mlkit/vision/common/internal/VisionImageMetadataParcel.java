/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Matrix
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable
 *  com.google.android.gms.common.internal.safeparcel.SafeParcelWriter
 *  com.google.mlkit.vision.common.internal.ImageUtils
 *  com.google.mlkit.vision.common.internal.zzg
 */
package com.google.mlkit.vision.common.internal;

import android.graphics.Matrix;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.mlkit.vision.common.internal.ImageUtils;
import com.google.mlkit.vision.common.internal.zzg;

public class VisionImageMetadataParcel
extends AbstractSafeParcelable {
    public static final Parcelable.Creator<VisionImageMetadataParcel> CREATOR = new zzg();
    public final int height;
    public final int rotation;
    public final long timestampMillis;
    public final int width;
    public final int zza;

    public VisionImageMetadataParcel(int n2, int n3, int n4, long l2, int n5) {
        this.width = n2;
        this.height = n3;
        this.zza = n4;
        this.timestampMillis = l2;
        this.rotation = n5;
    }

    public Matrix getUprightRotationMatrix() {
        return ImageUtils.getInstance().getUprightRotationMatrix(this.width, this.height, this.rotation);
    }

    public final void writeToParcel(Parcel parcel, int n2) {
        int n3 = SafeParcelWriter.beginObjectHeader((Parcel)parcel);
        SafeParcelWriter.writeInt((Parcel)parcel, (int)1, (int)this.width);
        SafeParcelWriter.writeInt((Parcel)parcel, (int)2, (int)this.height);
        SafeParcelWriter.writeInt((Parcel)parcel, (int)3, (int)this.zza);
        SafeParcelWriter.writeLong((Parcel)parcel, (int)4, (long)this.timestampMillis);
        SafeParcelWriter.writeInt((Parcel)parcel, (int)5, (int)this.rotation);
        SafeParcelWriter.finishObjectHeader((Parcel)parcel, (int)n3);
    }
}

