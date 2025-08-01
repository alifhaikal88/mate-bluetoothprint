/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Message
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.ironsource.sdk.l;

import android.os.Handler;
import android.os.Message;
import com.ironsource.sdk.h.c;
import com.ironsource.sdk.l.a;
import com.ironsource.sdk.l.b;
import com.ironsource.sdk.l.e;
import com.ironsource.sdk.utils.IronSourceStorageUtils;

final class g
implements Runnable {
    private final Handler a;
    private final a b;

    g(a a2, Handler handler) {
        this.b = a2;
        this.a = handler;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void run() {
        int n2;
        c c2 = new c(this.b.a.getParent(), this.b.a.getName());
        Message message = new Message();
        message.obj = c2;
        String string = IronSourceStorageUtils.makeDir(c2.getParent());
        if (string == null) {
            n2 = 1020;
        } else {
            a a2 = new a(c2, this.b.b, this.b.c, this.b.d, this.b.e);
            b b2 = new e(a2, string, 3L).a();
            n2 = b2.b == 200 ? 1016 : b2.b;
        }
        message.what = n2;
        this.a.sendMessage(message);
    }
}

