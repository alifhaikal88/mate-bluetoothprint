/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.NullPointerException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.ref.SoftReference
 *  java.util.Iterator
 *  java.util.LinkedHashMap
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Objects
 *  java.util.Set
 */
package com.bytedance.sdk.component.d.c.a;

import android.util.Log;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class c<K, V> {
    private final LinkedHashMap<K, SoftReference<V>> a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;

    public c(int n2) {
        if (n2 > 0) {
            this.c = n2;
            this.a = new LinkedHashMap(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private int c(K k2, V v2) {
        int n2 = this.b(k2, v2);
        if (n2 >= 0) {
            return n2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Negative size: ");
        stringBuilder.append(k2);
        stringBuilder.append("=");
        stringBuilder.append(v2);
        throw new IllegalStateException(stringBuilder.toString());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final V a(K k2) {
        Object object;
        Objects.requireNonNull(k2, (String)"key == null");
        c c2 = this;
        // MONITORENTER : c2
        SoftReference softReference = (SoftReference)this.a.get(k2);
        if (softReference != null) {
            object = softReference.get();
            if (object != null) {
                this.g = 1 + this.g;
                // MONITOREXIT : c2
                return (V)object;
            }
            this.a.remove(k2);
        } else {
            object = null;
        }
        this.h = 1 + this.h;
        // MONITOREXIT : c2
        V v2 = this.b(k2);
        if (v2 == null) {
            return null;
        }
        c2 = this;
        // MONITORENTER : c2
        this.e = 1 + this.e;
        SoftReference softReference2 = (SoftReference)this.a.put(k2, (Object)new SoftReference(v2));
        if (softReference2 != null) {
            object = softReference2.get();
        }
        if (object != null) {
            this.a.put(k2, (Object)softReference2);
        } else {
            this.b += this.c(k2, v2);
        }
        // MONITOREXIT : c2
        if (object != null) {
            this.a(false, k2, v2, object);
            return (V)object;
        }
        this.a(this.c);
        return v2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final V a(K k2, V v2) {
        if (k2 == null) throw new NullPointerException("key == null || value == null");
        if (v2 == null) throw new NullPointerException("key == null || value == null");
        c c2 = this;
        // MONITORENTER : c2
        this.d = 1 + this.d;
        this.b += this.c(k2, v2);
        SoftReference softReference = (SoftReference)this.a.put(k2, (Object)new SoftReference(v2));
        Object object = null;
        if (softReference != null && (object = softReference.get()) != null) {
            this.b -= this.c(k2, object);
        }
        // MONITOREXIT : c2
        if (object != null) {
            this.a(false, k2, object, v2);
        }
        this.a(this.c);
        return (V)object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(int n2) {
        do {
            Object object;
            Object object2;
            c c2 = this;
            synchronized (c2) {
                if (this.b < 0 || this.a.isEmpty() && this.b != 0) break;
                if (this.b <= n2) {
                    return;
                }
                Map.Entry entry = (Map.Entry)this.a.entrySet().iterator().next();
                if (entry == null) {
                    return;
                }
                object2 = entry.getKey();
                SoftReference softReference = (SoftReference)entry.getValue();
                this.a.remove(object2);
                if (softReference != null) {
                    object = softReference.get();
                    this.b -= this.c(object2, object);
                } else {
                    object = null;
                }
                this.f = 1 + this.f;
            }
            this.a(true, object2, object, null);
        } while (true);
        {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("oom maybe occured, clear cache. size= ");
            stringBuilder.append(this.b);
            stringBuilder.append(", maxSize: ");
            stringBuilder.append(n2);
            Log.e((String)"LruCache", (String)stringBuilder.toString());
            this.b = 0;
            this.a.clear();
            return;
        }
    }

    protected void a(boolean bl, K k2, V v2, V v3) {
    }

    protected int b(K k2, V v2) {
        return 1;
    }

    protected V b(K k2) {
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final String toString() {
        c c2 = this;
        synchronized (c2) {
            int n2 = this.g;
            int n3 = n2 + this.h;
            int n4 = n3 != 0 ? n2 * 100 / n3 : 0;
            Object[] arrobject = new Object[]{this.c, this.g, this.h, n4};
            return String.format((String)"LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", (Object[])arrobject);
        }
    }
}

