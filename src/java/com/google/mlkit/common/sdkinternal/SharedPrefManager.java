/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.os.SystemClock
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.firebase.components.Component
 *  com.google.firebase.components.Component$Builder
 *  com.google.firebase.components.ComponentFactory
 *  com.google.firebase.components.Dependency
 *  java.lang.Class
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.util.UUID
 */
package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.Dependency;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.ModelInfo;
import com.google.mlkit.common.sdkinternal.zzs;
import java.util.UUID;

public class SharedPrefManager {
    public static final Component<?> COMPONENT = Component.builder(SharedPrefManager.class).add(Dependency.required(MlKitContext.class)).add(Dependency.required(Context.class)).factory((ComponentFactory)zzs.zza).build();
    public static final String PREF_FILE = "com.google.mlkit.internal";
    protected final Context zza;

    public SharedPrefManager(Context context) {
        this.zza = context;
    }

    public static SharedPrefManager getInstance(MlKitContext mlKitContext) {
        return mlKitContext.get(SharedPrefManager.class);
    }

    public void clearDownloadingModelInfo(RemoteModel remoteModel) {
        SharedPrefManager sharedPrefManager = this;
        synchronized (sharedPrefManager) {
            String string2 = this.getDownloadingModelHash(remoteModel);
            SharedPreferences.Editor editor = this.zza().edit();
            Object[] arrobject = new Object[]{remoteModel.getUniqueModelNameForPersist()};
            SharedPreferences.Editor editor2 = editor.remove(String.format((String)"downloading_model_id_%s", (Object[])arrobject));
            Object[] arrobject2 = new Object[]{remoteModel.getUniqueModelNameForPersist()};
            SharedPreferences.Editor editor3 = editor2.remove(String.format((String)"downloading_model_hash_%s", (Object[])arrobject2)).remove(String.format((String)"downloading_model_type_%s", (Object[])new Object[]{string2}));
            Object[] arrobject3 = new Object[]{remoteModel.getUniqueModelNameForPersist()};
            SharedPreferences.Editor editor4 = editor3.remove(String.format((String)"downloading_begin_time_%s", (Object[])arrobject3));
            Object[] arrobject4 = new Object[]{remoteModel.getUniqueModelNameForPersist()};
            editor4.remove(String.format((String)"model_first_use_time_%s", (Object[])arrobject4)).apply();
            return;
        }
    }

    public void clearIncompatibleModelInfo(RemoteModel remoteModel) {
        SharedPrefManager sharedPrefManager = this;
        synchronized (sharedPrefManager) {
            SharedPreferences.Editor editor = this.zza().edit();
            Object[] arrobject = new Object[]{remoteModel.getUniqueModelNameForPersist()};
            editor.remove(String.format((String)"bad_hash_%s", (Object[])arrobject)).remove("app_version").apply();
            return;
        }
    }

    public void clearLatestModelHash(RemoteModel remoteModel) {
        SharedPrefManager sharedPrefManager = this;
        synchronized (sharedPrefManager) {
            SharedPreferences.Editor editor = this.zza().edit();
            Object[] arrobject = new Object[]{remoteModel.getUniqueModelNameForPersist()};
            editor.remove(String.format((String)"current_model_hash_%s", (Object[])arrobject)).commit();
            return;
        }
    }

    public String getDownloadingModelHash(RemoteModel remoteModel) {
        SharedPrefManager sharedPrefManager = this;
        synchronized (sharedPrefManager) {
            SharedPreferences sharedPreferences = this.zza();
            Object[] arrobject = new Object[]{remoteModel.getUniqueModelNameForPersist()};
            String string2 = sharedPreferences.getString(String.format((String)"downloading_model_hash_%s", (Object[])arrobject), null);
            return string2;
        }
    }

    public Long getDownloadingModelId(RemoteModel remoteModel) {
        SharedPrefManager sharedPrefManager = this;
        synchronized (sharedPrefManager) {
            long l2;
            block4 : {
                SharedPreferences sharedPreferences = this.zza();
                Object[] arrobject = new Object[]{remoteModel.getUniqueModelNameForPersist()};
                l2 = sharedPreferences.getLong(String.format((String)"downloading_model_id_%s", (Object[])arrobject), -1L);
                if (l2 >= 0L) break block4;
                return null;
            }
            Long l3 = l2;
            return l3;
        }
    }

    public String getIncompatibleModelHash(RemoteModel remoteModel) {
        SharedPrefManager sharedPrefManager = this;
        synchronized (sharedPrefManager) {
            SharedPreferences sharedPreferences = this.zza();
            Object[] arrobject = new Object[]{remoteModel.getUniqueModelNameForPersist()};
            String string2 = sharedPreferences.getString(String.format((String)"bad_hash_%s", (Object[])arrobject), null);
            return string2;
        }
    }

