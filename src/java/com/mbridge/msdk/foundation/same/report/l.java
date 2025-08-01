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
 *  com.mbridge.msdk.c.a
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.e.a.a.a
 *  com.mbridge.msdk.e.d
 *  com.mbridge.msdk.e.e
 *  com.mbridge.msdk.e.m
 *  com.mbridge.msdk.e.o
 *  com.mbridge.msdk.e.v
 *  com.mbridge.msdk.e.w
 *  com.mbridge.msdk.e.w$a
 *  com.mbridge.msdk.foundation.controller.authoritycontroller.a
 *  com.mbridge.msdk.foundation.controller.b
 *  com.mbridge.msdk.foundation.controller.c
 *  com.mbridge.msdk.foundation.db.BatchReportDao
 *  com.mbridge.msdk.foundation.same.net.e
 *  com.mbridge.msdk.foundation.same.net.f.d
 *  com.mbridge.msdk.foundation.same.net.g.d
 *  com.mbridge.msdk.foundation.same.report.BatchReportMessage
 *  com.mbridge.msdk.foundation.same.report.d.a
 *  com.mbridge.msdk.foundation.same.report.d.b
 *  com.mbridge.msdk.foundation.same.report.h
 *  com.mbridge.msdk.foundation.same.report.i
 *  com.mbridge.msdk.foundation.same.report.m
 *  com.mbridge.msdk.foundation.same.report.q
 *  com.mbridge.msdk.foundation.same.report.t
 *  com.mbridge.msdk.foundation.same.report.u
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.ac
 *  com.mbridge.msdk.foundation.tools.ai
 *  com.mbridge.msdk.foundation.tools.w
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.net.URLEncoder
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Stack
 *  java.util.concurrent.Executor
 *  java.util.concurrent.Executors
 *  java.util.concurrent.atomic.AtomicInteger
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.e.a.a.g;
import com.mbridge.msdk.e.e;
import com.mbridge.msdk.e.o;
import com.mbridge.msdk.e.v;
import com.mbridge.msdk.e.w;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.db.BatchReportDao;
import com.mbridge.msdk.foundation.same.net.f.d;
import com.mbridge.msdk.foundation.same.report.BatchReportMessage;
import com.mbridge.msdk.foundation.same.report.d.a;
import com.mbridge.msdk.foundation.same.report.d.b;
import com.mbridge.msdk.foundation.same.report.h;
import com.mbridge.msdk.foundation.same.report.i;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.same.report.t;
import com.mbridge.msdk.foundation.same.report.u;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.foundation.tools.w;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

