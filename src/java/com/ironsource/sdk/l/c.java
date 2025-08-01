/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  com.ironsource.environment.a
 *  com.ironsource.environment.a$1
 *  com.ironsource.sdk.utils.Logger
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.ironsource.sdk.l;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ironsource.environment.a;
import com.ironsource.sdk.g.e;
import com.ironsource.sdk.l.f;
import com.ironsource.sdk.utils.Logger;

public final class c
extends Handler {
    public f a;

    public c(Looper looper) {
        super(looper);
    }

    public final void handleMessage(Message message) {
        if (this.a == null) {
            StringBuilder stringBuilder = new StringBuilder("OnPreCacheCompletion listener is null, msg: ");
            stringBuilder.append(message.toString());
            Logger.i((String)"DownloadHandler", (String)stringBuilder.toString());
            return;
        }
        try {
            if (message.what != 1016) {
                e e2 = new e(message.what, a.1.a((int)message.what));
                this.a.a((com.ironsource.sdk.h.c)((Object)message.obj), e2);
                return;
            }
            this.a.a((com.ironsource.sdk.h.c)((Object)message.obj));
            return;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder("handleMessage | Got exception: ");
            stringBuilder.append(throwable.getMessage());
            Logger.i((String)"DownloadHandler", (String)stringBuilder.toString());
            throwable.printStackTrace();
            return;
        }
    }
}

