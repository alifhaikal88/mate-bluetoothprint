/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  kotlin.Metadata
 */
package com.unity3d.ads.gatewayclient;

import kotlin.Metadata;

@Metadata(d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\fH\u00c6\u0003JY\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fH\u00c6\u0001J\u0013\u0010\"\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020\u0003H\u00d6\u0001J\t\u0010%\u001a\u00020&H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f\u00a8\u0006'"}, d2={"Lcom/unity3d/ads/gatewayclient/RequestPolicy;", "", "maxDuration", "", "retryMaxInterval", "retryWaitBase", "retryJitterPct", "", "connectTimeout", "readTimeout", "writeTimeout", "shouldStoreLocally", "", "(IIIFIIIZ)V", "getConnectTimeout", "()I", "getMaxDuration", "getReadTimeout", "getRetryJitterPct", "()F", "getRetryMaxInterval", "getRetryWaitBase", "getShouldStoreLocally", "()Z", "getWriteTimeout", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class RequestPolicy {
    private final int connectTimeout;
    private final int maxDuration;
    private final int readTimeout;
    private final float retryJitterPct;
    private final int retryMaxInterval;
    private final int retryWaitBase;
    private final boolean shouldStoreLocally;
    private final int writeTimeout;

    public RequestPolicy(int n2, int n3, int n4, float f2, int n5, int n6, int n7, boolean bl) {
        this.maxDuration = n2;
        this.retryMaxInterval = n3;
        this.retryWaitBase = n4;
        this.retryJitterPct = f2;
        this.connectTimeout = n5;
        this.readTimeout = n6;
        this.writeTimeout = n7;
        this.shouldStoreLocally = bl;
    }

    public static /* synthetic */ RequestPolicy copy$default(RequestPolicy requestPolicy, int n2, int n3, int n4, float f2, int n5, int n6, int n7, boolean bl, int n8, Object object) {
        int n9 = (n8 & 1) != 0 ? requestPolicy.maxDuration : n2;
        int n10 = (n8 & 2) != 0 ? requestPolicy.retryMaxInterval : n3;
        int n11 = (n8 & 4) != 0 ? requestPolicy.retryWaitBase : n4;
        float f3 = (n8 & 8) != 0 ? requestPolicy.retryJitterPct : f2;
        int n12 = (n8 & 16) != 0 ? requestPolicy.connectTimeout : n5;
        int n13 = (n8 & 32) != 0 ? requestPolicy.readTimeout : n6;
        int n14 = (n8 & 64) != 0 ? requestPolicy.writeTimeout : n7;
        boolean bl2 = (n8 & 128) != 0 ? requestPolicy.shouldStoreLocally : bl;
        return requestPolicy.copy(n9, n10, n11, f3, n12, n13, n14, bl2);
    }

    public final int component1() {
        return this.maxDuration;
    }

    public final int component2() {
        return this.retryMaxInterval;
    }

    public final int component3() {
        return this.retryWaitBase;
    }

    public final float component4() {
        return this.retryJitterPct;
    }

    public final int component5() {
        return this.connectTimeout;
    }

    public final int component6() {
        return this.readTimeout;
    }

    public final int component7() {
        return this.writeTimeout;
    }

    public final boolean component8() {
        return this.shouldStoreLocally;
    }

    public final RequestPolicy copy(int n2, int n3, int n4, float f2, int n5, int n6, int n7, boolean bl) {
        RequestPolicy requestPolicy = new RequestPolicy(n2, n3, n4, f2, n5, n6, n7, bl);
        return requestPolicy;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof RequestPolicy)) {
            return false;
        }
        RequestPolicy requestPolicy = (RequestPolicy)object;
        if (this.maxDuration != requestPolicy.maxDuration) {
            return false;
        }
        if (this.retryMaxInterval != requestPolicy.retryMaxInterval) {
            return false;
        }
        if (this.retryWaitBase != requestPolicy.retryWaitBase) {
            return false;
        }
        if (Float.compare((float)this.retryJitterPct, (float)requestPolicy.retryJitterPct) != 0) {
            return false;
        }
        if (this.connectTimeout != requestPolicy.connectTimeout) {
            return false;
        }
        if (this.readTimeout != requestPolicy.readTimeout) {
            return false;
        }
        if (this.writeTimeout != requestPolicy.writeTimeout) {
            return false;
        }
        return this.shouldStoreLocally == requestPolicy.shouldStoreLocally;
    }

    public final int getConnectTimeout() {
        return this.connectTimeout;
    }

    public final int getMaxDuration() {
        return this.maxDuration;
    }

    public final int getReadTimeout() {
        return this.readTimeout;
    }

    public final float getRetryJitterPct() {
        return this.retryJitterPct;
    }

    public final int getRetryMaxInterval() {
        return this.retryMaxInterval;
    }

    public final int getRetryWaitBase() {
        return this.retryWaitBase;
    }

    public final boolean getShouldStoreLocally() {
        return this.shouldStoreLocally;
    }

    public final int getWriteTimeout() {
        return this.writeTimeout;
    }

    public int hashCode() {
        int n2 = 31 * (31 * (31 * (31 * (31 * (31 * (31 * this.maxDuration + this.retryMaxInterval) + this.retryWaitBase) + Float.floatToIntBits((float)this.retryJitterPct)) + this.connectTimeout) + this.readTimeout) + this.writeTimeout);
        int n3 = this.shouldStoreLocally ? 1 : 0;
        if (n3 != 0) {
            n3 = 1;
        }
        return n2 + n3;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RequestPolicy(maxDuration=");
        stringBuilder.append(this.maxDuration);
        stringBuilder.append(", retryMaxInterval=");
        stringBuilder.append(this.retryMaxInterval);
        stringBuilder.append(", retryWaitBase=");
        stringBuilder.append(this.retryWaitBase);
        stringBuilder.append(", retryJitterPct=");
        stringBuilder.append(this.retryJitterPct);
        stringBuilder.append(", connectTimeout=");
        stringBuilder.append(this.connectTimeout);
        stringBuilder.append(", readTimeout=");
        stringBuilder.append(this.readTimeout);
        stringBuilder.append(", writeTimeout=");
        stringBuilder.append(this.writeTimeout);
        stringBuilder.append(", shouldStoreLocally=");
        stringBuilder.append(this.shouldStoreLocally);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}

