/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.system.Os
 *  android.system.OsConstants
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.reflect.Field
 *  java.lang.reflect.Method
 */
package com.apm.insight.runtime;

import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class q {
    private static long a = -1L;

    public static class a {
        private static long a = -1L;

        public static long a() {
            if (a == -1L) {
                a = 1000L / a.b();
            }
            return a;
        }

        public static long a(long l2) {
            long l3 = a;
            if (l3 > 0L) {
                return l3;
            }
            long l4 = Build.VERSION.SDK_INT >= 21 ? Os.sysconf((int)OsConstants._SC_CLK_TCK) : (Build.VERSION.SDK_INT >= 14 ? a.a("_SC_CLK_TCK", l2) : l2);
            if (l4 > 0L) {
                l2 = l4;
            }
            a = l2;
            return l2;
        }

        private static long a(String string2, long l2) {
            try {
                int n2 = Class.forName((String)"libcore.io.OsConstants").getField(string2).getInt(null);
                Class class_ = Class.forName((String)"libcore.io.Libcore");
                Class class_2 = Class.forName((String)"libcore.io.Os");
                Object object = class_.getField("os").get(null);
                Class[] arrclass = new Class[]{Integer.TYPE};
                Method method = class_2.getMethod("sysconf", arrclass);
                Object[] arrobject = new Object[]{n2};
                long l3 = (Long)method.invoke(object, arrobject);
                return l3;
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                return l2;
            }
        }

        public static long b() {
            return a.a(100L);
        }
    }

}

