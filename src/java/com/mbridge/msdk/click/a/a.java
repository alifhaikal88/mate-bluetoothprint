/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.click.a
 *  com.mbridge.msdk.click.a.b
 *  com.mbridge.msdk.click.a.c
 *  com.mbridge.msdk.foundation.db.g
 *  com.mbridge.msdk.foundation.db.h
 *  com.mbridge.msdk.foundation.db.n
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.l
 *  com.mbridge.msdk.foundation.same.a
 *  com.mbridge.msdk.foundation.same.net.e
 *  com.mbridge.msdk.foundation.same.net.f.d
 *  com.mbridge.msdk.foundation.same.net.g.d
 *  com.mbridge.msdk.foundation.same.report.d.a
 *  com.mbridge.msdk.foundation.same.report.d.b
 *  com.mbridge.msdk.foundation.same.report.k
 *  com.mbridge.msdk.foundation.same.report.m
 *  com.mbridge.msdk.foundation.same.report.q
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.ac
 *  com.mbridge.msdk.foundation.tools.al
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuffer
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.net.URLEncoder
 *  java.util.Collection
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.mbridge.msdk.click.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.click.a.c;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.l;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.foundation.tools.al;
import com.safedk.android.utils.Logger;
import java.net.URLEncoder;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

public final class a {
    public static String a = "mtg_retry_report=1";
    public static int b = 10000;
    public static int c = 3;
    public static int d = 50;
    public static int e = 600000;
    public static int f = 0;
    public static int g = 1;
    public static int h = 2;
    public static int i = 3;
    public static int j = 4;
    public static int k = 5;
    private static String l = "RetryReportControl";
    private static int o;
    private static int p;
    private ConcurrentHashMap<String, com.mbridge.msdk.click.a.b> m = new ConcurrentHashMap();
    private c n = new c(d);
    private BroadcastReceiver q;
    private final Handler r = new b(Looper.getMainLooper());

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private a() {
        com.mbridge.msdk.c.c c2 = d.a().g(com.mbridge.msdk.foundation.controller.b.d().h());
        c = c2.s();
        b = 1000 * c2.u();
        e = 1000 * c2.t();
        o = c2.r();
        p = c2.q();
        if (this.q != null) return;
        this.q = new BroadcastReceiver(){

            public final void onReceive(Context context, Intent intent) {
                Logger.d((String)"Mintegral|SafeDK: Execution> Lcom/mbridge/msdk/click/a/a$2;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                this.safedk_a$2_onReceive_2faa52e6c08eb0fd9044fad7c808fcaf(context, intent);
            }

            public void safedk_a$2_onReceive_2faa52e6c08eb0fd9044fad7c808fcaf(Context context, Intent intent) {
                if ("android.net.conn.CONNECTIVITY_CHANGE".equals((Object)intent.getAction())) {
                    a.this.r.sendEmptyMessage(2);
                }
            }
        };
        Context context = com.mbridge.msdk.foundation.controller.b.d().g();
        if (context == null) return;
        try {
            IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            context.registerReceiver(this.q, intentFilter);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static a a() {
        return a.a;
    }

    private static void a(final Context context, final String string2) {
        if (context != null && !TextUtils.isEmpty((CharSequence)string2)) {
            try {
                com.mbridge.msdk.foundation.same.report.d.a a2 = new com.mbridge.msdk.foundation.same.report.d.a(context);
                com.mbridge.msdk.foundation.same.net.g.d d2 = q.a((String)string2, (Context)context);
                a2.post(0, com.mbridge.msdk.foundation.same.net.f.d.a().a, d2, (e)new com.mbridge.msdk.foundation.same.report.d.b(){

                    public final void onFailed(String string22) {
                        l l2 = new l();
                        l2.c(string2);
                        l2.a(System.currentTimeMillis());
                        l2.a(0);
                        l2.b("POST");
                        l2.a(com.mbridge.msdk.foundation.same.net.f.d.a().a);
                        n.a((g)h.a((Context)context)).a(l2);
                    }

                    public final void onSuccess(String string22) {
                        aa.d((String)l, (String)string22);
                    }
                });
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                aa.d((String)l, (String)exception.getMessage());
            }
        }
    }

    private static void a(Context context, String string2, String string3, String string4, String string5, int n2) {
        int n3 = ac.a().a("e_t_l", 0);
        int n4 = ac.a().a("metrics", "e_t_l", n3);
        boolean bl = false;
        if (n4 == 1) {
            bl = true;
        }
        if (bl) {
            m.a().a(context, string2, string3, string4, string5, n2);
            return;
        }
        if (context != null) {
            try {
                if (!TextUtils.isEmpty((CharSequence)string2)) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("key=2000105&");
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("url=");
                    stringBuilder.append(URLEncoder.encode((String)string3, (String)"utf-8"));
                    stringBuilder.append("&");
                    stringBuffer.append(stringBuilder.toString());
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("type=");
                    stringBuilder2.append(n2);
                    stringBuilder2.append("&");
                    stringBuffer.append(stringBuilder2.toString());
                    if (!TextUtils.isEmpty((CharSequence)com.mbridge.msdk.foundation.same.a.l)) {
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("b=");
                        stringBuilder3.append(com.mbridge.msdk.foundation.same.a.l);
                        stringBuilder3.append("&");
                        stringBuffer.append(stringBuilder3.toString());
                    }
                    if (!TextUtils.isEmpty((CharSequence)com.mbridge.msdk.foundation.same.a.m)) {
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append("c=");
                        stringBuilder4.append(com.mbridge.msdk.foundation.same.a.m);
                        stringBuilder4.append("&");
                        stringBuffer.append(stringBuilder4.toString());
                    }
                    if (!TextUtils.isEmpty((CharSequence)string4)) {
                        stringBuffer.append("rid=");
                        stringBuffer.append(string4);
                        stringBuffer.append("&");
                    }
                    if (!TextUtils.isEmpty((CharSequence)string4)) {
                        stringBuffer.append("rid_n=");
                        stringBuffer.append(string5);
                        stringBuffer.append("&");
                    }
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append("reason=");
                    stringBuilder5.append(URLEncoder.encode((String)string2, (String)"utf-8"));
                    stringBuffer.append(stringBuilder5.toString());
                    if (k.a().c()) {
                        k.a().a(stringBuffer.toString());
                        return;
                    }
                    a.a(context, stringBuffer.toString());
                    return;
                }
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    static /* synthetic */ void a(a a2) {
        c c2 = a2.n;
        if (c2 != null) {
            Iterator iterator = c2.a().iterator();
            while (iterator.hasNext()) {
                a2.a((String)iterator.next(), com.mbridge.msdk.click.a.b.b);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(com.mbridge.msdk.click.a.b b2) {
        String string2;
        String string3;
        block3 : {
            block2 : {
                try {
                    CampaignEx campaignEx = b2.f();
                    if (campaignEx == null) break block2;
                    String string4 = campaignEx.getRequestId();
                    string3 = campaignEx.getRequestIdNotice();
                    string2 = string4;
                    break block3;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return;
                }
            }
            string3 = string2 = "";
        }
        a.a(com.mbridge.msdk.foundation.controller.b.d().g(), b2.i().toString(), b2.g(), string2, string3, b2.d());
    }

    private void a(String string2) {
        Message message = this.r.obtainMessage();
        message.what = 1;
        message.obj = string2;
        this.r.sendMessageDelayed(message, (long)b);
    }

    private void a(String string2, int n2) {
        c c2 = this.n;
        if (c2 != null) {
            com.mbridge.msdk.click.a.b b2 = c2.a(string2);
            this.n.b(string2);
            if (b2 != null) {
                if (System.currentTimeMillis() <= b2.j() + (long)e) {
                    String string3;
                    b2.a(n2);
                    this.m.put((Object)string2, (Object)b2);
                    if (al.b((String)string2) == 0) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(string2);
                        stringBuilder.append("?");
                        stringBuilder.append(a);
                        string3 = stringBuilder.toString();
                    } else {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(string2);
                        stringBuilder.append("&");
                        stringBuilder.append(a);
                        string3 = stringBuilder.toString();
                    }
                    String string4 = string3;
                    CampaignEx campaignEx = b2.f();
                    com.mbridge.msdk.click.a.a((Context)com.mbridge.msdk.foundation.controller.b.d().g(), (CampaignEx)campaignEx, (String)b2.e(), (String)string4, (boolean)b2.a(), (boolean)b2.b(), (int)b2.d());
                    return;
                }
                if (n2 != com.mbridge.msdk.click.a.b.b) {
                    this.a(b2);
                    return;
                }
            } else {
                com.mbridge.msdk.click.a.b b3 = (com.mbridge.msdk.click.a.b)this.m.get((Object)string2);
                if (b3 != null && System.currentTimeMillis() <= b3.j() + (long)e && b3.h() < c && n2 != com.mbridge.msdk.click.a.b.b) {
                    this.a(string2);
                }
            }
        }
    }

    private boolean a(int n2) {
        return n2 == j || n2 == i;
        {
        }
    }

    private boolean b(int n2) {
        return n2 == g || n2 == h;
        {
        }
    }

    public final void a(String string2, String string3, CampaignEx campaignEx, String string4, boolean bl, boolean bl2, int n2) {
        block17 : {
            boolean bl3;
            com.mbridge.msdk.click.a.b b2;
            String string5;
            block19 : {
                block18 : {
                    boolean bl4 = this.a(n2) || this.b(n2) || n2 == k;
                    if (!bl4) break block17;
                    if (TextUtils.isEmpty((CharSequence)string2)) {
                        return;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("?");
                    stringBuilder.append(a);
                    String string6 = string2.replace((CharSequence)stringBuilder.toString(), (CharSequence)"");
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("&");
                    stringBuilder2.append(a);
                    string5 = string6.replace((CharSequence)stringBuilder2.toString(), (CharSequence)"");
                    if (this.m == null) {
                        this.m = new ConcurrentHashMap();
                    }
                    if ((b2 = (com.mbridge.msdk.click.a.b)this.m.remove((Object)string5)) == null) {
                        b2 = new com.mbridge.msdk.click.a.b(string2, string3);
                        b2.b(n2);
                        b2.a(bl);
                        b2.b(bl2);
                        b2.a(campaignEx);
                        b2.a(string4);
                    } else if (b2.c() != com.mbridge.msdk.click.a.b.b) {
                        b2.b(string3);
                    }
                    if (this.a(n2) && o != 0 || this.b(n2) && p != 0) break block18;
                    int n3 = k;
                    bl3 = false;
                    if (n2 != n3) break block19;
                }
                bl3 = true;
            }
            if (bl3) {
                if (System.currentTimeMillis() < b2.j() + (long)e) {
                    if (this.n == null) {
                        this.n = new c(d);
                    }
                    this.n.a(string5, b2);
                    if (b2.c() == com.mbridge.msdk.click.a.b.a) {
                        if (b2.h() <= c) {
                            this.a(string5);
                            return;
                        }
                        this.a(b2);
                        return;
                    }
                } else if (b2.c() == com.mbridge.msdk.click.a.b.a) {
                    this.a(b2);
                    return;
                }
            } else {
                this.a(b2);
            }
        }
    }

    private static final class a {
        private static a a = new a();
    }

    private static final class b
    extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        public final void handleMessage(Message message) {
            int n2 = message.what;
            if (n2 != 1) {
                if (n2 != 2) {
                    return;
                }
                a.a(a.a());
                return;
            }
            Object object = message.obj;
            if (object instanceof String) {
                String string2 = (String)object;
                a.a().a(string2, com.mbridge.msdk.click.a.b.a);
            }
        }
    }

}

