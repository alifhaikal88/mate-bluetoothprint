/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Handler$Callback
 *  android.os.Message
 *  java.lang.Object
 */
package com.pgl.ssdk;

import android.os.Handler;
import android.os.Message;
import com.pgl.ssdk.l;

class k
implements Handler.Callback {
    final /* synthetic */ l a;

    k(l l2) {
        this.a = l2;
    }

    public boolean handleMessage(Message message) {
        if (l.a(this.a) >= l.c(this.a)) {
            l.a(this.a, false);
            l.a(this.a, 0);
            l.d(this.a).quit();
            return false;
        }
        if (l.e(this.a)) {
            l.a(this.a, false);
            l.a(this.a, 0);
            l.d(this.a).quit();
            return true;
        }
        l.g(this.a).sendEmptyMessageDelayed(1, (long)(1 * l.f(this.a)));
        l.b(this.a);
        return false;
    }
}

