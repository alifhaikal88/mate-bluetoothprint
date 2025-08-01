/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.download.DownloadProgress
 *  java.lang.Object
 */
package com.mbridge.msdk.foundation.download;

import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadProgress;

public interface OnProgressStateListener<T> {
    public void onProgress(DownloadMessage<T> var1, DownloadProgress var2);
}

