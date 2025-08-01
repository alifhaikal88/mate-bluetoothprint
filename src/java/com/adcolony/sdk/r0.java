/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.HashMap
 */
package com.adcolony.sdk;

import android.os.Bundle;
import java.util.HashMap;

class r0 {
    private static int a;
    private static HashMap<String, Integer> b;
    private static HashMap<String, Integer> c;

    static {
        b = new HashMap();
        c = new HashMap();
    }

    static boolean a(int n2, Bundle bundle) {
        int n3 = (int)(System.currentTimeMillis() / 1000L);
        if (n2 != 0) {
            if (n2 != 1) {
                return false;
            }
            if (bundle == null) {
                return false;
            }
            String string = bundle.getString("zone_id");
            if (b.get((Object)string) == null) {
                b.put((Object)string, (Object)n3);
            }
            if (c.get((Object)string) == null) {
                c.put((Object)string, (Object)0);
            }
            if (n3 - (Integer)b.get((Object)string) > 1) {
                c.put((Object)string, (Object)1);
                b.put((Object)string, (Object)n3);
                return false;
            }
            int n4 = 1 + (Integer)c.get((Object)string);
            c.put((Object)string, (Object)n4);
            return n4 > 3;
        }
        if (n3 - a < 5) {
            return true;
        }
        a = n3;
        return false;
    }
}

