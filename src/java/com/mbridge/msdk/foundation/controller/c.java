/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.c.e
 *  com.mbridge.msdk.foundation.controller.authoritycontroller.a
 *  com.mbridge.msdk.foundation.db.e
 *  com.mbridge.msdk.foundation.db.g
 *  com.mbridge.msdk.foundation.db.h
 *  com.mbridge.msdk.foundation.db.l
 *  com.mbridge.msdk.foundation.db.n
 *  com.mbridge.msdk.foundation.entity.d
 *  com.mbridge.msdk.foundation.entity.h
 *  com.mbridge.msdk.foundation.entity.l
 *  com.mbridge.msdk.foundation.same.b.e
 *  com.mbridge.msdk.foundation.same.net.f.d
 *  com.mbridge.msdk.foundation.same.report.b.c
 *  com.mbridge.msdk.foundation.same.report.k
 *  com.mbridge.msdk.foundation.same.report.p
 *  com.mbridge.msdk.foundation.tools.FastKV
 *  com.mbridge.msdk.out.Frame
 *  java.io.File
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuffer
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.mbridge.msdk.foundation.controller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.MBridgeSDK;
import com.mbridge.msdk.foundation.controller.authoritycontroller.a;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.db.e;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.l;
import com.mbridge.msdk.foundation.db.n;
import com.mbridge.msdk.foundation.same.net.f.d;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.p;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.foundation.tools.y;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import java.io.File;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class c {
    private static volatile c h;
    public final int a = 1;
    public final int b = 2;
    public final int c = 3;
    public final int d = 4;
    public final int e = 5;
    public final int f = 6;
    Handler g = new Handler(Looper.getMainLooper()){

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final void handleMessage(Message message) {
            p p2;
            List list;
            try {
                int n2 = message.what;
                if (n2 != 2) {
                    if (n2 != 3) {
                        if (n2 != 4) {
                            if (n2 != 5) {
                                if (n2 != 6) {
                                    if (n2 != 9) {
                                        return;
                                    }
                                    com.mbridge.msdk.c.c c2 = (com.mbridge.msdk.c.c)message.obj;
                                    com.mbridge.msdk.foundation.tools.d d2 = b.d().f();
                                    if (d2 != null && d2.a() && c2 != null && c2.M() == 1) {
                                        com.mbridge.msdk.foundation.same.report.b.d.a(c.this.i).a();
                                    }
                                    if (d2 == null || !d2.b()) return;
                                    {
                                        com.mbridge.msdk.foundation.same.report.b.c.a();
                                        return;
                                    }
                                } else {
                                    String string;
                                    if (message.obj == null || !(message.obj instanceof String) || TextUtils.isEmpty((CharSequence)(string = (String)message.obj))) return;
                                    {
                                        if (k.a().c()) {
                                            k.a().a(string);
                                            return;
                                        }
                                        new p(c.this.i, 0).a("device_data", string, null, null);
                                        return;
                                    }
                                }
                            } else {
                                String string = (String)message.obj;
                                if (TextUtils.isEmpty((CharSequence)string)) return;
                                {
                                    if (k.a().c()) {
                                        k.a().a(string);
                                        return;
                                    }
                                    new p(c.this.i, 0).a("load_duration", string, null, null);
                                    return;
                                }
                            }
                        } else {
                            String string = (String)message.obj;
                            if (TextUtils.isEmpty((CharSequence)string)) return;
                            {
                                if (k.a().c()) {
                                    k.a().a(string);
                                    return;
                                }
                                new p(c.this.i, 0).a("click_duration", string, null, null);
                                return;
                            }
                        }
                    } else {
                        String[] arrstring;
                        String string;
                        File file = (File)message.obj;
                        if (file == null || TextUtils.isEmpty((CharSequence)(string = y.a(file))) || (arrstring = string.split("====")).length <= 0) return;
                        {
                            String string2 = arrstring[0];
                            new p(c.this.i).a(string2, file);
                            return;
                        }
                    }
                }
                if (!(message.obj instanceof List) || (list = (List)message.obj) == null || list.size() <= 0) return;
                p2 = new p(c.this.i, 0);
            }
            catch (Exception exception) {
                aa.d("SDKController", exception.getMessage());
                return;
            }
            for (int i2 = 0; i2 < list.size(); ++i2) {
                com.mbridge.msdk.foundation.entity.l l2 = (com.mbridge.msdk.foundation.entity.l)list.get(i2);
                Boolean bl = false;
                if (i2 == list.size() - 1) {
                    bl = true;
                }
                p2.a(l2, bl);
            }
        }
    };
    private Context i;
    private String j;
    private String k;
    private String l;
    private String m;
    private boolean n = false;
    private com.mbridge.msdk.b.a o;
    private String p;
    private boolean q = false;
    private AtomicBoolean r = null;
    private FastKV s = null;
    private Map<String, Object> t;
    private int u;

    private c() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static c a() {
        if (h != null) return h;
        Class<c> class_ = c.class;
        synchronized (c.class) {
            if (h != null) return h;
            h = new c();
            // ** MonitorExit[var1] (shouldn't be in output)
            return h;
        }
    }

    static /* synthetic */ void a(c c2, String string) {
        if (com.mbridge.msdk.c.d.a() == null) {
            return;
        }
        com.mbridge.msdk.c.d d2 = com.mbridge.msdk.c.d.a();
        if (d2 != null) {
            com.mbridge.msdk.c.c c3 = d2.b(string);
            if (c3 != null) {
                MBridgeConstans.OMID_JS_SERVICE_URL = c3.ax();
                MBridgeConstans.OMID_JS_H5_URL = c3.aw();
                if (!TextUtils.isEmpty((CharSequence)c3.E())) {
                    d.a().e = c3.E();
                    d.a().e();
                }
                if (!TextUtils.isEmpty((CharSequence)c3.F())) {
                    d.a().f = c3.F();
                    d.a().f();
                }
            } else {
                MBridgeConstans.OMID_JS_SERVICE_URL = com.mbridge.msdk.c.a.b.a;
                MBridgeConstans.OMID_JS_H5_URL = com.mbridge.msdk.c.a.b.b;
            }
        }
        if (com.mbridge.msdk.c.d.a().a(string) && com.mbridge.msdk.c.d.a().a(string, 1, null)) {
            new com.mbridge.msdk.c.e().a(c2.i, string, c2.l);
            return;
        }
        new p(c2.i).a();
    }

    private void d() {
        try {
            Class class_ = Class.forName((String)"com.mbridge.msdk.d.b");
            Object object = class_.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            class_.getDeclaredMethod("start", new Class[0]).invoke(object, new Object[0]);
            return;
        }
        catch (Throwable throwable) {
            aa.b("SDKController", throwable.getMessage(), throwable);
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a(Map<String, Object> map, int n2) {
        if (MBridgeSDKFactory.getMBridgeSDK().getStatus() != MBridgeSDK.PLUGIN_LOAD_STATUS.COMPLETED) {
            return;
        }
        this.t = map;
        this.u = n2;
        b.d().h();
        if (map == null) return;
        if (this.o == null) {
            this.o = new com.mbridge.msdk.b.a();
        }
        Map<String, Object> map2 = this.t;
        if (map2 == null) return;
        if (map2.size() <= 0 || !this.t.containsKey((Object)"layout_type") || (Integer)this.t.get((Object)"layout_type") != 0) return;
        Map<String, Object> map3 = this.t;
        int n3 = this.u;
        try {
            Class class_ = Class.forName((String)"com.mbridge.msdk.mbnative.e.a");
            Object object = class_.newInstance();
            Class[] arrclass = new Class[]{Map.class, Integer.TYPE};
            Method method = class_.getMethod("preload", arrclass);
            Object[] arrobject = new Object[]{map3, n3};
            method.invoke(object, arrobject);
            return;
        }
        catch (Exception exception) {
            try {
                exception.printStackTrace();
                return;
            }
            catch (Exception exception2) {
                exception2.printStackTrace();
            }
        }
    }

    /*
     * Exception decompiling
     */
    public final void a(Map var1, Context var2) {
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

    public final void b() {
        Handler handler = this.g;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void c() {
        List list;
        File file;
        int n2;
        h h2;
        e e2;
        String string;
        l l2;
        if (this.i == null) return;
        if (this.g == null) {
            return;
        }
        try {
            ac ac2 = ac.a();
            n2 = 0;
            int n3 = ac2.a("e_r_r_c_t_r_l", false) ? 5 : 1;
            com.mbridge.msdk.foundation.same.report.c.a.a();
            Context context = this.i;
            list = context != null && n.a((g)h.a((Context)context)).a() > 0 ? n.a((g)h.a((Context)context)).a(n3) : null;
        }
        catch (Exception exception) {
            if (!MBridgeConstans.DEBUG) return;
            aa.d("SDKController", exception.getMessage());
            return;
        }
        if (list != null && list.size() > 0) {
            Message message = this.g.obtainMessage();
            message.what = 2;
            message.obj = list;
            this.g.sendMessage(message);
        }
        if ((e2 = e.a((g)(h2 = h.a((Context)this.i)))).a() >= 20) {
            String string2 = com.mbridge.msdk.foundation.entity.d.a((List)e2.a(20));
            Message message = Message.obtain();
            message.obj = string2;
            message.what = 4;
            this.g.sendMessage(message);
        }
        if ((l2 = l.a((g)h2)).a() > 20) {
            List list2 = l2.a(20);
            String string3 = null;
            if (list2 != null) {
                int n4 = list2.size();
                string3 = null;
                if (n4 > 0) {
                    StringBuffer stringBuffer = new StringBuffer();
                    for (com.mbridge.msdk.foundation.entity.h h3 : list2) {
                        boolean bl = a.a().a("authority_general_data");
                        if (bl) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("ad_source_id=");
                            stringBuilder.append(h3.b());
                            stringBuffer.append(stringBuilder.toString());
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("&time=");
                            stringBuilder2.append(h3.c());
                            stringBuffer.append(stringBuilder2.toString());
                            StringBuilder stringBuilder3 = new StringBuilder();
                            stringBuilder3.append("&num=");
                            stringBuilder3.append(h3.d());
                            stringBuffer.append(stringBuilder3.toString());
                            StringBuilder stringBuilder4 = new StringBuilder();
                            stringBuilder4.append("&unit_id=");
                            stringBuilder4.append(h3.e());
                            stringBuffer.append(stringBuilder4.toString());
                            stringBuffer.append("&key=2000006");
                            StringBuilder stringBuilder5 = new StringBuilder();
                            stringBuilder5.append("&fb=");
                            stringBuilder5.append(h3.f());
                            stringBuffer.append(stringBuilder5.toString());
                            StringBuilder stringBuilder6 = new StringBuilder();
                            stringBuilder6.append("&network_str=");
                            stringBuilder6.append(h3.i());
                            stringBuffer.append(stringBuilder6.toString());
                            StringBuilder stringBuilder7 = new StringBuilder();
                            stringBuilder7.append("&network_type=");
                            stringBuilder7.append(h3.h());
                            stringBuffer.append(stringBuilder7.toString());
                        } else {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("ad_source_id=");
                            stringBuilder.append(h3.b());
                            stringBuffer.append(stringBuilder.toString());
                            StringBuilder stringBuilder8 = new StringBuilder();
                            stringBuilder8.append("&time=");
                            stringBuilder8.append(h3.c());
                            stringBuffer.append(stringBuilder8.toString());
                            StringBuilder stringBuilder9 = new StringBuilder();
                            stringBuilder9.append("&num=");
                            stringBuilder9.append(h3.d());
                            stringBuffer.append(stringBuilder9.toString());
                            StringBuilder stringBuilder10 = new StringBuilder();
                            stringBuilder10.append("&unit_id=");
                            stringBuilder10.append(h3.e());
                            stringBuffer.append(stringBuilder10.toString());
                            stringBuffer.append("&key=2000006");
                            StringBuilder stringBuilder11 = new StringBuilder();
                            stringBuilder11.append("&fb=");
                            stringBuilder11.append(h3.f());
                            stringBuffer.append(stringBuilder11.toString());
                        }
                        if (h3.a() == 1) {
                            stringBuffer.append("&hb=1");
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("&timeout=");
                        stringBuilder.append(h3.g());
                        stringBuilder.append("\n");
                        stringBuffer.append(stringBuilder.toString());
                    }
                    string3 = stringBuffer.toString();
                }
            }
            Message message = Message.obtain();
            message.obj = string3;
            message.what = 5;
            this.g.sendMessage(message);
        }
        if (!(file = new File(string = com.mbridge.msdk.foundation.same.b.e.b((com.mbridge.msdk.foundation.same.b.c)com.mbridge.msdk.foundation.same.b.c.h))).exists() || !file.isDirectory() || file.list().length <= 0) return;
        {
            String[] arrstring = file.list();
            int n5 = arrstring.length;
            while (n2 < n5) {
                String string4 = arrstring[n2];
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append("/");
                stringBuilder.append(string4);
                File file2 = new File(stringBuilder.toString());
                Message message = Message.obtain();
                message.obj = file2;
                message.what = 3;
                this.g.sendMessage(message);
                ++n2;
            }
        }
    }

}

