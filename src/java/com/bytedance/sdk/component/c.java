/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.HandlerThread
 *  android.os.Looper
 *  android.os.Message
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.Iterator
 *  java.util.LinkedList
 */
package com.bytedance.sdk.component;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.Iterator;
import java.util.LinkedList;

public class c {
    private static final Object a = new Object();
    private static volatile Handler b;
    private static final LinkedList<Runnable> c;
    private static Object d;

    static {
        c = new LinkedList();
        d = new Object();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Runnable runnable, boolean bl) {
        Object object;
        Handler handler = c.b();
        Object object2 = object = a;
        synchronized (object2) {
            c.add((Object)runnable);
            if (bl) {
                handler.sendEmptyMessageDelayed(1, 100L);
            } else {
                handler.sendEmptyMessage(1);
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Handler b() {
        Object object;
        if (b != null) {
            return b;
        }
        Object object2 = object = a;
        synchronized (object2) {
            if (b != null) return b;
            HandlerThread handlerThread = new HandlerThread("queued-work-looper", -2);
            handlerThread.start();
            b = new a(handlerThread.getLooper());
            return b;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private static void c() {
        Object object;
        Object object2;
        Object object3 = object2 = d;
        // MONITORENTER : object3
        Object object4 = object = a;
        // MONITORENTER : object4
        LinkedList<Runnable> linkedList = c;
        LinkedList linkedList2 = (LinkedList)linkedList.clone();
        linkedList.clear();
        c.b().removeMessages(1);
        // MONITOREXIT : object4
        if (linkedList2.size() > 0) {
            Iterator iterator = linkedList2.iterator();
            while (iterator.hasNext()) {
                ((Runnable)iterator.next()).run();
            }
        }
        // MONITOREXIT : object3
        return;
    }

    private static class a
    extends Handler {
        a(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            if (message.what == 1) {
                c.c();
            }
        }
    }

}

