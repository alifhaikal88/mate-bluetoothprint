/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.common.internal.Objects
 *  com.google.mlkit.common.model.zzb
 *  java.lang.Object
 */
package com.google.mlkit.common.model;

import com.google.android.gms.common.internal.Objects;
import com.google.mlkit.common.model.zzb;

public class DownloadConditions {
    private final boolean zza;
    private final boolean zzb;

    /* synthetic */ DownloadConditions(boolean bl, boolean bl2, zzb zzb2) {
        this.zza = bl;
        this.zzb = bl2;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof DownloadConditions)) {
            return false;
        }
        DownloadConditions downloadConditions = (DownloadConditions)object;
        return this.zza == downloadConditions.zza && this.zzb == downloadConditions.zzb;
    }

    public int hashCode() {
        Object[] arrobject = new Object[]{this.zza, this.zzb};
        return Objects.hashCode((Object[])arrobject);
    }

    public boolean isChargingRequired() {
        return this.zza;
    }

    public boolean isWifiRequired() {
        return this.zzb;
    }

    public static class Builder {
        private boolean zza = false;
        private boolean zzb = false;

        public DownloadConditions build() {
            return new DownloadConditions(this.zza, this.zzb, null);
        }

        public Builder requireCharging() {
            this.zza = true;
            return this;
        }

        public Builder requireWifi() {
            this.zzb = true;
            return this;
        }
    }

}

