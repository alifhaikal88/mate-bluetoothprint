/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.common.internal.Objects
 *  com.google.mlkit.vision.text.internal.TextRecognizerOptionsUtils
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.Executor
 *  java.util.concurrent.atomic.AtomicReference
 */
package com.google.mlkit.vision.text.korean;

import com.google.android.gms.common.internal.Objects;
import com.google.mlkit.vision.text.TextRecognizerOptionsInterface;
import com.google.mlkit.vision.text.internal.TextRecognizerOptionsUtils;
import com.google.mlkit.vision.text.korean.zza;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

public final class KoreanTextRecognizerOptions
implements TextRecognizerOptionsInterface {
    final AtomicReference zza = new AtomicReference();
    private final Executor zzb;

    /* synthetic */ KoreanTextRecognizerOptions(Executor executor, zza zza2) {
        this.zzb = executor;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof KoreanTextRecognizerOptions)) {
            return false;
        }
        KoreanTextRecognizerOptions koreanTextRecognizerOptions = (KoreanTextRecognizerOptions)object;
        return Objects.equal((Object)this.zzb, (Object)koreanTextRecognizerOptions.zzb);
    }

    @Override
    public final String getConfigLabel() {
        return "taser_tflite_gocrkorean_and_latin_mbv2_aksara_layout_gcn_mobile";
    }

    @Override
    public final Executor getExecutor() {
        return this.zzb;
    }

    @Override
    public final boolean getIsThickClient() {
        return TextRecognizerOptionsUtils.isThickClient((AtomicReference)this.zza, (String)"com.google.mlkit.dynamite.text.korean");
    }

    @Override
    public final String getLanguageHint() {
        return "ko";
    }

    @Override
    public final int getLoggingEventId() {
        if (this.getIsThickClient()) {
            return 24319;
        }
        return 24333;
    }

    @Override
    public final int getLoggingLanguageOption() {
        return 5;
    }

    @Override
    public final String getLoggingLibraryName() {
        if (!this.getIsThickClient()) {
            return "play-services-mlkit-text-recognition-korean";
        }
        return "text-recognition-korean";
    }

    @Override
    public final String getLoggingLibraryNameForOptionalModule() {
        return "optional-module-text-korean";
    }

    @Override
    public final String getModuleId() {
        if (!this.getIsThickClient()) {
            return "com.google.android.gms.mlkit_ocr_korean";
        }
        return "com.google.mlkit.dynamite.text.korean";
    }

    public int hashCode() {
        Object[] arrobject = new Object[]{this.zzb};
        return Objects.hashCode((Object[])arrobject);
    }

    public static class Builder {
        private Executor zza;

        public KoreanTextRecognizerOptions build() {
            return new KoreanTextRecognizerOptions(this.zza, null);
        }

        public Builder setExecutor(Executor executor) {
            this.zza = executor;
            return this;
        }
    }

}

