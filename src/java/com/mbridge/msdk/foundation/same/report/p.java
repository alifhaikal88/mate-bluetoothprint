/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.foundation.controller.authoritycontroller.a
 *  com.mbridge.msdk.foundation.entity.d
 *  com.mbridge.msdk.foundation.same.f.b
 *  com.mbridge.msdk.out.Frame
 *  java.io.File
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.URLEncoder
 */
package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.n;
import com.mbridge.msdk.foundation.entity.l;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.f.d;
import com.mbridge.msdk.foundation.same.report.d.a;
import com.mbridge.msdk.foundation.same.report.d.b;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.out.Frame;
import java.io.File;
import java.net.URLEncoder;

public class p {
    public static final String a = "p";
    private final Context b;
    private int c = 0;

    public p(Context context) {
        this.b = context.getApplicationContext();
    }

    public p(Context context, int n2) {
        this.b = context;
        this.c = n2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a() {
        try {
            if (!q.a()) {
                return;
            }
            a a2 = new a(this.b);
            String string2 = com.mbridge.msdk.foundation.controller.b.d().h();
            com.mbridge.msdk.c.c c2 = com.mbridge.msdk.c.d.a().b(string2);
            if (c2 == null) {
                c2 = com.mbridge.msdk.c.d.a().b();
            }
            int n2 = c2.L();
            int n3 = c2.K();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("key=2000053&Appid=");
            stringBuilder.append(string2);
            stringBuilder.append("&");
            stringBuilder.append("uptips2");
            stringBuilder.append("=");
            stringBuilder.append(n3);
            stringBuilder.append("&");
            stringBuilder.append("info_status");
            stringBuilder.append("=");
            stringBuilder.append(com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().c());
            stringBuilder.append("&");
            stringBuilder.append("iseu");
            stringBuilder.append("=");
            stringBuilder.append(n2);
            String string3 = stringBuilder.toString();
            String string4 = w.a();
            if (!TextUtils.isEmpty((CharSequence)string4)) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(string3);
                stringBuilder2.append("&");
                stringBuilder2.append("gaid");
                stringBuilder2.append("=");
                stringBuilder2.append(string4);
                string3 = stringBuilder2.toString();
            }
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(string3);
            stringBuilder3.append("&");
            stringBuilder3.append("GDPR_area");
            stringBuilder3.append("=");
            stringBuilder3.append(c2.aB());
            stringBuilder3.append("&");
            stringBuilder3.append("GDPR_consent");
            stringBuilder3.append("=");
            stringBuilder3.append(com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().f());
            String string5 = stringBuilder3.toString();
            if (k.a().c()) {
                k.a().a(string5);
                return;
            }
            com.mbridge.msdk.foundation.same.net.g.d d2 = q.a(string5, this.b, "");
            a2.post(0, d.a().a, d2, new b(){

                @Override
                public final void onFailed(String string2) {
                }

                @Override
                public final void onSuccess(String string2) {
                }
            });
            q.b();
            return;
        }
        catch (Throwable throwable) {
            aa.d(a, throwable.getMessage());
            return;
        }
    }

    public final void a(int n2, int n3, int n4, String string2, String string3) {
        StringBuilder stringBuilder;
        a a2;
        block4 : {
            try {
                a2 = new a(this.b);
                stringBuilder = new StringBuilder();
                stringBuilder.append("key");
                stringBuilder.append("=");
                stringBuilder.append("2000112");
                stringBuilder.append("&");
                stringBuilder.append("st_net");
                stringBuilder.append("=");
                stringBuilder.append(n3);
                stringBuilder.append("&");
                stringBuilder.append("result");
                stringBuilder.append("=");
                stringBuilder.append(n2);
                stringBuilder.append("&");
                stringBuilder.append("type");
                stringBuilder.append("=");
                stringBuilder.append(n4);
                stringBuilder.append("&");
                stringBuilder.append("url");
                stringBuilder.append("=");
                stringBuilder.append(string3);
                stringBuilder.append("&");
                stringBuilder.append("reason");
                stringBuilder.append("=");
                boolean bl = TextUtils.isEmpty((CharSequence)string2);
                if (!bl) break block4;
                string2 = "";
            }
            catch (Throwable throwable) {
                aa.d(a, "reportSettingLoadFailed onFailed");
                return;
            }
        }
        stringBuilder.append(string2);
        if (k.a().c()) {
            k.a().a(stringBuilder.toString());
            return;
        }
        com.mbridge.msdk.foundation.same.net.g.d d2 = q.a(stringBuilder.toString(), this.b, "");
        a2.post(0, d.a().a, d2, new b(){

            @Override
            public final void onFailed(String string2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("reportSettingLoadFailed onFailed:");
                stringBuilder.append(string2);
                aa.a("", stringBuilder.toString());
            }

            @Override
            public final void onSuccess(String string2) {
                aa.a("", "reportSettingLoadFailed onSuccess");
            }
        });
    }

