/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  com.applovin.exoplayer2.k.aa
 *  com.applovin.exoplayer2.k.ab
 *  com.applovin.exoplayer2.k.c
 *  com.applovin.exoplayer2.k.h
 *  com.applovin.exoplayer2.k.i
 *  com.applovin.exoplayer2.k.i$a
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.List
 *  java.util.Map
 */
package com.applovin.exoplayer2.k;

import android.content.Context;
import android.net.Uri;
import com.applovin.exoplayer2.k.aa;
import com.applovin.exoplayer2.k.ab;
import com.applovin.exoplayer2.k.c;
import com.applovin.exoplayer2.k.f;
import com.applovin.exoplayer2.k.h;
import com.applovin.exoplayer2.k.i;
import com.applovin.exoplayer2.k.l;
import com.applovin.exoplayer2.k.q;
import com.applovin.exoplayer2.k.s;
import com.applovin.exoplayer2.k.x;
import com.applovin.exoplayer2.l.ai;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class o
implements i {
    private final Context a;
    private final List<aa> b;
    private final i c;
    private i d;
    private i e;
    private i f;
    private i g;
    private i h;
    private i i;
    private i j;
    private i k;

    public o(Context context, i i2) {
        this.a = context.getApplicationContext();
        this.c = com.applovin.exoplayer2.l.a.b(i2);
        this.b = new ArrayList();
    }

    private void a(i i2) {
        for (int i3 = 0; i3 < this.b.size(); ++i3) {
            i2.a((aa)this.b.get(i3));
        }
    }

    private void a(i i2, aa aa2) {
        if (i2 != null) {
            i2.a(aa2);
        }
    }

    private i d() {
        if (this.h == null) {
            ab ab2 = new ab();
            this.h = ab2;
            this.a((i)ab2);
        }
        return this.h;
    }

    private i e() {
        if (this.d == null) {
            s s2 = new s();
            this.d = s2;
            this.a((i)s2);
        }
        return this.d;
    }

    private i f() {
        if (this.e == null) {
            c c2 = new c(this.a);
            this.e = c2;
            this.a((i)c2);
        }
        return this.e;
    }

    private i g() {
        if (this.f == null) {
            f f2 = new f(this.a);
            this.f = f2;
            this.a((i)f2);
        }
        return this.f;
    }

    /*
     * Exception decompiling
     */
    private i h() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl31 : ALOAD_0 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

    private i i() {
        if (this.i == null) {
            h h2 = new h();
            this.i = h2;
            this.a((i)h2);
        }
        return this.i;
    }

    private i j() {
        if (this.j == null) {
            x x2 = new x(this.a);
            this.j = x2;
            this.a((i)x2);
        }
        return this.j;
    }

    public int a(byte[] arrby, int n2, int n3) throws IOException {
        return com.applovin.exoplayer2.l.a.b(this.k).a(arrby, n2, n3);
    }

    public long a(l l2) throws IOException {
        String string;
        boolean bl = this.k == null;
        com.applovin.exoplayer2.l.a.b(bl);
        String string2 = l2.a.getScheme();
        this.k = ai.a(l2.a) ? ((string = l2.a.getPath()) != null && string.startsWith("/android_asset/") ? this.f() : this.e()) : ("asset".equals((Object)string2) ? this.f() : ("content".equals((Object)string2) ? this.g() : ("rtmp".equals((Object)string2) ? this.h() : ("udp".equals((Object)string2) ? this.d() : ("data".equals((Object)string2) ? this.i() : (!"rawresource".equals((Object)string2) && !"android.resource".equals((Object)string2) ? this.c : this.j()))))));
        return this.k.a(l2);
    }

    public Uri a() {
        i i2 = this.k;
        if (i2 == null) {
            return null;
        }
        return i2.a();
    }

    public void a(aa aa2) {
        com.applovin.exoplayer2.l.a.b(aa2);
        this.c.a(aa2);
        this.b.add((Object)aa2);
        this.a(this.d, aa2);
        this.a(this.e, aa2);
        this.a(this.f, aa2);
        this.a(this.g, aa2);
        this.a(this.h, aa2);
        this.a(this.i, aa2);
        this.a(this.j, aa2);
    }

    public Map<String, List<String>> b() {
        i i2 = this.k;
        if (i2 == null) {
            return Collections.emptyMap();
        }
        return i2.b();
    }

    public void c() throws IOException {
        i i2 = this.k;
        if (i2 != null) {
            try {
                i2.c();
                return;
            }
            finally {
                this.k = null;
            }
        }
    }

    public static final class a
    implements i.a {
        private final Context a;
        private final i.a b;
        private aa c;

        public a(Context context) {
            this(context, (i.a)new q.a());
        }

        public a(Context context, i.a a2) {
            this.a = context.getApplicationContext();
            this.b = a2;
        }

        public /* synthetic */ i a() {
            return this.b();
        }

        public o b() {
            o o2 = new o(this.a, this.b.a());
            aa aa2 = this.c;
            if (aa2 != null) {
                o2.a(aa2);
            }
            return o2;
        }
    }

}

