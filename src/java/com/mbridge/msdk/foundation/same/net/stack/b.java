/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.foundation.same.f.b
 *  com.mbridge.msdk.foundation.same.report.k
 *  com.mbridge.msdk.foundation.same.report.q
 *  com.mbridge.msdk.thrid.okhttp.ConnectionPool
 *  com.mbridge.msdk.thrid.okhttp.EventListener
 *  com.mbridge.msdk.thrid.okhttp.OkHttpClient
 *  com.mbridge.msdk.thrid.okhttp.OkHttpClient$Builder
 *  java.io.Serializable
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.net.URLEncoder
 *  java.util.concurrent.TimeUnit
 */
package com.mbridge.msdk.foundation.same.net.stack;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.c.c;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.thrid.okhttp.ConnectionPool;
import com.mbridge.msdk.thrid.okhttp.Dispatcher;
import com.mbridge.msdk.thrid.okhttp.EventListener;
import com.mbridge.msdk.thrid.okhttp.OkHttpClient;
import java.io.Serializable;
import java.net.URLEncoder;
import java.util.concurrent.TimeUnit;

public final class b {
    private OkHttpClient a = null;
    private c b;
    private String c = "";

    private b() {
    }

    public static b a() {
        return a.a;
    }

    public final void a(b b2) {
        if (b2 == null) {
            return;
        }
        Runnable runnable = new Runnable(b.a(b2)){
            final /* synthetic */ b a;
            {
                this.a = b3;
            }

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public final void run() {
                try {
                    StringBuilder stringBuilder = new StringBuilder("key=2000102&");
                    stringBuilder.append("app_id=");
                    stringBuilder.append(com.mbridge.msdk.foundation.controller.b.d().h());
                    stringBuilder.append("&");
                    stringBuilder.append("status=");
                    stringBuilder.append(this.a.a);
                    stringBuilder.append("&");
                    stringBuilder.append("domain=");
                    stringBuilder.append(this.a.f);
                    stringBuilder.append("&");
                    stringBuilder.append("method=");
                    stringBuilder.append(this.a.d);
                    stringBuilder.append("&");
                    boolean bl = TextUtils.isEmpty((CharSequence)this.a.h);
                    if (bl) {
                        if (!TextUtils.isEmpty((CharSequence)this.a.c)) {
                            stringBuilder.append("connect_e=");
                            stringBuilder.append(this.a.c);
                        } else if (!TextUtils.isEmpty((CharSequence)this.a.j)) {
                            stringBuilder.append("connect_e=");
                            stringBuilder.append(this.a.j);
                        }
                    } else {
                        stringBuilder.append("dns_r=");
                        stringBuilder.append(this.a.h);
                        stringBuilder.append("&");
                        stringBuilder.append("dns_d=");
                        stringBuilder.append(this.a.g);
                        stringBuilder.append("&");
                        stringBuilder.append("host=");
                        stringBuilder.append(this.a.e);
                        stringBuilder.append("&");
                        if (TextUtils.isEmpty((CharSequence)this.a.j)) {
                            boolean bl2 = TextUtils.isEmpty((CharSequence)this.a.c);
                            if (bl2) {
                                stringBuilder.append("call_d=");
                                stringBuilder.append(this.a.b);
                                stringBuilder.append("&");
                                stringBuilder.append("connect_d=");
                                stringBuilder.append(this.a.i);
                                stringBuilder.append("&");
                                stringBuilder.append("connection_d=");
                                stringBuilder.append(this.a.k);
                            } else {
                                stringBuilder.append("connect_d=");
                                stringBuilder.append(this.a.i);
                                stringBuilder.append("&");
                                stringBuilder.append("connection_e=");
                                stringBuilder.append(this.a.c);
                            }
                        } else {
                            stringBuilder.append("connect_e=");
                            stringBuilder.append(this.a.j);
                        }
                    }
                    if (k.a().c()) {
                        k.a().a(stringBuilder.toString());
                        return;
                    }
                    b b2 = b.this;
                    String string2 = stringBuilder.toString();
                    Context context = com.mbridge.msdk.foundation.controller.b.d().g();
                    com.mbridge.msdk.foundation.same.report.d.a a2 = new com.mbridge.msdk.foundation.same.report.d.a(context);
                    d d2 = q.a((Context)context);
                    d2.a("data", URLEncoder.encode((String)string2, (String)"utf-8"));
                    d2.a("m_sdk", "msdk");
                    a2.post(0, com.mbridge.msdk.foundation.same.net.f.d.a().a, d2, new com.mbridge.msdk.foundation.same.report.d.b(){

                        @Override
                        public final void onFailed(String string2) {
                            aa.a("OKHTTPClientManager", "report failed");
                        }

                        @Override
                        public final void onSuccess(String string2) {
                            aa.a("OKHTTPClientManager", "report success");
                        }
                    });
                    return;
                }
                catch (Exception exception) {
                    aa.d("OKHTTPClientManager", exception.getMessage());
                    return;
                }
            }
        };
        com.mbridge.msdk.foundation.same.f.b.a().execute(runnable);
    }

    /*
     * Exception decompiling
     */
    public final boolean a(String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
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

    public final OkHttpClient b() {
        b b2 = this;
        synchronized (b2) {
            if (this.a == null) {
                Dispatcher dispatcher = new Dispatcher();
                dispatcher.setMaxRequestsPerHost(50);
                dispatcher.setMaxRequests(256);
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                builder.readTimeout(100L, TimeUnit.SECONDS);
                builder.connectTimeout(60L, TimeUnit.SECONDS);
                builder.writeTimeout(60L, TimeUnit.SECONDS);
                builder.connectionPool(new ConnectionPool(32, 5L, TimeUnit.MINUTES));
                builder.dispatcher(dispatcher);
                builder.eventListener(new EventListener(){});
                this.a = builder.build();
            }
            OkHttpClient okHttpClient = this.a;
            return okHttpClient;
        }
    }

    public final b c() {
        b b2 = new b();
        b2.f = this.c;
        return b2;
    }

    private static final class a {
        private static final b a = new b();
    }

    public static final class b
    implements Serializable {
        public int a;
        public long b = 0L;
        public String c = "";
        public String d = "";
        public String e = "";
        public String f = "";
        public long g = 0L;
        public String h = "";
        public long i = 0L;
        public String j = "";
        public long k = 0L;

        public static b a(b b2) {
            b b3 = new b();
            b3.a = b2.a;
            b3.d = b2.d;
            b3.f = b2.f;
            b3.b = b2.b;
            b3.i = b2.i;
            b3.c = b2.c;
            b3.h = b2.h;
            b3.g = b2.g;
            b3.e = b2.e;
            b3.j = b2.j;
            b3.k = b2.k;
            return b3;
        }
    }

}

