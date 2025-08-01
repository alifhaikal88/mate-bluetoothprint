/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.util.Log
 *  com.mbridge.msdk.e.a
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.mbridge.msdk.e;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.e.a;
import com.mbridge.msdk.e.e;
import com.mbridge.msdk.e.j;
import com.mbridge.msdk.e.k;
import com.mbridge.msdk.e.l;
import com.mbridge.msdk.e.r;
import com.mbridge.msdk.e.t;
import com.mbridge.msdk.e.w;
import com.mbridge.msdk.e.y;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

public final class m {
    private static final ConcurrentHashMap<String, m> b = new ConcurrentHashMap();
    private final k a;

    private m(String string2, Context context, w w2) {
        k k2;
        this.a = k2 = new k(string2, this);
        k2.a(context);
        k2.a(w2);
    }

    public static m a(String string2, Context context, w w2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return null;
        }
        ConcurrentHashMap<String, m> concurrentHashMap = b;
        m m2 = (m)concurrentHashMap.get((Object)string2);
        if (y.a(m2)) {
            m2 = new m(string2, context, w2);
            concurrentHashMap.put((Object)string2, (Object)m2);
        }
        return m2;
    }

    private boolean b(e e2) {
        try {
            boolean bl = this.c(e2);
            return bl;
        }
        catch (Exception exception) {
            return false;
        }
    }

    private boolean c(e e2) {
        if (!y.a(e2) && !TextUtils.isEmpty((CharSequence)e2.a())) {
            return this.a.a(e2);
        }
        return false;
    }

    public static m[] d() {
        m[] arrm;
        block3 : {
            ConcurrentHashMap<String, m> concurrentHashMap = b;
            arrm = new m[concurrentHashMap.size()];
            int n2 = 0;
            try {
                Iterator iterator = concurrentHashMap.entrySet().iterator();
                while (iterator.hasNext()) {
                    arrm[n2] = (m)((Map.Entry)iterator.next()).getValue();
                }
            }
            catch (Exception exception) {
                if (!a.a) break block3;
                Log.e((String)"TrackManager", (String)"getAllTrackManager error", (Throwable)exception);
            }
            {
                ++n2;
                continue;
                break;
            }
        }
        return arrm;
    }

    public final String a() {
        if (true ^ this.a.q()) {
            if (a.a) {
                Log.e((String)"TrackManager", (String)"MBridgeTrackManager is already running");
            }
            return this.a.b();
        }
        return this.a.a();
    }

    public final void a(final e e2) {
        if (this.a.q()) {
            if (a.a) {
                Log.d((String)"TrackManager", (String)"SDK is shutdown, track event will not be processed");
            }
            return;
        }
        Runnable runnable = new Runnable(){

            public final void run() {
                if (!m.this.c(e2)) {
                    return;
                }
                m.this.a.g().a(e2);
                e2.c(m.a((m)m.this).d().f);
                JSONObject jSONObject = e2.d();
                if (jSONObject != null) {
                    try {
                        jSONObject.put("session_id", (Object)m.this.b());
                        long[] arrl = m.this.f();
                        jSONObject.put("track_time", arrl[0]);
                        jSONObject.put("track_count", arrl[1]);
                    }
                    catch (JSONException jSONException) {
                        jSONException.printStackTrace();
                    }
                    e2.a(jSONObject);
                }
                m.this.a.g().b(e2);
            }
        };
        try {
            this.a.h().a(runnable);
            return;
        }
        catch (Exception exception) {
            if (a.a) {
                Log.e((String)"TrackManager", (String)"trackEvent error", (Throwable)exception);
            }
            return;
        }
    }

    public final void a(JSONObject jSONObject) {
        this.a.a(jSONObject);
    }

    public final boolean a(String string2) {
        return this.b(new e(string2));
    }

    public final String b() {
        return this.a.b();
    }

    public final String c() {
        return this.a.c();
    }

    public final void e() {
        Runnable runnable = new Runnable(){

            public final void run() {
                try {
                    t.a().c();
                    m.this.a.n().b();
                    return;
                }
                catch (Exception exception) {
                    if (a.a) {
                        Log.e((String)"TrackManager", (String)"flush error", (Throwable)exception);
                    }
                    return;
                }
            }
        };
        try {
            this.a.h().a(runnable);
            return;
        }
        catch (Exception exception) {
            if (a.a) {
                Log.e((String)"TrackManager", (String)"flush error", (Throwable)exception);
            }
            return;
        }
    }

    public final long[] f() {
        return this.a.g().a();
    }

}

