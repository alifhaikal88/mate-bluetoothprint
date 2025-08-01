/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.common.internal.Objects
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.Executor
 *  java.util.concurrent.atomic.AtomicReference
 */
package com.google.mlkit.vision.text.chinese;

import com.google.android.gms.common.internal.Objects;
import com.google.mlkit.vision.text.TextRecognizerOptionsInterface;
import com.google.mlkit.vision.text.chinese.zza;
import com.google.mlkit.vision.text.internal.TextRecognizerOptionsUtils;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

public final class ChineseTextRecognizerOptions
implements TextRecognizerOptionsInterface {
    final AtomicReference zza = new AtomicReference();
    private final Executor zzb;

    /* synthetic */ ChineseTextRecognizerOptions(Executor executor, zza zza2) {
        this.zzb = executor;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ChineseTextRecognizerOptions)) {
            return false;
        }
        ChineseTextRecognizerOptions chineseTextRecognizerOptions = (ChineseTextRecognizerOptions)object;
        return Objects.equal((Object)this.zzb, (Object)chineseTextRecognizerOptions.zzb);
    }

    @Override
    public final String getConfigLabel() {
        return "taser_tflite_gocrchinese_and_latin_mbv2_aksara_layout_gcn_mobile";
    }

    @Override
    public final Executor getExecutor() {
        return this.zzb;
    }

    @Override
    public final boolean getIsThickClient() {
        return TextRecognizerOptionsUtils.isThickClient((AtomicReference<Boolean>)this.zza, "com.google.mlkit.dynamite.text.chinese");
    }

    @Override
    public final String getLanguageHint() {
        return "zh";
    }

    @Override
    public final int getLoggingEventId() {
        if (this.getIsThickClient()) {
            return 24316;
        }
        return 24330;
    }

    @Override
    public final int getLoggingLanguageOption() {
        return 2;
    }

    @Override
    public final String getLoggingLibraryName() {
        if (!this.getIsThickClient()) {
            return "play-services-mlkit-text-recognition-chinese";
        }
        return "text-recognition-chinese";
    }

    @Override
    public final String getLoggingLibraryNameForOptionalModule() {
        return "optional-module-text-chinese";
    }

    @Override
    public final String getModuleId() {
        if (!this.getIsThickClient()) {
            return "com.google.android.gms.mlkit_ocr_chinese";
        }
        return "com.google.mlkit.dynamite.text.chinese";
    }

    public int hashCode() {
        Object[] arrobject = new Object[]{this.zzb};
        return Objects.hashCode((Object[])arrobject);
    }

    public static class Builder {
        private Executor zza;

        public ChineseTextRecognizerOptions build() {
            return new ChineseTextRecognizerOptions(this.zza, null);
        }

        public Builder setExecutor(Executor executor) {
            this.zza = executor;
            return this;
        }
    }

}

