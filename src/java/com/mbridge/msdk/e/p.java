/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.mbridge.msdk.e.a
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  org.json.JSONObject
 */
package com.mbridge.msdk.e;

import android.util.Log;
import com.mbridge.msdk.e.a;
import com.mbridge.msdk.e.e;
import com.mbridge.msdk.e.g;
import com.mbridge.msdk.e.h;
import com.mbridge.msdk.e.l;
import com.mbridge.msdk.e.y;
import org.json.JSONObject;

final class p
implements l {
    private final g a;

    public p(g g2) {
        this.a = g2;
    }

    @Override
    public final void a(e e2) {
        if (y.a(this.a)) {
            return;
        }
        this.a.a(e2);
    }

    @Override
    public final long[] a() {
        if (y.a(this.a)) {
            return new long[]{0L, 0L};
        }
        return this.a.a();
    }

    @Override
    public final void b(e e2) {
        if (y.a(this.a)) {
            return;
        }
        try {
            h h2 = e2.i();
            if (y.b(h2)) {
                e2.a(h2.a(e2));
            }
            this.a.b(e2);
            return;
        }
        catch (Exception exception) {
            if (a.a) {
                Log.e((String)"TrackManager", (String)"process event error", (Throwable)exception);
            }
            return;
        }
    }
}

