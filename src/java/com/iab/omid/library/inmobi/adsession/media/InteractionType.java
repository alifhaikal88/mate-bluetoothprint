/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.inmobi.adsession.media;

public final class InteractionType
extends Enum<InteractionType> {
    private static final /* synthetic */ InteractionType[] $VALUES;
    public static final /* enum */ InteractionType CLICK;
    public static final /* enum */ InteractionType INVITATION_ACCEPTED;
    String interactionType;

    static {
        InteractionType interactionType;
        InteractionType interactionType2;
        CLICK = interactionType2 = new InteractionType("click");
        INVITATION_ACCEPTED = interactionType = new InteractionType("invitationAccept");
        $VALUES = new InteractionType[]{interactionType2, interactionType};
    }

    private InteractionType(String string3) {
        this.interactionType = string3;
    }

    public static InteractionType valueOf(String string2) {
        return (InteractionType)Enum.valueOf(InteractionType.class, (String)string2);
    }

    public static InteractionType[] values() {
        return (InteractionType[])$VALUES.clone();
    }

    public String toString() {
        return this.interactionType;
    }
}

