/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.RemoteException
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.android.gms.dynamic.IObjectWrapper
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbf
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkk
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbnz
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbob
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbom
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 */
package com.google.mlkit.vision.text.bundled.common;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbf;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbkk;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbnz;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbob;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbom;
import com.google.mlkit.vision.text.pipeline.VkpTextRecognizerOptions;
import com.google.mlkit.vision.text.pipeline.zbi;
import com.google.mlkit.vision.text.pipeline.zbn;
import com.google.mlkit.vision.text.pipeline.zbo;

final class zba
extends zbob {
    private final Context zba;
    private final String zbb;
    private final String zbc;
    private final String zbd;
    private zbi zbe;

    zba(Context context, String string, String string2, String string3) {
        this.zba = context;
        this.zbb = string;
        this.zbc = string2;
        this.zbd = string3;
    }

    public final zbom zbb(IObjectWrapper iObjectWrapper, zbnz zbnz2) throws RemoteException {
        zbi zbi2 = this.zbe;
        if (zbi2 != null) {
            zbn zbn2 = ((zbi)Preconditions.checkNotNull((Object)zbi2)).zbb(iObjectWrapper, zbnz2, true);
            zbo zbo2 = zbn2.zbc();
            if (zbo2.zbe()) {
                return zbn2.zbb();
            }
            throw (Throwable)zbo2.zbb().zba();
        }
        throw new RemoteException("Process is started without initiation.");
    }

    public final void zbc() throws RemoteException {
        if (this.zbe == null) {
            zbi zbi2;
            System.loadLibrary((String)"mlkit_google_ocr_pipeline");
            String string = this.zbd;
            String string2 = string != null && !string.isEmpty() ? this.zbd : "";
            VkpTextRecognizerOptions.Builder builder = VkpTextRecognizerOptions.builder(this.zbb, this.zbc, string2);
            this.zbe = zbi2 = zbi.zba(this.zba, builder.build());
            zbo zbo2 = zbi2.zbc();
            if (zbo2.zbe()) {
                return;
            }
            throw (Throwable)zbo2.zbb().zba();
        }
    }

    public final void zbd() {
        zbi zbi2 = this.zbe;
        if (zbi2 != null) {
            zbi2.zbd();
            this.zbe = null;
        }
    }

    public final zbf[] zbe(IObjectWrapper iObjectWrapper, zbnz zbnz2) throws RemoteException {
        throw new RemoteException("#recognizeBitmap should not be triggered from text thick client.");
    }
}

