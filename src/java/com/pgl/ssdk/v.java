/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.HandlerThread
 *  android.os.Looper
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.ref.WeakReference
 */
package com.pgl.ssdk;

import android.os.HandlerThread;
import android.os.Looper;
import com.pgl.ssdk.q;
import com.pgl.ssdk.r;
import com.pgl.ssdk.w;
import java.lang.ref.WeakReference;

public class v
extends r
implements w {
    private final HandlerThread b;

    v(HandlerThread handlerThread, q q2) {
        super(handlerThread.getLooper(), q2);
        this.b = handlerThread;
    }

    public void a(q q2) {
        this.a = new WeakReference((Object)q2);
    }

    public void a(String string) {
        HandlerThread handlerThread = this.b;
        if (handlerThread != null) {
            handlerThread.setName(string);
        }
    }
}

