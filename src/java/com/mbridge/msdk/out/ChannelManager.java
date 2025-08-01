/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 */
package com.mbridge.msdk.out;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.net.Aa;
import java.lang.reflect.Method;

public class ChannelManager {
    public static void setChannel(String string2) {
        try {
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                Aa aa2 = new Aa();
                Method method = aa2.getClass().getDeclaredMethod("b", new Class[]{String.class});
                method.setAccessible(true);
                method.invoke((Object)aa2, new Object[]{string2});
                return;
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }
}

