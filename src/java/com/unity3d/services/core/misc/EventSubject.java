/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.timer.IIntervalTimerFactory
 *  java.lang.Integer
 *  java.lang.Object
 *  java.util.Queue
 *  java.util.concurrent.Executors
 *  java.util.concurrent.ScheduledExecutorService
 */
package com.unity3d.services.core.misc;

import com.unity3d.services.core.misc.IEventListener;
import com.unity3d.services.core.timer.IIntervalTimer;
import com.unity3d.services.core.timer.IIntervalTimerFactory;
import com.unity3d.services.core.timer.IIntervalTimerListener;
import java.util.Queue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public class EventSubject<T> {
    private IEventListener<T> _eventListener;
    Queue<T> _eventQueue;
    IIntervalTimer _intervalTimer;

    public EventSubject(Queue<T> queue, Integer n2, IIntervalTimerFactory iIntervalTimerFactory) {
        this._eventQueue = queue;
        this._intervalTimer = iIntervalTimerFactory.createTimer(n2, Integer.valueOf((int)queue.size()), new IIntervalTimerListener(){

            @Override
            public void onNextIntervalTriggered() {
                EventSubject.this.sendNextEvent();
            }
        });
    }

    private void killTimer() {
        IIntervalTimer iIntervalTimer = this._intervalTimer;
        if (iIntervalTimer != null) {
            iIntervalTimer.kill();
            this._intervalTimer = null;
        }
    }

    private void startTimer() {
        IIntervalTimer iIntervalTimer = this._intervalTimer;
        if (iIntervalTimer != null) {
            iIntervalTimer.start(Executors.newSingleThreadScheduledExecutor());
        }
    }

    public boolean eventQueueIsEmpty() {
        return this._eventQueue.isEmpty();
    }

    public void sendNextEvent() {
        IEventListener<Object> iEventListener = this._eventListener;
        if (iEventListener != null) {
            iEventListener.onNextEvent(this._eventQueue.remove());
        }
        if (this._eventQueue.size() <= 0) {
            this.unsubscribe();
        }
    }

    public void subscribe(IEventListener<T> iEventListener) {
        Queue<T> queue = this._eventQueue;
        if (queue != null && queue.size() > 0 && this._intervalTimer != null) {
            if (iEventListener == null) {
                return;
            }
            this._eventListener = iEventListener;
            this.startTimer();
        }
    }

    public void unsubscribe() {
        this.killTimer();
        this._eventListener = null;
    }

}

