/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.apm.insight;

public final class CrashType
extends Enum<CrashType> {
    private static final /* synthetic */ CrashType[] $VALUES;
    public static final /* enum */ CrashType ALL;
    public static final /* enum */ CrashType ANR;
    public static final /* enum */ CrashType ASAN;
    public static final /* enum */ CrashType BLOCK;
    public static final /* enum */ CrashType CUSTOM_JAVA;
    public static final /* enum */ CrashType DART;
    public static final /* enum */ CrashType ENSURE;
    public static final /* enum */ CrashType JAVA;
    public static final /* enum */ CrashType LAUNCH;
    public static final /* enum */ CrashType NATIVE;
    public static final /* enum */ CrashType OOM;
    public static final /* enum */ CrashType TSAN;
    private String mName;

    static {
        CrashType crashType;
        CrashType crashType2;
        CrashType crashType3;
        CrashType crashType4;
        CrashType crashType5;
        CrashType crashType6;
        CrashType crashType7;
        CrashType crashType8;
        CrashType crashType9;
        CrashType crashType10;
        CrashType crashType11;
        CrashType crashType12;
        LAUNCH = crashType4 = new CrashType("launch");
        JAVA = crashType5 = new CrashType("java");
        NATIVE = crashType3 = new CrashType("native");
        ASAN = crashType11 = new CrashType("asan");
        TSAN = crashType8 = new CrashType("tsan");
        ANR = crashType12 = new CrashType("anr");
        BLOCK = crashType6 = new CrashType("block");
        ENSURE = crashType9 = new CrashType("ensure");
        DART = crashType10 = new CrashType("dart");
        CUSTOM_JAVA = crashType2 = new CrashType("custom_java");
        OOM = crashType7 = new CrashType("oom");
        ALL = crashType = new CrashType("all");
        $VALUES = new CrashType[]{crashType4, crashType5, crashType3, crashType11, crashType8, crashType12, crashType6, crashType9, crashType10, crashType2, crashType7, crashType};
    }

    private CrashType(String string2) {
        this.mName = string2;
    }

    public static CrashType valueOf(String string) {
        return (CrashType)Enum.valueOf(CrashType.class, (String)string);
    }

    public static CrashType[] values() {
        return (CrashType[])$VALUES.clone();
    }

    public String getName() {
        return this.mName;
    }

    public String toString() {
        return this.getName();
    }
}

