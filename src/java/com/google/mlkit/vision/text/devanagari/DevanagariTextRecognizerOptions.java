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
package com.google.mlkit.vision.text.devanagari;

import com.google.android.gms.common.internal.Objects;
import com.google.mlkit.vision.text.TextRecognizerOptionsInterface;
import com.google.mlkit.vision.text.devanagari.zza;
import com.google.mlkit.vision.text.internal.TextRecognizerOptionsUtils;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

public final class DevanagariTextRecognizerOptions
implements TextRecognizerOptionsInterface {
    final AtomicReference zza = new AtomicReference();
    private final Executor zzb;

    /* synthetic */ DevanagariTextRecognizerOptions(Executor executor, zza zza2) {
        this.zzb = executor;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof DevanagariTextRecognizerOptions)) {
            return false;
        }
        DevanagariTextRecognizerOptions devanagariTextRecognizerOptions = (DevanagariTextRecognizerOptions)object;
        return Objects.equal((Object)this.zzb, (Object)devanagariTextRecognizerOptions.zzb);
    }

    @Override
    public final String getConfigLabel() {
        return "taser_tflite_gocrdevanagari_and_latin_mbv2_aksara_layout_gcn_mobile";
    }

    @Override
    public final Executor getExecutor() {
        return this.zzb;
    }

    @Override
    public final boolean getIsThickClient() {
        return TextRecognizerOptionsUtils.isThickClient((AtomicReference)this.zza, (String)"com.google.mlkit.dynamite.text.devanagari");
    }

    @Override
    public final String getLanguageHint() {
        return "hi";
    }

    @Override
    public final int getLoggingEventId() {
        if (this.getIsThickClient()) {
            return 24320;
        }
        return 24331;
    }

    @Override
    public final int getLoggingLanguageOption() {
        return 3;
    }

    @Override
    public final String getLoggingLibraryName() {
        if (!this.getIsThickClient()) {
            return "play-services-mlkit-text-recognition-devanagari";
        }
        return "text-recognition-devanagari";
    }

    @Override
    public final String getLoggingLibraryNameForOptionalModule() {
        return "optional-module-text-devanagari";
    }

    @Override
    public final String getModuleId() {
        if (!this.getIsThickClient()) {
            return "com.google.android.gms.mlkit_ocr_devanagari";
        }
        return "com.google.mlkit.dynamite.text.devanagari";
    }

    public int hashCode() {
        Object[] arrobject = new Object[]{this.zzb};
        return Objects.hashCode((Object[])arrobject);
    }

    public static class Builder {
        private Executor zza;

        public DevanagariTextRecognizerOptions build() {
            return new DevanagariTextRecognizerOptions(this.zza, null);
        }

        public Builder setExecutor(Executor executor) {
            this.zza = executor;
            return this;
        }
    }

}

