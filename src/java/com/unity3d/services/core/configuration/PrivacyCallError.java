/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 */
package com.unity3d.services.core.configuration;

import kotlin.Metadata;

@Metadata(d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2={"Lcom/unity3d/services/core/configuration/PrivacyCallError;", "", "(Ljava/lang/String;I)V", "NETWORK_ISSUE", "LOCKED_423", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class PrivacyCallError
extends Enum<PrivacyCallError> {
    private static final /* synthetic */ PrivacyCallError[] $VALUES;
    public static final /* enum */ PrivacyCallError LOCKED_423;
    public static final /* enum */ PrivacyCallError NETWORK_ISSUE;

    static {
        NETWORK_ISSUE = new PrivacyCallError();
        LOCKED_423 = new PrivacyCallError();
        $VALUES = arrprivacyCallError = new PrivacyCallError[]{PrivacyCallError.NETWORK_ISSUE, PrivacyCallError.LOCKED_423};
    }

    public static PrivacyCallError valueOf(String string) {
        return (PrivacyCallError)Enum.valueOf(PrivacyCallError.class, (String)string);
    }

    public static PrivacyCallError[] values() {
        return (PrivacyCallError[])$VALUES.clone();
    }
}