public final class l {
    private static final String a = "l";
    private static volatile l b;
    private static String c = "roas";
    private com.mbridge.msdk.e.m d;
    private Handler e;
    private int f = 1;
    private long g = 0L;
    private String h;
    private BatchReportDao i;
    private AtomicInteger j;
    private Stack<Long> k;
    private Executor l;
    private volatile int m;
    private boolean n;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private l() {
        com.mbridge.msdk.c.a a2;
        this.h = d.a().H;
        this.l = Executors.newSingleThreadExecutor();
        this.m = 0;
        this.n = false;
        com.mbridge.msdk.c.c c2 = com.mbridge.msdk.c.d.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        if (c2 != null && (a2 = c2.h()) != null) {
            this.f = a2.f();
            this.g = 1000L * (long)a2.g();
            this.h = d.a().H;
            this.m = a2.h();
            boolean bl = a2.a() == 1;
            this.n = bl;
            if (bl && this.m != 1) {
                int n2 = ac.a().a("bcp", "type", ac.a().a("t_r_t", 0));
                if (n2 != 0 && n2 != 1) {
                    n2 = 0;
                }
                w.a a3 = new w.a().a((com.mbridge.msdk.e.d)new i()).a((v)new u());
                o o2 = n2 == 1 ? new o((com.mbridge.msdk.e.a.a.a)new t(2), d.a().i, d.a().m) : new o((com.mbridge.msdk.e.a.a.a)new g(), d.a().H, 0);
                com.mbridge.msdk.e.w w2 = a3.a(n2, o2).e(ac.a().a("t_m_e_t", 604800000)).a(ac.a().a("t_m_e_s", 50)).d(ac.a().a("t_m_r_c", 50)).b(ac.a().a("t_m_t", 15000)).c(ac.a().a("t_m_r_t_s", 2)).a();
                this.d = com.mbridge.msdk.e.m.a((String)c, (Context)com.mbridge.msdk.foundation.controller.b.d().g(), (com.mbridge.msdk.e.w)w2);
                JSONObject jSONObject = h.c();
                try {
                    String string2 = w.s((Context)com.mbridge.msdk.foundation.controller.b.d().g()) ? "pad" : "phone";
                    jSONObject.put("device_type", (Object)string2);
                    if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_other")) {
                        jSONObject.put(com.mbridge.msdk.foundation.same.net.g.d.d, (Object)w.s());
                    }
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
                this.d.a(jSONObject);
                this.d.a();
            }
        }
        String string3 = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\u521d\u59cb\u5316\u6279\u91cf\u4e0a\u62a5\uff1a ");
        stringBuilder.append(this.h);
        stringBuilder.append(" ");
        stringBuilder.append(this.f);
        stringBuilder.append(" ");
        stringBuilder.append(this.g);
        stringBuilder.append(" ");
        stringBuilder.append(this.m);
        aa.a((String)string3, (String)stringBuilder.toString());
        this.j = new AtomicInteger(0);
        this.k = new Stack();
        this.i = BatchReportDao.getInstance((Context)com.mbridge.msdk.foundation.controller.b.d().g());
        HandlerThread handlerThread = new HandlerThread("mb_revenue_batch_report_thread");
        handlerThread.start();
        this.e = new Handler(handlerThread.getLooper()){

            public final void handleMessage(Message message) {
                int n2 = message.what;
                if (n2 != 1) {
                    if (n2 != 2) {
                        if (n2 != 3) {
                            if (n2 != 4) {
                                return;
                            }
                            Bundle bundle = message.getData();
                            if (l.this.e != null && l.this.i != null && bundle != null && l.this.n) {
                                l.this.e.removeMessages(4);
                                long l2 = System.currentTimeMillis();
                                ArrayList arrayList = l.this.i.getBatchReportMessages(l2, 2);
                                if (arrayList != null && arrayList.size() > 0) {
                                    for (int i2 = 0; i2 < arrayList.size(); ++i2) {
                                        BatchReportMessage batchReportMessage = (BatchReportMessage)arrayList.get(i2);
                                        l.a(l.this, batchReportMessage.getReportMessage(), batchReportMessage.getTimestamp());
                                    }
                                }
                                String string2 = a;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("\u5207\u6362\u4e0a\u62a5lib\uff0c\u9700\u8981\u4e0a\u62a5\u7684\u6570\u636e\uff1a ");
                                int n3 = arrayList == null ? 0 : arrayList.size();
                                stringBuilder.append(n3);
                                aa.a((String)string2, (String)stringBuilder.toString());
                                return;
                            }
                        } else {
                            Bundle bundle = message.getData();
                            if (bundle != null) {
                                ArrayList arrayList = bundle.getParcelableArrayList("report_message");
                                long l3 = bundle.getLong("last_report_time");
                                l.b(l.this, arrayList, l3);
                                return;
                            }
                        }
                    } else {
                        Bundle bundle = message.getData();
                        if (l.this.e != null && l.this.i != null && bundle != null) {
                            l.this.e.removeMessages(1);
                            long l4 = bundle.getLong("last_report_time");
                            ArrayList arrayList = l.this.i.getBatchReportMessages(l4, 2);
                            l.a(l.this, arrayList, l4);
                            String string3 = a;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("\u961f\u5217\u4e0a\u62a5\u89e6\u53d1\u4e86\uff0c\u9700\u8981\u4e0a\u62a5\u7684\u6570\u636e\uff1a ");
                            int n4 = arrayList == null ? 0 : arrayList.size();
                            stringBuilder.append(n4);
                            aa.a((String)string3, (String)stringBuilder.toString());
                            return;
                        }
                    }
                } else {
                    Bundle bundle = message.getData();
                    if (l.this.e != null && l.this.i != null && bundle != null) {
                        l.this.e.removeMessages(2);
                        long l5 = System.currentTimeMillis();
                        ArrayList arrayList = l.this.i.getBatchReportMessages(l5, 2);
                        l.a(l.this, arrayList, l5);
                        l.this.j.set(0);
                        String string4 = a;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("\u8d85\u65f6\u4e0a\u62a5\u89e6\u53d1\u4e86\uff0c\u9700\u8981\u4e0a\u62a5\u7684\u6570\u636e\uff1a ");
                        int n5 = arrayList == null ? 0 : arrayList.size();
                        stringBuilder.append(n5);
                        aa.a((String)string4, (String)stringBuilder.toString());
                    }
                }
            }
        };
    }

