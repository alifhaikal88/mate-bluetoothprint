/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.common.internal.GmsLogger
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.android.gms.internal.mlkit_common.zzpi
 *  com.google.android.gms.internal.mlkit_common.zzpr
 *  com.google.android.gms.internal.mlkit_common.zzpu
 *  com.google.android.gms.internal.mlkit_common.zzqc
 *  java.io.File
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Objects
 */
package com.google.mlkit.common.sdkinternal.model;

import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzpi;
import com.google.android.gms.internal.mlkit_common.zzpr;
import com.google.android.gms.internal.mlkit_common.zzpu;
import com.google.android.gms.internal.mlkit_common.zzqc;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.internal.model.zza;
import com.google.mlkit.common.model.CustomRemoteModel;
import com.google.mlkit.common.model.LocalModel;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.common.sdkinternal.model.ModelInfoRetrieverInterop;
import com.google.mlkit.common.sdkinternal.model.ModelValidator;
import com.google.mlkit.common.sdkinternal.model.RemoteModelDownloadManager;
import com.google.mlkit.common.sdkinternal.model.RemoteModelFileManager;
import com.google.mlkit.common.sdkinternal.model.RemoteModelFileMover;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class CustomModelLoader {
    private static final GmsLogger zza = new GmsLogger("CustomModelLoader", "");
    private static final Map zzb = new HashMap();
    private final MlKitContext zzc;
    private final LocalModel zzd;
    private final CustomRemoteModel zze;
    private final RemoteModelDownloadManager zzf;
    private final RemoteModelFileManager zzg;
    private final zzpr zzh;
    private boolean zzi;

    private CustomModelLoader(MlKitContext mlKitContext, LocalModel localModel, CustomRemoteModel customRemoteModel) {
        if (customRemoteModel != null) {
            RemoteModelFileManager remoteModelFileManager;
            this.zzg = remoteModelFileManager = new RemoteModelFileManager(mlKitContext, customRemoteModel, null, new ModelFileHelper(mlKitContext), new zza(mlKitContext, customRemoteModel.getUniqueModelNameForPersist()));
            this.zzf = RemoteModelDownloadManager.getInstance(mlKitContext, customRemoteModel, new ModelFileHelper(mlKitContext), remoteModelFileManager, mlKitContext.get(ModelInfoRetrieverInterop.class));
            this.zzi = true;
        } else {
            this.zzg = null;
            this.zzf = null;
        }
        this.zzc = mlKitContext;
        this.zzd = localModel;
        this.zze = customRemoteModel;
        this.zzh = zzqc.zzb((String)"common");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static CustomModelLoader getInstance(MlKitContext mlKitContext, LocalModel localModel, CustomRemoteModel customRemoteModel) {
        Class<CustomModelLoader> class_ = CustomModelLoader.class;
        synchronized (CustomModelLoader.class) {
            String string2 = customRemoteModel == null ? ((LocalModel)Preconditions.checkNotNull((Object)localModel)).toString() : customRemoteModel.getUniqueModelNameForPersist();
            Map map = zzb;
            if (map.containsKey((Object)string2)) return (CustomModelLoader)map.get((Object)string2);
            map.put((Object)string2, (Object)new CustomModelLoader(mlKitContext, localModel, customRemoteModel));
            return (CustomModelLoader)map.get((Object)string2);
        }
    }

    private final File zza() throws MlKitException {
        String string2 = ((RemoteModelFileManager)Preconditions.checkNotNull((Object)this.zzg)).zzb();
        if (string2 == null) {
            zza.d("CustomModelLoader", "No existing model file");
            return null;
        }
        File file = new File(string2);
        File[] arrfile = file.listFiles();
        if (((File[])Preconditions.checkNotNull((Object)arrfile)).length == 1) {
            return arrfile[0];
        }
        return file;
    }

    private final void zzb() throws MlKitException {
        ((RemoteModelDownloadManager)Preconditions.checkNotNull((Object)this.zzf)).removeOrCancelDownload();
    }

    private static final LocalModel zzc(File file) {
        if (file.isDirectory()) {
            LocalModel.Builder builder = new LocalModel.Builder();
            builder.setAbsoluteManifestFilePath(new File(file.getAbsolutePath(), "manifest.json").toString());
            return builder.build();
        }
        LocalModel.Builder builder = new LocalModel.Builder();
        builder.setAbsoluteFilePath(file.getAbsolutePath());
        return builder.build();
    }

    public LocalModel createLocalModelByLatestExistingModel() throws MlKitException {
        CustomModelLoader customModelLoader = this;
        synchronized (customModelLoader) {
            File file;
            block4 : {
                zza.d("CustomModelLoader", "Try to get the latest existing model file.");
                file = this.zza();
                if (file != null) break block4;
                return null;
            }
            LocalModel localModel = CustomModelLoader.zzc(file);
            return localModel;
        }
    }

    /*
     * Enabled aggressive exception aggregation
     */
    public LocalModel createLocalModelByNewlyDownloadedModel() throws MlKitException {
        CustomModelLoader customModelLoader = this;
        synchronized (customModelLoader) {
            File file;
            block5 : {
                block10 : {
                    block8 : {
                        GmsLogger gmsLogger;
                        block6 : {
                            Integer n2;
                            Long l2;
                            block9 : {
                                String string2;
                                block7 : {
                                    gmsLogger = zza;
                                    gmsLogger.d("CustomModelLoader", "Try to get newly downloaded model file.");
                                    l2 = ((RemoteModelDownloadManager)Preconditions.checkNotNull((Object)this.zzf)).getDownloadingId();
                                    string2 = this.zzf.getDownloadingModelHash();
                                    if (l2 == null || string2 == null) break block6;
                                    n2 = this.zzf.getDownloadingModelStatusCode();
                                    if (n2 != null) break block7;
                                    this.zzb();
                                    break block8;
                                }
                                Objects.toString((Object)n2);
                                gmsLogger.d("CustomModelLoader", "Download Status code: ".concat(n2.toString()));
                                if (n2 != 8) break block9;
                                file = this.zzf.zzi(string2);
                                if (file == null) break block8;
                                gmsLogger.d("CustomModelLoader", "Moved the downloaded model to private folder successfully: ".concat(String.valueOf((Object)file.getParent())));
                                this.zzf.updateLatestModelHashAndType(string2);
                                break block10;
                            }
                            if (n2 == 16) {
                                this.zzh.zze(zzpu.zzg(), (RemoteModel)Preconditions.checkNotNull((Object)this.zze), false, this.zzf.getFailureReason(l2));
                                this.zzb();
                            }
                            break block8;
                        }
                        gmsLogger.d("CustomModelLoader", "No new model is downloading.");
                        this.zzb();
                    }
                    file = null;
                }
                if (file != null) break block5;
                return null;
            }
            LocalModel localModel = CustomModelLoader.zzc(file);
            return localModel;
        }
    }

    public void deleteLatestExistingModel() throws MlKitException {
        File file = this.zza();
        if (file != null) {
            ((RemoteModelFileManager)Preconditions.checkNotNull((Object)this.zzg)).zzc(file);
            SharedPrefManager.getInstance(this.zzc).clearLatestModelHash((RemoteModel)Preconditions.checkNotNull((Object)this.zze));
        }
    }

    public void deleteOldModels(LocalModel localModel) throws MlKitException {
        File file = new File((String)Preconditions.checkNotNull((Object)localModel.getAbsoluteFilePath())).getParentFile();
        if (((RemoteModelFileManager)Preconditions.checkNotNull((Object)this.zzg)).zzd((File)Preconditions.checkNotNull((Object)file))) {
            zza.d("CustomModelLoader", "All old models are deleted.");
            this.zzg.zza(file);
            return;
        }
        zza.e("CustomModelLoader", "Failed to delete old models");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void load(CustomModelLoaderHelper customModelLoaderHelper) throws MlKitException {
        CustomModelLoader customModelLoader = this;
        synchronized (customModelLoader) {
            LocalModel localModel = this.zzd;
            if (localModel == null) {
                localModel = this.createLocalModelByNewlyDownloadedModel();
            }
            if (localModel == null) {
                localModel = this.createLocalModelByLatestExistingModel();
            }
            if (localModel == null) throw new MlKitException("Model is not available.", 14);
            while (!customModelLoaderHelper.tryLoad(localModel)) {
                if (this.zze != null) {
                    this.deleteLatestExistingModel();
                    localModel = this.createLocalModelByLatestExistingModel();
                } else {
                    localModel = null;
                }
                if (localModel != null) continue;
                customModelLoaderHelper.logLoad();
                return;
            }
            if (this.zze != null && this.zzi) {
                this.deleteOldModels((LocalModel)Preconditions.checkNotNull((Object)localModel));
                this.zzi = false;
            }
            customModelLoaderHelper.logLoad();
            return;
        }
    }

    public static interface CustomModelLoaderHelper {
        public void logLoad() throws MlKitException;

        public boolean tryLoad(LocalModel var1) throws MlKitException;
    }

}

