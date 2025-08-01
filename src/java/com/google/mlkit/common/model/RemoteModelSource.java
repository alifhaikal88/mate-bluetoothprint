/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.common.internal.Objects
 *  com.google.android.gms.internal.mlkit_common.zzaa
 *  com.google.android.gms.internal.mlkit_common.zzz
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.mlkit.common.model;

import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.internal.mlkit_common.zzaa;
import com.google.android.gms.internal.mlkit_common.zzz;

public abstract class RemoteModelSource {
    private final String zza;

    protected RemoteModelSource(String string) {
        this.zza = string;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object != null) {
            Class class_ = this.getClass();
            if (object.getClass().equals((Object)class_)) {
                RemoteModelSource remoteModelSource = (RemoteModelSource)object;
                return Objects.equal((Object)this.zza, (Object)remoteModelSource.zza);
            }
        }
        return false;
    }

    public int hashCode() {
        Object[] arrobject = new Object[]{this.zza};
        return Objects.hashCode((Object[])arrobject);
    }

    public String toString() {
        zzz zzz2 = zzaa.zzb((String)"RemoteModelSource");
        zzz2.zza("firebaseModelName", (Object)this.zza);
        return zzz2.toString();
    }

    public final String zza() {
        return this.zza;
    }
}

