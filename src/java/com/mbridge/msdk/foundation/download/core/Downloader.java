/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.download.core.DownloadRequest
 *  com.mbridge.msdk.foundation.download.core.DownloadTask
 *  com.mbridge.msdk.foundation.download.core.GlobalComponent
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.foundation.download.core;

import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadResponse;
import com.mbridge.msdk.foundation.download.DownloadStatus;
import com.mbridge.msdk.foundation.download.core.DownloadRequest;
import com.mbridge.msdk.foundation.download.core.DownloadTask;
import com.mbridge.msdk.foundation.download.core.GlobalComponent;
import com.mbridge.msdk.foundation.download.core.SynchronizeAvailableDirectorPath;
import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;

public class Downloader
implements Runnable {
    private static final String TAG = "DownloadTask";
    private IDatabaseHelper databaseHelper;
    private volatile DownloadMessage downloadMessage;
    public final DownloadPriority downloadPriority;
    public volatile DownloadRequest downloadRequest;
    public final int sequence;

    Downloader(DownloadRequest downloadRequest) {
        this.downloadRequest = downloadRequest;
        this.downloadPriority = downloadRequest.getDownloadPriority();
        this.sequence = downloadRequest.getSequence();
    }

    public void run() {
        if (this.downloadRequest.getStatus() != DownloadStatus.RETRY) {
            this.downloadRequest.handlerStartEvent(this.downloadRequest.getDownloadMessage());
        }
        this.downloadRequest.setStatus(DownloadStatus.RUNNING);
        this.downloadMessage = this.downloadRequest.getDownloadMessage();
        this.databaseHelper = GlobalComponent.getInstance().getDatabaseHelper();
        SynchronizeAvailableDirectorPath.create(this.downloadRequest).run();
        String string = this.downloadRequest.getCacheDirectoryPath();
        this.downloadRequest.getCacheDirectorPathType();
        DownloadMessage downloadMessage = this.downloadMessage;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(this.downloadMessage.getSaveFileName());
        downloadMessage.setSaveFilePath(stringBuilder.toString());
        DownloadResponse downloadResponse = DownloadTask.create((DownloadRequest)this.downloadRequest, (DownloadMessage)this.downloadMessage, (IDatabaseHelper)this.databaseHelper).run();
        if (downloadResponse.isSuccessful()) {
            this.downloadRequest.handlerSuccessEvent(this.downloadMessage);
            return;
        }
        if (downloadResponse.getError() != null) {
            this.downloadRequest.handlerErrorEvent(this.downloadMessage, downloadResponse.getError());
            return;
        }
        if (downloadResponse.isCancelled()) {
            this.downloadRequest.handlerCancelEvent(this.downloadMessage);
        }
    }
}

