/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.download.OnDownloadStateListener
 *  com.mbridge.msdk.foundation.download.OnProgressStateListener
 *  com.mbridge.msdk.foundation.download.core.DownloadRequest
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.foundation.download.core;

import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.download.OnProgressStateListener;
import com.mbridge.msdk.foundation.download.core.DownloadRequest;

public interface RequestBuilder<T> {
    public DownloadRequest<T> build();

    public RequestBuilder<T> with(String var1, String var2);

    public RequestBuilder<T> withConnectTimeout(long var1);

    public RequestBuilder<T> withDirectoryPathExternal(String var1);

    public RequestBuilder<T> withDirectoryPathInternal(String var1);

    public RequestBuilder<T> withDownloadPriority(DownloadPriority var1);

    public RequestBuilder<T> withDownloadStateListener(OnDownloadStateListener var1);

    public RequestBuilder<T> withHeader(String var1, String var2);

    public RequestBuilder<T> withHttpRetryCounter(int var1);

    public RequestBuilder<T> withProgressStateListener(OnProgressStateListener var1);

    public RequestBuilder<T> withReadTimeout(long var1);

    public RequestBuilder<T> withTimeout(long var1);

    public RequestBuilder<T> withUserAgent(String var1);

    public RequestBuilder<T> withWriteTimeout(long var1);
}

