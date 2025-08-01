/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkk
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.google.mlkit.vision.text.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkk;
import com.google.mlkit.vision.text.pipeline.zbo;

final class zbb
extends zbo {
    private final int zba;
    private final zbkk zbb;

    zbb(int n2, zbkk zbkk2) {
        this.zba = n2;
        this.zbb = zbkk2;
    }

    public final boolean equals(Object object) {
        zbo zbo2;
        if (object == this) {
            return true;
        }
        return object instanceof zbo && this.zba == (zbo2 = (zbo)object).zba() && this.zbb.equals((Object)zbo2.zbb());
    }

    public final int hashCode() {
        int n2 = 1000003 ^ this.zba;
        return this.zbb.hashCode() ^ n2 * 1000003;
    }

    public final String toString() {
        int n2 = this.zba;
        String string = this.zbb.toString();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VkpStatus{exceptionType=");
        stringBuilder.append(n2);
        stringBuilder.append(", remoteException=");
        stringBuilder.append(string);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    @Override
    public final int zba() {
        return this.zba;
    }

    @Override
    public final zbkk zbb() {
        return this.zbb;
    }
}

