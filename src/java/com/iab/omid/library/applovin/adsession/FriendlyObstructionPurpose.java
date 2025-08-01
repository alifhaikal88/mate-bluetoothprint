/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.applovin.adsession;

public final class FriendlyObstructionPurpose
extends Enum<FriendlyObstructionPurpose> {
    private static final /* synthetic */ FriendlyObstructionPurpose[] $VALUES;
    public static final /* enum */ FriendlyObstructionPurpose CLOSE_AD;
    public static final /* enum */ FriendlyObstructionPurpose NOT_VISIBLE;
    public static final /* enum */ FriendlyObstructionPurpose OTHER;
    public static final /* enum */ FriendlyObstructionPurpose VIDEO_CONTROLS;

    static {
        FriendlyObstructionPurpose friendlyObstructionPurpose;
        FriendlyObstructionPurpose friendlyObstructionPurpose2;
        FriendlyObstructionPurpose friendlyObstructionPurpose3;
        FriendlyObstructionPurpose friendlyObstructionPurpose4;
        VIDEO_CONTROLS = friendlyObstructionPurpose = new FriendlyObstructionPurpose();
        CLOSE_AD = friendlyObstructionPurpose3 = new FriendlyObstructionPurpose();
        NOT_VISIBLE = friendlyObstructionPurpose2 = new FriendlyObstructionPurpose();
        OTHER = friendlyObstructionPurpose4 = new FriendlyObstructionPurpose();
        $VALUES = new FriendlyObstructionPurpose[]{friendlyObstructionPurpose, friendlyObstructionPurpose3, friendlyObstructionPurpose2, friendlyObstructionPurpose4};
    }

    public static FriendlyObstructionPurpose valueOf(String string) {
        return (FriendlyObstructionPurpose)Enum.valueOf(FriendlyObstructionPurpose.class, (String)string);
    }

    public static FriendlyObstructionPurpose[] values() {
        return (FriendlyObstructionPurpose[])$VALUES.clone();
    }
}

