/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.RemoteException
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.android.gms.dynamic.IObjectWrapper
 *  com.google.android.gms.dynamic.ObjectWrapper
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zboc
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zboe
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zboo
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.mlkit.vision.text.bundled.common;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zboc;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zboe;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zboo;
import com.google.mlkit.vision.text.bundled.common.zba;

public class BundledTextRecognizerCreator
extends zboe {
    public zba newTextRecognizer(IObjectWrapper iObjectWrapper) throws RemoteException {
        throw new RemoteException("Please use newTextRecognizerWithOptions instead.");
    }

    public zba newTextRecognizerWithOptions(IObjectWrapper iObjectWrapper, zboo zboo2) {
        return new zba((Context)Preconditions.checkNotNull((Object)((Context)ObjectWrapper.unwrap((IObjectWrapper)iObjectWrapper))), zboo2.zba(), zboo2.zbc(), zboo2.zbb());
    }
}

