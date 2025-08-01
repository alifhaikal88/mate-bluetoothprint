/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Looper
 *  android.os.Message
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.os.Looper;
import android.os.Message;

public interface HandlerWrapper {
    public Looper getLooper();

    public Message obtainMessage(int var1);

    public Message obtainMessage(int var1, int var2, int var3);

    public Message obtainMessage(int var1, int var2, int var3, Object var4);

    public Message obtainMessage(int var1, Object var2);

    public boolean post(Runnable var1);

    public boolean postDelayed(Runnable var1, long var2);

    public void removeCallbacksAndMessages(Object var1);

    public void removeMessages(int var1);

    public boolean sendEmptyMessage(int var1);

    public boolean sendEmptyMessageAtTime(int var1, long var2);
}

