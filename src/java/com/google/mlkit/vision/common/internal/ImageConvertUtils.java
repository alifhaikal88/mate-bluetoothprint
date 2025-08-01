/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$Config
 *  android.graphics.BitmapFactory
 *  android.graphics.Matrix
 *  android.media.Image
 *  android.media.Image$Plane
 *  android.os.Build
 *  android.os.Build$VERSION
 *  com.google.android.gms.common.internal.Preconditions
 *  java.lang.Double
 *  java.lang.IllegalArgumentException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 */
package com.google.mlkit.vision.common.internal;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.Image;
import android.os.Build;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.common.InputImage;
import java.nio.Buffer;
import java.nio.ByteBuffer;

public class ImageConvertUtils {
    private static final ImageConvertUtils zza = new ImageConvertUtils();

    private ImageConvertUtils() {
    }

    public static ByteBuffer bufferWithBackingArray(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return byteBuffer;
        }
        byteBuffer.rewind();
        byte[] arrby = new byte[byteBuffer.limit()];
        byteBuffer.get(arrby);
        return ByteBuffer.wrap((byte[])arrby);
    }

    public static ImageConvertUtils getInstance() {
        return zza;
    }

    public static Bitmap yv12ToBitmap(ByteBuffer byteBuffer, int n2, int n3, int n4) throws MlKitException {
        byte[] arrby = ImageConvertUtils.zzb(ImageConvertUtils.yv12ToNv21Buffer(byteBuffer, true).array(), n2, n3);
        Bitmap bitmap = BitmapFactory.decodeByteArray((byte[])arrby, (int)0, (int)arrby.length);
        return ImageConvertUtils.zza(bitmap, n4, bitmap.getWidth(), bitmap.getHeight());
    }

    public static ByteBuffer yv12ToNv21Buffer(ByteBuffer byteBuffer, boolean bl) {
        int n2;
        byteBuffer.rewind();
        int n3 = byteBuffer.limit();
        int n4 = n3 / 6;
        ByteBuffer byteBuffer2 = bl ? ByteBuffer.allocate((int)n3) : ByteBuffer.allocateDirect((int)n3);
        int n5 = 0;
        do {
            n2 = n4 * 4;
            if (n5 >= n2) break;
            byteBuffer2.put(n5, byteBuffer.get(n5));
            ++n5;
        } while (true);
        for (int j = 0; j < n4 + n4; ++j) {
            byteBuffer2.put(n2 + j, byteBuffer.get(n2 + n4 * (j % 2) + j / 2));
        }
        return byteBuffer2;
    }

    public static Bitmap zza(Bitmap bitmap, int n2, int n3, int n4) {
        if (n2 == 0) {
            return Bitmap.createBitmap((Bitmap)bitmap, (int)0, (int)0, (int)n3, (int)n4);
        }
        Matrix matrix = new Matrix();
        matrix.postRotate((float)n2);
        return Bitmap.createBitmap((Bitmap)bitmap, (int)0, (int)0, (int)n3, (int)n4, (Matrix)matrix, (boolean)true);
    }

    /*
     * Exception decompiling
     */
    private static byte[] zzb(byte[] var0, int var1, int var2) throws MlKitException {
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

    private static final void zzc(Image.Plane plane, int n2, int n3, byte[] arrby, int n4, int n5) {
        ByteBuffer byteBuffer = plane.getBuffer();
        byteBuffer.rewind();
        int n6 = (-1 + (byteBuffer.limit() + plane.getRowStride())) / plane.getRowStride();
        if (n6 == 0) {
            return;
        }
        int n7 = n2 / (n3 / n6);
        int n8 = 0;
        for (int j = 0; j < n6; ++j) {
            int n9 = n8;
            for (int i2 = 0; i2 < n7; ++i2) {
                arrby[n4] = byteBuffer.get(n9);
                n4 += n5;
                n9 += plane.getPixelStride();
            }
            n8 += plane.getRowStride();
        }
    }

    public byte[] byteBufferToByteArray(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            return byteBuffer.array();
        }
        byteBuffer.rewind();
        int n2 = byteBuffer.limit();
        byte[] arrby = new byte[n2];
        byteBuffer.get(arrby, 0, n2);
        return arrby;
    }

    public ByteBuffer cloneByteBuffer(ByteBuffer byteBuffer) {
        Preconditions.checkNotNull((Object)byteBuffer);
        int n2 = byteBuffer.capacity();
        int n3 = byteBuffer.position();
        ByteBuffer byteBuffer2 = byteBuffer.isDirect() ? ByteBuffer.allocateDirect((int)n2) : ByteBuffer.allocate((int)n2);
        byteBuffer2.limit(byteBuffer.limit());
        byteBuffer2.put((ByteBuffer)byteBuffer.rewind());
        byteBuffer2.position(n3);
        byteBuffer.position(n3);
        return byteBuffer2;
    }

    public Bitmap convertJpegToUpRightBitmap(Image image, int n2) {
        boolean bl = image.getFormat() == 256;
        Preconditions.checkArgument((boolean)bl, (Object)"Only JPEG is supported now");
        Image.Plane[] arrplane = image.getPlanes();
        if (arrplane != null && arrplane.length == 1) {
            ByteBuffer byteBuffer = arrplane[0].getBuffer();
            byteBuffer.rewind();
            int n3 = byteBuffer.remaining();
            byte[] arrby = new byte[n3];
            byteBuffer.get(arrby);
            Bitmap bitmap = BitmapFactory.decodeByteArray((byte[])arrby, (int)0, (int)n3);
            return ImageConvertUtils.zza(bitmap, n2, bitmap.getWidth(), bitmap.getHeight());
        }
        throw new IllegalArgumentException("Unexpected image format, JPEG should have exactly 1 image plane");
    }

    public ByteBuffer convertToNv21Buffer(InputImage inputImage, boolean bl) throws MlKitException {
        int n2 = inputImage.getFormat();
        if (n2 != -1) {
            if (n2 != 17) {
                if (n2 != 35) {
                    if (n2 == 842094169) {
                        return ImageConvertUtils.yv12ToNv21Buffer((ByteBuffer)Preconditions.checkNotNull((Object)inputImage.getByteBuffer()), bl);
                    }
                    throw new MlKitException("Unsupported image format", 13);
                }
                return this.yuv420ThreePlanesToNV21((Image.Plane[])Preconditions.checkNotNull((Object)inputImage.getPlanes()), inputImage.getWidth(), inputImage.getHeight());
            }
            if (bl) {
                return ImageConvertUtils.bufferWithBackingArray((ByteBuffer)Preconditions.checkNotNull((Object)inputImage.getByteBuffer()));
            }
            return (ByteBuffer)Preconditions.checkNotNull((Object)inputImage.getByteBuffer());
        }
        Bitmap bitmap = (Bitmap)Preconditions.checkNotNull((Object)inputImage.getBitmapInternal());
        if (Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
            bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, bitmap.isMutable());
        }
        Bitmap bitmap2 = bitmap;
        int n3 = bitmap2.getWidth();
        int n4 = bitmap2.getHeight();
        int n5 = n3 * n4;
        int[] arrn = new int[n5];
        bitmap2.getPixels(arrn, 0, n3, 0, 0, n3, n4);
        double d2 = n4;
        Double.isNaN((double)d2);
        int n6 = (int)Math.ceil((double)(d2 / 2.0));
        double d3 = n3;
        Double.isNaN((double)d3);
        int n7 = n5 + (int)Math.ceil((double)(d3 / 2.0)) * (n6 + n6);
        ByteBuffer byteBuffer = bl ? ByteBuffer.allocate((int)n7) : ByteBuffer.allocateDirect((int)n7);
        int n8 = 0;
        int n9 = 0;
        for (int j = 0; j < n4; ++j) {
            for (int i2 = 0; i2 < n3; ++i2) {
                int n10 = arrn[n9];
                int n11 = n10 >> 16;
                int n12 = n10 >> 8;
                int n13 = n10 & 255;
                int n14 = n8 + 1;
                int n15 = n11 & 255;
                int n16 = n12 & 255;
                byteBuffer.put(n8, (byte)Math.min((int)255, (int)(16 + (128 + (n15 * 66 + n16 * 129 + n13 * 25) >> 8))));
                if (j % 2 == 0 && n9 % 2 == 0) {
                    int n17 = n16 * 94;
                    int n18 = n15 * 112;
                    int n19 = n16 * 74;
                    int n20 = n15 * -38;
                    int n21 = n18 - n17;
                    int n22 = n13 * 18;
                    int n23 = n20 - n19;
                    int n24 = n13 * 112;
                    int n25 = 128 + (n21 - n22);
                    int n26 = 128 + (n23 + n24);
                    int n27 = n25 >> 8;
                    int n28 = n26 >> 8;
                    int n29 = n27 + 128;
                    int n30 = n28 + 128;
                    int n31 = n5 + 1;
                    byteBuffer.put(n5, (byte)Math.min((int)255, (int)n29));
                    n5 = n31 + 1;
                    byteBuffer.put(n31, (byte)Math.min((int)255, (int)n30));
                }
                ++n9;
                n8 = n14;
            }
        }
        return byteBuffer;
    }

    public Bitmap convertToUpRightBitmap(InputImage inputImage) throws MlKitException {
        int n2 = inputImage.getFormat();
        if (n2 != -1) {
            if (n2 != 17) {
                if (n2 != 35) {
                    if (n2 == 842094169) {
                        return ImageConvertUtils.yv12ToBitmap((ByteBuffer)Preconditions.checkNotNull((Object)inputImage.getByteBuffer()), inputImage.getWidth(), inputImage.getHeight(), inputImage.getRotationDegrees());
                    }
                    throw new MlKitException("Unsupported image format", 13);
                }
                return this.nv21ToBitmap(this.yuv420ThreePlanesToNV21((Image.Plane[])Preconditions.checkNotNull((Object)inputImage.getPlanes()), inputImage.getWidth(), inputImage.getHeight()), inputImage.getWidth(), inputImage.getHeight(), inputImage.getRotationDegrees());
            }
            return this.nv21ToBitmap((ByteBuffer)Preconditions.checkNotNull((Object)inputImage.getByteBuffer()), inputImage.getWidth(), inputImage.getHeight(), inputImage.getRotationDegrees());
        }
        return ImageConvertUtils.zza((Bitmap)Preconditions.checkNotNull((Object)inputImage.getBitmapInternal()), inputImage.getRotationDegrees(), inputImage.getWidth(), inputImage.getHeight());
    }

    public Bitmap getUpRightBitmap(InputImage inputImage) throws MlKitException {
        Bitmap bitmap = inputImage.getBitmapInternal();
        if (bitmap != null) {
            return ImageConvertUtils.zza(bitmap, inputImage.getRotationDegrees(), inputImage.getWidth(), inputImage.getHeight());
        }
        return this.convertToUpRightBitmap(inputImage);
    }

    public Bitmap nv21ToBitmap(ByteBuffer byteBuffer, int n2, int n3, int n4) throws MlKitException {
        byte[] arrby = ImageConvertUtils.zzb(this.byteBufferToByteArray(byteBuffer), n2, n3);
        Bitmap bitmap = BitmapFactory.decodeByteArray((byte[])arrby, (int)0, (int)arrby.length);
        return ImageConvertUtils.zza(bitmap, n4, bitmap.getWidth(), bitmap.getHeight());
    }

    public ByteBuffer yuv420ThreePlanesToNV21(Image.Plane[] arrplane, int n2, int n3) {
        int n4 = n2 * n3;
        int n5 = n4 / 4;
        byte[] arrby = new byte[n4 + (n5 + n5)];
        ByteBuffer byteBuffer = arrplane[1].getBuffer();
        ByteBuffer byteBuffer2 = arrplane[2].getBuffer();
        int n6 = byteBuffer2.position();
        int n7 = byteBuffer.limit();
        byteBuffer2.position(n6 + 1);
        byteBuffer.limit(n7 - 1);
        int n8 = byteBuffer2.remaining();
        int n9 = (n4 + n4) / 4;
        boolean bl = n8 == n9 - 2 && byteBuffer2.compareTo(byteBuffer) == 0;
        byteBuffer2.position(n6);
        byteBuffer.limit(n7);
        if (bl) {
            arrplane[0].getBuffer().get(arrby, 0, n4);
            ByteBuffer byteBuffer3 = arrplane[1].getBuffer();
            arrplane[2].getBuffer().get(arrby, n4, 1);
            byteBuffer3.get(arrby, n4 + 1, n9 - 1);
        } else {
            ImageConvertUtils.zzc(arrplane[0], n2, n3, arrby, 0, 1);
            ImageConvertUtils.zzc(arrplane[1], n2, n3, arrby, n4 + 1, 2);
            ImageConvertUtils.zzc(arrplane[2], n2, n3, arrby, n4, 2);
        }
        return ByteBuffer.wrap((byte[])arrby);
    }
}

