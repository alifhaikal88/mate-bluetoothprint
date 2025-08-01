/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Object
 */
package com.mbridge.msdk.foundation.download;

public class DownloadError {
    private Exception exception;

    public DownloadError(Exception exception) {
        this.exception = exception;
    }

    public Exception getException() {
        return this.exception;
    }
}

