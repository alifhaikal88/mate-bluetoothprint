/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.text.TextUtils
 *  java.io.UnsupportedEncodingException
 *  java.lang.CharSequence
 *  java.lang.Comparable
 *  java.lang.Enum
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.URLEncoder
 *  java.util.Collections
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 */
package com.mbridge.msdk.e.a;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.e.a.a;
import com.mbridge.msdk.e.a.a.d;
import com.mbridge.msdk.e.a.c;
import com.mbridge.msdk.e.a.e;
import com.mbridge.msdk.e.a.k;
import com.mbridge.msdk.e.a.n;
import com.mbridge.msdk.e.a.o;
import com.mbridge.msdk.e.a.p;
import com.mbridge.msdk.e.a.r;
import com.mbridge.msdk.e.a.u;
import com.mbridge.msdk.e.a.v;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public abstract class m<T>
implements Comparable<m<T>> {
    private c a;
    private String b;
    private p c;
    private final v.a d = null;
    private final int e;
    private final String f;
    private final int g;
    private final int h;
    private final Object i = new Object();
    private o.a j;
    private Integer k;
    private n l;
    private boolean m = false;
    private boolean n = false;
    private boolean o = false;
    private boolean p = false;
    private boolean q = false;
    private r r;
    private a.a s = null;
    private a t;

    public m(int n2, String string) {
        this(n2, string, 0);
    }

    public m(int n2, String string, int n3) {
        this.e = n2;
        this.f = string;
        this.g = n3;
        this.r = new e();
        boolean bl = TextUtils.isEmpty((CharSequence)string);
        int n4 = 0;
        if (!bl) {
            Uri uri = Uri.parse((String)string);
            n4 = 0;
            if (uri != null) {
                String string2 = uri.getHost();
                n4 = 0;
                if (string2 != null) {
                    n4 = string2.hashCode();
                }
            }
        }
        this.h = n4;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private byte[] a(Map<String, String> map, String string) {
        StringBuilder stringBuilder = new StringBuilder();
        try {
            Map.Entry entry;
            block5 : {
                Iterator iterator = map.entrySet().iterator();
                int n2 = 0;
                while (iterator.hasNext()) {
                    entry = (Map.Entry)iterator.next();
                    ++n2;
                    if (entry.getKey() != null && entry.getValue() != null) {
                        stringBuilder.append(URLEncoder.encode((String)((String)entry.getKey()), (String)string));
                        stringBuilder.append('=');
                        stringBuilder.append(URLEncoder.encode((String)((String)entry.getValue()), (String)string));
                        if (n2 > map.size() - 1) continue;
                        stringBuilder.append('&');
                        continue;
                    }
                    break block5;
                }
                return stringBuilder.toString().getBytes(string);
            }
            Object[] arrobject = new Object[]{entry.getKey(), entry.getValue()};
            throw new IllegalArgumentException(String.format((String)"Request#getParams() or Request#getPostParams() returned a map containing a null key or value: (%s, %s). All keys and values must be non-null.", (Object[])arrobject));
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Encoding not supported: ");
            stringBuilder2.append(string);
            RuntimeException runtimeException = new RuntimeException(stringBuilder2.toString(), (Throwable)unsupportedEncodingException);
            throw runtimeException;
        }
    }

    public final m<?> a(a.a a2) {
        this.s = a2;
        return this;
    }

    public final m<?> a(n n2) {
        this.l = n2;
        return this;
    }

    public final m<?> a(boolean bl) {
        this.m = bl;
        return this;
    }

    protected abstract o<T> a(k var1);

    public r a() {
        return this.r;
    }

    final void a(int n2) {
        n n3 = this.l;
        if (n3 != null) {
            n3.a(this, n2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final void a(a a2) {
        Object object;
        Object object2 = object = this.i;
        synchronized (object2) {
            this.t = a2;
            return;
        }
    }

    public final void a(o.a a2) {
        this.j = a2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    final void a(o<?> o2) {
        Object object;
        Object object2 = object = this.i;
        // MONITORENTER : object2
        a a2 = this.t;
        // MONITOREXIT : object2
        if (a2 == null) return;
        a2.a(this, o2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void a(u u2) {
        Object object;
        Object object2 = object = this.i;
        // MONITORENTER : object2
        o.a a2 = this.j;
        // MONITOREXIT : object2
        if (a2 == null) return;
        a2.a(u2);
    }

    protected abstract void a(T var1);

    final void a(String string) {
        n n2 = this.l;
        if (n2 != null) {
            n2.b(this);
        }
    }

    public final m<?> b(int n2) {
        this.k = n2;
        return this;
    }

    public final m<?> b(boolean bl) {
        this.p = bl;
        return this;
    }

    protected Map<String, String> b() {
        return null;
    }

    public final m<?> c(boolean bl) {
        this.q = bl;
        return this;
    }

    public Map<String, String> c() {
        return Collections.emptyMap();
    }

    public /* synthetic */ int compareTo(Object object) {
        b b2;
        m m2 = (m)object;
        b b3 = this.d();
        if (b3 == (b2 = m2.d())) {
            return this.k - m2.k;
        }
        return b2.ordinal() - b3.ordinal();
    }

    public b d() {
        return b.b;
    }

    public final int e() {
        return this.g;
    }

    public final int f() {
        return this.e;
    }

    public final int g() {
        return this.h;
    }

    public final String h() {
        return this.f;
    }

    public final String i() {
        String string;
        if (!TextUtils.isEmpty((CharSequence)this.b)) {
            return this.b;
        }
        if (this.a == null) {
            this.a = new d();
        }
        this.b = string = this.a.a(this);
        return string;
    }

    public final p j() {
        return this.c;
    }

    public final a.a k() {
        return this.s;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean l() {
        Object object;
        Object object2 = object = this.i;
        synchronized (object2) {
            return this.n;
        }
    }

    public final String m() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("application/x-www-form-urlencoded; charset=");
        stringBuilder.append("UTF-8");
        return stringBuilder.toString();
    }

    public final byte[] n() {
        Map<String, String> map = this.b();
        if (map != null && map.size() > 0) {
            return this.a(map, "UTF-8");
        }
        return null;
    }

    public final boolean o() {
        return this.m;
    }

    public final boolean p() {
        return this.p;
    }

    public final boolean q() {
        return this.q;
    }

    public final int r() {
        return this.a().a();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void s() {
        Object object;
        Object object2 = object = this.i;
        synchronized (object2) {
            this.o = true;
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean t() {
        Object object;
        Object object2 = object = this.i;
        synchronized (object2) {
            return this.o;
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("0x");
        stringBuilder.append(Integer.toHexString((int)this.h));
        String string = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        String string2 = this.l() ? "[X] " : "[ ] ";
        stringBuilder2.append(string2);
        stringBuilder2.append(this.f);
        stringBuilder2.append(" ");
        stringBuilder2.append(string);
        stringBuilder2.append(" ");
        stringBuilder2.append((Object)((Object)this.d()));
        stringBuilder2.append(" ");
        stringBuilder2.append((Object)this.k);
        return stringBuilder2.toString();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    final void u() {
        Object object;
        Object object2 = object = this.i;
        // MONITORENTER : object2
        a a2 = this.t;
        // MONITOREXIT : object2
        if (a2 == null) return;
        a2.a(this);
    }

    static interface a {
        public void a(m<?> var1);

        public void a(m<?> var1, o<?> var2);
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a;
        public static final /* enum */ b b;
        public static final /* enum */ b c;
        public static final /* enum */ b d;
        private static final /* synthetic */ b[] e;

        static {
            b b2;
            b b3;
            b b4;
            b b5;
            a = b5 = new b();
            b = b3 = new b();
            c = b2 = new b();
            d = b4 = new b();
            e = new b[]{b5, b3, b2, b4};
        }

        public static b valueOf(String string) {
            return (b)Enum.valueOf(b.class, (String)string);
        }

        public static b[] values() {
            return (b[])e.clone();
        }
    }

}

