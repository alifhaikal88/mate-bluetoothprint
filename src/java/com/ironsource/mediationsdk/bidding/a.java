/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.bidding.BiddingDataCallback
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.utils.d
 *  com.ironsource.mediationsdk.utils.j
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 *  java.util.concurrent.ArrayBlockingQueue
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.Callable
 */
package com.ironsource.mediationsdk.bidding;

import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.bidding.b;
import com.ironsource.mediationsdk.bidding.c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.d;
import com.ironsource.mediationsdk.utils.j;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;

public final class a
implements Callable<j> {
    final int a;
    final String b;
    private final AdData c;
    private final c d;
    private final b e;
    private final NetworkSettings f;

    public a(int n2, String string2, AdData adData, c c2, b b2, NetworkSettings networkSettings) {
        this.a = n2;
        this.b = string2;
        this.c = adData;
        this.d = c2;
        this.e = b2;
        this.f = networkSettings;
    }

    private j a() {
        d d2 = new d();
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.b);
        stringBuilder.append(" fetching bidding data");
        ironLog.verbose(stringBuilder.toString());
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(1);
        BiddingDataCallback biddingDataCallback = new BiddingDataCallback(this, d2, (BlockingQueue)arrayBlockingQueue){
            private /* synthetic */ d a;
            private /* synthetic */ BlockingQueue b;
            private /* synthetic */ a c;
            {
                this.c = a2;
                this.a = d2;
                this.b = blockingQueue;
            }

            public final void onFailure(String string2) {
                j j2 = new j(this.c.a, this.c.b, null, d.a((d)this.a), string2);
                this.b.add((Object)j2);
            }

            public final void onSuccess(Map<String, Object> map) {
                j j2 = new j(this.c.a, this.c.b, map, d.a((d)this.a), null);
                this.b.add((Object)j2);
            }
        };
        try {
            this.d.a(this.c, biddingDataCallback);
        }
        catch (Exception exception) {
            IronLog.INTERNAL.error(exception.getMessage());
            exception.printStackTrace();
        }
        b b2 = this.e;
        if (b2 != null) {
            b2.b(this.f);
        }
        return (j)arrayBlockingQueue.take();
    }

    public final /* synthetic */ Object call() {
        return this.a();
    }

}

