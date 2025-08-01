/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.webkit.JavascriptInterface
 *  com.ironsource.sdk.utils.Logger
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.reflect.Method
 *  java.security.AccessControlException
 */
package com.ironsource.sdk.controller;

import android.os.Build;
import android.webkit.JavascriptInterface;
import com.ironsource.sdk.controller.A;
import com.ironsource.sdk.utils.Logger;
import java.lang.reflect.Method;
import java.security.AccessControlException;

class d {
    private static final String b = "d";
    final A.d a;

    d(A.d d2) {
        this.a = d2;
    }

    final void a(String string, String string2) {
        d d2 = this;
        synchronized (d2) {
            if (this.a == null) {
                Logger.e((String)b, (String)"!!! nativeAPI == null !!!");
                return;
            }
            Method method = A.d.class.getDeclaredMethod(string, new Class[]{String.class});
            if (Build.VERSION.SDK_INT >= 17 && !method.isAnnotationPresent(JavascriptInterface.class)) {
                StringBuilder stringBuilder = new StringBuilder("Trying to access a private function: ");
                stringBuilder.append(string);
                throw new AccessControlException(stringBuilder.toString());
            }
            method.invoke((Object)this.a, new Object[]{string2});
            return;
        }
    }
}

