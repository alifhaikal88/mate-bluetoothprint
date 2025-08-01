/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.applovin.impl.sdk.d;

public final class e {
    private long a;
    private long b;
    private boolean c;
    private long d;
    private long e;
    private int f;
    private Throwable g;

    public void a() {
        this.c = true;
    }

    public void a(int n2) {
        this.f = n2;
    }

    public void a(long l2) {
        this.a = l2 + this.a;
    }

    public void a(Throwable throwable) {
        this.g = throwable;
    }

    public void b() {
        this.d = 1L + this.d;
    }

    public void b(long l2) {
        this.b = l2 + this.b;
    }

    public void c() {
        this.e = 1L + this.e;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CacheStatsTracker{totalDownloadedBytes=");
        stringBuilder.append(this.a);
        stringBuilder.append(", totalCachedBytes=");
        stringBuilder.append(this.b);
        stringBuilder.append(", isHTMLCachingCancelled=");
        stringBuilder.append(this.c);
        stringBuilder.append(", htmlResourceCacheSuccessCount=");
        stringBuilder.append(this.d);
        stringBuilder.append(", htmlResourceCacheFailureCount=");
        stringBuilder.append(this.e);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

