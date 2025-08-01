/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.out;

public final class ZoomOutTypeEnum
extends Enum<ZoomOutTypeEnum> {
    private static final /* synthetic */ ZoomOutTypeEnum[] $VALUES;
    public static final /* enum */ ZoomOutTypeEnum BigView;
    public static final /* enum */ ZoomOutTypeEnum FloatBall;
    public static final /* enum */ ZoomOutTypeEnum MediumView;
    public static final /* enum */ ZoomOutTypeEnum SmallView;
    private int index;

    static {
        ZoomOutTypeEnum zoomOutTypeEnum;
        ZoomOutTypeEnum zoomOutTypeEnum2;
        ZoomOutTypeEnum zoomOutTypeEnum3;
        ZoomOutTypeEnum zoomOutTypeEnum4;
        FloatBall = zoomOutTypeEnum3 = new ZoomOutTypeEnum(1);
        BigView = zoomOutTypeEnum = new ZoomOutTypeEnum(4);
        MediumView = zoomOutTypeEnum2 = new ZoomOutTypeEnum(3);
        SmallView = zoomOutTypeEnum4 = new ZoomOutTypeEnum(2);
        $VALUES = new ZoomOutTypeEnum[]{zoomOutTypeEnum3, zoomOutTypeEnum, zoomOutTypeEnum2, zoomOutTypeEnum4};
    }

    private ZoomOutTypeEnum(int n3) {
        this.index = n3;
    }

    public static ZoomOutTypeEnum valueOf(String string) {
        return (ZoomOutTypeEnum)Enum.valueOf(ZoomOutTypeEnum.class, (String)string);
    }

    public static ZoomOutTypeEnum[] values() {
        return (ZoomOutTypeEnum[])$VALUES.clone();
    }

    public final int getIndex() {
        return this.index;
    }
}

