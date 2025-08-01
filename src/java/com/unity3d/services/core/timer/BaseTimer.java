/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.lifecycle.IAppActiveListener
 *  com.unity3d.services.core.lifecycle.LifecycleCache
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.NullPointerException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.concurrent.RejectedExecutionException
 *  java.util.concurrent.ScheduledExecutorService
 *  java.util.concurrent.ScheduledFuture
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.unity3d.services.core.timer;

import com.unity3d.services.core.lifecycle.CachedLifecycle;
import com.unity3d.services.core.lifecycle.IAppActiveListener;
import com.unity3d.services.core.lifecycle.LifecycleCache;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.timer.IBaseTimer;
import com.unity3d.services.core.timer.ITimerListener;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class BaseTimer
implements IBaseTimer {
    final Integer _delayMs = 1000;
    private final AtomicBoolean _hasPaused = new AtomicBoolean(false);
    private final AtomicBoolean _isRunning = new AtomicBoolean(false);
    private final LifecycleCache _lifecycleCache;
    Integer _remainingDurationMs;
    private ScheduledFuture<?> _task;
    private ITimerListener _timerListener;
    private ScheduledExecutorService _timerService;
    final Integer _totalDurationMs;

    public BaseTimer(Integer n2, ITimerListener iTimerListener) {
        this(n2, iTimerListener, CachedLifecycle.getLifecycleListener());
    }

    public BaseTimer(Integer n2, ITimerListener iTimerListener, LifecycleCache lifecycleCache) {
        this._totalDurationMs = n2;
        this._remainingDurationMs = n2;
        this._timerListener = iTimerListener;
        this._lifecycleCache = lifecycleCache;
        this.addLifecycleListener();
    }

    private void addLifecycleListener() {
        LifecycleCache lifecycleCache = this._lifecycleCache;
        if (lifecycleCache == null) {
            return;
        }
        lifecycleCache.addActiveListener(new IAppActiveListener(){

            public void onAppStateChanged(boolean bl) {
                if (bl) {
                    if (BaseTimer.this._hasPaused.get()) {
                        BaseTimer.this._hasPaused.getAndSet(false);
                        BaseTimer.this.resume();
                        return;
                    }
                } else if (BaseTimer.this.isRunning()) {
                    BaseTimer.this.pause();
                    BaseTimer.this._hasPaused.getAndSet(true);
                }
            }
        });
    }

    private void notifyListeners() {
        ITimerListener iTimerListener = this._timerListener;
        if (iTimerListener != null) {
            iTimerListener.onTimerFinished();
        }
    }

    private void schedule() {
        void var1_5;
        try {
            this._task = this._timerService.scheduleAtFixedRate(new Runnable(){

                public void run() {
                    BaseTimer baseTimer = BaseTimer.this;
                    baseTimer._remainingDurationMs = baseTimer._remainingDurationMs - BaseTimer.this._delayMs;
                    BaseTimer.this.onStep();
                }
            }, (long)this._delayMs.intValue(), (long)this._delayMs.intValue(), TimeUnit.MILLISECONDS);
            return;
        }
        catch (RejectedExecutionException rejectedExecutionException) {
        }
        catch (NullPointerException nullPointerException) {
        }
        catch (IllegalArgumentException illegalArgumentException) {
        }
        catch (IllegalStateException illegalStateException) {
            // empty catch block
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ERROR: IntervalTimer failed to start due to exception ");
        stringBuilder.append(var1_5.getLocalizedMessage());
        DeviceLog.debug(stringBuilder.toString());
    }

    public boolean isRunning() {
        return this._isRunning.get();
    }

    @Override
    public void kill() {
        this.stop();
        this._timerListener = null;
    }

    public void onStep() {
        if (this._remainingDurationMs <= 0) {
            this.notifyListeners();
            this.kill();
        }
    }

    @Override
    public boolean pause() {
        ScheduledFuture<?> scheduledFuture = this._task;
        boolean bl = true;
        if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
            this._task.cancel(bl);
            this._task = null;
        } else {
            bl = false;
        }
        this._isRunning.getAndSet(false);
        return bl;
    }

    public void restart(ScheduledExecutorService scheduledExecutorService) {
        ScheduledExecutorService scheduledExecutorService2 = this._timerService;
        if (scheduledExecutorService2 == null || scheduledExecutorService2.isShutdown()) {
            this._timerService = scheduledExecutorService;
        }
        this._remainingDurationMs = this._totalDurationMs;
        this.schedule();
        this._isRunning.getAndSet(true);
    }

    @Override
    public boolean resume() {
        boolean bl;
        ScheduledExecutorService scheduledExecutorService = this._timerService;
        if (scheduledExecutorService != null && !scheduledExecutorService.isShutdown()) {
            bl = true;
            this.schedule();
        } else {
            bl = false;
        }
        this._isRunning.getAndSet(bl);
        return bl;
    }

    @Override
    public void start(ScheduledExecutorService scheduledExecutorService) {
        if (this._isRunning.compareAndSet(false, true)) {
            this._timerService = scheduledExecutorService;
            this.schedule();
        }
    }

    @Override
    public void stop() {
        ScheduledExecutorService scheduledExecutorService = this._timerService;
        if (scheduledExecutorService != null && !scheduledExecutorService.isShutdown()) {
            this._timerService.shutdown();
            this._timerService = null;
        }
        this._isRunning.getAndSet(false);
    }

}