    public static l a() {
        Class<l> class_ = l.class;
        synchronized (l.class) {
            if (b == null) {
                b = new l();
            }
            l l2 = b;
            // ** MonitorExit[var2] (shouldn't be in output)
            return l2;
        }
    }

    private void a(int n2, String string2) {
        HashMap hashMap = new HashMap();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n2);
        stringBuilder.append("");
        hashMap.put((Object)"state", (Object)stringBuilder.toString());
        if (n2 == 2) {
            hashMap.put((Object)"reason", (Object)string2);
        }
        m.a().b("m_ad_rev_s_s", "roas", "", "", (Map)hashMap);
    }

    static /* synthetic */ void a(l l2, String string2) {
        l2.i.addReportMessage(string2, 2);
        Handler handler = l2.e;
        if (handler != null && !handler.hasMessages(1)) {
            Message message = Message.obtain();
            message.what = 1;
            l2.e.sendMessageDelayed(message, l2.g);
        }
        if (l2.j.incrementAndGet() >= l2.f && l2.e != null) {
            Message message = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putLong("last_report_time", System.currentTimeMillis());
            message.setData(bundle);
            message.what = 2;
            l2.e.sendMessage(message);
            l2.j.set(0);
        }
    }

    static /* synthetic */ void a(l l2, String string2, long l3) {
        if (l2.d != null) {
            e e2 = new e("roas");
            e2.a(true);
            if (l3 != 0L) {
                e2.a(l3);
            }
            e2.b(1);
            try {
                e2.a(l2.b(string2));
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            l2.d.a(e2);
        }
    }

    static /* synthetic */ void a(l l2, ArrayList arrayList, long l3) {
        if (arrayList != null && arrayList.size() > 0) {
            Message message = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("report_message", arrayList);
            bundle.putLong("last_report_time", l3);
            message.setData(bundle);
            message.what = 3;
            l2.e.sendMessage(message);
        }
    }

    private JSONObject b(String string2) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return jSONObject;
        }
        String[] arrstring = string2.split("&");
        int n2 = arrstring.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                String[] arrstring2 = arrstring[i2].split("=");
                if (arrstring2.length != 2) continue;
                jSONObject.put(arrstring2[0], (Object)arrstring2[1]);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                break;
            }
            continue;
        }
        return jSONObject;
    }

    static /* synthetic */ void b(l l2, final ArrayList arrayList, final long l3) {
        if (arrayList != null && arrayList.size() > 0) {
            String string2 = a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("\u9700\u8981\u4e0a\u62a5\u7684\u6570\u636e\u6761\u6570\uff1a ");
            stringBuilder.append(arrayList.size());
            aa.a((String)string2, (String)stringBuilder.toString());
            Context context = com.mbridge.msdk.foundation.controller.b.d().g();
            if (context == null) {
                return;
            }
            com.mbridge.msdk.foundation.same.net.g.d d2 = q.a((Context)context);
            d2.a("app_id", com.mbridge.msdk.foundation.controller.b.d().h());
            d2.a("m_sdk", "msdk");
            d2.a("lqswt", String.valueOf((int)1));
            String string3 = w.s((Context)context) ? "pad" : "phone";
            d2.a("device_type", string3);
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_other")) {
                d2.a(com.mbridge.msdk.foundation.same.net.g.d.d, w.s());
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            int n2 = arrayList.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                BatchReportMessage batchReportMessage = (BatchReportMessage)arrayList.get(i2);
                if (batchReportMessage == null) continue;
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(batchReportMessage.getReportMessage());
                stringBuilder3.append("&ts=");
                stringBuilder3.append(batchReportMessage.getTimestamp());
                stringBuilder2.append(stringBuilder3.toString());
                if (i2 < 0 || i2 >= n2 - 1) continue;
                try {
                    stringBuilder2.append("\n");
                }
                catch (Throwable throwable) {
                    aa.d((String)a, (String)throwable.getMessage());
                    break;
                }
                continue;
            }
            try {
                String string4 = URLEncoder.encode((String)stringBuilder2.toString(), (String)"utf-8");
                d2.a("data", string4);
                String string5 = a;
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("\u9700\u8981\u6279\u91cf\u4e0a\u62a5\u7684\u6570\u636e\uff1a ");
                stringBuilder4.append(string4);
                aa.a((String)string5, (String)stringBuilder4.toString());
                a a2 = new a(com.mbridge.msdk.foundation.controller.b.d().g());
                l2.a(0, "");
                a2.post(0, l2.h, d2, (com.mbridge.msdk.foundation.same.net.e)new b(){

                    /*
                     * Exception decompiling
                     */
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
                    public final void onSuccess(String string2) {
                        Stack stack;
                        aa.a((String)a, (String)"\u6279\u91cf\u4e0a\u62a5\u6210\u529f");
                        l.this.a(1, "");
                        try {
                            if (l.this.i != null) {
                                l.this.i.deleteBatchReportMessagesByTimestamp(l3);
                            }
                        }
                        catch (Exception exception) {
                            aa.d((String)a, (String)exception.getMessage());
                        }
                        Stack stack2 = stack = l.this.k;
                        synchronized (stack2) {
                            l.this.k.clear();
                            return;
                        }
                    }
                });
                return;
            }
            catch (Exception exception) {
                aa.d((String)a, (String)exception.getMessage());
                return;
            }
        }
        aa.a((String)a, (String)"\u9700\u8981\u4e0a\u62a5\u7684\u6570\u636e\u6761\u6570\uff1a 0");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(final String string2) {
        l l2 = this;
        synchronized (l2) {
            int n2 = this.m;
            if (n2 == 1) {
                return;
            }
            Runnable runnable = new Runnable(){

                public final void run() {
                    if (l.this.i == null) {
                        return;
                    }
                    String string22 = a;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("\u63a5\u6536\u5230\u4e0a\u62a5\u6570\u636e\uff1a ");
                    stringBuilder.append(string2);
                    aa.a((String)string22, (String)stringBuilder.toString());
                    if (l.this.n) {
                        l.a(l.this, string2, 0L);
                        if ((Integer)ai.b((Context)com.mbridge.msdk.foundation.controller.b.d().g(), (String)"roas_use_event", (Object)0) == 0) {
                            ai.a((Context)com.mbridge.msdk.foundation.controller.b.d().g(), (String)"roas_use_event", (Object)1);
                            l.this.e.sendEmptyMessage(4);
                            return;
                        }
                    } else if (l.this.m != 1) {
                        l.a(l.this, string2);
                    }
                }
            };
            c.a();
            Executor executor = this.l;
            if (executor != null) {
                executor.execute(runnable);
            } else {
                runnable.run();
            }
            return;
        }
    }

    public final void b() {
        Handler handler = this.e;
        if (handler != null && !handler.hasMessages(1) && this.m != 1 && !this.n) {
            Message message = Message.obtain();
            message.what = 1;
            this.e.sendMessageDelayed(message, 5000L);
        }
    }

}

