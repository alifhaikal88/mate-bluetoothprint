/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  com.ironsource.environment.a
 *  com.ironsource.environment.a$1
 *  com.ironsource.sdk.l.f
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.ironsource.sdk.h;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ironsource.environment.a;
import com.ironsource.sdk.g.e;
import com.ironsource.sdk.h.c;
import com.ironsource.sdk.l.f;
import java.util.concurrent.ConcurrentHashMap;

public final class a
extends Handler {
    public final ConcurrentHashMap<String, f> a = new ConcurrentHashMap();

    public a(Looper looper) {
        super(looper);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void handleMessage(Message message) {
        f f2;
        String string;
        boolean bl;
        c c2;
        block7 : {
            block6 : {
                block5 : {
                    try {
                        c2 = (c)((Object)message.obj);
                        string = c2.getPath();
                        f2 = (f)this.a.get((Object)string);
                        if (f2 == null) {
                            return;
                        }
                        int n2 = message.what;
                        if (n2 != 1016 && n2 != 1015) break block5;
                        break block6;
                    }
                    catch (Throwable throwable) {
                        throwable.printStackTrace();
                        return;
                    }
                }
                bl = false;
                break block7;
            }
            bl = true;
        }
        if (bl) {
            f2.a(c2);
        } else {
            f2.a(c2, new e(message.what, a.1.a((int)message.what)));
        }
        this.a.remove((Object)string);
    }
}

