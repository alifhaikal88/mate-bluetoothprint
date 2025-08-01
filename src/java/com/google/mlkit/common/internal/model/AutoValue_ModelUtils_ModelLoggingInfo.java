/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.mlkit.common.internal.model.ModelUtils
 *  com.google.mlkit.common.internal.model.ModelUtils$ModelLoggingInfo
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.google.mlkit.common.internal.model;

import com.google.mlkit.common.internal.model.ModelUtils;

final class AutoValue_ModelUtils_ModelLoggingInfo
extends ModelUtils.ModelLoggingInfo {
    private final long zza;
    private final String zzb;
    private final boolean zzc;

    AutoValue_ModelUtils_ModelLoggingInfo(long l2, String string, boolean bl) {
        this.zza = l2;
        this.zzb = string;
        this.zzc = bl;
    }

    public final boolean equals(Object object) {
        ModelUtils.ModelLoggingInfo modelLoggingInfo;
        if (object == this) {
            return true;
        }
        return object instanceof ModelUtils.ModelLoggingInfo && this.zza == (modelLoggingInfo = (ModelUtils.ModelLoggingInfo)object).getSize() && this.zzb.equals((Object)modelLoggingInfo.getHash()) && this.zzc == modelLoggingInfo.isManifestModel();
    }

    public String getHash() {
        return this.zzb;
    }

    public long getSize() {
        return this.zza;
    }

    public final int hashCode() {
        long l2 = this.zza;
        long l3 = l2 ^ l2 >>> 32;
        int n2 = this.zzb.hashCode() ^ 1000003 * (1000003 ^ (int)l3);
        int n3 = true != this.zzc ? 1237 : 1231;
        return n3 ^ n2 * 1000003;
    }

    public boolean isManifestModel() {
        return this.zzc;
    }

    public final String toString() {
        long l2 = this.zza;
        String string = this.zzb;
        boolean bl = this.zzc;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ModelLoggingInfo{size=");
        stringBuilder.append(l2);
        stringBuilder.append(", hash=");
        stringBuilder.append(string);
        stringBuilder.append(", manifestModel=");
        stringBuilder.append(bl);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}

