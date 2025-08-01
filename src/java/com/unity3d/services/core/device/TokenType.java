/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.device;

public final class TokenType
extends Enum<TokenType> {
    private static final /* synthetic */ TokenType[] $VALUES;
    public static final /* enum */ TokenType TOKEN_NATIVE;
    public static final /* enum */ TokenType TOKEN_REMOTE;

    static {
        TokenType tokenType;
        TokenType tokenType2;
        TOKEN_NATIVE = tokenType2 = new TokenType();
        TOKEN_REMOTE = tokenType = new TokenType();
        $VALUES = new TokenType[]{tokenType2, tokenType};
    }

    public static TokenType valueOf(String string) {
        return (TokenType)Enum.valueOf(TokenType.class, (String)string);
    }

    public static TokenType[] values() {
        return (TokenType[])$VALUES.clone();
    }
}

