/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  android.util.Base64
 *  android.util.Log
 *  android.util.SparseArray
 *  com.bykv.vk.openvk.component.video.a.b.a.b
 *  com.bykv.vk.openvk.component.video.a.b.c
 *  com.bykv.vk.openvk.component.video.a.b.g
 *  com.bykv.vk.openvk.component.video.a.b.g$a
 *  com.bykv.vk.openvk.component.video.a.b.g$c
 *  com.bykv.vk.openvk.component.video.a.b.j
 *  com.bykv.vk.openvk.component.video.api.f.b
 *  com.bykv.vk.openvk.component.video.api.f.c
 *  com.bytedance.sdk.component.g.f
 *  com.bytedance.sdk.component.g.g
 *  com.bytedance.sdk.component.g.h
 *  java.io.BufferedReader
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.OutputStream
 *  java.io.Reader
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.net.InetAddress
 *  java.net.ServerSocket
 *  java.net.Socket
 *  java.nio.charset.Charset
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Set
 *  java.util.concurrent.Callable
 *  java.util.concurrent.Future
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicInteger
 */
package com.bykv.vk.openvk.component.video.a.b;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import com.bykv.vk.openvk.component.video.a.b.a.b;
import com.bykv.vk.openvk.component.video.a.b.b.c;
import com.bykv.vk.openvk.component.video.a.b.e;
import com.bykv.vk.openvk.component.video.a.b.g;
import com.bykv.vk.openvk.component.video.a.b.i;
import com.bykv.vk.openvk.component.video.a.b.j;
import com.bytedance.sdk.component.g.h;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class f {
    private static volatile f d;
    private volatile ServerSocket a;
    private volatile int b;
    private final AtomicInteger c = new AtomicInteger(0);
    private volatile c e;
    private volatile com.bykv.vk.openvk.component.video.a.b.a.c f;
    private volatile b g;
    private final SparseArray<Set<g>> h;
    private final g.c i;
    private volatile com.bykv.vk.openvk.component.video.a.b.c j;
    private volatile com.bykv.vk.openvk.component.video.a.b.c k;
    private final Runnable l;
    private final AtomicBoolean m;

    private f() {
        SparseArray sparseArray;
        this.h = sparseArray = new SparseArray(2);
        this.i = new g.c(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void a(g g2) {
                SparseArray sparseArray;
                SparseArray sparseArray2 = sparseArray = f.this.h;
                synchronized (sparseArray2) {
                    Set set = (Set)f.this.h.get(g2.f());
                    if (set != null) {
                        set.add((Object)g2);
                    }
                    return;
                }
            }

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void b(g g2) {
                SparseArray sparseArray;
                if (e.c) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("afterExecute, ProxyTask: ");
                    stringBuilder.append((Object)g2);
                    Log.d((String)"ProxyServer", (String)stringBuilder.toString());
                }
                int n2 = g2.f();
                SparseArray sparseArray2 = sparseArray = f.this.h;
                synchronized (sparseArray2) {
                    Set set = (Set)f.this.h.get(n2);
                    if (set != null) {
                        set.remove((Object)g2);
                    }
                    return;
                }
            }
        };
        this.l = new Runnable(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                f f2;
                try {
                    f.this.a = new ServerSocket(0, 50, InetAddress.getByName((String)f.this.i()));
                    f2 = f.this;
                }
                catch (IOException iOException) {
                    if (e.c) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("create ServerSocket error!  ");
                        stringBuilder.append(Log.getStackTraceString((Throwable)iOException));
                        Log.e((String)"ProxyServer", (String)stringBuilder.toString());
                    }
                    f.b("create ServerSocket error", Log.getStackTraceString((Throwable)iOException));
                    f.this.e();
                    return;
                }
                f2.b = f2.a.getLocalPort();
                if (f.this.b == -1) {
                    f.b("socket not bound", "");
                    f.this.e();
                    return;
                }
                j.a((String)f.this.i(), (int)f.this.b);
                if (!f.this.g()) {
                    return;
                }
                Object[] arrobject = new Object[]{"run:  state = ", f.this.c};
                com.bykv.vk.openvk.component.video.api.f.c.b((String)"ProxyServer", (Object[])arrobject);
                if (!f.this.c.compareAndSet(0, 1)) {
                    return;
                }
                Object[] arrobject2 = new Object[]{"run:  state = ", f.this.c};
                com.bykv.vk.openvk.component.video.api.f.c.b((String)"ProxyServer", (Object[])arrobject2);
                boolean bl = e.c;
                int n2 = 0;
                if (bl) {
                    com.bykv.vk.openvk.component.video.api.f.c.b((String)"ProxyServer", (String)"proxy server start!");
                }
                try {
                    int n3;
                    while ((n3 = f.this.c.get()) == 1) {
                        Socket socket;
                        try {
                            socket = f.this.a.accept();
                        }
                        catch (IOException iOException) {
                            iOException.printStackTrace();
                            f.b("accept error", Log.getStackTraceString((Throwable)iOException));
                            if (++n2 <= 3) continue;
                            break;
                        }
                        c c2 = f.this.e;
                        if (c2 != null) {
                            h h2 = new h("ProxyTask", 10, new g.a().a(c2).a(socket).a(f.this.i).a()){
                                final /* synthetic */ g a;
                                {
                                    this.a = g2;
                                    super(string, n2);
                                }

                                public void run() {
                                    this.a.run();
                                }
                            };
                            com.bytedance.sdk.component.g.f.c().execute((Runnable)h2);
                            continue;
                        }
                        com.bykv.vk.openvk.component.video.a.c.a.a(socket);
                    }
                }
                catch (Throwable throwable) {
                    String string = Log.getStackTraceString((Throwable)throwable);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("proxy server crashed!  ");
                    stringBuilder.append(string);
                    Log.e((String)"ProxyServer", (String)stringBuilder.toString());
                    f.b("error", string);
                }
                if (e.c) {
                    com.bykv.vk.openvk.component.video.api.f.c.b((String)"ProxyServer", (String)"proxy server closed!");
                }
                f.this.e();
            }

        };
        this.m = new AtomicBoolean();
        sparseArray.put(0, (Object)new HashSet());
        sparseArray.put(1, (Object)new HashSet());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static f a() {
        if (d != null) return d;
        Class<f> class_ = f.class;
        synchronized (f.class) {
            if (d != null) return d;
            d = new f();
            // ** MonitorExit[var1] (shouldn't be in output)
            return d;
        }
    }

    private static void b(String string, String string2) {
    }

    private void e() {
        if (this.c.compareAndSet(1, 2) || this.c.compareAndSet(0, 2)) {
            com.bykv.vk.openvk.component.video.a.c.a.a(this.a);
            this.f();
        }
    }

    /*
     * Exception decompiling
     */
    private void f() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 4[UNCONDITIONALDOLOOP]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    private boolean g() {
        block5 : {
            com.bytedance.sdk.component.g.g g2 = new com.bytedance.sdk.component.g.g((Callable)new a(this.i(), this.b), 5, 1);
            com.bytedance.sdk.component.g.f.c().submit((Runnable)g2);
            this.h();
            try {
                boolean bl = (Boolean)g2.get();
                if (bl) break block5;
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                f.b("ping error", Log.getStackTraceString((Throwable)throwable));
                this.e();
                return false;
            }
            Log.e((String)"ProxyServer", (String)"Ping error");
            f.b("ping error", "");
            this.e();
            return false;
        }
        com.bykv.vk.openvk.component.video.api.f.c.b((String)"ProxyServer", (String)"pingTest: ");
        if (e.c) {
            com.bykv.vk.openvk.component.video.api.f.c.b((String)"ProxyServer", (String)"Ping OK!");
        }
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void h() {
        Socket socket = null;
        try {
            try {
                socket = this.a.accept();
                socket.setSoTimeout(2000);
                if ("Ping".equals((Object)new BufferedReader((Reader)new InputStreamReader(socket.getInputStream())).readLine())) {
                    OutputStream outputStream = socket.getOutputStream();
                    outputStream.write("OK\n".getBytes(com.bykv.vk.openvk.component.video.a.c.a.a));
                    outputStream.flush();
                }
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
                f.b("ping error", Log.getStackTraceString((Throwable)iOException));
            }
        }
        catch (Throwable throwable2) {}
        com.bykv.vk.openvk.component.video.a.c.a.a(socket);
        com.bykv.vk.openvk.component.video.api.f.c.b((String)"ProxyServer", (String)"answerPing: ");
        return;
        com.bykv.vk.openvk.component.video.a.c.a.a(socket);
        throw throwable2;
    }

    private String i() {
        return new String(Base64.decode((byte[])"MTI3LjAuMC4x".getBytes(), (int)0));
    }

    public /* varargs */ String a(boolean bl, boolean bl2, String string, String ... arrstring) {
        if (arrstring != null && arrstring.length != 0) {
            String string2;
            if (TextUtils.isEmpty((CharSequence)string)) {
                f.b("key", "key is empty");
                return arrstring[0];
            }
            if (this.e == null) {
                f.b("db", "VideoProxyDB is null");
                return arrstring[0];
            }
            Object object = bl ? this.g : this.f;
            if (object == null) {
                f.b("cache", "Cache is null");
                return arrstring[0];
            }
            int n2 = this.c.get();
            if (n2 != 1) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("ProxyServer is not running, ");
                stringBuilder.append(n2);
                f.b("state", stringBuilder.toString());
                return arrstring[0];
            }
            List<String> list = com.bykv.vk.openvk.component.video.a.c.a.a(arrstring);
            if (list == null) {
                f.b("url", "url not start with http/https");
                return arrstring[0];
            }
            String string3 = bl2 ? string : com.bykv.vk.openvk.component.video.api.f.b.a((String)string);
            String string4 = i.a(string, string3, list);
            if (string4 == null) {
                f.b("url", "combine proxy url error");
                return arrstring[0];
            }
            if (bl) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("https://");
                stringBuilder.append(this.i());
                stringBuilder.append(":");
                stringBuilder.append(this.b);
                stringBuilder.append("?f=");
                stringBuilder.append(1);
                stringBuilder.append("&");
                stringBuilder.append(string4);
                string2 = stringBuilder.toString();
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("https://");
                stringBuilder.append(this.i());
                stringBuilder.append(":");
                stringBuilder.append(this.b);
                stringBuilder.append("?");
                stringBuilder.append(string4);
                string2 = stringBuilder.toString();
            }
            return string2.replaceFirst("s", "");
        }
        f.b("url", "url is empty");
        return null;
    }

    void a(com.bykv.vk.openvk.component.video.a.b.a.c c2) {
        this.f = c2;
    }

    void a(c c2) {
        this.e = c2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    boolean a(int n2, String string) {
        SparseArray<Set<g>> sparseArray;
        if (string == null) {
            return false;
        }
        SparseArray<Set<g>> sparseArray2 = sparseArray = this.h;
        synchronized (sparseArray2) {
            g g2;
            Set set = (Set)this.h.get(n2);
            if (set == null) return false;
            Iterator iterator = set.iterator();
            do {
                if (!iterator.hasNext()) return false;
            } while ((g2 = (g)iterator.next()) == null || !string.equals((Object)g2.h));
            return true;
        }
    }

    com.bykv.vk.openvk.component.video.a.b.c b() {
        return this.j;
    }

    com.bykv.vk.openvk.component.video.a.b.c c() {
        return this.k;
    }

    public void d() {
        if (this.m.compareAndSet(false, true)) {
            Thread thread = new Thread(this.l);
            thread.setName("csj_proxy_server");
            thread.start();
        }
    }

    private static final class a
    implements Callable<Boolean> {
        private final String a;
        private final int b;

        a(String string, int n2) {
            this.a = string;
            this.b = n2;
        }

        /*
         * Loose catch block
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        public Boolean a() {
            Socket socket;
            Throwable throwable;
            block7 : {
                Boolean bl;
                com.bykv.vk.openvk.component.video.api.f.c.b((String)"ProxyServer", (String)"call: ");
                socket = new Socket(this.a, this.b);
                try {
                    socket.setSoTimeout(2000);
                    OutputStream outputStream = socket.getOutputStream();
                    outputStream.write("Ping\n".getBytes(com.bykv.vk.openvk.component.video.a.c.a.a));
                    outputStream.flush();
                    if (!"OK".equals((Object)new BufferedReader((Reader)new InputStreamReader(socket.getInputStream())).readLine())) return false;
                    bl = true;
                }
                catch (Throwable throwable2) {}
                com.bykv.vk.openvk.component.video.a.c.a.a(socket);
                return bl;
                break block7;
                catch (Throwable throwable3) {
                    socket = null;
                    throwable = throwable3;
                }
            }
            try {
                throwable.printStackTrace();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("call: ");
                stringBuilder.append(throwable.getMessage());
                com.bykv.vk.openvk.component.video.api.f.c.b((String)"ProxyServer", (String)stringBuilder.toString());
                f.b("ping error", Log.getStackTraceString((Throwable)throwable));
                return false;
            }
            finally {
                com.bykv.vk.openvk.component.video.a.c.a.a(socket);
            }
        }

        public /* synthetic */ Object call() throws Exception {
            return this.a();
        }
    }

}

