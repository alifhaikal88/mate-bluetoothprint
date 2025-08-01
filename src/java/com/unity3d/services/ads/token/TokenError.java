/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.ads.token;

public final class TokenError
extends Enum<TokenError> {
    private static final /* synthetic */ TokenError[] $VALUES;
    public static final /* enum */ TokenError JSON_EXCEPTION;

    static {
        TokenError tokenError;
        JSON_EXCEPTION = tokenError = new TokenError();
        $VALUES = new TokenError[]{tokenError};
    }

    public static TokenError valueOf(String string) {
        return (TokenError)Enum.valueOf(TokenError.class, (String)string);
    }

    public static TokenError[] values() {
        return (TokenError[])$VALUES.clone();
    }
}

