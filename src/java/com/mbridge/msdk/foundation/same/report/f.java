/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.same.report.k
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.concurrent.Executor
 */
package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.n;
import com.mbridge.msdk.foundation.entity.l;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.report.b;
import com.mbridge.msdk.foundation.same.report.d.b;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.foundation.tools.aa;
import java.util.concurrent.Executor;

public final class f
implements o {
    @Override
    public final void a(Context context, b.b b2, com.mbridge.msdk.foundation.same.report.b b3, d d2) throws Exception {
        if (b3 != null && d2 != null) {
            com.mbridge.msdk.foundation.same.report.d.a a2 = new com.mbridge.msdk.foundation.same.report.d.a(context);
            if (b3.l() == null) {
                new com.mbridge.msdk.foundation.same.net.b();
            }
            if (b3.j()) {
                if (k.a().c() && !TextUtils.isEmpty((CharSequence)b3.p())) {
                    k.a().a(b3.p());
                } else {
                    String string2 = com.mbridge.msdk.foundation.same.net.f.d.a().a;
                    a a3 = new a(context, b2, b3, d2);
                    a2.postFocusReport(0, string2, d2, a3);
                }
            } else if (k.a().c() && !TextUtils.isEmpty((CharSequence)b3.p())) {
                k.a().a(b3.p());
            } else {
                String string3 = com.mbridge.msdk.foundation.same.net.f.d.a().a;
                a a4 = new a(context, b2, b3, d2);
                a2.post(0, string3, d2, a4);
            }
            if (MBridgeConstans.DEBUG) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("report: key = ");
                stringBuilder.append(b3.i());
                stringBuilder.append(" retry = ");
                stringBuilder.append(b3.k());
                stringBuilder.append(" isFocusReport = ");
                stringBuilder.append(b3.j());
                stringBuilder.append(" isTimer = ");
                stringBuilder.append(b3.o());
                stringBuilder.append("\ndata = ");
                stringBuilder.append(b3.p());
                aa.a("CommonReport", stringBuilder.toString());
            }
            return;
        }
        if (MBridgeConstans.DEBUG) {
            aa.d("CommonReport", "reportEvent or params or reportEvent is null");
        }
    }

    private static final class a
    extends b {
        private final Context a;
        private final b.b b;
        private final com.mbridge.msdk.foundation.same.report.b c;
        private final d d;
        private final boolean e;

        private a(Context context, b.b b2, com.mbridge.msdk.foundation.same.report.b b3, d d2) {
            this.a = context;
            this.b = b2;
            this.c = b3;
            this.d = d2;
            this.e = b3.k();
        }

        @Override
        public final void onFailed(String string2) {
            com.mbridge.msdk.foundation.same.report.b b2;
            if (MBridgeConstans.DEBUG) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("report failed: ");
                stringBuilder.append(string2);
                stringBuilder.append(" and isRetry = ");
                stringBuilder.append(this.e);
                aa.d("CommonReport", stringBuilder.toString());
            }
            if ((b2 = this.c) != null && this.e) {
                if (this.a == null) {
                    return;
                }
                final String string3 = b2.p();
                if (TextUtils.isEmpty((CharSequence)string3)) {
                    return;
                }
                final long l2 = this.c.q();
                if (l2 <= 0L) {
                    l2 = System.currentTimeMillis();
                }
                Runnable runnable = new Runnable(){

                    public final void run() {
                        block4 : {
                            if (!TextUtils.isEmpty((CharSequence)string3)) {
                                if (a == null) {
                                    return;
                                }
                                try {
                                    l l22 = new l();
                                    l22.c(string3);
                                    l22.a(l2);
                                    l22.a(0);
                                    l22.b("POST");
                                    l22.a(com.mbridge.msdk.foundation.same.net.f.d.a().a);
                                    n.a(h.a(a)).a(l22);
                                    return;
                                }
                                catch (Exception exception) {
                                    if (!MBridgeConstans.DEBUG) break block4;
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append("createReportDataThread error: ");
                                    stringBuilder.append(exception.getMessage());
                                    aa.d("CommonReport", stringBuilder.toString());
                                }
                            }
                        }
                    }
                };
                this.c.c().execute(runnable);
            }
        }

        @Override
        public final void onSuccess(String string2) {
            if (MBridgeConstans.DEBUG) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("report success: ");
                stringBuilder.append(string2);
                aa.a("CommonReport", stringBuilder.toString());
            }
        }

    }

}

