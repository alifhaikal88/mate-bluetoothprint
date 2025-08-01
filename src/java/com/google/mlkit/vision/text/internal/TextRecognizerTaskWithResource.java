/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.SystemClock
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzem
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzen
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzep
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzer
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzmb
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzmf
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzmg
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzmi
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzmm
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzmo
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzmu
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzmv
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzmw
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzmx
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzpe
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzpg
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzph
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzpi
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzpk
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzqs
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzra
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzrc
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzrd
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzrf
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzrg
 *  com.google.mlkit.common.sdkinternal.MlKitContext
 *  com.google.mlkit.vision.common.internal.ImageUtils
 *  com.google.mlkit.vision.text.Text
 *  java.lang.Boolean
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.System
 *  java.util.concurrent.Executor
 */
package com.google.mlkit.vision.text.internal;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.internal.mlkit_vision_text_common.zzem;
import com.google.android.gms.internal.mlkit_vision_text_common.zzen;
import com.google.android.gms.internal.mlkit_vision_text_common.zzep;
import com.google.android.gms.internal.mlkit_vision_text_common.zzer;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmb;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmf;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmg;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmi;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmm;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmo;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmu;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmv;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmw;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmx;
import com.google.android.gms.internal.mlkit_vision_text_common.zzpe;
import com.google.android.gms.internal.mlkit_vision_text_common.zzpg;
import com.google.android.gms.internal.mlkit_vision_text_common.zzph;
import com.google.android.gms.internal.mlkit_vision_text_common.zzpi;
import com.google.android.gms.internal.mlkit_vision_text_common.zzpk;
import com.google.android.gms.internal.mlkit_vision_text_common.zzqs;
import com.google.android.gms.internal.mlkit_vision_text_common.zzra;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrc;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrd;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrf;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrg;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.MLTask;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.MLTaskInput;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.TaskQueue;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.common.internal.ImageUtils;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognizerOptionsInterface;
import com.google.mlkit.vision.text.internal.LoggingUtils;
import com.google.mlkit.vision.text.internal.zzl;
import com.google.mlkit.vision.text.internal.zzo;
import com.google.mlkit.vision.text.internal.zzp;
import java.util.concurrent.Executor;

