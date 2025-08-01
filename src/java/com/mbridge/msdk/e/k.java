/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.util.Log
 *  com.mbridge.msdk.e.a
 *  com.mbridge.msdk.e.b
 *  com.mbridge.msdk.e.c
 *  com.mbridge.msdk.e.d
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.IllegalStateException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.UUID
 *  org.json.JSONObject
 */
package com.mbridge.msdk.e;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.e.a.a.a;
import com.mbridge.msdk.e.b;
import com.mbridge.msdk.e.c;
import com.mbridge.msdk.e.d;
import com.mbridge.msdk.e.e;
import com.mbridge.msdk.e.f;
import com.mbridge.msdk.e.g;
import com.mbridge.msdk.e.j;
import com.mbridge.msdk.e.l;
import com.mbridge.msdk.e.m;
import com.mbridge.msdk.e.n;
import com.mbridge.msdk.e.o;
import com.mbridge.msdk.e.p;
import com.mbridge.msdk.e.r;
import com.mbridge.msdk.e.t;
import com.mbridge.msdk.e.v;
import com.mbridge.msdk.e.w;
import com.mbridge.msdk.e.x;
import com.mbridge.msdk.e.y;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

class k {
    private static x a;
    private static String o = "";
    private final String b;
    private final m c;
    private Context d;
    private w e;
    private JSONObject f;
    private List<String> g;
    private List<String> h;
    private volatile c i;
    private volatile l j;
    private volatile d k;
    private volatile j l;
    private volatile r m;
    private volatile boolean n = true;
    private n p;

    k(String string2, m m2) {
        this.b = string2;
        this.c = m2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    final String a() {
        boolean bl;
        if (y.a((Object)this.d)) return "";
        if (y.a(this.e)) {
            return "";
        }
        this.n().a();
        this.n = false;
        if (TextUtils.isEmpty((CharSequence)o)) {
            o = UUID.randomUUID().toString();
        }
        if (bl = y.a(a)) return o;
        try {
            a.a(this.b(), this.b, this.c);
            t.a().b();
            return o;
        }
        catch (Exception exception) {
            try {
                if (!com.mbridge.msdk.e.a.a) return o;
                Log.e((String)"TrackManager", (String)"track manager start exception", (Throwable)exception);
                return o;
            }
            catch (Exception exception2) {
                if (com.mbridge.msdk.e.a.a) {
                    Log.e((String)"TrackManager", (String)"start error", (Throwable)exception2);
                }
                this.n = true;
            }
        }
        return "";
    }

    final void a(Context context) {
        this.d = context;
    }

    final void a(w w2) {
        this.e = w2;
    }

    final void a(JSONObject jSONObject) {
        this.f = jSONObject;
    }

    final boolean a(e e2) {
        block13 : {
            String string2;
            List<String> list;
            block12 : {
                block11 : {
                    if (y.a(e2)) {
                        return false;
                    }
                    f f2 = this.d().j;
                    if (y.b(f2)) {
                        try {
                            boolean bl = f2.a(e2);
                            return bl;
                        }
                        catch (Exception exception) {
                            if (!com.mbridge.msdk.e.a.a) break block11;
                            Log.e((String)"TrackManager", (String)"event filter apply exception", (Throwable)exception);
                        }
                    }
                }
                if (TextUtils.isEmpty((CharSequence)(string2 = e2.a()))) {
                    return false;
                }
                List<String> list2 = this.h;
                if (list2 != null) {
                    boolean bl;
                    try {
                        bl = list2.contains((Object)string2);
                    }
                    catch (Exception exception) {
                        if (!com.mbridge.msdk.e.a.a) break block12;
                        Log.e((String)"TrackManager", (String)"disallowTrackEventNames contains exception", (Throwable)exception);
                    }
                    return bl ^ true;
                }
            }
            if ((list = this.g) != null) {
                try {
                    boolean bl = list.contains((Object)string2);
                    return bl;
                }
                catch (Exception exception) {
                    if (!com.mbridge.msdk.e.a.a) break block13;
                    Log.e((String)"TrackManager", (String)"allowTrackEventNames contains exception", (Throwable)exception);
                }
            }
        }
        return true;
    }

    final String b() {
        if (TextUtils.isEmpty((CharSequence)o)) {
            String string2;
            o = string2 = UUID.randomUUID().toString();
            return string2;
        }
        return o;
    }

    final String c() {
        return this.b;
    }

    final w d() {
        w w2 = this.e;
        if (w2 == null) {
            this.e = w2 = new w.a().a();
        }
        return w2;
    }

    final JSONObject e() {
        JSONObject jSONObject = this.f;
        if (jSONObject == null) {
            this.f = jSONObject = new JSONObject();
        }
        return jSONObject;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final c f() {
        if (!y.a((Object)this.i)) return this.i;
        Class<k> class_ = k.class;
        synchronized (k.class) {
            String string2;
            if (!y.a((Object)this.i)) return this.i;
            Context context = this.d;
            if (TextUtils.isEmpty((CharSequence)this.b)) {
                string2 = String.format((String)"track_manager_%s.db", (Object[])new Object[]{"default"});
            } else {
                Object[] arrobject = new Object[]{this.b};
                string2 = String.format((String)"track_manager_%s.db", (Object[])arrobject);
            }
            this.i = new c(new b(context, string2, "event_table"), "event_table");
            // ** MonitorExit[var5_1] (shouldn't be in output)
            return this.i;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final l g() {
        if (!y.a(this.j)) return this.j;
        Class<k> class_ = k.class;
        synchronized (k.class) {
            if (!y.a(this.j)) return this.j;
            this.j = new p(new g(this.f(), this.n(), this.h()));
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return this.j;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final j h() {
        if (!y.a(this.l)) return this.l;
        Class<k> class_ = k.class;
        synchronized (k.class) {
            if (!y.a(this.l)) return this.l;
            this.l = new j();
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return this.l;
        }
    }

    final d i() {
        if (y.a((Object)this.k)) {
            this.k = this.d().h;
        }
        return this.k;
    }

    final m j() {
        return this.c;
    }

    final int k() {
        if (this.d().a < 0) {
            return 50;
        }
        return this.d().a;
    }

    final int l() {
        return Math.max((int)this.d().b, (int)0);
    }

    final int m() {
        return Math.max((int)this.d().e, (int)0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final r n() {
        if (!y.a(this.m)) return this.m;
        Class<k> class_ = k.class;
        synchronized (k.class) {
            if (!y.a(this.m)) return this.m;
            this.m = new r(this);
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return this.m;
        }
    }

    final boolean o() throws IllegalStateException {
        if (!y.a(this.d())) {
            if (!y.a((Object)this.i())) {
                if (!y.a(this.d().i)) {
                    if (!y.a(this.d().g) && !y.a(this.d().g.c())) {
                        if (!TextUtils.isEmpty((CharSequence)this.d().g.b())) {
                            return true;
                        }
                        throw new IllegalStateException("report url is null");
                    }
                    throw new IllegalStateException("networkStackConfig or stack can not be null");
                }
                throw new IllegalStateException("responseHandler can not be null");
            }
            throw new IllegalStateException("decorate can not be null");
        }
        throw new IllegalStateException("config can not be null");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final n p() {
        if (!y.a(this.p)) return this.p;
        Class<k> class_ = k.class;
        synchronized (k.class) {
            if (!y.a(this.p)) return this.p;
            int n2 = this.d().d <= 0 ? 2 : this.d().d;
            this.p = new n(n2, this.d().g, this.d().i, this.d().c);
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return this.p;
        }
    }

    final boolean q() {
        return this.n;
    }
}

