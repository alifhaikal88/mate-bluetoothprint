/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentResolver
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.Matrix
 *  android.media.Image
 *  android.media.Image$Plane
 *  android.net.Uri
 *  android.os.SystemClock
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.android.gms.internal.mlkit_vision_common.zzmj
 *  com.google.android.gms.internal.mlkit_vision_common.zzms
 *  com.google.android.gms.internal.mlkit_vision_common.zzmu
 *  com.google.mlkit.common.sdkinternal.MLTaskInput
 *  com.google.mlkit.vision.common.internal.ImageConvertUtils
 *  com.google.mlkit.vision.common.internal.ImageUtils
 *  com.google.mlkit.vision.common.zzb
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.annotation.Annotation
 *  java.lang.annotation.Retention
 *  java.lang.annotation.RetentionPolicy
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 */
package com.google.mlkit.vision.common;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.net.Uri;
import android.os.SystemClock;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_vision_common.zzmj;
import com.google.android.gms.internal.mlkit_vision_common.zzms;
import com.google.android.gms.internal.mlkit_vision_common.zzmu;
import com.google.mlkit.common.sdkinternal.MLTaskInput;
import com.google.mlkit.vision.common.internal.ImageConvertUtils;
import com.google.mlkit.vision.common.internal.ImageUtils;
import com.google.mlkit.vision.common.zzb;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.Buffer;
import java.nio.ByteBuffer;

