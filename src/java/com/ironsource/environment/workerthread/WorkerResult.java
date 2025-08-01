/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Object
 *  java.util.concurrent.Callable
 */
package com.ironsource.environment.workerthread;

import java.util.concurrent.Callable;

public abstract class WorkerResult<T> {
    private WorkerResult() {
    }

    /* synthetic */ WorkerResult(byte by) {
        this();
    }

    public static final class Canceled<T>
    extends WorkerResult<T> {
        public Callable<T> callable;

        public Canceled(Callable<T> callable) {
            super((byte)0);
            this.callable = callable;
        }
    }

    public static final class Completed<T>
    extends WorkerResult<T> {
        public T data;

        public Completed(T t2) {
            super((byte)0);
            this.data = t2;
        }
    }

    public static final class Failed<T>
    extends WorkerResult<T> {
        public Callable<T> callable;
        public Exception exception;

        public Failed(Callable<T> callable, Exception exception) {
            super((byte)0);
            this.callable = callable;
            this.exception = exception;
        }
    }

}

