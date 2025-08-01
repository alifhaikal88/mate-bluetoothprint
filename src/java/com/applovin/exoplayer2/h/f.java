/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.SparseArray
 *  com.applovin.exoplayer2.e.l
 *  com.applovin.exoplayer2.k.i
 *  com.applovin.exoplayer2.k.i$a
 *  com.applovin.exoplayer2.k.o
 *  com.applovin.exoplayer2.k.o$a
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.reflect.Constructor
 */
package com.applovin.exoplayer2.h;

import android.content.Context;
import android.util.SparseArray;
import com.applovin.exoplayer2.e.l;
import com.applovin.exoplayer2.h.r;
import com.applovin.exoplayer2.h.u;
import com.applovin.exoplayer2.k.i;
import com.applovin.exoplayer2.k.o;
import java.lang.reflect.Constructor;

public final class f
implements r {
    private final i.a a;
    private final SparseArray<r> b;
    private final int[] c;
    private long d;
    private long e;
    private long f;
    private float g;
    private float h;

    public f(Context context, l l2) {
        this((i.a)new o.a(context), l2);
    }

    public f(i.a a2, l l2) {
        this.a = a2;
        SparseArray<r> sparseArray = f.a(a2, l2);
        this.b = sparseArray;
        this.c = new int[sparseArray.size()];
        for (int i2 = 0; i2 < this.b.size(); ++i2) {
            this.c[i2] = this.b.keyAt(i2);
        }
        this.d = -9223372036854775807L;
        this.e = -9223372036854775807L;
        this.f = -9223372036854775807L;
        this.g = -3.4028235E38f;
        this.h = -3.4028235E38f;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static SparseArray<r> a(i.a var0, l var1_1) {
        var2_2 = new SparseArray();
        try {
            var2_2.put(0, (Object)((r)Class.forName((String)"com.applovin.exoplayer2.source.dash.DashMediaSource$Factory").asSubclass(r.class).getConstructor(new Class[]{i.a.class}).newInstance(new Object[]{var0})));
            ** GOTO lbl-1000
        }
        catch (Exception v0) {
            try lbl-1000: // 2 sources:
            {
                var2_2.put(1, (Object)((r)Class.forName((String)"com.applovin.exoplayer2.source.smoothstreaming.SsMediaSource$Factory").asSubclass(r.class).getConstructor(new Class[]{i.a.class}).newInstance(new Object[]{var0})));
                ** GOTO lbl-1000
            }
            catch (Exception v1) {
                try lbl-1000: // 2 sources:
                {
                    var2_2.put(2, (Object)((r)Class.forName((String)"com.applovin.exoplayer2.source.hls.HlsMediaSource$Factory").asSubclass(r.class).getConstructor(new Class[]{i.a.class}).newInstance(new Object[]{var0})));
                    ** GOTO lbl-1000
                }
                catch (Exception v2) {
                    try lbl-1000: // 2 sources:
                    {
                        var2_2.put(3, (Object)((r)Class.forName((String)"com.applovin.exoplayer2.source.rtsp.RtspMediaSource$Factory").asSubclass(r.class).getConstructor(new Class[0]).newInstance(new Object[0])));
                    }
                    catch (Exception v3) {}
                }
            }
        }
        var2_2.put(4, (Object)new u.a(var0, var1_1));
        return var2_2;
    }
}

