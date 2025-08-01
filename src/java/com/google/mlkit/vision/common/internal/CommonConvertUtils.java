/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  android.graphics.Matrix
 *  android.graphics.Point
 *  android.graphics.PointF
 *  android.graphics.Rect
 *  android.graphics.RectF
 *  android.media.Image
 *  android.media.Image$Plane
 *  android.os.SystemClock
 *  com.google.android.gms.internal.mlkit_vision_common.zzmj
 *  com.google.android.gms.internal.mlkit_vision_common.zzms
 *  com.google.android.gms.internal.mlkit_vision_common.zzmu
 *  com.google.android.gms.internal.mlkit_vision_common.zzmw
 *  com.google.android.odml.image.BitmapExtractor
 *  com.google.android.odml.image.ByteBufferExtractor
 *  com.google.android.odml.image.ImageProperties
 *  com.google.android.odml.image.MediaImageExtractor
 *  com.google.android.odml.image.MlImage
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.ByteBuffer
 *  java.util.List
 */
package com.google.mlkit.vision.common.internal;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.Image;
import android.os.SystemClock;
import com.google.android.gms.internal.mlkit_vision_common.zzmj;
import com.google.android.gms.internal.mlkit_vision_common.zzms;
import com.google.android.gms.internal.mlkit_vision_common.zzmu;
import com.google.android.gms.internal.mlkit_vision_common.zzmw;
import com.google.android.odml.image.BitmapExtractor;
import com.google.android.odml.image.ByteBufferExtractor;
import com.google.android.odml.image.ImageProperties;
import com.google.android.odml.image.MediaImageExtractor;
import com.google.android.odml.image.MlImage;
import com.google.mlkit.vision.common.InputImage;
import java.nio.ByteBuffer;
import java.util.List;

public class CommonConvertUtils {
    public static InputImage convertMlImagetoInputImage(MlImage mlImage) {
        InputImage inputImage;
        ImageProperties imageProperties = (ImageProperties)mlImage.getContainedImageProperties().get(0);
        int n2 = imageProperties.getStorageType();
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    inputImage = null;
                } else {
                    Image image = MediaImageExtractor.extract((MlImage)mlImage);
                    int n3 = image.getFormat() == 256 ? image.getPlanes()[0].getBuffer().limit() : 3 * image.getPlanes()[0].getBuffer().limit() / 2;
                    int n4 = n3;
                    CommonConvertUtils.zza(image.getFormat(), 5, SystemClock.elapsedRealtime(), mlImage.getHeight(), mlImage.getWidth(), n4, mlImage.getRotation());
                    inputImage = InputImage.fromMediaImage(image, mlImage.getRotation());
                }
            } else {
                ByteBuffer byteBuffer = ByteBufferExtractor.extract((MlImage)mlImage);
                int n5 = imageProperties.getImageFormat();
                Object object = n5 != 4 ? (n5 != 5 ? null : Integer.valueOf((int)842094169)) : Integer.valueOf((int)17);
                inputImage = null;
                if (object != null) {
                    CommonConvertUtils.zza(object, 3, SystemClock.elapsedRealtime(), mlImage.getHeight(), mlImage.getWidth(), byteBuffer.limit(), mlImage.getRotation());
                    inputImage = InputImage.fromByteBuffer(byteBuffer, mlImage.getWidth(), mlImage.getHeight(), mlImage.getRotation(), object);
                }
            }
        } else {
            Bitmap bitmap = BitmapExtractor.extract((MlImage)mlImage);
            CommonConvertUtils.zza(-1, 1, SystemClock.elapsedRealtime(), mlImage.getHeight(), mlImage.getWidth(), bitmap.getAllocationByteCount(), mlImage.getRotation());
            inputImage = InputImage.fromBitmap(bitmap, mlImage.getRotation());
        }
        if (inputImage != null) {
            zzmw.zza();
        }
        return inputImage;
    }

    public static int convertToAndroidImageFormat(int n2) {
        int n3 = 17;
        if (n2 != n3 && n2 != (n3 = 35) && n2 != (n3 = 842094169)) {
            return 0;
        }
        return n3;
    }

    public static int convertToMVRotation(int n2) {
        if (n2 != 0) {
            if (n2 != 90) {
                if (n2 != 180) {
                    if (n2 == 270) {
                        return 3;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Invalid rotation: ");
                    stringBuilder.append(n2);
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
                return 2;
            }
            return 1;
        }
        return 0;
    }

    public static void transformPointArray(Point[] arrpoint, Matrix matrix) {
        int n2 = arrpoint.length;
        float[] arrf = new float[n2 + n2];
        int n3 = 0;
        for (int i2 = 0; i2 < arrpoint.length; ++i2) {
            float f2 = arrpoint[i2].x;
            int n4 = i2 + i2;
            arrf[n4] = f2;
            arrf[n4 + 1] = arrpoint[i2].y;
        }
        matrix.mapPoints(arrf);
        while (n3 < arrpoint.length) {
            Point point = arrpoint[n3];
            int n5 = n3 + n3;
            point.set((int)arrf[n5], (int)arrf[n5 + 1]);
            ++n3;
        }
    }

    public static void transformPointF(PointF pointF, Matrix matrix) {
        float[] arrf = new float[]{pointF.x, pointF.y};
        matrix.mapPoints(arrf);
        pointF.set(arrf[0], arrf[1]);
    }

    public static void transformPointList(List<PointF> list, Matrix matrix) {
        int n2 = list.size();
        float[] arrf = new float[n2 + n2];
        int n3 = 0;
        for (int i2 = 0; i2 < list.size(); ++i2) {
            float f2 = ((PointF)list.get((int)i2)).x;
            int n4 = i2 + i2;
            arrf[n4] = f2;
            arrf[n4 + 1] = ((PointF)list.get((int)i2)).y;
        }
        matrix.mapPoints(arrf);
        while (n3 < list.size()) {
            PointF pointF = (PointF)list.get(n3);
            int n5 = n3 + n3;
            pointF.set(arrf[n5], arrf[n5 + 1]);
            ++n3;
        }
    }

    public static void transformRect(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        rect.set((int)rectF.left, (int)rectF.top, (int)rectF.right, (int)rectF.bottom);
    }

    private static void zza(int n2, int n3, long l2, int n4, int n5, int n6, int n7) {
        zzmu.zzb((zzmj)zzms.zzb((String)"vision-common"), (int)n2, (int)n3, (long)l2, (int)n4, (int)n5, (int)n6, (int)n7);
    }
}

