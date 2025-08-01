/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.download.core.DownloadRequest
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.CopyOnWriteArrayList
 *  java.util.concurrent.Future
 *  java.util.concurrent.atomic.AtomicInteger
 */
package com.mbridge.msdk.foundation.download.core;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadStatus;
import com.mbridge.msdk.foundation.download.core.DownloadExecutor;
import com.mbridge.msdk.foundation.download.core.DownloadRequest;
import com.mbridge.msdk.foundation.download.core.Downloader;
import com.mbridge.msdk.foundation.download.core.ExecutorManager;
import com.mbridge.msdk.foundation.download.core.ExecutorSupplier;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

public class DownloadRequestQueue<T> {
    private static final String TAG = "DownloadRequestQueue";
    private final ConcurrentHashMap<String, DownloadRequest<T>> currentRequestMap = new ConcurrentHashMap();
    private final ConcurrentHashMap<String, CopyOnWriteArrayList<DownloadRequest<T>>> delayRequestMap = new ConcurrentHashMap();
    private final AtomicInteger sequenceGenerator = new AtomicInteger();

    private DownloadRequestQueue() {
    }

    private void cancelAndRemoveFromMap(DownloadRequest downloadRequest, String string2) {
        if (downloadRequest != null) {
            downloadRequest.cancel(downloadRequest.getDownloadMessage());
        }
    }

    public static DownloadRequestQueue getInstance() {
        return ClassHolder.DOWNLOAD_REQUEST_QUEUE;
    }

    private int getSequenceNumber() {
        return this.sequenceGenerator.incrementAndGet();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void addRequest(DownloadRequest<T> downloadRequest) {
        DownloadRequestQueue downloadRequestQueue = this;
        synchronized (downloadRequestQueue) {
            String string2 = downloadRequest.getDownloadId();
            downloadRequest.setSequence(this.getSequenceNumber());
            if (this.currentRequestMap.containsKey((Object)string2)) {
                DownloadStatus downloadStatus = downloadRequest.getStatus() != DownloadStatus.RETRY ? DownloadStatus.DELAY : DownloadStatus.RETRY;
                downloadRequest.setStatus(downloadStatus);
                if (this.delayRequestMap.containsKey((Object)string2)) {
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList)this.delayRequestMap.get((Object)string2);
                    if (copyOnWriteArrayList != null) {
                        copyOnWriteArrayList.add(downloadRequest);
                        this.delayRequestMap.remove((Object)string2);
                        this.delayRequestMap.put((Object)string2, (Object)copyOnWriteArrayList);
                    }
                } else {
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    copyOnWriteArrayList.add(downloadRequest);
                    this.delayRequestMap.put((Object)string2, (Object)copyOnWriteArrayList);
                }
            } else {
                DownloadStatus downloadStatus = downloadRequest.getStatus() != DownloadStatus.RETRY ? DownloadStatus.QUEUED : DownloadStatus.RETRY;
                downloadRequest.setStatus(downloadStatus);
                this.currentRequestMap.put((Object)string2, downloadRequest);
                downloadRequest.setFuture(ExecutorManager.getInstance().getExecutorSupplier().getDownloadTasks().submit(new Downloader(downloadRequest)));
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void cancel(String string2) {
        DownloadRequestQueue downloadRequestQueue = this;
        synchronized (downloadRequestQueue) {
            CopyOnWriteArrayList copyOnWriteArrayList;
            if (!TextUtils.isEmpty((CharSequence)string2) && this.delayRequestMap.containsKey((Object)string2) && (copyOnWriteArrayList = (CopyOnWriteArrayList)this.delayRequestMap.get((Object)string2)) != null && copyOnWriteArrayList.size() > 0) {
                for (DownloadRequest downloadRequest : copyOnWriteArrayList) {
                    copyOnWriteArrayList.remove((Object)downloadRequest);
                    downloadRequest.handlerCancelEvent(downloadRequest.getDownloadMessage());
                }
                if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                    this.delayRequestMap.remove((Object)string2);
                    this.delayRequestMap.put((Object)string2, (Object)copyOnWriteArrayList);
                } else {
                    this.delayRequestMap.remove((Object)string2);
                }
            }
            if (TextUtils.isEmpty((CharSequence)string2)) return;
            this.cancelAndRemoveFromMap((DownloadRequest)this.currentRequestMap.get((Object)string2), string2);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void cancelAll() {
        DownloadRequestQueue downloadRequestQueue = this;
        synchronized (downloadRequestQueue) {
            Iterator iterator = this.delayRequestMap.entrySet().iterator();
            while (iterator.hasNext()) {
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList)((Map.Entry)iterator.next()).getValue();
                if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) continue;
                for (DownloadRequest downloadRequest : copyOnWriteArrayList) {
                    if (downloadRequest == null) continue;
                    downloadRequest.handlerCancelEvent(downloadRequest.getDownloadMessage());
                }
            }
            this.delayRequestMap.clear();
            Iterator iterator2 = this.currentRequestMap.entrySet().iterator();
            while (iterator2.hasNext()) {
                DownloadRequest downloadRequest = (DownloadRequest)((Map.Entry)iterator2.next()).getValue();
                this.cancelAndRemoveFromMap(downloadRequest, downloadRequest.getDownloadId());
            }
            return;
        }
    }

    public void finish(DownloadRequest downloadRequest) {
        DownloadRequestQueue downloadRequestQueue = this;
        synchronized (downloadRequestQueue) {
            CopyOnWriteArrayList copyOnWriteArrayList;
            String string2 = downloadRequest.getDownloadId();
            this.currentRequestMap.remove((Object)string2);
            if (this.delayRequestMap.containsKey((Object)string2) && (copyOnWriteArrayList = (CopyOnWriteArrayList)this.delayRequestMap.remove((Object)string2)) != null && copyOnWriteArrayList.size() > 0) {
                DownloadRequest downloadRequest2 = (DownloadRequest)copyOnWriteArrayList.remove(0);
                downloadRequest2.setStatus(DownloadStatus.QUEUED);
                this.currentRequestMap.put((Object)string2, (Object)downloadRequest2);
                downloadRequest2.setFuture(ExecutorManager.getInstance().getExecutorSupplier().getDownloadTasks().submit(new Downloader(downloadRequest2)));
                if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                    this.delayRequestMap.put((Object)string2, (Object)copyOnWriteArrayList);
                }
            }
            return;
        }
    }

    public DownloadStatus getStatus(String string2) {
        DownloadRequestQueue downloadRequestQueue = this;
        synchronized (downloadRequestQueue) {
            block5 : {
                DownloadRequest downloadRequest = (DownloadRequest)this.currentRequestMap.get((Object)string2);
                if (downloadRequest == null) break block5;
                DownloadStatus downloadStatus = downloadRequest.getStatus();
                return downloadStatus;
            }
            DownloadStatus downloadStatus = DownloadStatus.UNKNOWN;
            return downloadStatus;
        }
    }

    public void initialize() {
    }

    private static final class ClassHolder {
        private static final DownloadRequestQueue DOWNLOAD_REQUEST_QUEUE = new DownloadRequestQueue();

        private ClassHolder() {
        }
    }

}

