/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  android.graphics.Matrix
 *  android.media.Image
 *  androidx.lifecycle.Lifecycle
 *  androidx.lifecycle.Lifecycle$Event
 *  androidx.lifecycle.LifecycleObserver
 *  androidx.lifecycle.OnLifecycleEvent
 *  com.google.android.gms.common.internal.GmsLogger
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.android.gms.tasks.CancellationToken
 *  com.google.android.gms.tasks.CancellationTokenSource
 *  com.google.android.gms.tasks.OnCompleteListener
 *  com.google.android.gms.tasks.OnFailureListener
 *  com.google.android.gms.tasks.Task
 *  com.google.android.gms.tasks.Tasks
 *  com.google.android.odml.image.MlImage
 *  com.google.android.odml.image.MlImage$Internal
 *  com.google.mlkit.common.sdkinternal.MLTask
 *  com.google.mlkit.common.sdkinternal.MLTaskInput
 *  com.google.mlkit.vision.common.internal.CommonConvertUtils
 *  com.google.mlkit.vision.common.internal.zza
 *  com.google.mlkit.vision.common.internal.zzb
 *  com.google.mlkit.vision.common.internal.zzc
 *  com.google.mlkit.vision.common.internal.zzd
 *  com.google.mlkit.vision.common.internal.zze
 *  java.io.Closeable
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.Void
 *  java.nio.ByteBuffer
 *  java.util.concurrent.Callable
 *  java.util.concurrent.Executor
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.google.mlkit.vision.common.internal;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.odml.image.MlImage;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.MLTask;
import com.google.mlkit.common.sdkinternal.MLTaskInput;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.common.internal.CommonConvertUtils;
import com.google.mlkit.vision.common.internal.zza;
import com.google.mlkit.vision.common.internal.zzb;
import com.google.mlkit.vision.common.internal.zzc;
import com.google.mlkit.vision.common.internal.zzd;
import com.google.mlkit.vision.common.internal.zze;
import java.io.Closeable;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

public class MobileVisionBase<DetectionResultT>
implements Closeable,
LifecycleObserver {
    public static final /* synthetic */ int zza;
    private static final GmsLogger zzb = new GmsLogger("MobileVisionBase", "");
    private final AtomicBoolean zzc = new AtomicBoolean(false);
    private final MLTask zzd;
    private final CancellationTokenSource zze;
    private final Executor zzf;
    private final Task zzg;

    public MobileVisionBase(MLTask<DetectionResultT, InputImage> mLTask, Executor executor) {
        CancellationTokenSource cancellationTokenSource;
        this.zzd = mLTask;
        this.zze = cancellationTokenSource = new CancellationTokenSource();
        this.zzf = executor;
        mLTask.pin();
        this.zzg = mLTask.callAfterLoad(executor, (Callable)zzb.zza, cancellationTokenSource.getToken()).addOnFailureListener((OnFailureListener)zzc.zza);
    }

    static /* synthetic */ void zzc(Exception exception) {
        zzb.e("MobileVisionBase", "Error preloading model resource", (Throwable)exception);
    }

    @OnLifecycleEvent(value=Lifecycle.Event.ON_DESTROY)
    public void close() {
        MobileVisionBase mobileVisionBase = this;
        synchronized (mobileVisionBase) {
            if (!this.zzc.getAndSet(true)) {
                this.zze.cancel();
                this.zzd.unpin(this.zzf);
                return;
            }
            return;
        }
    }

    public Task<Void> closeWithTask() {
        MobileVisionBase mobileVisionBase = this;
        synchronized (mobileVisionBase) {
            block4 : {
                if (this.zzc.getAndSet(true)) break block4;
                this.zze.cancel();
                Task task = this.zzd.unpinWithTask(this.zzf);
                return task;
            }
            Task task = Tasks.forResult(null);
            return task;
        }
    }

    public Task<Void> getInitTaskBase() {
        MobileVisionBase mobileVisionBase = this;
        synchronized (mobileVisionBase) {
            Task task = this.zzg;
            return task;
        }
    }

    public Task<DetectionResultT> process(Bitmap bitmap, int n2) {
        return this.processBase(InputImage.fromBitmap(bitmap, n2));
    }

    public Task<DetectionResultT> process(Image image, int n2) {
        return this.processBase(InputImage.fromMediaImage(image, n2));
    }

    public Task<DetectionResultT> process(Image image, int n2, Matrix matrix) {
        return this.processBase(InputImage.fromMediaImage(image, n2, matrix));
    }

    public Task<DetectionResultT> process(ByteBuffer byteBuffer, int n2, int n3, int n4, int n5) {
        return this.processBase(InputImage.fromByteBuffer(byteBuffer, n2, n3, n4, n5));
    }

    public Task<DetectionResultT> processBase(MlImage mlImage) {
        MobileVisionBase mobileVisionBase = this;
        synchronized (mobileVisionBase) {
            block6 : {
                block5 : {
                    Preconditions.checkNotNull((Object)mlImage, (Object)"MlImage can not be null");
                    if (!this.zzc.get()) break block5;
                    Task task = Tasks.forException((Exception)new MlKitException("This detector is already closed!", 14));
                    return task;
                }
                if (mlImage.getWidth() < 32 || mlImage.getHeight() < 32) break block6;
                mlImage.getInternal().acquire();
                Task task = this.zzd.callAfterLoad(this.zzf, (Callable)new zzd(this, mlImage), this.zze.getToken()).addOnCompleteListener((OnCompleteListener)new zze(mlImage));
                return task;
            }
            Task task = Tasks.forException((Exception)new MlKitException("MlImage width and height should be at least 32!", 3));
            return task;
        }
    }

    public Task<DetectionResultT> processBase(InputImage inputImage) {
        MobileVisionBase mobileVisionBase = this;
        synchronized (mobileVisionBase) {
            block6 : {
                block5 : {
                    Preconditions.checkNotNull((Object)inputImage, (Object)"InputImage can not be null");
                    if (!this.zzc.get()) break block5;
                    Task task = Tasks.forException((Exception)new MlKitException("This detector is already closed!", 14));
                    return task;
                }
                if (inputImage.getWidth() < 32 || inputImage.getHeight() < 32) break block6;
                Task task = this.zzd.callAfterLoad(this.zzf, (Callable)new zza(this, inputImage), this.zze.getToken());
                return task;
            }
            Task task = Tasks.forException((Exception)new MlKitException("InputImage width and height should be at least 32!", 3));
            return task;
        }
    }

    /*
     * Exception decompiling
     */
    final /* synthetic */ Object zza(InputImage var1) throws Exception {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:885)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    final /* synthetic */ Object zzb(MlImage mlImage) throws Exception {
        InputImage inputImage = CommonConvertUtils.convertMlImagetoInputImage((MlImage)mlImage);
        if (inputImage != null) {
            return this.zzd.run((MLTaskInput)inputImage);
        }
        throw new MlKitException("Current type of MlImage is not supported.", 13);
    }
}

