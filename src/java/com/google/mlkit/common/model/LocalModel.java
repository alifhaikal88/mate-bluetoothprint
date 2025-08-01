/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.google.android.gms.common.internal.Objects
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.android.gms.internal.mlkit_common.zzaa
 *  com.google.android.gms.internal.mlkit_common.zzz
 *  com.google.mlkit.common.model.zzc
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.mlkit.common.model;

import android.net.Uri;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzaa;
import com.google.android.gms.internal.mlkit_common.zzz;
import com.google.mlkit.common.model.zzc;

public class LocalModel {
    private final String zza;
    private final String zzb;
    private final Uri zzc;
    private final boolean zzd;

    /* synthetic */ LocalModel(String string, String string2, Uri uri, boolean bl, zzc zzc2) {
        this.zza = string;
        this.zzb = string2;
        this.zzc = uri;
        this.zzd = bl;
    }

    public boolean equals(Object object) {
        if (object == null) {
            return false;
        }
        if (object == this) {
            return true;
        }
        if (!(object instanceof LocalModel)) {
            return false;
        }
        LocalModel localModel = (LocalModel)object;
        return Objects.equal((Object)this.zza, (Object)localModel.zza) && Objects.equal((Object)this.zzb, (Object)localModel.zzb) && Objects.equal((Object)this.zzc, (Object)localModel.zzc) && this.zzd == localModel.zzd;
    }

    public String getAbsoluteFilePath() {
        return this.zza;
    }

    public String getAssetFilePath() {
        return this.zzb;
    }

    public Uri getUri() {
        return this.zzc;
    }

    public int hashCode() {
        Object[] arrobject = new Object[]{this.zza, this.zzb, this.zzc, this.zzd};
        return Objects.hashCode((Object[])arrobject);
    }

    public boolean isManifestFile() {
        return this.zzd;
    }

    public String toString() {
        zzz zzz2 = zzaa.zza((Object)this);
        zzz2.zza("absoluteFilePath", (Object)this.zza);
        zzz2.zza("assetFilePath", (Object)this.zzb);
        zzz2.zza("uri", (Object)this.zzc);
        zzz2.zzb("isManifestFile", this.zzd);
        return zzz2.toString();
    }

    public static class Builder {
        private String zza = null;
        private String zzb = null;
        private Uri zzc = null;
        private boolean zzd = false;

        public LocalModel build() {
            String string = this.zza;
            boolean bl = true;
            if (!(string != null && this.zzb == null && this.zzc == null || string == null && this.zzb != null && this.zzc == null || string == null && this.zzb == null && this.zzc != null)) {
                bl = false;
            }
            Preconditions.checkArgument((boolean)bl, (Object)"Set one of filePath, assetFilePath and URI.");
            LocalModel localModel = new LocalModel(this.zza, this.zzb, this.zzc, this.zzd, null);
            return localModel;
        }

        public Builder setAbsoluteFilePath(String string) {
            Preconditions.checkNotEmpty((String)string, (Object)"Model Source file path can not be empty");
            String string2 = this.zzb;
            boolean bl = false;
            if (string2 == null) {
                Uri uri = this.zzc;
                bl = false;
                if (uri == null) {
                    boolean bl2 = this.zzd;
                    bl = false;
                    if (!bl2) {
                        bl = true;
                    }
                }
            }
            Preconditions.checkArgument((boolean)bl, (Object)"A local model source is from absolute file path, asset file path or URI, you can only set one of them.");
            this.zza = string;
            return this;
        }

        public Builder setAbsoluteManifestFilePath(String string) {
            boolean bl;
            block2 : {
                block3 : {
                    Preconditions.checkNotEmpty((String)string, (Object)"Manifest file path can not be empty");
                    String string2 = this.zzb;
                    bl = false;
                    if (string2 != null) break block2;
                    Uri uri = this.zzc;
                    bl = false;
                    if (uri != null) break block2;
                    if (this.zza == null) break block3;
                    boolean bl2 = this.zzd;
                    bl = false;
                    if (!bl2) break block2;
                }
                bl = true;
            }
            Preconditions.checkArgument((boolean)bl, (Object)"A local model source is from absolute file path, asset file path or URI, you can only set one of them.");
            this.zza = string;
            this.zzd = true;
            return this;
        }

        public Builder setAssetFilePath(String string) {
            Preconditions.checkNotEmpty((String)string, (Object)"Model Source file path can not be empty");
            String string2 = this.zza;
            boolean bl = false;
            if (string2 == null) {
                Uri uri = this.zzc;
                bl = false;
                if (uri == null) {
                    boolean bl2 = this.zzd;
                    bl = false;
                    if (!bl2) {
                        bl = true;
                    }
                }
            }
            Preconditions.checkArgument((boolean)bl, (Object)"A local model source is from absolute file path, asset file path or URI, you can only set one of them.");
            this.zzb = string;
            return this;
        }

        public Builder setAssetManifestFilePath(String string) {
            boolean bl;
            block2 : {
                block3 : {
                    Preconditions.checkNotEmpty((String)string, (Object)"Manifest file path can not be empty");
                    String string2 = this.zza;
                    bl = false;
                    if (string2 != null) break block2;
                    Uri uri = this.zzc;
                    bl = false;
                    if (uri != null) break block2;
                    if (this.zzb == null) break block3;
                    boolean bl2 = this.zzd;
                    bl = false;
                    if (!bl2) break block2;
                }
                bl = true;
            }
            Preconditions.checkArgument((boolean)bl, (Object)"A local model source is from absolute file path, asset file path or URI, you can only set one of them.");
            this.zzb = string;
            this.zzd = true;
            return this;
        }

        public Builder setUri(Uri uri) {
            String string = this.zza;
            boolean bl = false;
            if (string == null) {
                String string2 = this.zzb;
                bl = false;
                if (string2 == null) {
                    bl = true;
                }
            }
            Preconditions.checkArgument((boolean)bl, (Object)"A local model source is from absolute file path, asset file path or URI, you can only set one of them.");
            this.zzc = uri;
            return this;
        }
    }

}

