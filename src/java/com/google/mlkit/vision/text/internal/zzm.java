/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzrd
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzro
 *  com.google.mlkit.common.sdkinternal.ExecutorSelector
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.Executor
 */
package com.google.mlkit.vision.text.internal;

import com.google.android.gms.internal.mlkit_vision_text_common.zzrd;
import com.google.android.gms.internal.mlkit_vision_text_common.zzro;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.TextRecognizerOptionsInterface;
import com.google.mlkit.vision.text.internal.TextRecognizerImpl;
import com.google.mlkit.vision.text.internal.TextRecognizerTaskWithResource;
import com.google.mlkit.vision.text.internal.zzn;
import java.util.concurrent.Executor;

public final class zzm {
    private final zzn zza;
    private final ExecutorSelector zzb;

    zzm(zzn zzn2, ExecutorSelector executorSelector) {
        this.zza = zzn2;
        this.zzb = executorSelector;
    }

    public final TextRecognizer zza(TextRecognizerOptionsInterface textRecognizerOptionsInterface) {
        return new TextRecognizerImpl((TextRecognizerTaskWithResource)this.zza.get((Object)textRecognizerOptionsInterface), this.zzb.getExecutorToUse(textRecognizerOptionsInterface.getExecutor()), zzro.zzb((String)textRecognizerOptionsInterface.getLoggingLibraryName()), textRecognizerOptionsInterface);
    }
}

