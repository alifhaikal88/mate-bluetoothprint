/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.ironsource.a.a
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.ironsource.sdk.a;

import android.util.Log;
import com.ironsource.a.a;
import com.ironsource.a.b;
import com.ironsource.a.c;
import com.ironsource.sdk.a.d;
import com.ironsource.sdk.a.h;
import java.util.HashMap;
import java.util.Map;

public final class f {
    private static f a;
    private b b;

    private f() {
    }

    private static f a() {
        if (a == null) {
            a = new f();
        }
        return a;
    }

    public static void a(a a2, d d2) {
        if (a2 != null) {
            try {
                f.a().b = new b(a2, d2);
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public static void a(h.a a2) {
        f.a(a2, (Map<String, Object>)new HashMap());
    }

    public static void a(h.a a2, Map<String, Object> map) {
        b b2 = f.a().b;
        if (b2 == null) {
            Log.d((String)"sdk5Events", (String)"logEvent failed eventsTracker doesn't exist");
            return;
        }
        if (map != null) {
            map.put((Object)"eventid", (Object)a2.b);
        }
        b2.a(a2.a, map);
    }
}

