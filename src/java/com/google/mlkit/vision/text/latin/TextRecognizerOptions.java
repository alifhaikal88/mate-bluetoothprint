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
package com.google.mlkit.vision.text.latin;

import com.google.android.gms.common.internal.Objects;
import com.google.mlkit.vision.text.TextRecognizerOptionsInterface;
import com.google.mlkit.vision.text.internal.TextRecognizerOptionsUtils;
import com.google.mlkit.vision.text.latin.zza;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

public class TextRecognizerOptions
implements TextRecognizerOptionsInterface {
    public static final TextRecognizerOptions DEFAULT_OPTIONS = new Builder().build();
    final AtomicReference zza = new AtomicReference();
    private final Executor zzb;

    /* synthetic */ TextRecognizerOptions(Executor executor, zza zza2) {
        this.zzb = executor;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof TextRecognizerOptions)) {
            return false;
        }
        TextRecognizerOptions textRecognizerOptions = (TextRecognizerOptions)object;
        return Objects.equal((Object)this.zzb, (Object)textRecognizerOptions.zzb);
    }

    @Override
    public final String getConfigLabel() {
        return "taser_tflite_gocrlatin_mbv2_scriptid_aksara_layout_gcn_mobile";
    }

    @Override
    public final Executor getExecutor() {
        return this.zzb;
    }

    @Override
    public final boolean getIsThickClient() {
        return TextRecognizerOptionsUtils.isThickClient((AtomicReference)this.zza, (String)"com.google.mlkit.dynamite.text.latin");
    }

    @Override
    public final String getLanguageHint() {
        return "en";
    }

    @Override
    public final int getLoggingEventId() {
        if (this.getIsThickClient()) {
            return 24317;
        }
        return 24306;
    }

    @Override
    public final int getLoggingLanguageOption() {
        return 1;
    }

    @Override
    public final String getLoggingLibraryName() {
        if (!this.getIsThickClient()) {
            return "play-services-mlkit-text-recognition";
        }
        return "text-recognition";
    }

    @Override
    public final String getLoggingLibraryNameForOptionalModule() {
        return "optional-module-text-latin";
    }

    @Override
    public final String getModuleId() {
        if (!this.getIsThickClient()) {
            return "com.google.android.gms.vision.ocr";
        }
        return "com.google.mlkit.dynamite.text.latin";
    }

    public int hashCode() {
        Object[] arrobject = new Object[]{this.zzb};
        return Objects.hashCode((Object[])arrobject);
    }

    public static class Builder {
        private Executor zza;

        public TextRecognizerOptions build() {
            return new TextRecognizerOptions(this.zza, null);
        }

        public Builder setExecutor(Executor executor) {
            this.zza = executor;
            return this;
        }
    }

}

