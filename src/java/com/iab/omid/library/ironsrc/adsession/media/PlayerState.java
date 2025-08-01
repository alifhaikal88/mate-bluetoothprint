/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.ironsrc.adsession.media;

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
        MINIMIZED = playerState2 = new PlayerState("minimized");
        COLLAPSED = playerState4 = new PlayerState("collapsed");
        NORMAL = playerState = new PlayerState("normal");
        EXPANDED = playerState3 = new PlayerState("expanded");
        FULLSCREEN = playerState5 = new PlayerState("fullscreen");
        $VALUES = new PlayerState[]{playerState2, playerState4, playerState, playerState3, playerState5};
    }

    private PlayerState(String string2) {
        this.playerState = string2;
    }

    public static PlayerState valueOf(String string) {
        return (PlayerState)Enum.valueOf(PlayerState.class, (String)string);
    }

    public static PlayerState[] values() {
        return (PlayerState[])$VALUES.clone();
    }

    public final String toString() {
        return this.playerState;
    }
}

