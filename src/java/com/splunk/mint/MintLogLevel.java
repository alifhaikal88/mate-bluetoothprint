/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.splunk.mint;

public final class MintLogLevel
extends Enum<MintLogLevel> {
    private static final /* synthetic */ MintLogLevel[] $VALUES;
    public static final /* enum */ MintLogLevel Debug;
    public static final /* enum */ MintLogLevel Error;
    public static final /* enum */ MintLogLevel Info;
    public static final /* enum */ MintLogLevel Verbose;
    public static final /* enum */ MintLogLevel Warning;

    static {
        Verbose = new MintLogLevel();
        Debug = new MintLogLevel();
        Info = new MintLogLevel();
        Warning = new MintLogLevel();
        Error = new MintLogLevel();
        MintLogLevel[] arrmintLogLevel = new MintLogLevel[]{Verbose, Debug, Info, Warning, Error};
        $VALUES = arrmintLogLevel;
    }

    public static MintLogLevel valueOf(String string2) {
        return (MintLogLevel)Enum.valueOf(MintLogLevel.class, (String)string2);
    }

    public static MintLogLevel[] values() {
        return (MintLogLevel[])$VALUES.clone();
    }
}

