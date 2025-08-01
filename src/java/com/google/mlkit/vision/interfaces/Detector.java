/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  android.graphics.Matrix
 *  android.media.Image
 *  androidx.lifecycle.LifecycleObserver
 *  com.google.android.gms.tasks.Task
 *  java.io.Closeable
 *  java.lang.Object
 *  java.lang.annotation.Annotation
 *  java.lang.annotation.Retention
 *  java.lang.annotation.RetentionPolicy
 *  java.nio.ByteBuffer
 */
package com.google.mlkit.vision.interfaces;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import androidx.lifecycle.LifecycleObserver;
import com.google.android.gms.tasks.Task;
import java.io.Closeable;
import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

public interface Detector<DetectionResultT>
extends Closeable,
LifecycleObserver {
    public static final int TYPE_BARCODE_SCANNING = 1;
    public static final int TYPE_DOCUMENT_DETECTION = 10;
    public static final int TYPE_FACE_DETECTION = 2;
    public static final int TYPE_IMAGE_CAPTIONING = 9;
    public static final int TYPE_IMAGE_LABELING = 3;
    public static final int TYPE_OBJECT_DETECTION = 5;
    public static final int TYPE_POSE_DETECTION = 6;
    public static final int TYPE_SEGMENTATION = 7;
    public static final int TYPE_SELFIE_FACE_DETECTION = 8;
    public static final int TYPE_TEXT_RECOGNITION = 4;

    public int getDetectorType();

    public Task<DetectionResultT> process(Bitmap var1, int var2);

    public Task<DetectionResultT> process(Image var1, int var2);

    public Task<DetectionResultT> process(Image var1, int var2, Matrix var3);

    public Task<DetectionResultT> process(ByteBuffer var1, int var2, int var3, int var4, int var5);

    @Retention(value=RetentionPolicy.CLASS)
    public static @interface DetectorType {
    }

}

