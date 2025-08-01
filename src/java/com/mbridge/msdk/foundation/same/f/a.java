/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.mbridge.msdk.foundation.same.net.f.d
 *  com.mbridge.msdk.foundation.same.report.q
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.mbridge.msdk.foundation.same.f;

import android.content.Context;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;

public final class a
implements Runnable {
    private String a;
    private String b;

    public a(String string, String string2) {
        this.a = string;
        this.b = string2;
    }

    public final void run() {
        try {
            com.mbridge.msdk.foundation.same.report.d.a a2 = new com.mbridge.msdk.foundation.same.report.d.a(b.d().g());
            d d2 = q.a((String)this.a, (Context)b.d().g(), (String)this.b);
            a2.post(0, com.mbridge.msdk.foundation.same.net.f.d.a().a, d2, new com.mbridge.msdk.foundation.same.report.d.b(){

                @Override
                public final void onFailed(String string) {
                    aa.d("ReportTask", string);
                }

                @Override
                public final void onSuccess(String string) {
                    aa.d("ReportTask", string);
                }
            });
            return;
        }
        catch (Throwable throwable) {
            aa.d("ReportTask", throwable.getMessage());
            return;
        }
    }

}

