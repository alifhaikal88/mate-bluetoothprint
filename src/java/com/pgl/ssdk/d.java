/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Class
 *  java.lang.Double
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.reflect.Constructor
 *  java.lang.reflect.Method
 */
package com.pgl.ssdk;

import android.content.Context;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class d {
    private static double a = -1.0;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String a(Context context) {
        int n2;
        double d2;
        double d3 = a;
        d2 = 0.0;
        if (d3 >= d2) {
            n2 = (int)d3;
            do {
                return Integer.toString((int)n2);
                break;
            } while (true);
        }
        try {
            Class class_ = Class.forName((String)"com.android.internal.os.PowerProfile");
            Object object = class_.getConstructor(new Class[]{Context.class}).newInstance(new Object[]{context});
            Method method = class_.getDeclaredMethod("getAveragePower", new Class[]{String.class});
            method.setAccessible(true);
            d2 = (Double)method.invoke(object, new Object[]{"battery.capacity"});
        }
        catch (Throwable throwable) {}
        a = d2;
        n2 = (int)d2;
        return Integer.toString((int)n2);
    }
}

