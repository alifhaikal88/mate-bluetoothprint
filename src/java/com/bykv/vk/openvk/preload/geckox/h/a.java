/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bykv.vk.openvk.preload.geckox.h;

import android.util.Log;
import com.bykv.vk.openvk.preload.a.f;
import com.bykv.vk.openvk.preload.geckox.c.b;
import com.bykv.vk.openvk.preload.geckox.h.c;

final class a
implements c {
    a() {
    }

    @Override
    public final void a(String string2, String string3, Throwable throwable) {
        Log.w((String)string2, (String)string3, (Throwable)throwable);
    }

    @Override
    public final /* varargs */ void a(String string2, Object ... arrobject) {
        if (arrobject == null) {
            Log.d((String)string2, (String)"null");
            return;
        }
        try {
            Log.d((String)string2, (String)b.a().a.a(arrobject));
        }
        catch (Throwable throwable) {}
    }

    @Override
    public final void b(String string2, String string3, Throwable throwable) {
        Log.e((String)string2, (String)string3, (Throwable)throwable);
    }
}

