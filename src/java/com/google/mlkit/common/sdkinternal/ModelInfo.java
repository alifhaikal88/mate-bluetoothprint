/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.google.mlkit.common.sdkinternal.ModelType
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.mlkit.common.sdkinternal;

import android.net.Uri;
import com.google.mlkit.common.sdkinternal.ModelType;

public class ModelInfo {
    private final String zza;
    private final Uri zzb;
    private final String zzc;
    private final ModelType zzd;

    public ModelInfo(String string, Uri uri, String string2, ModelType modelType) {
        this.zza = string;
        this.zzb = uri;
        this.zzc = string2;
        this.zzd = modelType;
    }

    public String getModelHash() {
        return this.zzc;
    }

    public String getModelNameForPersist() {
        return this.zza;
    }

    public ModelType getModelType() {
        return this.zzd;
    }

    public Uri getModelUri() {
        return this.zzb;
    }
}