    public String getLatestModelHash(RemoteModel remoteModel) {
        SharedPrefManager sharedPrefManager = this;
        synchronized (sharedPrefManager) {
            SharedPreferences sharedPreferences = this.zza();
            Object[] arrobject = new Object[]{remoteModel.getUniqueModelNameForPersist()};
            String string2 = sharedPreferences.getString(String.format((String)"current_model_hash_%s", (Object[])arrobject), null);
            return string2;
        }
    }

    public String getMlSdkInstanceId() {
        SharedPrefManager sharedPrefManager = this;
        synchronized (sharedPrefManager) {
            block4 : {
                String string2 = this.zza().getString("ml_sdk_instance_id", null);
                if (string2 == null) break block4;
                return string2;
            }
            String string3 = UUID.randomUUID().toString();
            this.zza().edit().putString("ml_sdk_instance_id", string3).apply();
            return string3;
        }
    }

    public long getModelDownloadBeginTimeMs(RemoteModel remoteModel) {
        SharedPrefManager sharedPrefManager = this;
        synchronized (sharedPrefManager) {
            SharedPreferences sharedPreferences = this.zza();
            Object[] arrobject = new Object[]{remoteModel.getUniqueModelNameForPersist()};
            long l2 = sharedPreferences.getLong(String.format((String)"downloading_begin_time_%s", (Object[])arrobject), 0L);
            return l2;
        }
    }

    public long getModelFirstUseTimeMs(RemoteModel remoteModel) {
        SharedPrefManager sharedPrefManager = this;
        synchronized (sharedPrefManager) {
            SharedPreferences sharedPreferences = this.zza();
            Object[] arrobject = new Object[]{remoteModel.getUniqueModelNameForPersist()};
            long l2 = sharedPreferences.getLong(String.format((String)"model_first_use_time_%s", (Object[])arrobject), 0L);
            return l2;
        }
    }

    public String getPreviousAppVersion() {
        SharedPrefManager sharedPrefManager = this;
        synchronized (sharedPrefManager) {
            String string2 = this.zza().getString("app_version", null);
            return string2;
        }
    }

    public void setDownloadingModelInfo(long l2, ModelInfo modelInfo) {
        SharedPrefManager sharedPrefManager = this;
        synchronized (sharedPrefManager) {
            String string2 = modelInfo.getModelNameForPersist();
            String string3 = modelInfo.getModelHash();
            this.zza().edit().putString(String.format((String)"downloading_model_hash_%s", (Object[])new Object[]{string2}), string3).putLong(String.format((String)"downloading_model_id_%s", (Object[])new Object[]{string2}), l2).putLong(String.format((String)"downloading_begin_time_%s", (Object[])new Object[]{string2}), SystemClock.elapsedRealtime()).apply();
            return;
        }
    }

    public void setIncompatibleModelInfo(RemoteModel remoteModel, String string2, String string3) {
        SharedPrefManager sharedPrefManager = this;
        synchronized (sharedPrefManager) {
            SharedPreferences.Editor editor = this.zza().edit();
            Object[] arrobject = new Object[]{remoteModel.getUniqueModelNameForPersist()};
            editor.putString(String.format((String)"bad_hash_%s", (Object[])arrobject), string2).putString("app_version", string3).apply();
            return;
        }
    }

    public void setLatestModelHash(RemoteModel remoteModel, String string2) {
        SharedPrefManager sharedPrefManager = this;
        synchronized (sharedPrefManager) {
            SharedPreferences.Editor editor = this.zza().edit();
            Object[] arrobject = new Object[]{remoteModel.getUniqueModelNameForPersist()};
            editor.putString(String.format((String)"current_model_hash_%s", (Object[])arrobject), string2).apply();
            return;
        }
    }

    public void setModelFirstUseTimeMs(RemoteModel remoteModel, long l2) {
        SharedPrefManager sharedPrefManager = this;
        synchronized (sharedPrefManager) {
            SharedPreferences.Editor editor = this.zza().edit();
            Object[] arrobject = new Object[]{remoteModel.getUniqueModelNameForPersist()};
            editor.putLong(String.format((String)"model_first_use_time_%s", (Object[])arrobject), l2).apply();
            return;
        }
    }

    protected final SharedPreferences zza() {
        return this.zza.getSharedPreferences(PREF_FILE, 0);
    }

    public final String zzb(String string2, long l2) {
        SharedPrefManager sharedPrefManager = this;
        synchronized (sharedPrefManager) {
            SharedPreferences sharedPreferences = this.zza();
            Object[] arrobject = new Object[]{Preconditions.checkNotNull((Object)string2), l2};
            String string3 = sharedPreferences.getString(String.format((String)"cached_local_model_hash_%1s_%2s", (Object[])arrobject), null);
            return string3;
        }
    }

    public final void zzc(String string2, long l2, String string3) {
        SharedPrefManager sharedPrefManager = this;
        synchronized (sharedPrefManager) {
            SharedPreferences.Editor editor = this.zza().edit();
            Object[] arrobject = new Object[]{Preconditions.checkNotNull((Object)string2), l2};
            editor.putString(String.format((String)"cached_local_model_hash_%1s_%2s", (Object[])arrobject), string3).apply();
            return;
        }
    }
}

