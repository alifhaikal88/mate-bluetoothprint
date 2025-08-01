/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.common.internal.Objects
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.mlkit.nl.languageid.zza
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.Executor
 */
package com.google.mlkit.nl.languageid;

import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.nl.languageid.zza;
import java.util.concurrent.Executor;

public class LanguageIdentificationOptions {
    public static final LanguageIdentificationOptions zza = new Builder().build();
    private final Float zzb;
    private final Executor zzc;

    /* synthetic */ LanguageIdentificationOptions(Float f2, Executor executor, zza zza2) {
        this.zzb = f2;
        this.zzc = executor;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof LanguageIdentificationOptions)) {
            return false;
        }
        LanguageIdentificationOptions languageIdentificationOptions = (LanguageIdentificationOptions)object;
        return Objects.equal((Object)languageIdentificationOptions.zzb, (Object)this.zzb) && Objects.equal((Object)languageIdentificationOptions.zzc, (Object)this.zzc);
    }

    public Float getConfidenceThreshold() {
        return this.zzb;
    }

    public Executor getExecutor() {
        return this.zzc;
    }

    public int hashCode() {
        Object[] arrobject = new Object[]{this.zzb, this.zzc};
        return Objects.hashCode((Object[])arrobject);
    }

    public static class Builder {
        private Float zza;
        private Executor zzb;

        public LanguageIdentificationOptions build() {
            return new LanguageIdentificationOptions(this.zza, this.zzb, null);
        }

        public Builder setConfidenceThreshold(float f2) {
            boolean bl = f2 >= 0.0f && f2 <= 1.0f;
            Object[] arrobject = new Object[1];
            Float f3 = Float.valueOf((float)f2);
            arrobject[0] = f3;
            Preconditions.checkArgument((boolean)bl, (String)"Threshold value %f should be between 0 and 1", (Object[])arrobject);
            this.zza = f3;
            return this;
        }

        public Builder setExecutor(Executor executor) {
            boolean bl = executor != null;
            Preconditions.checkArgument((boolean)bl, (Object)"Custom executor should not be null");
            this.zzb = executor;
            return this;
        }
    }

}

