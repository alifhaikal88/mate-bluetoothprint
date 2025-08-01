/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.dycreator.bus;

public final class ThreadMode
extends Enum<ThreadMode> {
    public static final /* enum */ ThreadMode Async;
    public static final /* enum */ ThreadMode BackgroundThread;
    public static final /* enum */ ThreadMode MainThread;
    public static final /* enum */ ThreadMode PostThread;
    private static final /* synthetic */ ThreadMode[] a;

    static {
        ThreadMode threadMode;
        ThreadMode threadMode2;
        ThreadMode threadMode3;
        ThreadMode threadMode4;
        PostThread = threadMode4 = new ThreadMode();
        MainThread = threadMode3 = new ThreadMode();
        BackgroundThread = threadMode2 = new ThreadMode();
        Async = threadMode = new ThreadMode();
        a = new ThreadMode[]{threadMode4, threadMode3, threadMode2, threadMode};
    }

    public static ThreadMode valueOf(String string) {
        return (ThreadMode)Enum.valueOf(ThreadMode.class, (String)string);
    }

    public static ThreadMode[] values() {
        return (ThreadMode[])a.clone();
    }
}

