/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.mlkit.vision.text.pipeline.VkpTextRecognizerOptions
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.google.mlkit.vision.text.pipeline;

import com.google.mlkit.vision.text.pipeline.VkpTextRecognizerOptions;
import com.google.mlkit.vision.text.pipeline.zbd;

final class zbe
extends VkpTextRecognizerOptions {
    private final String zba;
    private final String zbb;
    private final String zbc;

    /* synthetic */ zbe(String string, String string2, String string3, zbd zbd2) {
        this.zba = string;
        this.zbb = string2;
        this.zbc = string3;
    }

    public final boolean equals(Object object) {
        VkpTextRecognizerOptions vkpTextRecognizerOptions;
        if (object == this) {
            return true;
        }
        return object instanceof VkpTextRecognizerOptions && this.zba.equals((Object)(vkpTextRecognizerOptions = (VkpTextRecognizerOptions)object).zba()) && this.zbb.equals((Object)vkpTextRecognizerOptions.zbc()) && this.zbc.equals((Object)vkpTextRecognizerOptions.zbb());
    }

    public final int hashCode() {
        int n2 = 1000003 ^ this.zba.hashCode();
        int n3 = this.zbb.hashCode() ^ n2 * 1000003;
        return this.zbc.hashCode() ^ n3 * 1000003;
    }

    public final String toString() {
        String string = this.zba;
        String string2 = this.zbb;
        String string3 = this.zbc;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VkpTextRecognizerOptions{configLabel=");
        stringBuilder.append(string);
        stringBuilder.append(", modelDir=");
        stringBuilder.append(string2);
        stringBuilder.append(", languageHint=");
        stringBuilder.append(string3);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    final String zba() {
        return this.zba;
    }

    final String zbb() {
        return this.zbc;
    }

    final String zbc() {
        return this.zbb;
    }
}

