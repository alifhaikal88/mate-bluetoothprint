/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.ironsrc.adsession;

public final class Owner
extends Enum<Owner> {
    private static final /* synthetic */ Owner[] $VALUES;
    public static final /* enum */ Owner JAVASCRIPT;
    public static final /* enum */ Owner NATIVE;
    public static final /* enum */ Owner NONE;
    private final String owner;

    static {
        Owner owner;
        Owner owner2;
        Owner owner3;
        NATIVE = owner2 = new Owner("native");
        JAVASCRIPT = owner = new Owner("javascript");
        NONE = owner3 = new Owner("none");
        $VALUES = new Owner[]{owner2, owner, owner3};
    }

    private Owner(String string2) {
        this.owner = string2;
    }

    public static Owner valueOf(String string) {
        return (Owner)Enum.valueOf(Owner.class, (String)string);
    }

    public static Owner[] values() {
        return (Owner[])$VALUES.clone();
    }

    public final String toString() {
        return this.owner;
    }
}

