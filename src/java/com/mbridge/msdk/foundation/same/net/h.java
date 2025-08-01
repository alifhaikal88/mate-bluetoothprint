/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Process
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  javax.net.ssl.SSLSocketFactory
 */
package com.mbridge.msdk.foundation.same.net;

import android.content.Context;
import android.os.Process;
import com.mbridge.msdk.foundation.same.net.a.a;
import com.mbridge.msdk.foundation.same.net.c;
import com.mbridge.msdk.foundation.same.net.g;
import com.mbridge.msdk.foundation.same.net.i;
import com.mbridge.msdk.foundation.same.net.k;
import com.mbridge.msdk.foundation.same.net.stack.OkHttpStack;
import com.mbridge.msdk.foundation.tools.aa;
import javax.net.ssl.SSLSocketFactory;

public class h {
    private static final String a = "h";
    private com.mbridge.msdk.foundation.same.net.stack.a b;
    private g c;
    private c d;

    public h(Context context, SSLSocketFactory sSLSocketFactory, c c2) {
        this.b = new OkHttpStack();
        this.c = new com.mbridge.msdk.foundation.same.net.e.a(this.b, c2);
        this.d = c2;
    }

    public h(Context context, SSLSocketFactory sSLSocketFactory, c c2, com.mbridge.msdk.foundation.same.net.stack.a a2) {
        this.b = a2 == null ? new OkHttpStack() : a2;
        this.c = new com.mbridge.msdk.foundation.same.net.e.a(this.b, c2);
        this.d = c2;
    }

    public final void a(i i2) {
        Process.setThreadPriority((int)10);
        try {
            this.d.c(i2);
            if (i2.c()) {
                i2.a("network-discard-cancelled");
                this.d.b(i2);
                this.d.a(i2);
                return;
            }
            this.d.d(i2);
            k k2 = i2.a(this.c.a(i2));
            this.d.a(i2, k2);
            return;
        }
        catch (Exception exception) {
            String string = a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unhandled exception ");
            stringBuilder.append(exception.getMessage());
            aa.d(string, stringBuilder.toString());
            this.d.a(i2, new a(4, null));
            return;
        }
        catch (a a2) {
            this.d.a(i2, a2);
            return;
        }
    }
}

