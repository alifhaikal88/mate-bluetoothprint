/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.mlkit.vision.text.pipeline.VkpTextRecognizerOptions
 *  com.google.mlkit.vision.text.pipeline.VkpTextRecognizerOptions$Builder
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Objects
 */
package com.google.mlkit.vision.text.pipeline;

import com.google.mlkit.vision.text.pipeline.VkpTextRecognizerOptions;
import com.google.mlkit.vision.text.pipeline.zbd;
import com.google.mlkit.vision.text.pipeline.zbe;
import java.util.Objects;

final class zbc
extends VkpTextRecognizerOptions.Builder {
    private String zba;
    private String zbb;
    private String zbc;

    zbc() {
    }

    public final VkpTextRecognizerOptions build() {
        String string;
        String string2;
        String string3 = this.zba;
        if (string3 != null && (string2 = this.zbb) != null && (string = this.zbc) != null) {
            return new zbe(string3, string2, string, null);
        }
        StringBuilder stringBuilder = new StringBuilder();
        if (this.zba == null) {
            stringBuilder.append(" configLabel");
        }
        if (this.zbb == null) {
            stringBuilder.append(" modelDir");
        }
        if (this.zbc == null) {
            stringBuilder.append(" languageHint");
        }
        throw new IllegalStateException("Missing required properties:".concat(stringBuilder.toString()));
    }

    final VkpTextRecognizerOptions.Builder setConfigLabel(String string) {
        Objects.requireNonNull((Object)string, (String)"Null configLabel");
        this.zba = string;
        return this;
    }

    public final VkpTextRecognizerOptions.Builder setLanguageHint(String string) {
        Objects.requireNonNull((Object)string, (String)"Null languageHint");
        this.zbc = string;
        return this;
    }

    public final VkpTextRecognizerOptions.Builder setModelDir(String string) {
        Objects.requireNonNull((Object)string, (String)"Null modelDir");
        this.zbb = string;
        return this;
    }
}

