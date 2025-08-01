/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  android.os.IBinder
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  java.lang.Class
 *  java.lang.IllegalAccessException
 *  java.lang.IllegalArgumentException
 *  java.lang.NoSuchMethodException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.reflect.InvocationTargetException
 *  java.lang.reflect.Method
 */
package com.applovin.exoplayer2.l;

import android.os.Bundle;
import android.os.IBinder;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public final class b {
    private static Method a;

    public static IBinder a(Bundle bundle, String string) {
        if (ai.a >= 18) {
            return bundle.getBinder(string);
        }
        return b.b(bundle, string);
    }

    private static IBinder b(Bundle bundle, String string) {
        void var3_9;
        Method method = a;
        if (method == null) {
            try {
                Method method2;
                a = method2 = Bundle.class.getMethod("getIBinder", new Class[]{String.class});
                method2.setAccessible(true);
                method = a;
            }
            catch (NoSuchMethodException noSuchMethodException) {
                q.a((String)"BundleUtil", (String)"Failed to retrieve getIBinder method", (Throwable)noSuchMethodException);
                return null;
            }
        }
        try {
            IBinder iBinder = (IBinder)method.invoke((Object)bundle, new Object[]{string});
            return iBinder;
        }
        catch (IllegalArgumentException illegalArgumentException) {
        }
        catch (IllegalAccessException illegalAccessException) {
        }
        catch (InvocationTargetException invocationTargetException) {
            // empty catch block
        }
        q.a((String)"BundleUtil", (String)"Failed to invoke getIBinder via reflection", (Throwable)var3_9);
        return null;
    }
}

