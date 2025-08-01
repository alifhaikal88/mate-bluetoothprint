/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.mlkit.common.model.RemoteModelSource
 *  com.google.mlkit.common.model.zza
 *  com.google.mlkit.common.sdkinternal.ModelType
 *  com.google.mlkit.common.sdkinternal.model.BaseModel
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.mlkit.common.model;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.model.RemoteModelSource;
import com.google.mlkit.common.model.zza;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.BaseModel;

public final class CustomRemoteModel
extends RemoteModel {
    private final RemoteModelSource zzb;

    /* synthetic */ CustomRemoteModel(RemoteModelSource remoteModelSource, zza zza2) {
        String string = TextUtils.isEmpty((CharSequence)remoteModelSource.zza()) ? "no_model_name" : remoteModelSource.zza();
        super(string, null, ModelType.CUSTOM);
        this.zzb = remoteModelSource;
    }

    public RemoteModelSource getRemoteModelSource() {
        return this.zzb;
    }

    public static class Builder {
        private final RemoteModelSource zza;

        public Builder(RemoteModelSource remoteModelSource) {
            Preconditions.checkNotNull((Object)remoteModelSource);
            this.zza = remoteModelSource;
        }

        public CustomRemoteModel build() {
            return new CustomRemoteModel(this.zza, null);
        }
    }

}

