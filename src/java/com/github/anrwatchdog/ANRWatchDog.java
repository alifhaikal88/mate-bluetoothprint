/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Debug
 *  android.os.Handler
 *  android.os.Looper
 *  android.util.Log
 *  com.github.anrwatchdog.ANRWatchDog$1
 *  com.github.anrwatchdog.ANRWatchDog$2
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 */
package com.github.anrwatchdog;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.github.anrwatchdog.ANRError;
import com.github.anrwatchdog.ANRWatchDog;

public class ANRWatchDog
extends Thread {
    private static final ANRListener DEFAULT_ANR_LISTENER = new 1();
    private static final int DEFAULT_ANR_TIMEOUT = 5000;
    private static final InterruptionListener DEFAULT_INTERRUPTION_LISTENER = new 2();
    private ANRListener _anrListener = DEFAULT_ANR_LISTENER;
    private boolean _ignoreDebugger = false;
    private InterruptionListener _interruptionListener = DEFAULT_INTERRUPTION_LISTENER;
    private boolean _logThreadsWithoutStackTrace = false;
    private String _namePrefix = "";
    private volatile int _tick = 0;
    private final Runnable _ticker = new Runnable(){

        public void run() {
            ANRWatchDog aNRWatchDog = ANRWatchDog.this;
            aNRWatchDog._tick = (1 + aNRWatchDog._tick) % Integer.MAX_VALUE;
        }
    };
    private final int _timeoutInterval;
    private final Handler _uiHandler = new Handler(Looper.getMainLooper());

    public ANRWatchDog() {
        this(5000);
    }

    public ANRWatchDog(int n2) {
        this._timeoutInterval = n2;
    }

    public void run() {
        this.setName("|ANR-WatchDog|");
        int n2 = -1;
        while (!this.isInterrupted()) {
            int n3 = this._tick;
            this._uiHandler.post(this._ticker);
            try {
                Thread.sleep((long)this._timeoutInterval);
                if (this._tick != n3) continue;
            }
            catch (InterruptedException interruptedException) {
                this._interruptionListener.onInterrupted(interruptedException);
                break;
            }
            if (!this._ignoreDebugger && Debug.isDebuggerConnected()) {
                if (this._tick != n2) {
                    Log.w((String)"ANRWatchdog", (String)"An ANR was detected but ignored because the debugger is connected (you can prevent this with setIgnoreDebugger(true))");
                }
                n2 = this._tick;
                continue;
            }
            String string2 = this._namePrefix;
            ANRError aNRError = string2 != null ? ANRError.New(string2, this._logThreadsWithoutStackTrace) : ANRError.NewMainOnly();
            this._anrListener.onAppNotResponding(aNRError);
            return;
        }
    }

    public ANRWatchDog setANRListener(ANRListener aNRListener) {
        if (aNRListener == null) {
            this._anrListener = DEFAULT_ANR_LISTENER;
            return this;
        }
        this._anrListener = aNRListener;
        return this;
    }

    public ANRWatchDog setIgnoreDebugger(boolean bl) {
        this._ignoreDebugger = bl;
        return this;
    }

    public ANRWatchDog setInterruptionListener(InterruptionListener interruptionListener) {
        if (interruptionListener == null) {
            this._interruptionListener = DEFAULT_INTERRUPTION_LISTENER;
            return this;
        }
        this._interruptionListener = interruptionListener;
        return this;
    }

    public ANRWatchDog setLogThreadsWithoutStackTrace(boolean bl) {
        this._logThreadsWithoutStackTrace = bl;
        return this;
    }

    public ANRWatchDog setReportMainThreadOnly() {
        this._namePrefix = null;
        return this;
    }

    public ANRWatchDog setReportThreadNamePrefix(String string2) {
        if (string2 == null) {
            string2 = "";
        }
        this._namePrefix = string2;
        return this;
    }

    public static interface ANRListener {
        public void onAppNotResponding(ANRError var1);
    }

    public static interface InterruptionListener {
        public void onInterrupted(InterruptedException var1);
    }

}

