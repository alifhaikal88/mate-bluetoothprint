/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.mbridge.msdk.foundation.download.core;

import com.mbridge.msdk.foundation.download.core.DefaultExecutorSupplier;
import com.mbridge.msdk.foundation.download.core.ExecutorSupplier;

public class ExecutorManager {
    private static ExecutorManager instance;
    private final ExecutorSupplier executorSupplier = new DefaultExecutorSupplier();

    private ExecutorManager() {
    }

    public static ExecutorManager getInstance() {
        return ClassHolder.EXECUTOR_MANAGER;
    }

    public static void shutDown() {
        if (instance != null) {
            instance = null;
        }
    }

    public ExecutorSupplier getExecutorSupplier() {
        return this.executorSupplier;
    }

    private static final class ClassHolder {
        private static final ExecutorManager EXECUTOR_MANAGER = new ExecutorManager();

        private ClassHolder() {
        }
    }

}

