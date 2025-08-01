/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.applovin.exoplayer2.e.d.a
 *  com.applovin.exoplayer2.e.g.e
 *  com.applovin.exoplayer2.e.g.g
 *  com.applovin.exoplayer2.e.h.c
 *  com.applovin.exoplayer2.e.i.ac
 *  com.applovin.exoplayer2.e.j.a
 *  java.lang.Exception
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.reflect.Constructor
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.applovin.exoplayer2.e;

import android.net.Uri;
import com.applovin.exoplayer2.e.c.b;
import com.applovin.exoplayer2.e.e.d;
import com.applovin.exoplayer2.e.g.g;
import com.applovin.exoplayer2.e.h;
import com.applovin.exoplayer2.e.h.c;
import com.applovin.exoplayer2.e.i.a;
import com.applovin.exoplayer2.e.i.ac;
import com.applovin.exoplayer2.e.i.e;
import com.applovin.exoplayer2.e.i.w;
import com.applovin.exoplayer2.e.l;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class f
implements l {
    private static final int[] b;
    private static final Constructor<? extends h> c;
    private boolean d;
    private boolean e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m = 1;
    private int n;
    private int o = 112800;

    /*
     * Exception decompiling
     */
    static {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl103.1 : ALOAD_0 : trying to set 1 previously set to 0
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

    private void a(int n2, List<h> list) {
        int n3 = 2;
        switch (n2) {
            default: {
                return;
            }
            case 14: {
                list.add((Object)new com.applovin.exoplayer2.e.d.a());
                return;
            }
            case 12: {
                list.add((Object)new com.applovin.exoplayer2.e.j.a());
                return;
            }
            case 11: {
                list.add((Object)new ac(this.m, this.n, this.o));
                return;
            }
            case 10: {
                list.add((Object)new w());
                return;
            }
            case 9: {
                list.add((Object)new c());
                return;
            }
            case 8: {
                list.add((Object)new com.applovin.exoplayer2.e.g.e(this.k));
                list.add((Object)new g(this.j));
                return;
            }
            case 7: {
                int n4 = this.l | this.d;
                if (!this.e) {
                    n3 = 0;
                }
                list.add((Object)new com.applovin.exoplayer2.e.f.d(n3 | n4));
                return;
            }
            case 6: {
                list.add((Object)new d(this.i));
                return;
            }
            case 5: {
                list.add((Object)new b());
                return;
            }
            case 4: {
                Constructor<? extends h> constructor = c;
                if (constructor != null) {
                    try {
                        Object[] arrobject = new Object[]{this.h};
                        list.add((Object)((h)constructor.newInstance(arrobject)));
                        return;
                    }
                    catch (Exception exception) {
                        throw new IllegalStateException("Unexpected error creating FLAC extractor", (Throwable)exception);
                    }
                }
                list.add((Object)new com.applovin.exoplayer2.e.b.b(this.h));
                return;
            }
            case 3: {
                int n5 = this.g | this.d;
                if (!this.e) {
                    n3 = 0;
                }
                list.add((Object)new com.applovin.exoplayer2.e.a.a(n3 | n5));
                return;
            }
            case 2: {
                int n6 = this.f | this.d;
                if (!this.e) {
                    n3 = 0;
                }
                list.add((Object)new e(n3 | n6));
                return;
            }
            case 1: {
                list.add((Object)new com.applovin.exoplayer2.e.i.c());
                return;
            }
            case 0: 
        }
        list.add((Object)new a());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public h[] a(Uri uri, Map<String, List<String>> map) {
        f f2 = this;
        synchronized (f2) {
            int n2;
            ArrayList arrayList = new ArrayList(14);
            int n3 = com.applovin.exoplayer2.l.l.a(map);
            if (n3 != -1) {
                this.a(n3, (List<h>)arrayList);
            }
            if ((n2 = com.applovin.exoplayer2.l.l.a(uri)) != -1 && n2 != n3) {
                this.a(n2, (List<h>)arrayList);
            }
            int[] arrn = b;
            int n4 = arrn.length;
            int n5 = 0;
            while (n5 < n4) {
                int n6 = arrn[n5];
                if (n6 != n3 && n6 != n2) {
                    this.a(n6, (List<h>)arrayList);
                }
                ++n5;
            }
            return (h[])arrayList.toArray((Object[])new h[arrayList.size()]);
        }
    }

    @Override
    public h[] createExtractors() {
        f f2 = this;
        synchronized (f2) {
            h[] arrh = this.a(Uri.EMPTY, (Map<String, List<String>>)new HashMap());
            return arrh;
        }
    }
}