public class InputImage
implements MLTaskInput {
    public static final int IMAGE_FORMAT_BITMAP = -1;
    public static final int IMAGE_FORMAT_NV21 = 17;
    public static final int IMAGE_FORMAT_YUV_420_888 = 35;
    public static final int IMAGE_FORMAT_YV12 = 842094169;
    private volatile Bitmap zza;
    private volatile ByteBuffer zzb;
    private volatile zzb zzc;
    private final int zzd;
    private final int zze;
    private final int zzf;
    private final int zzg;
    private final Matrix zzh;

    private InputImage(Bitmap bitmap, int n2) {
        this.zza = (Bitmap)Preconditions.checkNotNull((Object)bitmap);
        this.zzd = bitmap.getWidth();
        this.zze = bitmap.getHeight();
        InputImage.zza(n2);
        this.zzf = n2;
        this.zzg = -1;
        this.zzh = null;
    }

    private InputImage(Image image, int n2, int n3, int n4, Matrix matrix) {
        Preconditions.checkNotNull((Object)image);
        this.zzc = new zzb(image);
        this.zzd = n2;
        this.zze = n3;
        InputImage.zza(n4);
        this.zzf = n4;
        this.zzg = 35;
        this.zzh = matrix;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private InputImage(ByteBuffer var1_1, int var2_2, int var3_3, int var4_4, int var5_5) {
        super();
        if (var5_5 == 842094169) ** GOTO lbl7
        if (var5_5 != 17) {
            var6_6 = false;
        } else {
            var5_5 = 17;
lbl7: // 2 sources:
            var6_6 = true;
        }
        Preconditions.checkArgument((boolean)var6_6);
        this.zzb = (ByteBuffer)Preconditions.checkNotNull((Object)var1_1);
        var7_7 = var1_1.limit();
        var8_8 = var2_2 * var3_3;
        var9_9 = false;
        if (var7_7 > var8_8) {
            var9_9 = true;
        }
        Preconditions.checkArgument((boolean)var9_9, (Object)"Image dimension, ByteBuffer size and format don't match. Please check if the ByteBuffer is in the decalred format.");
        var1_1.rewind();
        this.zzd = var2_2;
        this.zze = var3_3;
        InputImage.zza(var4_4);
        this.zzf = var4_4;
        this.zzg = var5_5;
        this.zzh = null;
    }

    public static InputImage fromBitmap(Bitmap bitmap, int n2) {
        long l2 = SystemClock.elapsedRealtime();
        InputImage inputImage = new InputImage(bitmap, n2);
        InputImage.zzc(-1, 1, l2, bitmap.getHeight(), bitmap.getWidth(), bitmap.getAllocationByteCount(), n2);
        return inputImage;
    }

    public static InputImage fromByteArray(byte[] arrby, int n2, int n3, int n4, int n5) {
        long l2 = SystemClock.elapsedRealtime();
        InputImage inputImage = new InputImage(ByteBuffer.wrap((byte[])((byte[])Preconditions.checkNotNull((Object)arrby))), n2, n3, n4, n5);
        InputImage.zzc(n5, 2, l2, n3, n2, arrby.length, n4);
        return inputImage;
    }

    public static InputImage fromByteBuffer(ByteBuffer byteBuffer, int n2, int n3, int n4, int n5) {
        long l2 = SystemClock.elapsedRealtime();
        InputImage inputImage = new InputImage(byteBuffer, n2, n3, n4, n5);
        InputImage.zzc(n5, 3, l2, n3, n2, byteBuffer.limit(), n4);
        return inputImage;
    }

    public static InputImage fromFilePath(Context context, Uri uri) throws IOException {
        Preconditions.checkNotNull((Object)context, (Object)"Please provide a valid Context");
        Preconditions.checkNotNull((Object)uri, (Object)"Please provide a valid imageUri");
        long l2 = SystemClock.elapsedRealtime();
        Bitmap bitmap = ImageUtils.getInstance().zza(context.getContentResolver(), uri);
        InputImage inputImage = new InputImage(bitmap, 0);
        InputImage.zzc(-1, 4, l2, bitmap.getHeight(), bitmap.getWidth(), bitmap.getAllocationByteCount(), 0);
        return inputImage;
    }

    public static InputImage fromMediaImage(Image image, int n2) {
        return InputImage.zzb(image, n2, null);
    }

    public static InputImage fromMediaImage(Image image, int n2, Matrix matrix) {
        boolean bl = image.getFormat() == 35;
        Preconditions.checkArgument((boolean)bl, (Object)"Only YUV_420_888 is supported now");
        return InputImage.zzb(image, n2, matrix);
    }

    private static int zza(int n2) {
        boolean bl = true;
        if (n2 != 0 && n2 != 90 && n2 != 180) {
            if (n2 == 270) {
                n2 = 270;
            } else {
                bl = false;
            }
        }
        Preconditions.checkArgument((boolean)bl, (Object)"Invalid rotation. Only 0, 90, 180, 270 are supported currently.");
        return n2;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static InputImage zzb(Image image, int n2, Matrix matrix) {
        int n3;
        InputImage inputImage;
        long l2 = SystemClock.elapsedRealtime();
        Preconditions.checkNotNull((Object)image, (Object)"Please provide a valid image");
        InputImage.zza(n2);
        int n4 = image.getFormat();
        boolean bl = true;
        if (n4 != 256 && image.getFormat() != 35) {
            bl = false;
        }
        Preconditions.checkArgument((boolean)bl, (Object)"Only JPEG and YUV_420_888 are supported now");
        Image.Plane[] arrplane = image.getPlanes();
        if (image.getFormat() == 256) {
            n3 = image.getPlanes()[0].getBuffer().limit();
            inputImage = new InputImage(ImageConvertUtils.getInstance().convertJpegToUpRightBitmap(image, n2), 0);
        } else {
            for (Image.Plane plane : arrplane) {
                if (plane.getBuffer() == null) continue;
                plane.getBuffer().rewind();
            }
            int n5 = image.getWidth();
            int n6 = image.getHeight();
            inputImage = new InputImage(image, n5, n6, n2, matrix);
            n3 = 3 * image.getPlanes()[0].getBuffer().limit() / 2;
        }
        int n7 = n3;
        InputImage inputImage2 = inputImage;
        InputImage.zzc(image.getFormat(), 5, l2, image.getHeight(), image.getWidth(), n7, n2);
        return inputImage2;
    }

    private static void zzc(int n2, int n3, long l2, int n4, int n5, int n6, int n7) {
        zzmu.zza((zzmj)zzms.zzb((String)"vision-common"), (int)n2, (int)n3, (long)l2, (int)n4, (int)n5, (int)n6, (int)n7);
    }

    public Bitmap getBitmapInternal() {
        return this.zza;
    }

    public ByteBuffer getByteBuffer() {
        return this.zzb;
    }

    public Matrix getCoordinatesMatrix() {
        return this.zzh;
    }

    public int getFormat() {
        return this.zzg;
    }

    public int getHeight() {
        return this.zze;
    }

    public Image getMediaImage() {
        if (this.zzc == null) {
            return null;
        }
        return this.zzc.zza();
    }

    public Image.Plane[] getPlanes() {
        if (this.zzc == null) {
            return null;
        }
        return this.zzc.zzb();
    }

    public int getRotationDegrees() {
        return this.zzf;
    }

    public int getWidth() {
        return this.zzd;
    }

    @Retention(value=RetentionPolicy.CLASS)
    public static @interface ImageFormat {
    }

}

