/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.same.a.c
 *  java.lang.Class
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.NullPointerException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Collection
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.LinkedHashMap
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Objects
 *  java.util.Set
 */
package com.mbridge.msdk.click.a;

import com.mbridge.msdk.click.a.b;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public final class c
implements com.mbridge.msdk.foundation.same.a.c<String, b> {
    private final LinkedHashMap<String, b> a;
    private final int b;
    private int c;

    public c(int n2) {
        if (n2 > 0) {
            this.b = n2;
            this.a = new LinkedHashMap(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void a(int var1_1) {
        do {
            var11_4 = this;
            // MONITORENTER : var11_4
            if (this.c < 0 || this.a.isEmpty() && this.c != 0) ** GOTO lbl28
            if (this.c <= var1_1) ** GOTO lbl26
            if (this.a.isEmpty()) {
                return;
            }
            var6_2 = (Map.Entry)this.a.entrySet().iterator().next();
            if (var6_2 == null) {
                // MONITOREXIT : var11_4
                return;
            }
            var7_3 = (String)var6_2.getKey();
            (b)var6_2.getValue();
            {
                catch (Throwable var2_6) {
                    // MONITOREXIT : var11_4
                    throw var2_6;
                }
            }
            try {
                this.a.remove((Object)var7_3);
                this.c = -1 + this.c;
                ** GOTO lbl-1000
            }
            catch (Throwable v0) {
                // MONITOREXIT : var11_4
                continue;
lbl26: // 1 sources:
                // MONITOREXIT : var11_4
                return;
lbl28: // 1 sources:
                var3_5 = new StringBuilder();
                var3_5.append(this.getClass().getName());
                var3_5.append(".sizeOf() is reporting inconsistent results!");
                throw new IllegalStateException(var3_5.toString());
            }
            break;
        } while (true);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final b a(String string) {
        Objects.requireNonNull((Object)string, (String)"key == null");
        c c2 = this;
        synchronized (c2) {
            b b2 = (b)this.a.get((Object)string);
            if (b2 != null) {
                return b2;
            }
            return null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Collection<String> a() {
        c c2 = this;
        synchronized (c2) {
            return new HashSet((Collection)this.a.keySet());
        }
    }

    public final /* synthetic */ void a(Object object) {
        this.b((String)object);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean a(String string, b b2) {
        if (string != null && b2 != null) {
            c c2 = this;
            synchronized (c2) {
                this.c = 1 + this.c;
                if ((b)this.a.put((Object)string, (Object)b2) != null) {
                    --this.c;
                }
            }
            this.a(this.b);
            return true;
        }
        throw new NullPointerException("key == null || value == null");
    }

    public final /* synthetic */ Object b(Object object) {
        return this.a((String)object);
    }

    public final void b() {
        this.a(-1);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b(String string) {
        Objects.requireNonNull((Object)string, (String)"key == null");
        c c2 = this;
        synchronized (c2) {
            if ((b)this.a.remove((Object)string) != null) {
                this.c = -1 + this.c;
            }
            return;
        }
    }

    public final String toString() {
        c c2 = this;
        synchronized (c2) {
            Object[] arrobject = new Object[]{this.b};
            String string = String.format((String)"LruCache[maxSize=%d]", (Object[])arrobject);
            return string;
        }
    }
}

