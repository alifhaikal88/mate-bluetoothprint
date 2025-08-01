/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 */
package com.vungle.ads.internal.privacy;

import kotlin.Metadata;

@Metadata(d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\r\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0007R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0005j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b"}, d2={"Lcom/vungle/ads/internal/privacy/COPPA;", "", "value", "", "(Ljava/lang/String;ILjava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getValue", "()Ljava/lang/Boolean;", "COPPA_ENABLED", "COPPA_DISABLED", "COPPA_NOTSET", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class COPPA
extends Enum<COPPA> {
    private static final /* synthetic */ COPPA[] $VALUES;
    public static final /* enum */ COPPA COPPA_DISABLED;
    public static final /* enum */ COPPA COPPA_ENABLED;
    public static final /* enum */ COPPA COPPA_NOTSET;
    private final Boolean value;

    static {
        COPPA_ENABLED = new COPPA(true);
        COPPA_DISABLED = new COPPA(false);
        COPPA_NOTSET = new COPPA(null);
        $VALUES = arrcOPPA = new COPPA[]{COPPA.COPPA_ENABLED, COPPA.COPPA_DISABLED, COPPA.COPPA_NOTSET};
    }

    private COPPA(Boolean bl) {
        this.value = bl;
    }

    public static COPPA valueOf(String string2) {
        return (COPPA)Enum.valueOf(COPPA.class, (String)string2);
    }

    public static COPPA[] values() {
        return (COPPA[])$VALUES.clone();
    }

    public final Boolean getValue() {
        return this.value;
    }
}

