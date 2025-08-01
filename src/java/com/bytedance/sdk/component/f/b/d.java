/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.b.a.b
 *  com.bytedance.sdk.component.b.a.c
 *  com.bytedance.sdk.component.b.a.f
 *  com.bytedance.sdk.component.b.a.i
 *  com.bytedance.sdk.component.b.a.j
 *  com.bytedance.sdk.component.b.a.l
 *  com.bytedance.sdk.component.b.a.l$a
 *  com.bytedance.sdk.component.b.a.m
 *  com.bytedance.sdk.component.b.a.n
 *  com.bytedance.sdk.component.b.a.o
 *  com.bytedance.sdk.component.f.a.a
 *  com.bytedance.sdk.component.f.b
 *  com.bytedance.sdk.component.f.d.d
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.f.b;

import android.text.TextUtils;
import com.bytedance.sdk.component.b.a.f;
import com.bytedance.sdk.component.b.a.i;
import com.bytedance.sdk.component.b.a.j;
import com.bytedance.sdk.component.b.a.l;
import com.bytedance.sdk.component.b.a.m;
import com.bytedance.sdk.component.b.a.n;
import com.bytedance.sdk.component.b.a.o;
import com.bytedance.sdk.component.f.a.a;
import com.bytedance.sdk.component.f.b;
import com.bytedance.sdk.component.f.b.c;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class d
extends c {
    m a = null;

    public d(j j2) {
        super(j2);
    }

    /*
     * Exception decompiling
     */
    private byte[] d(String var1_1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // java.lang.IllegalStateException: Backjump on non jumping statement [] lbl49 : af: try { 7[TRYBLOCK]

        // org.benf.cfr.reader.b.a.a.b.g$1.a(Cleaner.java:44)
        // org.benf.cfr.reader.b.a.a.b.g$1.a(Cleaner.java:22)
        // org.benf.cfr.reader.util.d.c.d(GraphVisitorDFS.java:68)
        // org.benf.cfr.reader.b.a.a.b.g.a(Cleaner.java:54)
        // org.benf.cfr.reader.b.a.a.b.ao.a(RemoveDeterministicJumps.java:38)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:443)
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

    public b a() {
        block11 : {
            HashMap hashMap;
            n n2;
            block12 : {
                l.a a2;
                block10 : {
                    block9 : {
                        a2 = new l.a();
                        boolean bl = TextUtils.isEmpty((CharSequence)this.f);
                        if (!bl) break block9;
                        com.bytedance.sdk.component.f.d.d.b((String)"PostExecutor", (String)"execute: Url is Empty");
                        b b2 = new b(false, 5000, "URL_NULL_MSG", null, "URL_NULL_BODY", 1L, 1L);
                        return b2;
                    }
                    a2.a(this.f);
                    if (this.a != null) break block10;
                    com.bytedance.sdk.component.f.d.d.b((String)"PostExecutor", (String)"RequestBody is null, content type is not support!!");
                    b b3 = new b(false, 5000, "BODY_NULL_MSG", null, "BODY_NULL_BODY", 1L, 1L);
                    return b3;
                }
                this.a(a2);
                a2.a((Object)this.b());
                l l2 = a2.a(this.a).b();
                n2 = this.c.a(l2).a();
                if (n2 == null) break block11;
                hashMap = new HashMap();
                f f2 = n2.g();
                if (f2 == null) break block12;
                int n3 = 0;
                do {
                    if (n3 >= f2.a()) break;
                    hashMap.put((Object)f2.a(n3), (Object)f2.b(n3));
                    ++n3;
                } while (true);
            }
            try {
                b b4 = new b(n2.d(), n2.c(), n2.e(), (Map)hashMap, n2.f().b(), n2.b(), n2.a());
                return b4;
            }
            catch (Throwable throwable) {
                b b5 = new b(false, 5001, throwable.getMessage(), null, "BODY_NULL_BODY", 1L, 1L);
                return b5;
            }
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(final a a2) {
        try {
            l.a a3 = new l.a();
            if (TextUtils.isEmpty((CharSequence)this.f)) {
                a2.a((c)this, new IOException("Url is Empty"));
                return;
            }
            a3.a(this.f);
            if (this.a == null) {
                if (a2 == null) return;
                a2.a((c)this, new IOException("RequestBody is null, content type is not support!!"));
                return;
            }
            this.a(a3);
            a3.a((Object)this.b());
            l l2 = a3.a(this.a).b();
            this.c.a(l2).a(new com.bytedance.sdk.component.b.a.c(){

                public void a(com.bytedance.sdk.component.b.a.b b2, n n2) throws IOException {
                    a a22 = a2;
                    if (a22 != null) {
                        IOException iOException;
                        HashMap hashMap;
                        b b3;
                        block9 : {
                            if (n2 == null) {
                                a22.a((c)d.this, new IOException("No response"));
                                return;
                            }
                            b3 = null;
                            hashMap = new HashMap();
                            f f2 = n2.g();
                            if (f2 == null) break block9;
                            int n3 = 0;
                            do {
                                if (n3 >= f2.a()) break;
                                hashMap.put((Object)f2.a(n3), (Object)f2.b(n3));
                                ++n3;
                            } while (true);
                        }
                        try {
                            b b4;
                            b3 = b4 = new b(n2.d(), n2.c(), n2.e(), (Map)hashMap, n2.f().b(), n2.b(), n2.a());
                            iOException = null;
                        }
                        catch (Throwable throwable) {
                            iOException = new IOException(throwable);
                        }
                        if (b3 != null) {
                            a2.a((c)d.this, b3);
                            return;
                        }
                        a a3 = a2;
                        d d2 = d.this;
                        if (iOException == null) {
                            iOException = new IOException("Unexpected exception");
                        }
                        a3.a((c)d2, iOException);
                    }
                }

                public void a(com.bytedance.sdk.component.b.a.b b2, IOException iOException) {
                    a a22 = a2;
                    if (a22 != null) {
                        a22.a((c)d.this, iOException);
                    }
                }
            });
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            a2.a((c)this, new IOException(throwable.getMessage()));
            return;
        }
    }

    public void a(String string, boolean bl) {
        if (bl) {
            this.a("application/json; charset=utf-8", this.d(string));
            this.b("Content-Encoding", "gzip");
            return;
        }
        this.c(string);
    }

    public void a(String string, byte[] arrby) {
        this.a = m.a((i)i.a((String)string), (byte[])arrby);
    }

    public void a(JSONObject jSONObject) {
        String string = jSONObject != null ? jSONObject.toString() : "{}";
        this.a = m.a((i)i.a((String)"application/json; charset=utf-8"), (String)string);
    }

    public m c() {
        return this.a;
    }

    public void c(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            string = "{}";
        }
        this.a = m.a((i)i.a((String)"application/json; charset=utf-8"), (String)string);
    }

}

