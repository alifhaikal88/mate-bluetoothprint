/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.foundation.download;

public final class DownloadStatus
extends Enum<DownloadStatus> {
    private static final /* synthetic */ DownloadStatus[] $VALUES;
    public static final /* enum */ DownloadStatus CANCELLED;
    public static final /* enum */ DownloadStatus COMPLETED;
    public static final /* enum */ DownloadStatus DELAY;
    public static final /* enum */ DownloadStatus FAILED;
    public static final /* enum */ DownloadStatus PAUSED;
    public static final /* enum */ DownloadStatus QUEUED;
    public static final /* enum */ DownloadStatus RETRY;
    public static final /* enum */ DownloadStatus RUNNING;
    public static final /* enum */ DownloadStatus UNKNOWN;

    static {
        DownloadStatus downloadStatus;
        DownloadStatus downloadStatus2;
        DownloadStatus downloadStatus3;
        DownloadStatus downloadStatus4;
        DownloadStatus downloadStatus5;
        DownloadStatus downloadStatus6;
        DownloadStatus downloadStatus7;
        DownloadStatus downloadStatus8;
        DownloadStatus downloadStatus9;
        QUEUED = downloadStatus3 = new DownloadStatus();
        RUNNING = downloadStatus4 = new DownloadStatus();
        PAUSED = downloadStatus6 = new DownloadStatus();
        COMPLETED = downloadStatus7 = new DownloadStatus();
        CANCELLED = downloadStatus = new DownloadStatus();
        FAILED = downloadStatus8 = new DownloadStatus();
        DELAY = downloadStatus5 = new DownloadStatus();
        RETRY = downloadStatus9 = new DownloadStatus();
        UNKNOWN = downloadStatus2 = new DownloadStatus();
        $VALUES = new DownloadStatus[]{downloadStatus3, downloadStatus4, downloadStatus6, downloadStatus7, downloadStatus, downloadStatus8, downloadStatus5, downloadStatus9, downloadStatus2};
    }

    public static DownloadStatus valueOf(String string) {
        return (DownloadStatus)Enum.valueOf(DownloadStatus.class, (String)string);
    }

    public static DownloadStatus[] values() {
        return (DownloadStatus[])$VALUES.clone();
    }
}

