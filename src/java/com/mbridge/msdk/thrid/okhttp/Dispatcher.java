/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.thrid.okhttp.RealCall
 *  com.mbridge.msdk.thrid.okhttp.RealCall$AsyncCall
 *  com.mbridge.msdk.thrid.okhttp.internal.Util
 *  java.lang.AssertionError
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayDeque
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Deque
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.SynchronousQueue
 *  java.util.concurrent.ThreadFactory
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.TimeUnit
 *  javax.annotation.Nullable
 */
package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.Call;
import com.mbridge.msdk.thrid.okhttp.RealCall;
import com.mbridge.msdk.thrid.okhttp.internal.Util;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

public final class Dispatcher {
    static final /* synthetic */ boolean $assertionsDisabled;
    @Nullable
    private ExecutorService executorService;
    @Nullable
    private Runnable idleCallback;
    private int maxRequests = 64;
    private int maxRequestsPerHost = 5;
    private final Deque<RealCall.AsyncCall> readyAsyncCalls = new ArrayDeque();
    private final Deque<RealCall.AsyncCall> runningAsyncCalls = new ArrayDeque();
    private final Deque<RealCall> runningSyncCalls = new ArrayDeque();

    public Dispatcher() {
    }

    public Dispatcher(ExecutorService executorService) {
        this.executorService = executorService;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private <T> void finished(Deque<T> deque, T t2) {
        Dispatcher dispatcher = this;
        // MONITORENTER : dispatcher
        if (!deque.remove(t2)) throw new AssertionError((Object)"Call wasn't in-flight!");
        Runnable runnable = this.idleCallback;
        // MONITOREXIT : dispatcher
        if (this.promoteAndExecute()) return;
        if (runnable == null) return;
        runnable.run();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private boolean promoteAndExecute() {
        ArrayList arrayList;
        boolean bl;
        int n2;
        block7 : {
            arrayList = new ArrayList();
            Dispatcher dispatcher = this;
            // MONITORENTER : dispatcher
            Iterator iterator = this.readyAsyncCalls.iterator();
            while (iterator.hasNext()) {
                RealCall.AsyncCall asyncCall = (RealCall.AsyncCall)iterator.next();
                if (this.runningAsyncCalls.size() >= this.maxRequests) break;
                if (this.runningCallsForHost(asyncCall) >= this.maxRequestsPerHost) continue;
                iterator.remove();
                arrayList.add((Object)asyncCall);
                this.runningAsyncCalls.add((Object)asyncCall);
            }
            int n3 = this.runningCallsCount();
            n2 = 0;
            if (n3 > 0) {
                bl = true;
                // MONITOREXIT : dispatcher
                break block7;
            }
            bl = false;
        }
        int n4 = arrayList.size();
        while (n2 < n4) {
            ((RealCall.AsyncCall)arrayList.get(n2)).executeOn(this.executorService());
            ++n2;
        }
        return bl;
        {
            catch (Throwable throwable) {}
            {
                // MONITOREXIT : dispatcher
                throw throwable;
            }
        }
    }

    private int runningCallsForHost(RealCall.AsyncCall asyncCall) {
        Iterator iterator = this.runningAsyncCalls.iterator();
        int n2 = 0;
        while (iterator.hasNext()) {
            RealCall.AsyncCall asyncCall2 = (RealCall.AsyncCall)iterator.next();
            if (asyncCall2.get().forWebSocket || !asyncCall2.host().equals((Object)asyncCall.host())) continue;
            ++n2;
        }
        return n2;
    }

    public void cancelAll() {
        Dispatcher dispatcher = this;
        synchronized (dispatcher) {
            try {
                Iterator iterator = this.readyAsyncCalls.iterator();
                while (iterator.hasNext()) {
                    ((RealCall.AsyncCall)iterator.next()).get().cancel();
                }
                Iterator iterator2 = this.runningAsyncCalls.iterator();
                while (iterator2.hasNext()) {
                    ((RealCall.AsyncCall)iterator2.next()).get().cancel();
                }
                Iterator iterator3 = this.runningSyncCalls.iterator();
                while (iterator3.hasNext()) {
                    ((RealCall)iterator3.next()).cancel();
                }
                return;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void enqueue(RealCall.AsyncCall asyncCall) {
        Dispatcher dispatcher = this;
        synchronized (dispatcher) {
            this.readyAsyncCalls.add((Object)asyncCall);
        }
        this.promoteAndExecute();
    }

    void executed(RealCall realCall) {
        Dispatcher dispatcher = this;
        synchronized (dispatcher) {
            this.runningSyncCalls.add((Object)realCall);
            return;
        }
    }

    public ExecutorService executorService() {
        Dispatcher dispatcher = this;
        synchronized (dispatcher) {
            if (this.executorService == null) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, (BlockingQueue)new SynchronousQueue(), Util.threadFactory((String)"OkHttp Dispatcher", (boolean)false));
                this.executorService = threadPoolExecutor;
            }
            ExecutorService executorService = this.executorService;
            return executorService;
        }
    }

    void finished(RealCall.AsyncCall asyncCall) {
        this.finished((Deque<T>)this.runningAsyncCalls, (T)asyncCall);
    }

    void finished(RealCall realCall) {
        this.finished((Deque<T>)this.runningSyncCalls, (T)realCall);
    }

    public int getMaxRequests() {
        Dispatcher dispatcher = this;
        synchronized (dispatcher) {
            int n2 = this.maxRequests;
            return n2;
        }
    }

    public int getMaxRequestsPerHost() {
        Dispatcher dispatcher = this;
        synchronized (dispatcher) {
            int n2 = this.maxRequestsPerHost;
            return n2;
        }
    }

    public List<Call> queuedCalls() {
        Dispatcher dispatcher = this;
        synchronized (dispatcher) {
            try {
                ArrayList arrayList = new ArrayList();
                Iterator iterator = this.readyAsyncCalls.iterator();
                while (iterator.hasNext()) {
                    arrayList.add((Object)((RealCall.AsyncCall)iterator.next()).get());
                }
                List list = Collections.unmodifiableList((List)arrayList);
                return list;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
        }
    }

    public int queuedCallsCount() {
        Dispatcher dispatcher = this;
        synchronized (dispatcher) {
            int n2 = this.readyAsyncCalls.size();
            return n2;
        }
    }

    public List<Call> runningCalls() {
        Dispatcher dispatcher = this;
        synchronized (dispatcher) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.runningSyncCalls);
                Iterator iterator = this.runningAsyncCalls.iterator();
                while (iterator.hasNext()) {
                    arrayList.add((Object)((RealCall.AsyncCall)iterator.next()).get());
                }
                List list = Collections.unmodifiableList((List)arrayList);
                return list;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
        }
    }

    public int runningCallsCount() {
        Dispatcher dispatcher = this;
        synchronized (dispatcher) {
            int n2 = this.runningAsyncCalls.size();
            int n3 = this.runningSyncCalls.size();
            int n4 = n2 + n3;
            return n4;
        }
    }

    public void setIdleCallback(@Nullable Runnable runnable) {
        Dispatcher dispatcher = this;
        synchronized (dispatcher) {
            this.idleCallback = runnable;
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void setMaxRequests(int n2) {
        if (n2 >= 1) {
            Dispatcher dispatcher = this;
            synchronized (dispatcher) {
                this.maxRequests = n2;
            }
            this.promoteAndExecute();
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("max < 1: ");
        stringBuilder.append(n2);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void setMaxRequestsPerHost(int n2) {
        if (n2 >= 1) {
            Dispatcher dispatcher = this;
            synchronized (dispatcher) {
                this.maxRequestsPerHost = n2;
            }
            this.promoteAndExecute();
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("max < 1: ");
        stringBuilder.append(n2);
        throw new IllegalArgumentException(stringBuilder.toString());
    }
}

