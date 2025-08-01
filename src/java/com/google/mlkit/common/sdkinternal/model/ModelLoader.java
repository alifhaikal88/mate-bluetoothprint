/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.google.android.gms.common.internal.GmsLogger
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.mlkit.common.model.RemoteModel
 *  com.google.mlkit.common.sdkinternal.model.LocalModelLoader
 *  com.google.mlkit.common.sdkinternal.model.RemoteModelLoader
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.Throwable
 *  java.nio.MappedByteBuffer
 *  java.util.ArrayList
 *  java.util.List
 */
package com.google.mlkit.common.sdkinternal.model;

import android.net.Uri;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.LocalModel;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.model.LocalModelLoader;
import com.google.mlkit.common.sdkinternal.model.RemoteModelLoader;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.List;

public class ModelLoader {
    private static final GmsLogger zza = new GmsLogger("ModelLoader", "");
    public final LocalModelLoader localModelLoader;
    protected ModelLoadingState modelLoadingState = ModelLoadingState.NO_MODEL_LOADED;
    public final RemoteModelLoader remoteModelLoader;
    private final ModelLoadingLogger zzb;

    public ModelLoader(RemoteModelLoader remoteModelLoader, LocalModelLoader localModelLoader, ModelLoadingLogger modelLoadingLogger) {
        boolean bl = true;
        if (remoteModelLoader == null && localModelLoader == null) {
            bl = false;
        }
        Preconditions.checkArgument((boolean)bl, (Object)"At least one of RemoteModelLoader or LocalModelLoader must be non-null.");
        Preconditions.checkNotNull((Object)modelLoadingLogger);
        this.remoteModelLoader = remoteModelLoader;
        this.localModelLoader = localModelLoader;
        this.zzb = modelLoadingLogger;
    }

