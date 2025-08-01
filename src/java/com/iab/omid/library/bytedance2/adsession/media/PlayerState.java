/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.bytedance2.adsession.media;

public final class PlayerState
extends Enum<PlayerState> {
    private static final /* synthetic */ PlayerState[] $VALUES;
    public static final /* enum */ PlayerState COLLAPSED;
    public static final /* enum */ PlayerState EXPANDED;
    public static final /* enum */ PlayerState FULLSCREEN;
    public static final /* enum */ PlayerState MINIMIZED;
    public static final /* enum */ PlayerState NORMAL;
    private final String playerState;

    static {
        PlayerState playerState;
        PlayerState playerState2;
        PlayerState playerState3;
        PlayerState playerState4;
        PlayerState playerState5;
        MINIMIZED = playerState5 = new PlayerState("minimized");
        COLLAPSED = playerState2 = new PlayerState("collapsed");
        NORMAL = playerState4 = new PlayerState("normal");
        EXPANDED = playerState = new PlayerState("expanded");
        FULLSCREEN = playerState3 = new PlayerState("fullscreen");
        $VALUES = new PlayerState[]{playerState5, playerState2, playerState4, playerState, playerState3};
    }

    private PlayerState(String string3) {
        this.playerState = string3;
    }

    public static PlayerState valueOf(String string2) {
        return (PlayerState)Enum.valueOf(PlayerState.class, (String)string2);
    }

    public static PlayerState[] values() {
        return (PlayerState[])$VALUES.clone();
    }

    public String toString() {
        return this.playerState;
    }
}

