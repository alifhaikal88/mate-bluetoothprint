/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Process
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.mbridge.msdk.foundation.same.net;

import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.u;

public class Aa {
    private static final String C_END = "_mv_end";
    private static final String C_START = "mv_channel_";
    private static String a = "";

    public static String a() {
        return a;
    }

    private static void b(String string2) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            String string3;
            Integer n2;
            try {
                string3 = u.b(string2);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                string3 = null;
            }
            if (!TextUtils.isEmpty((CharSequence)string3) && string3.startsWith(C_START) && string3.endsWith(C_END) && (n2 = Aa.c(string3)) != null) {
                a = String.valueOf((Object)n2);
                return;
            }
            if (!MBridgeConstans.DEBUG) {
                a = "";
                return;
            }
            Aa.g();
            throw new RuntimeException("please don't update this value");
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static Integer c(String string2) {
        Throwable throwable;
        Integer n3;
        block4 : {
            Integer n2 = null;
            if (string2 == null) return n2;
            int n4 = string2.indexOf(C_START);
            int n5 = string2.indexOf(C_END);
            n2 = null;
            if (n4 == -1) return n2;
            n2 = null;
            if (n5 == -1) return n2;
            n2 = null;
            if (n5 <= n4) return n2;
            String string3 = string2.substring(n4 + 11, n5);
            n3 = Integer.valueOf((String)string3);
            try {
                int n6 = n3;
                if (n6 <= 0) return null;
                return n3;
            }
            catch (Throwable throwable2) {}
            break block4;
            catch (Throwable throwable3) {
                throwable = throwable3;
                n3 = null;
            }
        }
        throwable.printStackTrace();
        return n3;
    }

    private static void g() {
        new Handler().postDelayed(new Runnable(){

            public final void run() {
                try {
                    Process.killProcess((int)Process.myPid());
                    return;
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                    return;
                }
            }
        }, 500L);
    }

}

