/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  kotlin.Metadata
 */
package com.ironsource.sdk.g;

import kotlin.Metadata;

@Metadata(d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007\u00a8\u0006\u0014"}, d2={"Lcom/ironsource/sdk/data/ViewVisibilityParams;", "", "isVisible", "", "isWindowVisible", "isShown", "(ZZZ)V", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "json", "Lorg/json/JSONObject;", "toString", "", "sdk5_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class g {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public g(boolean bl, boolean bl2, boolean bl3) {
        this.a = bl;
        this.b = bl2;
        this.c = bl3;
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof g)) {
            return false;
        }
        g g2 = (g)object;
        if (this.a != g2.a) {
            return false;
        }
        if (this.b != g2.b) {
            return false;
        }
        return this.c == g2.c;
    }

    public final int hashCode() {
        int n2 = this.a;
        int n3 = 1;
        if (n2 != 0) {
            n2 = 1;
        }
        int n4 = n2 * 31;
        int n5 = this.b ? 1 : 0;
        if (n5 != 0) {
            n5 = 1;
        }
        int n6 = 31 * (n4 + n5);
        int n7 = this.c;
        if (n7 == 0) {
            n3 = n7;
        }
        return n6 + n3;
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder("ViewVisibilityParams(isVisible=");
        stringBuilder.append(this.a);
        stringBuilder.append(", isWindowVisible=");
        stringBuilder.append(this.b);
        stringBuilder.append(", isShown=");
        stringBuilder.append(this.c);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}