    private final String zza() {
        RemoteModelLoader remoteModelLoader;
        LocalModelLoader localModelLoader = this.localModelLoader;
        String string = null;
        if (localModelLoader != null) {
            if (localModelLoader.getLocalModel().getAssetFilePath() != null) {
                string = this.localModelLoader.getLocalModel().getAssetFilePath();
            } else if (this.localModelLoader.getLocalModel().getAbsoluteFilePath() != null) {
                string = this.localModelLoader.getLocalModel().getAbsoluteFilePath();
            } else {
                Uri uri = this.localModelLoader.getLocalModel().getUri();
                string = null;
                if (uri != null) {
                    string = ((Uri)Preconditions.checkNotNull((Object)this.localModelLoader.getLocalModel().getUri())).toString();
                }
            }
        }
        String string2 = (remoteModelLoader = this.remoteModelLoader) == null ? "unspecified" : remoteModelLoader.getRemoteModel().getUniqueModelNameForPersist();
        return String.format((String)"Local model path: %s. Remote model name: %s. ", (Object[])new Object[]{string, string2});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean zzb(ModelContentHandler modelContentHandler, List list) throws MlKitException {
        ModelLoader modelLoader = this;
        synchronized (modelLoader) {
            MappedByteBuffer mappedByteBuffer;
            LocalModelLoader localModelLoader = this.localModelLoader;
            if (localModelLoader != null && (mappedByteBuffer = localModelLoader.load()) != null) {
                try {
                    modelContentHandler.constructModel(mappedByteBuffer);
                }
                catch (RuntimeException runtimeException) {
                    list.add((Object)18);
                    throw runtimeException;
                }
                zza.d("ModelLoader", "Local model source is loaded successfully");
                return true;
            }
            return false;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean zzc(ModelContentHandler modelContentHandler, List list) throws MlKitException {
        ModelLoader modelLoader = this;
        synchronized (modelLoader) {
            RemoteModelLoader remoteModelLoader = this.remoteModelLoader;
            if (remoteModelLoader != null) {
                block7 : {
                    MappedByteBuffer mappedByteBuffer;
                    try {
                        mappedByteBuffer = remoteModelLoader.load();
                        if (mappedByteBuffer == null) break block7;
                    }
                    catch (MlKitException mlKitException) {
                        zza.d("ModelLoader", "Remote model source can NOT be loaded, try local model.");
                        list.add((Object)20);
                        throw mlKitException;
                    }
                    try {
                        modelContentHandler.constructModel(mappedByteBuffer);
                    }
                    catch (RuntimeException runtimeException) {
                        list.add((Object)19);
                        throw runtimeException;
                    }
                    zza.d("ModelLoader", "Remote model source is loaded successfully");
                    return true;
                }
                zza.d("ModelLoader", "Remote model source can NOT be loaded, try local model.");
                list.add((Object)21);
            }
            return false;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean isRemoteModelLoaded() {
        ModelLoader modelLoader = this;
        synchronized (modelLoader) {
            ModelLoadingState modelLoadingState = this.modelLoadingState;
            ModelLoadingState modelLoadingState2 = ModelLoadingState.REMOTE_MODEL_LOADED;
            if (modelLoadingState != modelLoadingState2) return false;
            return true;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void loadWithModelContentHandler(ModelContentHandler modelContentHandler) throws MlKitException {
        ModelLoader modelLoader = this;
        synchronized (modelLoader) {
            Throwable throwable;
            Exception exception;
            boolean bl;
            ArrayList arrayList = new ArrayList();
            boolean bl2 = false;
            try {
                bl = this.zzc(modelContentHandler, (List)arrayList);
                exception = null;
            }
            catch (Exception exception2) {
                exception = exception2;
                bl = false;
            }
            if (bl) {
                this.zzb.logErrorCodes((List<Integer>)arrayList);
                this.modelLoadingState = ModelLoadingState.REMOTE_MODEL_LOADED;
                return;
            }
            try {
                bl2 = this.zzb(modelContentHandler, (List)arrayList);
                throwable = null;
            }
            catch (Exception exception3) {
                // empty catch block
            }
            if (bl2) {
                this.zzb.logErrorCodes((List<Integer>)arrayList);
                this.modelLoadingState = ModelLoadingState.LOCAL_MODEL_LOADED;
                return;
            }
            arrayList.add((Object)17);
            this.zzb.logErrorCodes((List<Integer>)arrayList);
            this.modelLoadingState = ModelLoadingState.NO_MODEL_LOADED;
            if (exception != null) {
                throw new MlKitException("Remote model load failed with the model options: ".concat(String.valueOf((Object)this.zza())), 14, exception);
            }
            if (throwable != null) {
                throw new MlKitException("Local model load failed with the model options: ".concat(String.valueOf((Object)this.zza())), 14, throwable);
            }
            throw new MlKitException("Cannot load any model with the model options: ".concat(String.valueOf((Object)this.zza())), 14);
        }
    }

    public static interface ModelContentHandler {
        public void constructModel(MappedByteBuffer var1) throws MlKitException;
    }

    public static interface ModelLoadingLogger {
        public void logErrorCodes(List<Integer> var1);
    }

    protected static final class ModelLoadingState
    extends Enum<ModelLoadingState> {
        public static final /* enum */ ModelLoadingState LOCAL_MODEL_LOADED;
        public static final /* enum */ ModelLoadingState NO_MODEL_LOADED;
        public static final /* enum */ ModelLoadingState REMOTE_MODEL_LOADED;
        private static final /* synthetic */ ModelLoadingState[] zza;

        static {
            ModelLoadingState modelLoadingState;
            ModelLoadingState modelLoadingState2;
            ModelLoadingState modelLoadingState3;
            NO_MODEL_LOADED = modelLoadingState2 = new ModelLoadingState();
            REMOTE_MODEL_LOADED = modelLoadingState3 = new ModelLoadingState();
            LOCAL_MODEL_LOADED = modelLoadingState = new ModelLoadingState();
            zza = new ModelLoadingState[]{modelLoadingState2, modelLoadingState3, modelLoadingState};
        }

        public static ModelLoadingState[] values() {
            return (ModelLoadingState[])zza.clone();
        }
    }

}

