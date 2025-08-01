/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.download.DownloadResponse
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.foundation.download.core;

import com.mbridge.msdk.foundation.download.DownloadResponse;

public interface IDownloadTask {
    public static final String TAG = "DownloadTask";

    public DownloadResponse run();
}

