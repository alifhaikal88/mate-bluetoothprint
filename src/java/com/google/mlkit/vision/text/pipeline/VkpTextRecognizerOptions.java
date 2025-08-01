/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.mlkit.vision.text.pipeline;

import com.google.mlkit.vision.text.pipeline.zbc;

public abstract class VkpTextRecognizerOptions {
    public static Builder builder(String string, String string2, String string3) {
        zbc zbc2 = new zbc();
        zbc2.setConfigLabel(string);
        if (string2 == null) {
            string2 = "mlkit-google-ocr-models";
        }
        ((Builder)zbc2).setModelDir(string2);
        ((Builder)zbc2).setLanguageHint(string3);
        return zbc2;
    }

    abstract String zba();

    abstract String zbb();

    abstract String zbc();

    public static abstract class Builder {
        public abstract VkpTextRecognizerOptions build();

        abstract Builder setConfigLabel(String var1);

        public abstract Builder setLanguageHint(String var1);

        public abstract Builder setModelDir(String var1);
    }

}

