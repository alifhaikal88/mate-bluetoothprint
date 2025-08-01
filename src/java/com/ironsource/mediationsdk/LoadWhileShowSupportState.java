/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.ironsource.mediationsdk;

public final class LoadWhileShowSupportState
extends Enum<LoadWhileShowSupportState> {
    public static final /* enum */ LoadWhileShowSupportState LOAD_WHILE_SHOW_BY_INSTANCE;
    public static final /* enum */ LoadWhileShowSupportState LOAD_WHILE_SHOW_BY_NETWORK;
    public static final /* enum */ LoadWhileShowSupportState NONE;
    private static final /* synthetic */ LoadWhileShowSupportState[] a;

    static {
        LoadWhileShowSupportState loadWhileShowSupportState;
        LoadWhileShowSupportState loadWhileShowSupportState2;
        LoadWhileShowSupportState loadWhileShowSupportState3;
        NONE = loadWhileShowSupportState2 = new LoadWhileShowSupportState();
        LOAD_WHILE_SHOW_BY_INSTANCE = loadWhileShowSupportState = new LoadWhileShowSupportState();
        LOAD_WHILE_SHOW_BY_NETWORK = loadWhileShowSupportState3 = new LoadWhileShowSupportState();
        a = new LoadWhileShowSupportState[]{loadWhileShowSupportState2, loadWhileShowSupportState, loadWhileShowSupportState3};
    }

    public static LoadWhileShowSupportState valueOf(String string) {
        return (LoadWhileShowSupportState)Enum.valueOf(LoadWhileShowSupportState.class, (String)string);
    }

    public static LoadWhileShowSupportState[] values() {
        return (LoadWhileShowSupportState[])a.clone();
    }
}

