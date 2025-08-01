/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.common.Feature
 *  com.google.mlkit.common.sdkinternal.OptionalModuleUtils
 *  java.lang.Object
 */
package com.google.mlkit.vision.text.internal;

import com.google.android.gms.common.Feature;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.google.mlkit.vision.text.TextRecognizerOptionsInterface;

public final class TextOptionalModuleUtils {
    private TextOptionalModuleUtils() {
    }

    static Feature[] zza(TextRecognizerOptionsInterface textRecognizerOptionsInterface) {
        if (textRecognizerOptionsInterface.getIsThickClient()) {
            return OptionalModuleUtils.EMPTY_FEATURES;
        }
        switch (textRecognizerOptionsInterface.getLoggingLanguageOption()) {
            default: {
                Feature[] arrfeature = new Feature[]{OptionalModuleUtils.FEATURE_OCR};
                return arrfeature;
            }
            case 6: 
            case 7: {
                Feature[] arrfeature = new Feature[]{OptionalModuleUtils.FEATURE_OCR_COMMON};
                return arrfeature;
            }
            case 5: {
                Feature[] arrfeature = new Feature[]{OptionalModuleUtils.FEATURE_OCR_KOREAN};
                return arrfeature;
            }
            case 4: {
                Feature[] arrfeature = new Feature[]{OptionalModuleUtils.FEATURE_OCR_JAPANESE};
                return arrfeature;
            }
            case 3: {
                Feature[] arrfeature = new Feature[]{OptionalModuleUtils.FEATURE_OCR_DEVANAGARI};
                return arrfeature;
            }
            case 2: 
        }
        Feature[] arrfeature = new Feature[]{OptionalModuleUtils.FEATURE_OCR_CHINESE};
        return arrfeature;
    }
}

