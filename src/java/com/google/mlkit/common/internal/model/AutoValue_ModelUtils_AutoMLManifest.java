/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.mlkit.common.internal.model.ModelUtils
 *  com.google.mlkit.common.internal.model.ModelUtils$AutoMLManifest
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Objects
 */
package com.google.mlkit.common.internal.model;

import com.google.mlkit.common.internal.model.ModelUtils;
import java.util.Objects;

final class AutoValue_ModelUtils_AutoMLManifest
extends ModelUtils.AutoMLManifest {
    private final String zza;
    private final String zzb;
    private final String zzc;

    AutoValue_ModelUtils_AutoMLManifest(String string, String string2, String string3) {
        Objects.requireNonNull((Object)string, (String)"Null modelType");
        this.zza = string;
        Objects.requireNonNull((Object)string2, (String)"Null modelFile");
        this.zzb = string2;
        Objects.requireNonNull((Object)string3, (String)"Null labelsFile");
        this.zzc = string3;
    }

    public final boolean equals(Object object) {
        ModelUtils.AutoMLManifest autoMLManifest;
        if (object == this) {
            return true;
        }
        return object instanceof ModelUtils.AutoMLManifest && this.zza.equals((Object)(autoMLManifest = (ModelUtils.AutoMLManifest)object).getModelType()) && this.zzb.equals((Object)autoMLManifest.getModelFile()) && this.zzc.equals((Object)autoMLManifest.getLabelsFile());
    }

    public String getLabelsFile() {
        return this.zzc;
    }

    public String getModelFile() {
        return this.zzb;
    }

    public String getModelType() {
        return this.zza;
    }

    public final int hashCode() {
        int n2 = 1000003 ^ this.zza.hashCode();
        int n3 = this.zzb.hashCode() ^ n2 * 1000003;
        return this.zzc.hashCode() ^ n3 * 1000003;
    }

    public final String toString() {
        String string = this.zza;
        String string2 = this.zzb;
        String string3 = this.zzc;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AutoMLManifest{modelType=");
        stringBuilder.append(string);
        stringBuilder.append(", modelFile=");
        stringBuilder.append(string2);
        stringBuilder.append(", labelsFile=");
        stringBuilder.append(string3);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}

