/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkz
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbom
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Objects
 */
package com.google.mlkit.vision.text.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkz;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbom;
import com.google.mlkit.vision.text.pipeline.zbn;
import com.google.mlkit.vision.text.pipeline.zbo;
import java.util.Objects;

final class zba
extends zbn {
    private final zbo zba;
    private final zbom zbb;
    private final zbkz zbc;
    private final boolean zbd;

    zba(zbo zbo2, zbom zbom2, zbkz zbkz2, boolean bl) {
        this.zba = zbo2;
        this.zbb = zbom2;
        Objects.requireNonNull((Object)zbkz2, (String)"Null lineBoxParcels");
        this.zbc = zbkz2;
        this.zbd = bl;
    }

    public final boolean equals(Object object) {
        zbn zbn2;
        if (object == this) {
            return true;
        }
        return object instanceof zbn && this.zba.equals((Object)(zbn2 = (zbn)object).zbc()) && this.zbb.equals((Object)zbn2.zbb()) && this.zbc.equals((Object)zbn2.zba()) && this.zbd == zbn2.zbd();
    }

    public final int hashCode() {
        int n2 = 1000003 ^ this.zba.hashCode();
        int n3 = this.zbb.hashCode() ^ n2 * 1000003;
        int n4 = this.zbc.hashCode() ^ n3 * 1000003;
        int n5 = true != this.zbd ? 1237 : 1231;
        return n5 ^ n4 * 1000003;
    }

    public final String toString() {
        String string = this.zba.toString();
        String string2 = this.zbb.toString();
        String string3 = this.zbc.toString();
        boolean bl = this.zbd;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VkpResults{status=");
        stringBuilder.append(string);
        stringBuilder.append(", textParcel=");
        stringBuilder.append(string2);
        stringBuilder.append(", lineBoxParcels=");
        stringBuilder.append(string3);
        stringBuilder.append(", fromColdCall=");
        stringBuilder.append(bl);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    @Override
    public final zbkz zba() {
        return this.zbc;
    }

    @Override
    public final zbom zbb() {
        return this.zbb;
    }

    @Override
    public final zbo zbc() {
        return this.zba;
    }

    @Override
    public final boolean zbd() {
        return this.zbd;
    }
}

