/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package org.checkerframework.checker.units.qual;

public final class Prefix
extends Enum<Prefix> {
    private static final /* synthetic */ Prefix[] $VALUES;
    public static final /* enum */ Prefix atto;
    public static final /* enum */ Prefix centi;
    public static final /* enum */ Prefix deca;
    public static final /* enum */ Prefix deci;
    public static final /* enum */ Prefix exa;
    public static final /* enum */ Prefix femto;
    public static final /* enum */ Prefix giga;
    public static final /* enum */ Prefix hecto;
    public static final /* enum */ Prefix kilo;
    public static final /* enum */ Prefix mega;
    public static final /* enum */ Prefix micro;
    public static final /* enum */ Prefix milli;
    public static final /* enum */ Prefix nano;
    public static final /* enum */ Prefix one;
    public static final /* enum */ Prefix peta;
    public static final /* enum */ Prefix pico;
    public static final /* enum */ Prefix tera;
    public static final /* enum */ Prefix yocto;
    public static final /* enum */ Prefix yotta;
    public static final /* enum */ Prefix zepto;
    public static final /* enum */ Prefix zetta;

    static {
        Prefix prefix;
        Prefix prefix2;
        Prefix prefix3;
        Prefix prefix4;
        Prefix prefix5;
        Prefix prefix6;
        Prefix prefix7;
        Prefix prefix8;
        Prefix prefix9;
        Prefix prefix10;
        Prefix prefix11;
        Prefix prefix12;
        Prefix prefix13;
        Prefix prefix14;
        Prefix prefix15;
        Prefix prefix16;
        Prefix prefix17;
        Prefix prefix18;
        Prefix prefix19;
        Prefix prefix20;
        Prefix prefix21;
        yotta = prefix13 = new Prefix();
        zetta = prefix14 = new Prefix();
        exa = prefix21 = new Prefix();
        peta = prefix7 = new Prefix();
        tera = prefix9 = new Prefix();
        giga = prefix = new Prefix();
        mega = prefix16 = new Prefix();
        kilo = prefix12 = new Prefix();
        hecto = prefix4 = new Prefix();
        deca = prefix15 = new Prefix();
        one = prefix8 = new Prefix();
        deci = prefix11 = new Prefix();
        centi = prefix5 = new Prefix();
        milli = prefix2 = new Prefix();
        micro = prefix19 = new Prefix();
        nano = prefix17 = new Prefix();
        pico = prefix6 = new Prefix();
        femto = prefix3 = new Prefix();
        atto = prefix18 = new Prefix();
        zepto = prefix20 = new Prefix();
        yocto = prefix10 = new Prefix();
        $VALUES = new Prefix[]{prefix13, prefix14, prefix21, prefix7, prefix9, prefix, prefix16, prefix12, prefix4, prefix15, prefix8, prefix11, prefix5, prefix2, prefix19, prefix17, prefix6, prefix3, prefix18, prefix20, prefix10};
    }

    public static Prefix valueOf(String string) {
        return (Prefix)Enum.valueOf(Prefix.class, (String)string);
    }

    public static Prefix[] values() {
        return (Prefix[])$VALUES.clone();
    }
}

