/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.download.DownloadPriority
 *  com.mbridge.msdk.foundation.download.core.Downloader
 *  java.lang.Comparable
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.util.concurrent.FutureTask
 */
package com.mbridge.msdk.foundation.download.core;

import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.core.Downloader;
import java.util.concurrent.FutureTask;

public class DownloadFutureTask
extends FutureTask<Downloader>
implements Comparable<DownloadFutureTask> {
    private final Downloader downloader;

    DownloadFutureTask(Downloader downloader) {
        super((Runnable)downloader, null);
        this.downloader = downloader;
    }

    public int compareTo(DownloadFutureTask downloadFutureTask) {
        DownloadPriority downloadPriority = this.downloader.downloadPriority;
        DownloadPriority downloadPriority2 = downloadFutureTask.downloader.downloadPriority;
        if (downloadPriority == downloadPriority2) {
            return this.downloader.sequence - downloadFutureTask.downloader.sequence;
        }
        return downloadPriority2.ordinal() - downloadPriority.ordinal();
    }
}

