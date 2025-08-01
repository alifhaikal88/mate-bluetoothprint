/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Bundle
 *  android.os.Handler
 *  android.os.HandlerThread
 *  android.os.Looper
 *  android.os.Message
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.net.URLEncoder
 *  java.util.ArrayList
 *  java.util.Stack
 *  java.util.concurrent.Executor
 *  java.util.concurrent.Executors
 *  java.util.concurrent.atomic.AtomicInteger
 */
package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.db.BatchReportDao;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.report.BatchReportMessage;
import com.mbridge.msdk.foundation.same.report.d.a;
import com.mbridge.msdk.foundation.same.report.d.b;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Stack;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public final class k {
    private static final String a = "k";
    private static volatile k b;
    private Handler c;
    private boolean d = false;
    private int e = 30;
    private long f = 5000L;
    private String g;
    private BatchReportDao h;
    private AtomicInteger i;
    private Stack<Long> j;
    private Executor k;

    private k() {
        this.g = com.mbridge.msdk.foundation.same.net.f.d.a().a;
        this.k = Executors.newSingleThreadExecutor();
        com.mbridge.msdk.c.c c2 = com.mbridge.msdk.c.d.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        if (c2 != null) {
            int n2;
            this.e = c2.an();
            this.f = 1000 * c2.ao();
            int n3 = c2.ap();
            if (n3 != (n2 = 1)) {
                n2 = 0;
            }
            this.d = n2;
        }
        if (!this.d) {
            return;
        }
        this.i = new AtomicInteger(0);
        this.j = new Stack();
        this.h = BatchReportDao.getInstance(com.mbridge.msdk.foundation.controller.b.d().g());
        HandlerThread handlerThread = new HandlerThread("mb_batch_report_thread");
        handlerThread.start();
        this.c = new Handler(handlerThread.getLooper()){

            public final void handleMessage(Message message) {
                int n2 = message.what;
                if (n2 != 1) {
                    if (n2 != 2) {
                        if (n2 != 3) {
                            return;
                        }
                        Bundle bundle = message.getData();
                        if (bundle != null) {
                            ArrayList arrayList = bundle.getParcelableArrayList("report_message");
                            long l2 = bundle.getLong("last_report_time");
                            k.b(k.this, arrayList, l2);
                            return;
                        }
                    } else {
                        Bundle bundle = message.getData();
                        if (k.this.c != null && k.this.h != null && bundle != null) {
                            k.this.c.removeMessages(1);
                            long l3 = bundle.getLong("last_report_time");
                            ArrayList<BatchReportMessage> arrayList = k.this.h.getBatchReportMessages(l3, 1);
                            k.a(k.this, arrayList, l3);
                            return;
                        }
                    }
                } else {
                    Bundle bundle = message.getData();
                    if (k.this.c != null && k.this.h != null && bundle != null) {
                        k.this.c.removeMessages(2);
                        long l4 = System.currentTimeMillis();
                        ArrayList<BatchReportMessage> arrayList = k.this.h.getBatchReportMessages(l4, 1);
                        k.a(k.this, arrayList, l4);
                        k.this.i.set(0);
                    }
                }
            }
        };
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static k a() {
        if (b != null) return b;
        Class<k> class_ = k.class;
        synchronized (k.class) {
            if (b != null) return b;
            b = new k();
            // ** MonitorExit[var1] (shouldn't be in output)
            return b;
        }
    }

    static /* synthetic */ void a(k k2, ArrayList arrayList, long l2) {
        if (arrayList != null && arrayList.size() > 0) {
            Message message = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("report_message", arrayList);
            bundle.putLong("last_report_time", l2);
            message.setData(bundle);
            message.what = 3;
            k2.c.sendMessage(message);
        }
    }

    static /* synthetic */ void b(k k2, final ArrayList arrayList, final long l2) {
        if (arrayList != null && arrayList.size() > 0) {
            Context context = com.mbridge.msdk.foundation.controller.b.d().g();
            if (context == null) {
                return;
            }
            d d2 = q.a(context);
            d2.a("app_id", com.mbridge.msdk.foundation.controller.b.d().h());
            d2.a("m_sdk", "msdk");
            d2.a("lqswt", String.valueOf((int)1));
            StringBuilder stringBuilder = new StringBuilder();
            com.mbridge.msdk.c.c c2 = com.mbridge.msdk.c.d.a().g(com.mbridge.msdk.foundation.controller.b.d().h());
            for (int i2 = 0; i2 < arrayList.size(); ++i2) {
                BatchReportMessage batchReportMessage = (BatchReportMessage)arrayList.get(i2);
                if (batchReportMessage == null) continue;
                String string2 = batchReportMessage.getReportMessage();
                if (!TextUtils.isEmpty((CharSequence)string2) && !string2.contains((CharSequence)"&ts=")) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(string2);
                    stringBuilder2.append("&ts=");
                    stringBuilder2.append(batchReportMessage.getTimestamp());
                    string2 = stringBuilder2.toString();
                }
                if (!q.a(c2, string2)) continue;
                stringBuilder.append(string2);
                if (i2 < 0 || i2 >= arrayList.size() - 1) continue;
                stringBuilder.append("\n");
            }
            try {
                d2.a("data", URLEncoder.encode((String)stringBuilder.toString(), (String)"utf-8"));
                new a(com.mbridge.msdk.foundation.controller.b.d().g()).post(0, k2.g, d2, new b(){

                    /*
                     * Exception decompiling
                     */
                    @Override
                    public final void onFailed(String var1_1) {
                        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 4[TRYBLOCK]
                        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
                        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
                        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
                        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
                        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
                        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
                        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
                        // org.benf.cfr.reader.entities.g.p(Method.java:396)
                        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
                        // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                        // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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

                    /*
                     * Enabled aggressive block sorting
                     * Enabled unnecessary exception pruning
                     * Enabled aggressive exception aggregation
                     */
                    @Override
                    public final void onSuccess(String string2) {
                        Stack stack;
                        try {
                            if (k.this.h != null) {
                                k.this.h.deleteBatchReportMessagesByTimestamp(l2);
                            }
                        }
                        catch (Exception exception) {
                            aa.d(a, exception.getMessage());
                        }
                        Stack stack2 = stack = k.this.j;
                        synchronized (stack2) {
                            k.this.j.clear();
                            return;
                        }
                    }
                });
                return;
            }
            catch (Exception exception) {
                aa.d(a, exception.getMessage());
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(final String string2) {
        k k2 = this;
        synchronized (k2) {
            Runnable runnable = new Runnable(){

                public final void run() {
                    if (k.this.h != null) {
                        if (!k.this.d) {
                            return;
                        }
                        String string22 = a;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("\u63a5\u6536\u5230\u4e0a\u62a5\u6570\u636e\uff1a ");
                        stringBuilder.append(string2);
                        aa.a(string22, stringBuilder.toString());
                        k.this.h.addReportMessage(string2, 1);
                        if (k.this.c != null && k.this.f > 0L && !k.this.c.hasMessages(1)) {
                            Message message = Message.obtain();
                            message.what = 1;
                            k.this.c.sendMessageDelayed(message, k.this.f);
                        }
                        if (k.this.i.incrementAndGet() >= k.this.e && k.this.c != null) {
                            Message message = Message.obtain();
                            Bundle bundle = new Bundle();
                            bundle.putLong("last_report_time", System.currentTimeMillis());
                            message.setData(bundle);
                            message.what = 2;
                            k.this.c.sendMessage(message);
                            k.this.i.set(0);
                        }
                    }
                }
            };
            c.a();
            Executor executor = this.k;
            if (executor != null) {
                executor.execute(runnable);
            } else {
                runnable.run();
            }
            return;
        }
    }

    public final void b() {
        Handler handler;
        if (this.d && (handler = this.c) != null && !handler.hasMessages(1)) {
            Message message = Message.obtain();
            message.what = 1;
            this.c.sendMessageDelayed(message, 5000L);
        }
    }

    public final boolean c() {
        k k2 = this;
        synchronized (k2) {
            boolean bl = this.d;
            return bl;
        }
    }

}

