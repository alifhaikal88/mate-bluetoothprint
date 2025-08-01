/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 */
package com.unity3d.ads.core.data.model;

import kotlin.Metadata;

@Metadata(d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/unity3d/ads/core/data/model/InitializationState;", "", "(Ljava/lang/String;I)V", "NOT_INITIALIZED", "INITIALIZING", "INITIALIZED_SUCCESSFULLY", "INITIALIZED_FAILED", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class InitializationState
extends Enum<InitializationState> {
    private static final /* synthetic */ InitializationState[] $VALUES;
    public static final /* enum */ InitializationState INITIALIZED_FAILED;
    public static final /* enum */ InitializationState INITIALIZED_SUCCESSFULLY;
    public static final /* enum */ InitializationState INITIALIZING;
    public static final /* enum */ InitializationState NOT_INITIALIZED;

    static {
        NOT_INITIALIZED = new InitializationState();
        INITIALIZING = new InitializationState();
        INITIALIZED_SUCCESSFULLY = new InitializationState();
        INITIALIZED_FAILED = new InitializationState();
        $VALUES = arrinitializationState = new InitializationState[]{InitializationState.NOT_INITIALIZED, InitializationState.INITIALIZING, InitializationState.INITIALIZED_SUCCESSFULLY, InitializationState.INITIALIZED_FAILED};
    }

    public static InitializationState valueOf(String string2) {
        return (InitializationState)Enum.valueOf(InitializationState.class, (String)string2);
    }

    public static InitializationState[] values() {
        return (InitializationState[])$VALUES.clone();
    }
}

