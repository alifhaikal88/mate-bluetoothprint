/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.openadsdk.b.a.d
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.concurrent.atomic.AtomicInteger
 */
package com.bytedance.sdk.openadsdk.core.settings;

import android.util.Log;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.b.a.d;
import java.util.concurrent.atomic.AtomicInteger;

public class k {
    private static final AtomicInteger a = new AtomicInteger(1);

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    protected static void a(int n2) {
        int n3;
        block7 : {
            void var2_6;
            block8 : {
                block6 : {
                    n3 = 1;
                    if (n2 != n3 && n2 != 2) {
                        return;
                    }
                    AtomicInteger atomicInteger = a;
                    int n4 = atomicInteger.get();
                    if (n4 == n2) break block6;
                    try {
                        atomicInteger.set(n2);
                        break block7;
                    }
                    catch (Throwable throwable) {
                        break block8;
                    }
                }
                n3 = 0;
                break block7;
                catch (Throwable throwable) {
                    n3 = 0;
                }
            }
            l.e((String)"SdkSwitch", (String)var2_6.getMessage());
        }
        if (n3 == 0) return;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("switch status changed: ");
        stringBuilder.append(k.a());
        Log.e((String)"SdkSwitch", (String)stringBuilder.toString());
        if (k.a()) {
            d.b();
            return;
        }
        d.c();
    }

    public static boolean a() {
        return a.get() == 1;
    }
}

