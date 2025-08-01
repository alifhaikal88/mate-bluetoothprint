/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.environment.workerthread.WorkerManager
 *  com.ironsource.environment.workerthread.WorkerManager$WorkEndedListener
 *  com.ironsource.environment.workerthread.WorkerResult
 *  com.ironsource.environment.workerthread.WorkerResult$Canceled
 *  com.ironsource.environment.workerthread.WorkerResult$Completed
 *  com.ironsource.environment.workerthread.WorkerResult$Failed
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.utils.j
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.Callable
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.TimeUnit
 */
package com.ironsource.mediationsdk.bidding;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.environment.workerthread.WorkerManager;
import com.ironsource.environment.workerthread.WorkerResult;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class d {
    static /* synthetic */ void a(d d2, List list, List list2, long l2) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("tokens received=");
        stringBuilder.append(list.size());
        stringBuilder.append(", reached timeout=");
        stringBuilder.append(list2.size());
        stringBuilder.append(", total duration=");
        stringBuilder.append(l2);
        stringBuilder.append(" millis");
        ironLog.verbose(stringBuilder.toString());
        for (j j2 : list) {
            StringBuilder stringBuilder2;
            IronLog ironLog2;
            String string2;
            if (j2.c() != null) {
                ironLog2 = IronLog.INTERNAL;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(j2.b());
                stringBuilder2.append(" - success (");
                stringBuilder2.append(j2.d());
                string2 = " millis)";
            } else {
                ironLog2 = IronLog.INTERNAL;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(j2.b());
                stringBuilder2.append(" - failed (");
                stringBuilder2.append(j2.d());
                stringBuilder2.append(" millis) error: ");
                string2 = j2.e();
            }
            stringBuilder2.append(string2);
            ironLog2.verbose(stringBuilder2.toString());
        }
        for (String string3 : list2) {
            IronLog ironLog3 = IronLog.INTERNAL;
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(string3);
            stringBuilder3.append(" reached timeout");
            ironLog3.verbose(stringBuilder3.toString());
        }
    }

    public final void a(List<com.ironsource.mediationsdk.bidding.a> list, a a2, long l2, TimeUnit timeUnit) {
        try {
            if (list.isEmpty()) {
                IronLog.INTERNAL.verbose("BiddingDataCallable list is empty");
                return;
            }
            WorkerManager workerManager = new WorkerManager((ExecutorService)IronSourceThreadManager.INSTANCE.getThreadPoolExecutor());
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                workerManager.addCallable((Callable)((com.ironsource.mediationsdk.bidding.a)iterator.next()));
            }
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("instances=");
            stringBuilder.append(list.size());
            stringBuilder.append(", timeout=");
            stringBuilder.append(l2);
            stringBuilder.append(" millis");
            ironLog.verbose(stringBuilder.toString());
            workerManager.startWork((WorkerManager.WorkEndedListener)new WorkerManager.WorkEndedListener<j>(this, a2){
                private /* synthetic */ a a;
                private /* synthetic */ d b;
                {
                    this.b = d2;
                    this.a = a2;
                }

                public final void onWorkCompleted(List<WorkerResult<j>> list, long l2) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (WorkerResult workerResult : list) {
                        if (workerResult instanceof WorkerResult.Completed) {
                            arrayList2.add((Object)((j)((WorkerResult.Completed)workerResult).data));
                            continue;
                        }
                        if (workerResult instanceof WorkerResult.Canceled) {
                            arrayList.add((Object)((com.ironsource.mediationsdk.bidding.a)((WorkerResult.Canceled)workerResult).callable).b);
                            continue;
                        }
                        if (!(workerResult instanceof WorkerResult.Failed)) continue;
                        WorkerResult.Failed failed = (WorkerResult.Failed)workerResult;
                        com.ironsource.mediationsdk.bidding.a a2 = (com.ironsource.mediationsdk.bidding.a)failed.callable;
                        j j2 = new j(a2.a, a2.b, null, 0L, failed.exception.getMessage());
                        arrayList2.add((Object)j2);
                    }
                    d.a(this.b, (List)arrayList2, (List)arrayList, l2);
                    this.a.a((List<j>)arrayList2, l2, (List<String>)arrayList);
                }

                public final void onWorkFailed(String string2) {
                    StringBuilder stringBuilder = new StringBuilder("failed to collect bidding data, error= ");
                    stringBuilder.append(string2);
                    String string3 = stringBuilder.toString();
                    IronLog.INTERNAL.verbose(string3);
                    this.a.a(string3);
                }
            }, l2, timeUnit);
            return;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder("Exception - failed to collect bidding data, error= ");
            stringBuilder.append(throwable.getMessage());
            String string2 = stringBuilder.toString();
            IronLog.INTERNAL.error(string2);
            a2.a(string2);
            return;
        }
    }

    public static interface a {
        public void a(String var1);

        public void a(List<j> var1, long var2, List<String> var4);
    }

}

