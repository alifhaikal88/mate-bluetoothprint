/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Looper
 *  java.lang.Class
 *  java.lang.Error
 *  java.lang.Object
 *  java.lang.StackTraceElement
 *  java.lang.String
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.Comparator
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.TreeMap
 */
package com.github.anrwatchdog;

import android.os.Looper;
import com.github.anrwatchdog.ANRError$$;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class ANRError
extends Error {
    private static final long serialVersionUID = 1L;

    private ANRError($$_Thread _Thread2) {
        super("Application Not Responding", (Throwable)_Thread2);
    }

    static ANRError New(String string2, boolean bl) {
        final Thread thread = Looper.getMainLooper().getThread();
        TreeMap treeMap = new TreeMap((Comparator)new Comparator<Thread>(){

            public int compare(Thread thread4, Thread thread2) {
                if (thread4 == thread2) {
                    return 0;
                }
                Thread thread3 = thread;
                if (thread4 == thread3) {
                    return 1;
                }
                if (thread2 == thread3) {
                    return -1;
                }
                return thread2.getName().compareTo(thread4.getName());
            }
        });
        for (Map.Entry entry : Thread.getAllStackTraces().entrySet()) {
            if (entry.getKey() != thread && (!((Thread)entry.getKey()).getName().startsWith(string2) || !bl && ((StackTraceElement[])entry.getValue()).length <= 0)) continue;
            treeMap.put(entry.getKey(), entry.getValue());
        }
        Iterator iterator = treeMap.entrySet().iterator();
        $$_Thread _Thread2 = null;
        while (iterator.hasNext()) {
            Map.Entry entry = (Map.Entry)iterator.next();
            ANRError$$ aNRError$$ = new ANRError$$(((Thread)entry.getKey()).getName(), (StackTraceElement[])entry.getValue(), null);
            aNRError$$.getClass();
            _Thread2 = new $$_Thread(aNRError$$, _Thread2, null);
        }
        return new ANRError(_Thread2);
    }

    static ANRError NewMainOnly() {
        Thread thread = Looper.getMainLooper().getThread();
        StackTraceElement[] arrstackTraceElement = thread.getStackTrace();
        ANRError$$ aNRError$$ = new ANRError$$(thread.getName(), arrstackTraceElement, null);
        aNRError$$.getClass();
        return new ANRError(new $$_Thread(aNRError$$, null, null));
    }

    public Throwable fillInStackTrace() {
        this.setStackTrace(new StackTraceElement[0]);
        return this;
    }

}

