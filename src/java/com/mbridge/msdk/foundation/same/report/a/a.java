/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.db.g
 *  com.mbridge.msdk.foundation.db.h
 *  com.mbridge.msdk.foundation.db.l
 *  com.mbridge.msdk.foundation.entity.h
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.foundation.same.report.a;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.l;
import com.mbridge.msdk.foundation.entity.h;
import com.mbridge.msdk.foundation.tools.w;

public final class a {
    private h a;
    private com.mbridge.msdk.foundation.db.h b = null;
    private Context c;

    public a(h h2) {
        Context context;
        Context context2;
        this.a = h2;
        this.c = context = b.d().g();
        this.b = com.mbridge.msdk.foundation.db.h.a((Context)context);
        if (this.a != null && (context2 = this.c) != null) {
            int n2 = w.r(context2);
            this.a.d(n2);
            this.a.c(w.a(this.c, n2));
        }
    }

    public final void a() {
        if (this.a != null) {
            l.a((g)this.b).a(this.a);
        }
    }

    public final void a(int n2) {
        h h2 = this.a;
        if (h2 != null) {
            h2.b(n2);
        }
    }

    public final void a(String string) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            this.a.a(string);
        }
    }

    public final void b(int n2) {
        h h2 = this.a;
        if (h2 != null) {
            h2.c(n2);
        }
    }

    public final void b(String string) {
        h h2 = this.a;
        if (h2 != null) {
            h2.b(string);
        }
    }

    public final void c(int n2) {
        h h2 = this.a;
        if (h2 != null) {
            h2.a(n2);
        }
    }
}

