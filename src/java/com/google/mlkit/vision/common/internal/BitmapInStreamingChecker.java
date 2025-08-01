/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.SystemClock
 *  com.google.android.gms.common.internal.GmsLogger
 *  com.google.android.gms.common.internal.Preconditions
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.util.LinkedList
 *  java.util.concurrent.TimeUnit
 */
package com.google.mlkit.vision.common.internal;

import android.os.SystemClock;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.vision.common.InputImage;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;

public class BitmapInStreamingChecker {
    private static final GmsLogger zza = new GmsLogger("StreamingFormatChecker", "");
    private final LinkedList zzb = new LinkedList();
    private long zzc = -1L;

    public void check(InputImage inputImage) {
        if (inputImage.getFormat() != -1) {
            return;
        }
        long l2 = SystemClock.elapsedRealtime();
        this.zzb.add((Object)l2);
        if (this.zzb.size() > 5) {
            this.zzb.removeFirst();
        }
        if (this.zzb.size() == 5 && l2 - (Long)Preconditions.checkNotNull((Object)((Long)this.zzb.peekFirst())) < 5000L) {
            long l3 = this.zzc;
            if (l3 != -1L && l2 - l3 < TimeUnit.SECONDS.toMillis(5L)) {
                return;
            }
            this.zzc = l2;
            zza.w("StreamingFormatChecker", "ML Kit has detected that you seem to pass camera frames to the detector as a Bitmap object. This is inefficient. Please use YUV_420_888 format for camera2 API or NV21 format for (legacy) camera API and directly pass down the byte array to ML Kit.");
        }
    }
}

