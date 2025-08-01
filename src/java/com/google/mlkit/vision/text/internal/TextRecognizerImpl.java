/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.common.Feature
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzmu
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzmw
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzmx
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzpe
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzpg
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzph
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzpi
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzpk
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzqs
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzrd
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzrg
 *  com.google.android.gms.tasks.Task
 *  com.google.android.odml.image.MlImage
 *  com.google.mlkit.vision.text.Text
 *  java.util.concurrent.Executor
 */
package com.google.mlkit.vision.text.internal;

import com.google.android.gms.common.Feature;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmu;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmw;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmx;
import com.google.android.gms.internal.mlkit_vision_text_common.zzpe;
import com.google.android.gms.internal.mlkit_vision_text_common.zzpg;
import com.google.android.gms.internal.mlkit_vision_text_common.zzph;
import com.google.android.gms.internal.mlkit_vision_text_common.zzpi;
import com.google.android.gms.internal.mlkit_vision_text_common.zzpk;
import com.google.android.gms.internal.mlkit_vision_text_common.zzqs;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrd;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrg;
import com.google.android.gms.tasks.Task;
import com.google.android.odml.image.MlImage;
import com.google.mlkit.common.sdkinternal.MLTask;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.common.internal.MobileVisionBase;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.TextRecognizerOptionsInterface;
import com.google.mlkit.vision.text.internal.LoggingUtils;
import com.google.mlkit.vision.text.internal.TextOptionalModuleUtils;
import com.google.mlkit.vision.text.internal.TextRecognizerTaskWithResource;
import java.util.concurrent.Executor;

public class TextRecognizerImpl
extends MobileVisionBase<Text>
implements TextRecognizer {
    private final TextRecognizerOptionsInterface zzb;

    TextRecognizerImpl(TextRecognizerTaskWithResource textRecognizerTaskWithResource, Executor executor, zzrd zzrd2, TextRecognizerOptionsInterface textRecognizerOptionsInterface) {
        super(textRecognizerTaskWithResource, executor);
        this.zzb = textRecognizerOptionsInterface;
        zzmx zzmx2 = new zzmx();
        zzmu zzmu2 = textRecognizerOptionsInterface.getIsThickClient() ? zzmu.zzc : zzmu.zzb;
        zzmx2.zze(zzmu2);
        zzpe zzpe2 = new zzpe();
        zzph zzph2 = new zzph();
        zzph2.zza(LoggingUtils.zza(textRecognizerOptionsInterface.getLoggingLanguageOption()));
        zzpe2.zze(zzph2.zzc());
        zzmx2.zzh(zzpe2.zzf());
        zzrd2.zzd(zzrg.zzg((zzmx)zzmx2, (int)1), zzmw.zzg);
    }

    @Override
    public final int getDetectorType() {
        return 4;
    }

    public final Feature[] getOptionalFeatures() {
        return TextOptionalModuleUtils.zza(this.zzb);
    }

    @Override
    public final Task<Text> process(MlImage mlImage) {
        return super.processBase(mlImage);
    }

    @Override
    public final Task<Text> process(InputImage inputImage) {
        return super.processBase(inputImage);
    }
}

