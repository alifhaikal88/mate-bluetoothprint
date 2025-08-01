/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentResolver
 *  android.graphics.Bitmap
 *  android.graphics.Matrix
 *  android.media.Image
 *  android.media.Image$Plane
 *  android.net.Uri
 *  com.google.android.gms.common.internal.GmsLogger
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.android.gms.dynamic.IObjectWrapper
 *  com.google.android.gms.dynamic.ObjectWrapper
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.ByteBuffer
 */
package com.google.mlkit.vision.common.internal;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.net.Uri;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.common.InputImage;
import java.io.IOException;
import java.nio.ByteBuffer;

public class ImageUtils {
    private static final GmsLogger zza = new GmsLogger("MLKitImageUtils", "");
    private static final ImageUtils zzb = new ImageUtils();

    private ImageUtils() {
    }

    public static ImageUtils getInstance() {
        return zzb;
    }

    public IObjectWrapper getImageDataWrapper(InputImage inputImage) throws MlKitException {
        int n2 = inputImage.getFormat();
        if (n2 != -1) {
            if (n2 != 17) {
                if (n2 != 35) {
                    if (n2 != 842094169) {
                        int n3 = inputImage.getFormat();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Unsupported image format: ");
                        stringBuilder.append(n3);
                        throw new MlKitException(stringBuilder.toString(), 3);
                    }
                } else {
                    return ObjectWrapper.wrap((Object)inputImage.getMediaImage());
                }
            }
            return ObjectWrapper.wrap((Object)((ByteBuffer)Preconditions.checkNotNull((Object)inputImage.getByteBuffer())));
        }
        return ObjectWrapper.wrap((Object)((Bitmap)Preconditions.checkNotNull((Object)inputImage.getBitmapInternal())));
    }

    public int getMobileVisionImageFormat(InputImage inputImage) {
        return inputImage.getFormat();
    }

    public int getMobileVisionImageSize(InputImage inputImage) {
        if (inputImage.getFormat() == -1) {
            return ((Bitmap)Preconditions.checkNotNull((Object)inputImage.getBitmapInternal())).getAllocationByteCount();
        }
        if (inputImage.getFormat() != 17 && inputImage.getFormat() != 842094169) {
            if (inputImage.getFormat() != 35) {
                return 0;
            }
            return 3 * ((Image.Plane[])Preconditions.checkNotNull((Object)inputImage.getPlanes()))[0].getBuffer().limit() / 2;
        }
        return ((ByteBuffer)Preconditions.checkNotNull((Object)inputImage.getByteBuffer())).limit();
    }

    public Matrix getUprightRotationMatrix(int n2, int n3, int n4) {
        if (n4 == 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        int n5 = -n2;
        float f2 = -n3;
        matrix.postTranslate((float)n5 / 2.0f, f2 / 2.0f);
        matrix.postRotate((float)(n4 * 90));
        int n6 = n4 % 2;
        int n7 = n6 != 0 ? n3 : n2;
        if (n6 == 0) {
            n2 = n3;
        }
        matrix.postTranslate((float)n7 / 2.0f, (float)n2 / 2.0f);
        return matrix;
    }

    /*
     * Exception decompiling
     */
    public final Bitmap zza(ContentResolver var1, Uri var2) throws IOException {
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
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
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
}

