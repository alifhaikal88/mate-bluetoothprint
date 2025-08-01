/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.google.android.gms.common.internal.Objects
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.android.gms.internal.mlkit_common.zzaa
 *  com.google.android.gms.internal.mlkit_common.zzz
 *  com.google.mlkit.common.sdkinternal.ModelType
 *  com.google.mlkit.common.sdkinternal.model.BaseModel
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.EnumMap
 *  java.util.Map
 */
package com.google.mlkit.common.model;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzaa;
import com.google.android.gms.internal.mlkit_common.zzz;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.BaseModel;
import java.util.EnumMap;
import java.util.Map;

public abstract class RemoteModel {
    public static final Map zza;
    private static final Map zzb;
    private final String zzc;
    private final BaseModel zzd;
    private final ModelType zze;
    private String zzf;

    static {
        zzb = new EnumMap(BaseModel.class);
        zza = new EnumMap(BaseModel.class);
    }

    protected RemoteModel(String string, BaseModel baseModel, ModelType modelType) {
        boolean bl = TextUtils.isEmpty((CharSequence)string);
        boolean bl2 = baseModel != null;
        boolean bl3 = false;
        if (bl == bl2) {
            bl3 = true;
        }
        Preconditions.checkArgument((boolean)bl3, (Object)"One of cloud model name and base model cannot be empty");
        this.zzc = string;
        this.zzd = baseModel;
        this.zze = modelType;
    }

    public boolean baseModelHashMatches(String string) {
        BaseModel baseModel = this.zzd;
        if (baseModel == null) {
            return false;
        }
        return string.equals(zzb.get((Object)baseModel));
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof RemoteModel)) {
            return false;
        }
        RemoteModel remoteModel = (RemoteModel)object;
        return Objects.equal((Object)this.zzc, (Object)remoteModel.zzc) && Objects.equal((Object)this.zzd, (Object)remoteModel.zzd) && Objects.equal((Object)this.zze, (Object)remoteModel.zze);
    }

    public String getModelHash() {
        return this.zzf;
    }

    public String getModelName() {
        return this.zzc;
    }

    public String getModelNameForBackend() {
        String string = this.zzc;
        if (string != null) {
            return string;
        }
        return (String)zza.get((Object)this.zzd);
    }

    public ModelType getModelType() {
        return this.zze;
    }

    public String getUniqueModelNameForPersist() {
        String string = this.zzc;
        if (string != null) {
            return string;
        }
        return "COM.GOOGLE.BASE_".concat(String.valueOf((Object)((String)zza.get((Object)this.zzd))));
    }

    public int hashCode() {
        Object[] arrobject = new Object[]{this.zzc, this.zzd, this.zze};
        return Objects.hashCode((Object[])arrobject);
    }

    public boolean isBaseModel() {
        return this.zzd != null;
    }

    public void setModelHash(String string) {
        this.zzf = string;
    }

    public String toString() {
        zzz zzz2 = zzaa.zzb((String)"RemoteModel");
        zzz2.zza("modelName", (Object)this.zzc);
        zzz2.zza("baseModel", (Object)this.zzd);
        zzz2.zza("modelType", (Object)this.zze);
        return zzz2.toString();
    }
}

