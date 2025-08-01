/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.splunk.mint.ActionTimer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.splunk.mint;

import com.splunk.mint.ActionTimer;
import com.splunk.mint.Utils;
import java.util.concurrent.ConcurrentHashMap;

class TimerManager {
    private static TimerManager instance;
    ConcurrentHashMap<String, Timer> timers = new ConcurrentHashMap();

    protected TimerManager() {
    }

    public static TimerManager getInstance() {
        if (instance == null) {
            instance = new TimerManager();
        }
        return instance;
    }

    public String timerStart(String string2) {
        Timer timer = new Timer(string2);
        String string3 = Utils.getRandomSessionNumber();
        this.timers.put((Object)string3, (Object)timer);
        return string3;
    }

    public void timerStop(String string2) {
        Timer timer = (Timer)this.timers.get((Object)string2);
        if (timer == null) {
            return;
        }
        timer.stop();
        ActionTimer.createTimer((String)timer.getName(), (long)timer.getElapsedTime()).save();
    }

    class Timer {
        long elapsedTime = -1L;
        final String name;
        long startTime = System.nanoTime();

        public Timer(String string2) {
            this.name = string2;
        }

        public long getElapsedTime() {
            return this.elapsedTime;
        }

        public String getName() {
            return this.name;
        }

        public void stop() {
            this.elapsedTime = System.nanoTime() - this.startTime;
        }
    }

}

