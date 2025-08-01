/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.mmadbridge.adsession.media;

public final class Position
extends Enum<Position> {
    private static final /* synthetic */ Position[] $VALUES;
    public static final /* enum */ Position MIDROLL;
    public static final /* enum */ Position POSTROLL;
    public static final /* enum */ Position PREROLL;
    public static final /* enum */ Position STANDALONE;
    private final String position;

    static {
        Position position;
        Position position2;
        Position position3;
        Position position4;
        PREROLL = position4 = new Position("preroll");
        MIDROLL = position3 = new Position("midroll");
        POSTROLL = position2 = new Position("postroll");
        STANDALONE = position = new Position("standalone");
        $VALUES = new Position[]{position4, position3, position2, position};
    }

    private Position(String string2) {
        this.position = string2;
    }

    public static Position valueOf(String string) {
        return (Position)Enum.valueOf(Position.class, (String)string);
    }

    public static Position[] values() {
        return (Position[])$VALUES.clone();
    }

    public String toString() {
        return this.position;
    }
}

