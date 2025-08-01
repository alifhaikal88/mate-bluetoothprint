/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.ads.token;

public final class TokenEvent
extends Enum<TokenEvent> {
    private static final /* synthetic */ TokenEvent[] $VALUES;
    public static final /* enum */ TokenEvent QUEUE_EMPTY;
    public static final /* enum */ TokenEvent TOKEN_ACCESS;
    public static final /* enum */ TokenEvent TOKEN_NATIVE_DATA;

    static {
        TokenEvent tokenEvent;
        TokenEvent tokenEvent2;
        TokenEvent tokenEvent3;
        TOKEN_ACCESS = tokenEvent = new TokenEvent();
        QUEUE_EMPTY = tokenEvent2 = new TokenEvent();
        TOKEN_NATIVE_DATA = tokenEvent3 = new TokenEvent();
        $VALUES = new TokenEvent[]{tokenEvent, tokenEvent2, tokenEvent3};
    }

    public static TokenEvent valueOf(String string) {
        return (TokenEvent)Enum.valueOf(TokenEvent.class, (String)string);
    }

    public static TokenEvent[] values() {
        return (TokenEvent[])$VALUES.clone();
    }
}