public class TextRecognizerTaskWithResource
extends MLTask<Text, InputImage> {
    private static final TaskQueue taskQueue;
    static boolean zza = true;
    private static final ImageUtils zzb;
    private final zzl zzc;
    private final zzrd zzd;
    private final zzrf zze;
    private final TextRecognizerOptionsInterface zzf;

    static {
        zzb = ImageUtils.getInstance();
        taskQueue = new TaskQueue();
    }

    TextRecognizerTaskWithResource(zzrd zzrd2, zzl zzl2, TextRecognizerOptionsInterface textRecognizerOptionsInterface) {
        super(taskQueue);
        this.zzd = zzrd2;
        this.zzc = zzl2;
        this.zze = zzrf.zza((Context)MlKitContext.getInstance().getApplicationContext());
        this.zzf = textRecognizerOptionsInterface;
    }

    private final void zzf(zzmv zzmv2, long l, InputImage inputImage) {
        long l2 = SystemClock.elapsedRealtime() - l;
        zzo zzo2 = new zzo(this, l2, zzmv2, inputImage);
        this.zzd.zzf((zzrc)zzo2, zzmw.zzf);
        zzen zzen2 = new zzen();
        zzen2.zza(zzmv2);
        zzen2.zzb(Boolean.valueOf((boolean)zza));
        zzph zzph2 = new zzph();
        zzph2.zza(LoggingUtils.zza(this.zzf.getLoggingLanguageOption()));
        zzen2.zzc(zzph2.zzc());
        zzep zzep2 = zzen2.zzd();
        zzp zzp2 = new zzp(this);
        zzrd zzrd2 = this.zzd;
        zzmw zzmw2 = zzmw.zzbi;
        Executor executor = MLTaskExecutor.workerThreadExecutor();
        zzra zzra2 = new zzra(zzrd2, zzmw2, (Object)zzep2, l2, zzp2);
        executor.execute((Runnable)zzra2);
        long l3 = System.currentTimeMillis();
        zzrf zzrf2 = this.zze;
        int n = this.zzf.getLoggingEventId();
        long l4 = l3 - l2;
        zzrf2.zzc(n, zzmv2.zza(), l4, l3);
    }

    @Override
    public final void load() throws MlKitException {
        TextRecognizerTaskWithResource textRecognizerTaskWithResource = this;
        synchronized (textRecognizerTaskWithResource) {
            this.zzc.zzb();
            return;
        }
    }

    @Override
    public final void release() {
        TextRecognizerTaskWithResource textRecognizerTaskWithResource = this;
        synchronized (textRecognizerTaskWithResource) {
            zza = true;
            this.zzc.zzc();
            return;
        }
    }

    final /* synthetic */ zzqs zzc(long l, zzmv zzmv2, InputImage inputImage) {
        zzpe zzpe2 = new zzpe();
        zzmm zzmm2 = new zzmm();
        zzmm2.zzc(Long.valueOf((long)l));
        zzmm2.zzd(zzmv2);
        zzmm2.zze(Boolean.valueOf((boolean)zza));
        Boolean bl = true;
        zzmm2.zza(bl);
        zzmm2.zzb(bl);
        zzpe2.zzd(zzmm2.zzf());
        ImageUtils imageUtils = zzb;
        int n = imageUtils.getMobileVisionImageFormat(inputImage);
        int n2 = imageUtils.getMobileVisionImageSize(inputImage);
        zzmf zzmf2 = new zzmf();
        zzmg zzmg2 = n != -1 ? (n != 35 ? (n != 842094169 ? (n != 16 ? (n != 17 ? zzmg.zza : zzmg.zzc) : zzmg.zzb) : zzmg.zzd) : zzmg.zze) : zzmg.zzg;
        zzmf2.zza(zzmg2);
        zzmf2.zzb(Integer.valueOf((int)n2));
        zzpe2.zzc(zzmf2.zzd());
        zzph zzph2 = new zzph();
        zzph2.zza(LoggingUtils.zza(this.zzf.getLoggingLanguageOption()));
        zzpe2.zze(zzph2.zzc());
        zzpg zzpg2 = zzpe2.zzf();
        zzmx zzmx2 = new zzmx();
        zzmu zzmu2 = this.zzf.getIsThickClient() ? zzmu.zzc : zzmu.zzb;
        zzmx2.zze(zzmu2);
        zzmx2.zzh(zzpg2);
        return zzrg.zzf((zzmx)zzmx2);
    }

    final /* synthetic */ zzqs zzd(zzep zzep2, int n, zzmb zzmb2) {
        zzmx zzmx2 = new zzmx();
        zzmu zzmu2 = this.zzf.getIsThickClient() ? zzmu.zzc : zzmu.zzb;
        zzmx2.zze(zzmu2);
        zzem zzem2 = new zzem();
        zzem2.zza(Integer.valueOf((int)n));
        zzem2.zzc(zzep2);
        zzem2.zzb(zzmb2);
        zzmx2.zzd(zzem2.zze());
        return zzrg.zzf((zzmx)zzmx2);
    }

    public final Text zze(InputImage inputImage) throws MlKitException {
        TextRecognizerTaskWithResource textRecognizerTaskWithResource = this;
        synchronized (textRecognizerTaskWithResource) {
            long l = SystemClock.elapsedRealtime();
            try {
                Text text = this.zzc.zza(inputImage);
                this.zzf(zzmv.zza, l, inputImage);
                zza = false;
                return text;
            }
            catch (MlKitException mlKitException) {
                zzmv zzmv2 = mlKitException.getErrorCode() == 14 ? zzmv.zzk : zzmv.zzV;
                this.zzf(zzmv2, l, inputImage);
                throw mlKitException;
            }
        }
    }
}

