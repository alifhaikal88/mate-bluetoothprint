/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.same.net.f.b
 *  java.io.ByteArrayOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Comparable
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.zip.GZIPInputStream
 */
package com.mbridge.msdk.foundation.same.net;

import com.mbridge.msdk.foundation.same.net.a.a;
import com.mbridge.msdk.foundation.same.net.c;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.e.b;
import com.mbridge.msdk.foundation.same.net.j;
import com.mbridge.msdk.foundation.same.net.k;
import com.mbridge.msdk.foundation.same.net.l;
import com.mbridge.msdk.foundation.tools.aa;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.GZIPInputStream;

public abstract class i<T>
implements Comparable<i<T>> {
    private static final String c = "i";
    protected ConcurrentHashMap<String, String> a = new ConcurrentHashMap();
    protected e<T> b = null;
    private final boolean d;
    private final int e;
    private final String f;
    private Integer g;
    private j h;
    private boolean i = false;
    private l j;
    private int k = 2;

    public i(int n2, String string) {
        this.f = string;
        this.e = n2;
        this.d = false;
        this.j = new com.mbridge.msdk.foundation.same.net.b();
    }

    public i(int n2, String string, e<T> e2) {
        this.f = string;
        this.e = n2;
        this.b = e2;
        this.d = false;
        this.j = new com.mbridge.msdk.foundation.same.net.b();
    }

    public i(int n2, String string, e<T> e2, boolean bl) {
        this.f = string;
        this.e = n2;
        this.b = e2;
        this.d = bl;
        this.j = new com.mbridge.msdk.foundation.same.net.b();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private byte[] a(b var1_1) throws IOException, a {
        block15 : {
            block14 : {
                block13 : {
                    var2_2 = null;
                    var6_3 = var1_1.c();
                    if (com.mbridge.msdk.foundation.same.net.f.b.b(var1_1.b()) && !(var6_3 instanceof GZIPInputStream)) {
                        var6_3 = new GZIPInputStream(var6_3);
                    }
                    if (var6_3 == null) break block13;
                    var8_4 = new ByteArrayOutputStream();
                    var10_5 = new byte[1024];
                    while ((var11_6 = var6_3.read(var10_5)) != -1) {
                        var8_4.write(var10_5, 0, var11_6);
                    }
                    var12_7 = var8_4.toByteArray();
                    if (var6_3 == null) ** GOTO lbl18
                    try {
                        var6_3.close();
lbl18: // 2 sources:
                        var8_4.close();
                        return var12_7;
                    }
                    catch (IOException var13_8) {}
                    catch (Throwable var9_9) {
                        var7_10 = var6_3;
                        var4_11 = var8_4;
                        var3_12 = var9_9;
                    }
                    break block14;
                }
                try {
                    throw new a(7, null);
                }
                catch (Throwable var3_13) {
                    var7_10 = var6_3;
                    var4_11 = null;
                }
            }
            var2_2 = var7_10;
            break block15;
            catch (Throwable var3_14) {
                var4_11 = null;
            }
        }
        if (var2_2 == null) ** GOTO lbl41
        try {
            var2_2.close();
lbl41: // 2 sources:
            if (var4_11 == null) throw var3_12;
            var4_11.close();
            throw var3_12;
        }
        catch (IOException var5_15) {}
        aa.d(i.c, var13_8.getMessage());
        return var12_7;
        aa.d(i.c, var5_15.getMessage());
        throw var3_12;
    }

    public final int a() {
        return this.e;
    }

    public final i<?> a(int n2) {
        this.g = n2;
        return this;
    }

    public final i<?> a(j j2) {
        this.h = j2;
        return this;
    }

    public final i<?> a(l l2) {
        this.j = l2;
        return this;
    }

    protected abstract k<T> a(com.mbridge.msdk.foundation.same.net.e.c var1);

    public final void a(long l2, long l3) {
        e<T> e2 = this.b;
        if (e2 != null) {
            e2.onProgressChange(l2, l3);
        }
    }

    public final void a(a a2) {
        e<T> e2 = this.b;
        if (e2 != null) {
            e2.onError(a2);
        }
    }

    public final void a(e<T> e2) {
        this.b = e2;
    }

    public final void a(k<T> k2) {
        e<T> e2 = this.b;
        if (e2 != null) {
            e2.onSuccess(k2);
        }
    }

    public final void a(String string) {
        j j2 = this.h;
        if (j2 != null) {
            j2.b(this);
        }
    }

    public final void a(String string, String string2) {
        this.a.remove((Object)string);
        this.a.put((Object)string, (Object)string2);
    }

    public byte[] a(b b2, c c2) throws IOException, a {
        if (b2.c() != null) {
            return this.a(b2);
        }
        return new byte[0];
    }

    public final String b() {
        return this.f;
    }

    public final void b(int n2) {
        if (n2 >= 1 && n2 <= 4) {
            this.k = n2;
        }
    }

    public final boolean c() {
        return this.i;
    }

    public /* synthetic */ int compareTo(Object object) {
        int n2;
        i i2 = (i)object;
        int n3 = this.g();
        if (n3 == (n2 = i2.g())) {
            return this.g - i2.g;
        }
        return n2 - n3;
    }

    public final Map<String, String> d() {
        return this.a;
    }

    public byte[] e() {
        return null;
    }

    public final void f() {
        this.a("Charset", "UTF-8");
        if (this.d) {
            this.a("Connection", "keep-alive");
            return;
        }
        this.a("Connection", "close");
    }

    public int g() {
        return this.k;
    }

    public final int h() {
        try {
            int n2 = this.j.b();
            return n2;
        }
        catch (Exception exception) {
            return 10;
        }
    }

    public final int i() {
        try {
            int n2 = this.j.c();
            return n2;
        }
        catch (Exception exception) {
            return 10;
        }
    }

    public final int j() {
        try {
            int n2 = this.j.d();
            return n2;
        }
        catch (Exception exception) {
            return 10;
        }
    }

    public final int k() {
        try {
            int n2 = this.j.e();
            return n2;
        }
        catch (Exception exception) {
            return 10;
        }
    }

    public final int l() {
        try {
            int n2 = this.j.f();
            return n2;
        }
        catch (Exception exception) {
            return 0;
        }
    }

    public final l m() {
        return this.j;
    }

    public final void n() {
        e<T> e2 = this.b;
        if (e2 != null) {
            e2.onCancel();
        }
    }

    public final void o() {
        e<T> e2 = this.b;
        if (e2 != null) {
            e2.onPreExecute();
        }
    }

    public final void p() {
        e<T> e2 = this.b;
        if (e2 != null) {
            e2.onFinish();
        }
    }

    public final void q() {
        e<T> e2 = this.b;
        if (e2 != null) {
            e2.onRetry();
        }
    }

    public final void r() {
        e<T> e2 = this.b;
        if (e2 != null) {
            e2.onNetworking();
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        String string = this.i ? "[X] " : "[ ] ";
        stringBuilder.append(string);
        stringBuilder.append(this.f);
        stringBuilder.append(" ");
        stringBuilder.append(this.g());
        stringBuilder.append(" ");
        stringBuilder.append((Object)this.g);
        return stringBuilder.toString();
    }
}

