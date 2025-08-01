/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.google.android.gms.dynamite.DynamiteModule
 *  com.google.mlkit.common.sdkinternal.MlKitContext
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.atomic.AtomicReference
 */
package com.google.mlkit.vision.text.internal;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import java.util.concurrent.atomic.AtomicReference;

public final class TextRecognizerOptionsUtils {
    private TextRecognizerOptionsUtils() {
    }

    public static boolean isThickClient(AtomicReference<Boolean> atomicReference, String string) {
        if (atomicReference.get() != null) {
            return (Boolean)atomicReference.get();
        }
        boolean bl = DynamiteModule.getLocalVersion((Context)MlKitContext.getInstance().getApplicationContext(), (String)string) > 0;
        atomicReference.set((Object)bl);
        return bl;
    }
}

