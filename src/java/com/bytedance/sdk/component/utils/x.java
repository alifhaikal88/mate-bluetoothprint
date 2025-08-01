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
package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

public class x
extends Handler {
    protected WeakReference<a> a;

    public x(Looper looper, a a2) {
        super(looper);
        if (a2 != null) {
            this.a = new WeakReference((Object)a2);
        }
    }

    public x(a a2) {
        if (a2 != null) {
            this.a = new WeakReference((Object)a2);
        }
    }

    public void handleMessage(Message message) {
        WeakReference<a> weakReference = this.a;
        if (weakReference == null) {
            return;
        }
        a a2 = (a)weakReference.get();
        if (a2 != null && message != null) {
            a2.a(message);
        }
    }

    public static interface a {
        public void a(Message var1);
    }

}

