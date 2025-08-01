/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.internal.mlkit_language_id_common.zze
 *  com.google.android.gms.internal.mlkit_language_id_common.zzf
 *  com.google.android.gms.internal.mlkit_language_id_common.zzg
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 */
package com.google.mlkit.nl.languageid;

import com.google.android.gms.internal.mlkit_language_id_common.zze;
import com.google.android.gms.internal.mlkit_language_id_common.zzf;
import com.google.android.gms.internal.mlkit_language_id_common.zzg;
import java.util.Arrays;

public final class IdentifiedLanguage {
    private final String zza;
    private final float zzb;

    public IdentifiedLanguage(String string, float f2) {
        this.zza = string;
        this.zzb = f2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof IdentifiedLanguage)) {
            return false;
        }
        IdentifiedLanguage identifiedLanguage = (IdentifiedLanguage)object;
        return Float.compare((float)identifiedLanguage.zzb, (float)this.zzb) == 0 && zzg.zza((Object)this.zza, (Object)identifiedLanguage.zza);
    }

    public float getConfidence() {
        return this.zzb;
    }

    public String getLanguageTag() {
        return this.zza;
    }

    public int hashCode() {
        Object[] arrobject = new Object[]{this.zza, Float.valueOf((float)this.zzb)};
        return Arrays.hashCode((Object[])arrobject);
    }

    public String toString() {
        zze zze2 = zzf.zza((Object)this);
        zze2.zzb("languageTag", (Object)this.zza);
        zze2.zza("confidence", this.zzb);
        return zze2.toString();
    }
}