    public final void a(int n2, int n3, String string2, String string3, String string4) {
        try {
            a a2 = new a(this.b);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("key");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)"2000058", (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("appid");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)com.mbridge.msdk.foundation.controller.b.d().h(), (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("dl_type");
            stringBuilder.append("=");
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(n2);
            stringBuilder2.append("");
            stringBuilder.append(URLEncoder.encode((String)stringBuilder2.toString(), (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("dl_link_type");
            stringBuilder.append("=");
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(n3);
            stringBuilder3.append("");
            stringBuilder.append(URLEncoder.encode((String)stringBuilder3.toString(), (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("rid");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string2, (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("rid_n");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string3, (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("cid");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string4, (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("tgt_v");
            stringBuilder.append("=");
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(w.k(this.b));
            stringBuilder4.append("");
            stringBuilder.append(URLEncoder.encode((String)stringBuilder4.toString(), (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("app_v_n");
            stringBuilder.append("=");
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append(w.j(this.b));
            stringBuilder5.append("");
            stringBuilder.append(URLEncoder.encode((String)stringBuilder5.toString(), (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("app_v_c");
            stringBuilder.append("=");
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append(w.i(this.b));
            stringBuilder6.append("");
            stringBuilder.append(URLEncoder.encode((String)stringBuilder6.toString(), (String)"utf-8"));
            if (k.a().c()) {
                k.a().a(stringBuilder.toString());
                return;
            }
            com.mbridge.msdk.foundation.same.net.g.d d2 = q.a(stringBuilder.toString(), this.b, "");
            a2.post(0, d.a().a, d2, new b(){

                @Override
                public final void onFailed(String string2) {
                }

                @Override
                public final void onSuccess(String string2) {
                }
            });
            return;
        }
        catch (Exception exception) {
            if (MBridgeConstans.DEBUG) {
                exception.printStackTrace();
            }
            return;
        }
    }

    public final void a(int n2, String string2) {
        a a2 = new a(this.b);
        com.mbridge.msdk.foundation.same.net.g.d d2 = q.a("event", q.a(null, n2, "request"), this.b, string2);
        a2.post(0, d.a().a, d2, new b(){

            @Override
            public final void onFailed(String string2) {
            }

            @Override
            public final void onSuccess(String string2) {
            }
        });
    }

    public final void a(final l l2, final Boolean bl) {
        if (l2 != null) {
            if (l2.c().equals((Object)"GET")) {
                new a(this.b).get(0, l2.b(), null, new b(){

                    @Override
                    public final void onFailed(String string2) {
                    }

                    @Override
                    public final void onSuccess(String string2) {
                        Runnable runnable = new Runnable(){

                            public final void run() {
                                block5 : {
                                    try {
                                        if (p.this.b != null) {
                                            if (l2 == null) {
                                                return;
                                            }
                                            n.a(h.a(p.this.b)).a(l2.b());
                                            if (bl.booleanValue() && n.a(h.a(p.this.b)).b() > 20) {
                                                c.a().c();
                                                return;
                                            }
                                            break block5;
                                        }
                                        return;
                                    }
                                    catch (Exception exception) {
                                        if (!MBridgeConstans.DEBUG) break block5;
                                        aa.b(p.a, "reportNetError", exception);
                                    }
                                }
                            }
                        };
                        com.mbridge.msdk.foundation.same.f.b.b().execute(runnable);
                    }

                });
                return;
            }
            if (l2.c().equals((Object)"POST")) {
                a a2 = new a(this.b);
                if (TextUtils.isEmpty((CharSequence)l2.d())) {
                    return;
                }
                com.mbridge.msdk.foundation.same.net.g.d d2 = q.a(l2.d(), this.b, l2.a());
                if (l2.e() > 0) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(l2.e());
                    stringBuilder.append("");
                    d2.a("retry", stringBuilder.toString());
                }
                a2.post(0, l2.b(), d2, new b(){

                    @Override
                    public final void onFailed(String string2) {
                        Runnable runnable = new Runnable(){

                            public final void run() {
                                if (p.this.b != null) {
                                    if (l2 == null) {
                                        return;
                                    }
                                    n.a(h.a(p.this.b)).a(l2);
                                }
                            }
                        };
                        com.mbridge.msdk.foundation.same.f.b.b().execute(runnable);
                    }

                    @Override
                    public final void onSuccess(String string2) {
                        Runnable runnable = new Runnable(){

                            public final void run() {
                                block5 : {
                                    if (p.this.b != null) {
                                        if (l2 == null) {
                                            return;
                                        }
                                        try {
                                            n.a(h.a(p.this.b)).a(l2.d(), l2.b(), l2.f());
                                            if (bl.booleanValue() && n.a(h.a(p.this.b)).a() > 0) {
                                                c.a().c();
                                                return;
                                            }
                                        }
                                        catch (Exception exception) {
                                            if (!MBridgeConstans.DEBUG) break block5;
                                            aa.b(p.a, "reportNetError", exception);
                                        }
                                    }
                                }
                            }
                        };
                        com.mbridge.msdk.foundation.same.f.b.b().execute(runnable);
                    }

                });
            }
        }
    }

    public final void a(String string2, com.mbridge.msdk.foundation.entity.d d2, String string3) {
        a a2 = new a(this.b);
        String string4 = com.mbridge.msdk.foundation.entity.d.a((com.mbridge.msdk.foundation.entity.d)d2);
        if (TextUtils.isEmpty((CharSequence)string4)) {
            return;
        }
        if (k.a().c()) {
            k.a().a(string4);
            return;
        }
        com.mbridge.msdk.foundation.same.net.g.d d3 = q.a(string4, this.b, string3);
        a2.post(0, d.a().a, d3, new b(){

            @Override
            public final void onFailed(String string2) {
            }

            @Override
            public final void onSuccess(String string2) {
            }
        });
    }

    public final void a(String string2, final File file) {
        a a2 = new a(this.b);
        com.mbridge.msdk.foundation.same.net.g.d d2 = q.a(this.b, string2);
        a2.post(0, d.a().a, d2, new b(){

            @Override
            public final void onFailed(String string2) {
            }

            @Override
            public final void onSuccess(String string2) {
                File file2 = file;
                if (file2 != null) {
                    file2.delete();
                }
            }
        });
    }

    public final void a(String string2, String string3, String string4) {
        try {
            a a2 = new a(this.b);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("click_type=");
            stringBuilder.append(URLEncoder.encode((String)"1", (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("cid");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string2, (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("unit_id");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string3, (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("key");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)"2000027", (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("http_url");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string4, (String)"utf-8"));
            String string5 = stringBuilder.toString();
            if (k.a().c()) {
                k.a().a(string5);
                return;
            }
            com.mbridge.msdk.foundation.same.net.g.d d2 = q.a(string5, this.b, string3);
            a2.post(0, d.a().a, d2, new b(){

                @Override
                public final void onFailed(String string2) {
                }

                @Override
                public final void onSuccess(String string2) {
                }
            });
            return;
        }
        catch (Exception exception) {
            aa.d(a, exception.getMessage());
            return;
        }
    }

    public final void a(final String string2, String string3, String string4, Frame frame) {
        a a2 = new a(this.b);
        com.mbridge.msdk.foundation.same.net.g.d d2 = q.a(string3, this.b, string4);
        if (frame != null) {
            d2.a("session_id", frame.getSessionId());
            d2.a("parent_session_id", frame.getParentSessionId());
        }
        a2.post(0, d.a().a, d2, new b(){

            @Override
            public final void onFailed(String string22) {
            }

            @Override
            public final void onSuccess(String string22) {
                if ("click_duration".equals((Object)string2) || "load_duration".equals((Object)string2)) {
                    Runnable runnable = new Runnable(){

                        public final void run() {
                            c.a().c();
                        }
                    };
                    com.mbridge.msdk.foundation.same.f.b.b().execute(runnable);
                }
            }

        });
    }

    public final void a(String string2, String string3, String string4, String string5, String string6) {
        try {
            a a2 = new a(this.b);
            StringBuilder stringBuilder = new StringBuilder();
            int n2 = w.r(this.b);
            stringBuilder.append("key");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)"2000071", (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("rid");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string2, (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("rid_n");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string3, (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("cid");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string4, (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("unit_id");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string5, (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("reason");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string6, (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("network_type");
            stringBuilder.append("=");
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(n2);
            stringBuilder2.append("");
            stringBuilder.append(URLEncoder.encode((String)stringBuilder2.toString(), (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("result");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)"0", (String)"utf-8"));
            if (k.a().c()) {
                k.a().a(stringBuilder.toString());
                return;
            }
            com.mbridge.msdk.foundation.same.net.g.d d2 = q.a(stringBuilder.toString(), this.b, string5);
            a2.post(0, d.a().a, d2, new b(){

                @Override
                public final void onFailed(String string2) {
                }

                @Override
                public final void onSuccess(String string2) {
                }
            });
            return;
        }
        catch (Exception exception) {
            if (MBridgeConstans.DEBUG) {
                exception.printStackTrace();
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String string2, String string3, String string4, String string5, String string6, boolean bl) {
        try {
            if (TextUtils.isEmpty((CharSequence)string6)) return;
            a a2 = new a(this.b);
            StringBuilder stringBuilder = new StringBuilder();
            if (bl) {
                stringBuilder.append("hb=");
                stringBuilder.append(1);
                stringBuilder.append("&");
            }
            stringBuilder.append("key");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)"2000066", (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("rid");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string2, (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("rid_n");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string3, (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("cid");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string4, (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("unit_id");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string5, (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("err_method");
            stringBuilder.append("=");
            stringBuilder.append(string6);
            if (k.a().c()) {
                k.a().a(stringBuilder.toString());
                return;
            }
            com.mbridge.msdk.foundation.same.net.g.d d2 = q.a(stringBuilder.toString(), this.b, string5);
            a2.post(0, d.a().a, d2, new b(){

                @Override
                public final void onFailed(String string2) {
                }

                @Override
                public final void onSuccess(String string2) {
                }
            });
            return;
        }
        catch (Exception exception) {
            if (!MBridgeConstans.DEBUG) return;
            exception.printStackTrace();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b(String string2, String string3, String string4, String string5, String string6, boolean bl) {
        try {
            a a2 = new a(this.b);
            StringBuilder stringBuilder = new StringBuilder();
            if (bl) {
                stringBuilder.append("hb=");
                stringBuilder.append(1);
                stringBuilder.append("&");
            }
            stringBuilder.append("key");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)"2000065", (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("rid");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string2, (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("rid_n");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string3, (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("cid");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string4, (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("unit_id");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string5, (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("click_url");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string6, (String)"utf-8"));
            if (k.a().c()) {
                k.a().a(stringBuilder.toString());
                return;
            }
            com.mbridge.msdk.foundation.same.net.g.d d2 = q.a(stringBuilder.toString(), this.b, string5);
            a2.post(0, d.a().a, d2, new b(){

                @Override
                public final void onFailed(String string2) {
                }

                @Override
                public final void onSuccess(String string2) {
                }
            });
            return;
        }
        catch (Exception exception) {
            if (MBridgeConstans.DEBUG) {
                exception.printStackTrace();
            }
            return;
        }
    }

}

