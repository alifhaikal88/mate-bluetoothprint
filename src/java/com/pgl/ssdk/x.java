/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.LinkedBlockingQueue
 */
package com.pgl.ssdk;

import com.pgl.ssdk.w;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class x {
    private BlockingQueue a = new LinkedBlockingQueue();

    private x(int n2) {
    }

    public static x a(int n2) {
        return new x(n2);
    }

    public w a() {
        return (w)this.a.poll();
    }
}

