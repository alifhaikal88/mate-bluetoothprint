/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 */
package com.ironsource.mediationsdk.adunit.e;

import kotlin.Metadata;

@Metadata(d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2={"Lcom/ironsource/mediationsdk/adunit/waterfall/WaterfallLoadingStrategy;", "", "(Ljava/lang/String;I)V", "DEFAULT", "BIDDER_SENSITIVE", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class e
extends Enum<e> {
    public static final /* enum */ e a;
    public static final /* enum */ e b;
    private static final /* synthetic */ e[] c;

    static {
        e e2;
        e e3;
        a = e3 = new e();
        b = e2 = new e();
        c = new e[]{e3, e2};
    }

    public static e valueOf(String string) {
        return (e)Enum.valueOf(e.class, (String)string);
    }

    public static e[] values() {
        return (e[])c.clone();
    }
}

