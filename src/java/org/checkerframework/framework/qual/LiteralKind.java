/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.List
 */
package org.checkerframework.framework.qual;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public final class LiteralKind
extends Enum<LiteralKind> {
    private static final /* synthetic */ LiteralKind[] $VALUES;
    public static final /* enum */ LiteralKind ALL;
    public static final /* enum */ LiteralKind BOOLEAN;
    public static final /* enum */ LiteralKind CHAR;
    public static final /* enum */ LiteralKind DOUBLE;
    public static final /* enum */ LiteralKind FLOAT;
    public static final /* enum */ LiteralKind INT;
    public static final /* enum */ LiteralKind LONG;
    public static final /* enum */ LiteralKind NULL;
    public static final /* enum */ LiteralKind PRIMITIVE;
    public static final /* enum */ LiteralKind STRING;

    static {
        LiteralKind literalKind;
        LiteralKind literalKind2;
        LiteralKind literalKind3;
        LiteralKind literalKind4;
        LiteralKind literalKind5;
        LiteralKind literalKind6;
        LiteralKind literalKind7;
        LiteralKind literalKind8;
        LiteralKind literalKind9;
        LiteralKind literalKind10;
        NULL = literalKind6 = new LiteralKind();
        INT = literalKind8 = new LiteralKind();
        LONG = literalKind7 = new LiteralKind();
        FLOAT = literalKind3 = new LiteralKind();
        DOUBLE = literalKind10 = new LiteralKind();
        BOOLEAN = literalKind4 = new LiteralKind();
        CHAR = literalKind5 = new LiteralKind();
        STRING = literalKind = new LiteralKind();
        ALL = literalKind2 = new LiteralKind();
        PRIMITIVE = literalKind9 = new LiteralKind();
        $VALUES = new LiteralKind[]{literalKind6, literalKind8, literalKind7, literalKind3, literalKind10, literalKind4, literalKind5, literalKind, literalKind2, literalKind9};
    }

    public static List<LiteralKind> allLiteralKinds() {
        ArrayList arrayList = new ArrayList((Collection)Arrays.asList((Object[])LiteralKind.values()));
        arrayList.remove((Object)ALL);
        arrayList.remove((Object)PRIMITIVE);
        return arrayList;
    }

    public static List<LiteralKind> primitiveLiteralKinds() {
        LiteralKind[] arrliteralKind = new LiteralKind[]{INT, LONG, FLOAT, DOUBLE, BOOLEAN, CHAR};
        return Arrays.asList((Object[])arrliteralKind);
    }

    public static LiteralKind valueOf(String string2) {
        return (LiteralKind)Enum.valueOf(LiteralKind.class, (String)string2);
    }

    public static LiteralKind[] values() {
        return (LiteralKind[])$VALUES.clone();
    }
}

