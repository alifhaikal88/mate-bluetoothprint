/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.HandlerThread
 *  android.os.Looper
 *  java.lang.Object
 *  java.lang.ref.WeakReference
 */
package com.bytedance.sdk.component.g.a;

import android.os.HandlerThread;
import android.os.Looper;
import com.bytedance.sdk.component.g.a.c;
import com.bytedance.sdk.component.utils.x;
import java.lang.ref.WeakReference;

public class b
extends x
implements c {
    private final HandlerThread b;

    b(HandlerThread handlerThread, x.a a2) {
        super(handlerThread.getLooper(), a2);
        this.b = handlerThread;
    }

    @Override
    public void a() {
        this.removeCallbacksAndMessages(null);
        if (this.a != null) {
            this.a.clear();
            this.a = null;
        }
    }

    public void a(x.a a2) {
        this.a = new WeakReference((Object)a2);
    }

    public void b() {
        HandlerThread handlerThread = this.b;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }
}

