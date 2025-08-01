/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.f.c.a
 *  java.io.IOException
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.f.c;

import com.bytedance.sdk.component.b.a.h;
import com.bytedance.sdk.component.b.a.l;
import com.bytedance.sdk.component.b.a.n;
import com.bytedance.sdk.component.f.c.a;
import com.bytedance.sdk.component.f.c.e;
import com.bytedance.sdk.component.f.c.g;
import java.io.IOException;

public class f
implements h {
    private int a;

    @Override
    public n a(h.a a2) throws IOException {
        String string;
        String string2;
        IOException iOException;
        l l2 = a2.a();
        if (g.a().a(this.a).b() != null) {
            g.a().a(this.a).b().e();
        }
        if (!(string = l2.b().toString()).equals((Object)(string2 = g.a().a(this.a).a(string)))) {
            l2 = l2.g().a(string2).b();
        }
        n n2 = null;
        try {
            n n3;
            n2 = n3 = a2.a(l2);
            iOException = null;
        }
        catch (Exception exception) {
            iOException = new IOException(exception.getMessage());
            g.a().a(this.a).a(l2, exception);
        }
        g.a().a(this.a).a(l2, n2);
        if (iOException == null) {
            if (n2 == null) {
                n2 = a2.a(l2);
            }
            return n2;
        }
        throw iOException;
    }

    public void a(int n2) {
        this.a = n2;
    }
}

