/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.download.core.DownloadRequest
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.mbridge.msdk.foundation.download.core;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.download.OnProgressStateListener;
import com.mbridge.msdk.foundation.download.core.DownloadRequest;
import com.mbridge.msdk.foundation.download.core.RequestBuilder;
import com.mbridge.msdk.foundation.download.utils.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DownloadRequestBuilder<T>
implements RequestBuilder<T> {
    long connectTimeout;
    String directoryPathExternal;
    String directoryPathInternal;
    DownloadMessage<T> downloadMessage;
    DownloadPriority downloadPriority = DownloadPriority.MEDIUM;
    OnDownloadStateListener downloadStateListener;
    Map<String, String> extraMap;
    HashMap<String, List<String>> headerMap;
    OnProgressStateListener progressStateListener;
    long readTimeout;
    int retry;
    long timeout;
    String userAgent;
    long writeTimeout;

    public DownloadRequestBuilder(DownloadMessage<T> downloadMessage) {
        this.downloadMessage = downloadMessage;
    }

    @Override
    public DownloadRequest<T> build() {
        return DownloadRequest.create((DownloadRequestBuilder)this);
    }

    @Override
    public RequestBuilder<T> with(String string, String string2) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            if (TextUtils.isEmpty((CharSequence)string2)) {
                return this;
            }
            if (Objects.isNull(this.extraMap)) {
                this.extraMap = new HashMap();
            }
            this.extraMap.put((Object)string, (Object)string2);
        }
        return this;
    }

    @Override
    public DownloadRequestBuilder<T> withConnectTimeout(long l2) {
        this.connectTimeout = l2;
        return this;
    }

    @Override
    public RequestBuilder<T> withDirectoryPathExternal(String string) {
        this.directoryPathExternal = string;
        return this;
    }

    @Override
    public RequestBuilder<T> withDirectoryPathInternal(String string) {
        this.directoryPathInternal = string;
        return this;
    }

    @Override
    public RequestBuilder<T> withDownloadPriority(DownloadPriority downloadPriority) {
        this.downloadPriority = downloadPriority;
        return this;
    }

    @Override
    public RequestBuilder<T> withDownloadStateListener(OnDownloadStateListener onDownloadStateListener) {
        this.downloadStateListener = onDownloadStateListener;
        return this;
    }

    @Override
    public DownloadRequestBuilder<T> withHeader(String string, String string2) {
        List list;
        if (this.headerMap == null) {
            this.headerMap = new HashMap(4);
        }
        if ((list = (List)this.headerMap.get((Object)string)) == null) {
            list = new ArrayList();
            this.headerMap.put((Object)string, (Object)list);
        }
        if (!list.contains((Object)string2)) {
            list.add((Object)string2);
        }
        return this;
    }

    @Override
    public DownloadRequestBuilder<T> withHttpRetryCounter(int n2) {
        this.retry = n2;
        return this;
    }

    @Override
    public RequestBuilder<T> withProgressStateListener(OnProgressStateListener onProgressStateListener) {
        this.progressStateListener = onProgressStateListener;
        return this;
    }

    @Override
    public DownloadRequestBuilder<T> withReadTimeout(long l2) {
        this.readTimeout = l2;
        return this;
    }

    @Override
    public RequestBuilder<T> withTimeout(long l2) {
        this.timeout = l2;
        return this;
    }

    @Override
    public DownloadRequestBuilder<T> withUserAgent(String string) {
        this.userAgent = string;
        return this;
    }

    @Override
    public RequestBuilder<T> withWriteTimeout(long l2) {
        this.writeTimeout = l2;
        return this;
    }
}

