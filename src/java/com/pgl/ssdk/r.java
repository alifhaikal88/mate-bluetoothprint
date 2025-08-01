/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  java.lang.Object
 *  java.lang.ref.WeakReference
 */
package com.pgl.ssdk;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.pgl.ssdk.q;
import java.lang.ref.WeakReference;

public class r
extends Handler {
    protected WeakReference a;

    public r(Looper looper, q q2) {
        super(looper);
        if (q2 != null) {
            this.a = new WeakReference((Object)q2);
        }
    }

    public void handleMessage(Message message) {
        WeakReference weakReference = this.a;
        if (weakReference == null) {
            return;
        }
        q q2 = (q)weakReference.get();
        if (q2 != null && message != null) {
            q2.a(message);
        }
    }
}

