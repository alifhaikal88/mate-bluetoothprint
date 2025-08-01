/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Comparator
 */
package com.apm.insight.runtime;

import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.q;
import java.util.Comparator;

public class g {
    private static final Comparator<a> a = new Comparator<a>(){

        public final int a(a a2, a a3) {
            int n2 = a2.b + a2.c;
            int n3 = a3.b + a3.c;
            if (n2 != n3) {
                if (n2 > n3) {
                    return -1;
                }
                return 1;
            }
            return 0;
        }

        public /* synthetic */ int compare(Object object, Object object2) {
            return this.a((a)object, (a)object2);
        }
    };
    private static byte[] b = new byte[4096];

    public static long a(int n2) {
        return NativeImpl.c(n2) * q.a.a();
    }

    public static class a {
        public String a = "unknown";
        public int b;
        public int c;

        a() {
        }
    }

}

