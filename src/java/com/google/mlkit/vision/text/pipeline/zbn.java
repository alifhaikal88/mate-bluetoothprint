/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkz
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbom
 *  com.google.mlkit.vision.text.pipeline.zba
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.google.mlkit.vision.text.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkz;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbom;
import com.google.mlkit.vision.text.pipeline.zba;
import com.google.mlkit.vision.text.pipeline.zbo;
import java.util.List;

public abstract class zbn {
    public static zbn zbe(zbo zbo2) {
        return new zba(zbo2, new zbom("", (List)zbkz.zbh()), zbkz.zbh(), false);
    }

    public abstract zbkz zba();

    public abstract zbom zbb();

    public abstract zbo zbc();

    public abstract boolean zbd();
}

