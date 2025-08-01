/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.common.internal.GmsLogger
 *  com.google.android.gms.internal.mlkit_common.zzpi
 *  com.google.android.gms.internal.mlkit_common.zzpr
 *  com.google.android.gms.internal.mlkit_common.zzpu
 *  com.google.android.gms.internal.mlkit_common.zzqc
 *  com.google.mlkit.common.sdkinternal.MlKitContext
 *  com.google.mlkit.common.sdkinternal.SharedPrefManager
 *  java.io.File
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.nio.MappedByteBuffer
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Objects
 */
package com.google.mlkit.common.sdkinternal.model;

import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.internal.mlkit_common.zzpi;
import com.google.android.gms.internal.mlkit_common.zzpr;
import com.google.android.gms.internal.mlkit_common.zzpu;
import com.google.android.gms.internal.mlkit_common.zzqc;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.common.sdkinternal.model.ModelInfoRetrieverInterop;
import com.google.mlkit.common.sdkinternal.model.ModelValidator;
import com.google.mlkit.common.sdkinternal.model.RemoteModelDownloadManager;
import com.google.mlkit.common.sdkinternal.model.RemoteModelFileManager;
import com.google.mlkit.common.sdkinternal.model.RemoteModelFileMover;
import com.google.mlkit.common.sdkinternal.model.RemoteModelLoaderHelper;
import java.io.File;
import java.nio.MappedByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class RemoteModelLoader {
    private static final GmsLogger zza = new GmsLogger("RemoteModelLoader", "");
    private static final Map zzb = new HashMap();
    private final MlKitContext zzc;
    private final RemoteModel zzd;
    private final RemoteModelDownloadManager zze;
    private final RemoteModelFileManager zzf;
    private final RemoteModelLoaderHelper zzg;
    private final zzpr zzh;
    private boolean zzi;

    private RemoteModelLoader(MlKitContext mlKitContext, RemoteModel remoteModel, ModelValidator modelValidator, RemoteModelLoaderHelper remoteModelLoaderHelper, RemoteModelFileMover remoteModelFileMover) {
        RemoteModelFileManager remoteModelFileManager;
        this.zzf = remoteModelFileManager = new RemoteModelFileManager(mlKitContext, remoteModel, modelValidator, new ModelFileHelper(mlKitContext), remoteModelFileMover);
        this.zzi = true;
        this.zze = RemoteModelDownloadManager.getInstance(mlKitContext, remoteModel, new ModelFileHelper(mlKitContext), remoteModelFileManager, (ModelInfoRetrieverInterop)mlKitContext.get(ModelInfoRetrieverInterop.class));
        this.zzg = remoteModelLoaderHelper;
        this.zzc = mlKitContext;
        this.zzd = remoteModel;
        this.zzh = zzqc.zzb((String)"common");
    }

    public static RemoteModelLoader getInstance(MlKitContext mlKitContext, RemoteModel remoteModel, ModelValidator modelValidator, RemoteModelLoaderHelper remoteModelLoaderHelper, RemoteModelFileMover remoteModelFileMover) {
        Class<RemoteModelLoader> class_ = RemoteModelLoader.class;
        synchronized (RemoteModelLoader.class) {
            String string = remoteModel.getUniqueModelNameForPersist();
            Map map = zzb;
            if (!map.containsKey((Object)string)) {
                RemoteModelLoader remoteModelLoader = new RemoteModelLoader(mlKitContext, remoteModel, modelValidator, remoteModelLoaderHelper, remoteModelFileMover);
                map.put((Object)string, (Object)remoteModelLoader);
            }
            RemoteModelLoader remoteModelLoader = (RemoteModelLoader)map.get((Object)string);
            // ** MonitorExit[var11_5] (shouldn't be in output)
            return remoteModelLoader;
        }
    }

    private final MappedByteBuffer zza(String string) throws MlKitException {
        return this.zzg.loadModelAtPath(string);
    }

    private final MappedByteBuffer zzb(File file) throws MlKitException {
        try {
            MappedByteBuffer mappedByteBuffer = this.zza(file.getAbsolutePath());
            return mappedByteBuffer;
        }
        catch (Exception exception) {
            this.zzf.zzc(file);
            throw new MlKitException("Failed to load newly downloaded model.", 14, exception);
        }
    }

    public RemoteModel getRemoteModel() {
        return this.zzd;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public MappedByteBuffer load() throws MlKitException {
        RemoteModelLoader remoteModelLoader = this;
        synchronized (remoteModelLoader) {
            GmsLogger gmsLogger;
            MappedByteBuffer mappedByteBuffer;
            block12 : {
                block10 : {
                    block8 : {
                        Integer n;
                        Long l;
                        block11 : {
                            boolean bl;
                            String string;
                            block9 : {
                                gmsLogger = zza;
                                gmsLogger.d("RemoteModelLoader", "Try to load newly downloaded model file.");
                                bl = this.zzi;
                                l = this.zze.getDownloadingId();
                                string = this.zze.getDownloadingModelHash();
                                if (l == null || string == null) break block8;
                                n = this.zze.getDownloadingModelStatusCode();
                                if (n != null) break block9;
                                this.zze.removeOrCancelDownload();
                                break block10;
                            }
                            Objects.toString((Object)n);
                            gmsLogger.d("RemoteModelLoader", "Download Status code: ".concat(n.toString()));
                            if (n != 8) break block11;
                            File file = this.zze.zzi(string);
                            if (file == null) break block10;
                            mappedByteBuffer = this.zzb(file);
                            gmsLogger.d("RemoteModelLoader", "Moved the downloaded model to private folder successfully: ".concat(String.valueOf((Object)file.getParent())));
                            this.zze.updateLatestModelHashAndType(string);
                            if (bl && this.zzf.zzd(file)) {
                                gmsLogger.d("RemoteModelLoader", "All old models are deleted.");
                                mappedByteBuffer = this.zzb(this.zzf.zza(file));
                            }
                            break block12;
                        }
                        if (n == 16) {
                            this.zzh.zze(zzpu.zzg(), this.zzd, false, this.zze.getFailureReason(l));
                            this.zze.removeOrCancelDownload();
                        }
                        break block10;
                    }
                    gmsLogger.d("RemoteModelLoader", "No new model is downloading.");
                    this.zze.removeOrCancelDownload();
                }
                mappedByteBuffer = null;
            }
            if (mappedByteBuffer == null) {
                gmsLogger.d("RemoteModelLoader", "Loading existing model file.");
                String string = this.zzf.zzb();
                if (string == null) {
                    gmsLogger.d("RemoteModelLoader", "No existing model file");
                    return null;
                }
                try {
                    return this.zza(string);
                }
                catch (Exception exception) {
                    this.zzf.zzc(new File(string));
                    SharedPrefManager.getInstance((MlKitContext)this.zzc).clearLatestModelHash(this.zzd);
                    throw new MlKitException("Failed to load an already downloaded model.", 14, exception);
                }
            }
            this.zzi = false;
            return mappedByteBuffer;
        }
    }
}

