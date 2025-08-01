/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.dycreator.listener.action;

public final class EAction
extends Enum<EAction> {
    public static final /* enum */ EAction ACTIVITY;
    public static final /* enum */ EAction CLOSE;
    public static final /* enum */ EAction DEEPLINK;
    public static final /* enum */ EAction DOWNLOAD;
    public static final /* enum */ EAction FEEDBACK;
    public static final /* enum */ EAction INSTALL;
    public static final /* enum */ EAction NOTICE;
    public static final /* enum */ EAction PERMISSION_INFO;
    public static final /* enum */ EAction PRIVATE_ADDRESS;
    private static final /* synthetic */ EAction[] a;

    static {
        EAction eAction;
        EAction eAction2;
        EAction eAction3;
        EAction eAction4;
        EAction eAction5;
        EAction eAction6;
        EAction eAction7;
        EAction eAction8;
        EAction eAction9;
        DOWNLOAD = eAction8 = new EAction();
        DEEPLINK = eAction6 = new EAction();
        INSTALL = eAction9 = new EAction();
        CLOSE = eAction3 = new EAction();
        ACTIVITY = eAction2 = new EAction();
        FEEDBACK = eAction7 = new EAction();
        NOTICE = eAction5 = new EAction();
        PERMISSION_INFO = eAction = new EAction();
        PRIVATE_ADDRESS = eAction4 = new EAction();
        a = new EAction[]{eAction8, eAction6, eAction9, eAction3, eAction2, eAction7, eAction5, eAction, eAction4};
    }

    public static EAction valueOf(String string) {
        return (EAction)Enum.valueOf(EAction.class, (String)string);
    }

    public static EAction[] values() {
        return (EAction[])a.clone();
    }
}

