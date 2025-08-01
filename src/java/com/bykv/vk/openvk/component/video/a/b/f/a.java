/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bykv.vk.openvk.component.video.a.b.a.c
 *  com.bykv.vk.openvk.component.video.a.b.d
 *  com.bykv.vk.openvk.component.video.a.b.f
 *  com.bykv.vk.openvk.component.video.a.c.a
 *  com.bykv.vk.openvk.component.video.api.c
 *  com.bykv.vk.openvk.component.video.api.c.c
 *  com.bykv.vk.openvk.component.video.api.f.c
 *  com.bytedance.sdk.component.utils.l
 *  java.io.File
 *  java.io.IOException
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Queue
 *  java.util.concurrent.ArrayBlockingQueue
 *  java.util.concurrent.LinkedBlockingQueue
 */
package com.bykv.vk.openvk.component.video.a.b.f;

import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.a.b.d;
import com.bykv.vk.openvk.component.video.a.b.e;
import com.bykv.vk.openvk.component.video.a.b.f;
import com.bykv.vk.openvk.component.video.api.f.c;
import com.bytedance.sdk.component.utils.l;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class a {
    public static final boolean a = c.c();
    private HashMap<String, Boolean> b = new HashMap();
    private a c;

    private a() {
        this.b();
    }

    public static a a() {
        return b.a;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static com.bykv.vk.openvk.component.video.a.b.a.c c() {
        void var3_5;
        com.bykv.vk.openvk.component.video.a.b.a.c c2;
        block5 : {
            File file = new File(com.bykv.vk.openvk.component.video.api.c.a().getCacheDir(), "proxy_cache");
            if (!file.exists()) {
                file.mkdirs();
            }
            c2 = null;
            com.bykv.vk.openvk.component.video.a.b.a.c c3 = new com.bykv.vk.openvk.component.video.a.b.a.c(file);
            try {
                c3.a(104857600L);
                return c3;
            }
            catch (IOException iOException) {
                c2 = c3;
            }
            break block5;
            catch (IOException iOException) {
                // empty catch block
            }
        }
        var3_5.printStackTrace();
        return c2;
    }

    public boolean a(com.bykv.vk.openvk.component.video.api.c.c c2) {
        if (this.b()) {
            this.c.a(c2);
            return true;
        }
        return false;
    }

    public String b(com.bykv.vk.openvk.component.video.api.c.c c2) {
        if (c2 == null) {
            return null;
        }
        boolean bl = true ^ TextUtils.isEmpty((CharSequence)c2.n());
        String string = bl ? c2.n() : c2.m();
        f f2 = f.a();
        String[] arrstring = new String[]{c2.m()};
        return f2.a(false, bl, string, arrstring);
    }

    public boolean b() {
        if (this.c != null) {
            return true;
        }
        com.bykv.vk.openvk.component.video.a.b.a.c c2 = a.c();
        if (c2 == null) {
            return false;
        }
        e.a(true);
        e.b(true);
        e.a(1);
        f.a().d();
        try {
            a a2;
            this.c = a2 = new a();
            a2.setName("csj_video_cache_preloader");
            this.c.start();
            e.a(c2, com.bykv.vk.openvk.component.video.api.c.a());
            d.c().a(30000L, 30000L, 30000L);
        }
        catch (Exception exception) {
            return false;
        }
        d.c().a(10485759);
        return true;
    }

    class com.bykv.vk.openvk.component.video.a.b.f.a$a
    extends Thread {
        private Queue<a> b = new LinkedBlockingQueue();
        private boolean c = true;
        private final Queue<a> d = new ArrayBlockingQueue(10);
        private Queue<a> e = new LinkedBlockingQueue();

        private a a(int n2, com.bykv.vk.openvk.component.video.api.c.c c2) {
            this.b();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("pool: ");
            stringBuilder.append(this.d.size());
            l.b((String)"VideoCachePreloader", (String)stringBuilder.toString());
            a a2 = (a)this.d.poll();
            if (a2 == null) {
                a2 = new a();
            }
            a2.a = n2;
            a2.f = c2;
            return a2;
        }

        private void a() {
        }

        private void a(a a2) {
            this.a();
            a2.c = null;
            a2.b = null;
            a2.a = -1;
            a2.f = null;
            this.d.offer((Object)a2);
        }

        private void b() {
        }

        private void b(a a2) {
            com.bykv.vk.openvk.component.video.a.b.f.a$a a3 = this;
            synchronized (a3) {
                this.b();
                this.e.add((Object)a2);
                this.notify();
                return;
            }
        }

        private void c() {
            a a2;
            this.a();
            while ((a2 = (a)this.e.poll()) != null) {
                a2.b = a2.f.m();
                String[] arrstring = new String[]{a2.f.m()};
                a2.c = arrstring;
                int n2 = a2.f.a();
                if (n2 <= 0) {
                    n2 = a2.f.c();
                }
                a2.d = n2;
                a2.e = a2.f.n();
                if (!TextUtils.isEmpty((CharSequence)a2.f.n())) {
                    a2.b = a2.f.n();
                }
                a2.f = null;
                this.c(a2);
            }
        }

        private void c(a a2) {
            this.a();
            if (a2 == null) {
                return;
            }
            this.b.offer((Object)a2);
            this.notify();
        }

        public void a(com.bykv.vk.openvk.component.video.api.c.c c2) {
            this.b(this.a(0, c2));
        }

        /*
         * Unable to fully structure code
         * Enabled aggressive exception aggregation
         */
        public void run() {
            while (this.c) {
                var13_11 = this;
                synchronized (var13_11) {
                    if (!this.e.isEmpty()) {
                        this.c();
                    }
                    block6 : while (!this.b.isEmpty()) {
                        block25 : {
                            var3_2 = (a)this.b.poll();
                            if (var3_2 == null) continue;
                            var4_3 = var3_2.a;
                            if (var4_3 == 0) break block25;
                            if (var4_3 != 1) {
                                if (var4_3 != 2) {
                                    if (var4_3 != 3) {
                                        if (var4_3 == 4) {
                                            d.c().d();
                                            this.c = false;
                                        }
                                    } else {
                                        d.c().d();
                                        if (e.c() != null) {
                                            e.c().a();
                                        }
                                        if (e.b() != null) {
                                            e.b().a();
                                        }
                                    }
                                } else {
                                    d.c().d();
                                }
                            } else {
                                d.c().a(var3_2.b);
                            }
                            ** GOTO lbl46
                        }
                        if (var3_2.c == null || var3_2.c.length <= 0) ** GOTO lbl46
                        var5_4 = new ArrayList();
                        var6_5 = var3_2.c;
                        var7_6 = var6_5.length;
                        var8_7 = 0;
lbl35: // 2 sources:
                        do {
                            if (var8_7 < var7_6) {
                                var9_8 = var6_5[var8_7];
                                if (com.bykv.vk.openvk.component.video.a.c.a.a((String)var9_8)) {
                                    var5_4.add((Object)var9_8);
                                }
                                ** break block23
                            }
                            var11_9 = (String[])var5_4.toArray((Object[])new String[var5_4.size()]);
                            if (TextUtils.isEmpty((CharSequence)var3_2.e)) break block24;
                            var12_10 = true;
lbl44: // 2 sources:
                            do {
                                d.c().a(false, var12_10, var3_2.d, var3_2.b, var11_9);
lbl46: // 6 sources:
                                this.a(var3_2);
                                continue block6;
                                break;
                            } while (true);
                            break;
                        } while (true);
                    }
                    try {
                        this.wait();
                    }
                    catch (InterruptedException var2_1) {
                        var2_1.printStackTrace();
                    }
                    continue;
                    catch (Throwable var1_12) {}
                    {
                        throw var1_12;
                    }
                }
            }
            return;
lbl-1000: // 1 sources:
            {
                block24 : {
                    
                    ++var8_7;
                    ** continue;
                }
                var12_10 = false;
                ** continue;
            }
        }

        private class a {
            public int a;
            public String b;
            public String[] c;
            public int d;
            public String e;
            public com.bykv.vk.openvk.component.video.api.c.c f;
        }

    }

    private static class b {
        private static final a a = new a();
    }

}

