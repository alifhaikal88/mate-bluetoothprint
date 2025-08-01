/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.RemoteException
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkk
 *  com.google.mlkit.vision.text.pipeline.zbb
 *  java.lang.Object
 */
package com.google.mlkit.vision.text.pipeline;

import android.os.RemoteException;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkk;
import com.google.mlkit.vision.text.pipeline.zbb;

public abstract class zbo {
    static zbo zbc(int n2, RemoteException remoteException) {
        return new zbb(n2, zbkk.zbe((Object)remoteException));
    }

    public static zbo zbd() {
        return new zbb(0, zbkk.zbd());
    }

    public abstract int zba();

    public abstract zbkk zbb();

    public final boolean zbe() {
        return !this.zbb().zbc();
    }
}

