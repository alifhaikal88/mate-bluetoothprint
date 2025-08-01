/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.mbridge.msdk.foundation.download;

import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;

public interface OnDownloadStateListener<T> {
    public void onDownloadComplete(DownloadMessage<T> var1);

    public void onDownloadError(DownloadMessage<T> var1, DownloadError var2);

    public void onDownloadStart(DownloadMessage<T> var1);
}

