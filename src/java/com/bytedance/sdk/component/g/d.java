/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Looper
 *  android.text.TextUtils
 *  android.util.Log
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.StackTraceElement
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.atomic.AtomicInteger
 */
package com.bytedance.sdk.component.g;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.g.c;
import com.bytedance.sdk.component.g.f;
import com.bytedance.sdk.component.utils.l;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public class d {
    public static final String[] a;
    public static final String[] b;
    private static AtomicInteger c;
    private static int d;
    private static int e;

    static {
        c = new AtomicInteger(0);
        a = new String[]{"com.bytedance.sdk", "com.bykv.vk", "com.ss", "tt_pangle"};
        b = new String[]{"tt_pangle", "bd_tracker"};
        d = 0;
        e = 0;
    }

    public static void a() {
        try {
            d.b();
        }
        catch (Throwable throwable) {}
    }

    private static boolean a(String string2, String[] arrstring) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            if (arrstring == null) {
                return false;
            }
            int n2 = arrstring.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!string2.contains((CharSequence)arrstring[i2])) continue;
                return true;
            }
        }
        return false;
    }

    private static void b() {
        block16 : {
            c c2 = f.i();
            if (c2 == null) {
                return;
            }
            AtomicInteger atomicInteger = c;
            int n2 = 1;
            int n3 = atomicInteger.addAndGet(n2);
            if (f.c < 0 || n3 % f.c != 0) break block16;
            if (Looper.getMainLooper() == Looper.myLooper()) {
                return;
            }
            Map map = Thread.getAllStackTraces();
            HashMap hashMap = new HashMap();
            if (map == null) {
                return;
            }
            boolean bl = l.a();
            int n4 = map.size();
            if (n4 > e) {
                e = n4;
            }
            Iterator iterator = map.entrySet().iterator();
            int n5 = 0;
            int n6 = 0;
            while (iterator.hasNext()) {
                Map.Entry entry = (Map.Entry)iterator.next();
                n6 += n2;
                Thread thread = (Thread)entry.getKey();
                StackTraceElement[] arrstackTraceElement = (StackTraceElement[])entry.getValue();
                StringBuilder stringBuilder = new StringBuilder("\n");
                if (bl) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Thread Name is : ");
                    stringBuilder2.append(thread.getName());
                    stringBuilder.append(stringBuilder2.toString());
                    stringBuilder.append("\n");
                }
                String string2 = null;
                int n7 = arrstackTraceElement.length;
                for (int i2 = 0; i2 < n7; ++i2) {
                    Iterator iterator2;
                    block17 : {
                        String string3;
                        block19 : {
                            String string4;
                            block18 : {
                                string4 = arrstackTraceElement[i2].toString();
                                iterator2 = iterator;
                                if (bl) {
                                    StringBuilder stringBuilder3 = new StringBuilder();
                                    stringBuilder3.append(string4);
                                    stringBuilder3.append("\n");
                                    stringBuilder.append(stringBuilder3.toString());
                                }
                                if (!TextUtils.isEmpty(string2)) break block17;
                                if (d.a(string4, a)) break block18;
                                String string5 = thread.getName();
                                string3 = string4;
                                if (!d.a(string5, b)) break block17;
                                break block19;
                            }
                            string3 = string4;
                        }
                        ++n5;
                        string2 = string3;
                    }
                    iterator = iterator2;
                }
                Iterator iterator3 = iterator;
                if (bl) {
                    if (!TextUtils.isEmpty(string2)) {
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append(string2);
                        stringBuilder4.append("&");
                        stringBuilder4.append(thread.getName());
                        String string6 = stringBuilder4.toString();
                        a a2 = (a)hashMap.get((Object)string6);
                        if (a2 != null) {
                            a2.a(1 + a2.a());
                        } else {
                            a2 = new a(string6, 1, stringBuilder.toString(), thread.getName());
                        }
                        hashMap.put((Object)string6, (Object)a2);
                    }
                    if (!TextUtils.isEmpty((CharSequence)stringBuilder.toString())) {
                        StringBuilder stringBuilder5 = new StringBuilder();
                        stringBuilder5.append("Thread index = ");
                        stringBuilder5.append(n6);
                        stringBuilder5.append("   &&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                        Log.e((String)"PoolTaskStatistics", (String)stringBuilder5.toString());
                        Log.w((String)"PoolTaskStatistics", (String)stringBuilder.toString());
                    }
                }
                iterator = iterator3;
                n2 = 1;
            }
            if (n5 > d) {
                d = n5;
            }
            if (bl) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("SDK current threads=");
                stringBuilder.append(n5);
                stringBuilder.append(", SDK Max threads=");
                stringBuilder.append(d);
                stringBuilder.append(", Application threads = ");
                stringBuilder.append(n4);
                stringBuilder.append(", Application max threads = ");
                stringBuilder.append(e);
                Log.e((String)"PoolTaskStatistics", (String)stringBuilder.toString());
                Iterator iterator4 = hashMap.entrySet().iterator();
                while (iterator4.hasNext()) {
                    Log.i((String)"PoolTaskStatistics", (String)((a)((Map.Entry)iterator4.next()).getValue()).toString());
                }
            }
            c2.a(new com.bytedance.sdk.component.g.b.a(n5, d, n4, e));
        }
    }

    public static class a {
        public int a = 0;
        public String b = null;
        public String c = null;
        public String d = null;

        public a(String string2, int n2, String string3, String string4) {
            this.c = string2;
            this.a = n2;
            this.d = string3;
            this.b = string4;
        }

        public int a() {
            return this.a;
        }

        public void a(int n2) {
            this.a = n2;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ThreadModel{times=");
            stringBuilder.append(this.a);
            stringBuilder.append(", name='");
            stringBuilder.append(this.b);
            stringBuilder.append('\'');
            stringBuilder.append(", lastStackStack='");
            stringBuilder.append(this.c);
            stringBuilder.append('\'');
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

}

