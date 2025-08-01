/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.offline;

import java.io.IOException;

public interface Downloader {
    public void cancel();

    public void download() throws InterruptedException, IOException;

    public float getDownloadPercentage();

    public long getDownloadedBytes();

    public void remove() throws InterruptedException;
}

