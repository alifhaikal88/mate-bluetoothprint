/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.mbridge.msdk.foundation.same.net;

import com.mbridge.msdk.foundation.same.net.a.a;
import com.mbridge.msdk.foundation.same.net.k;

public interface e<T> {
    public void onCancel();

    public void onError(a var1);

    public void onFinish();

    public void onNetworking();

    public void onPreExecute();

    public void onProgressChange(long var1, long var3);

    public void onRetry();

    public void onSuccess(k<T> var1);
}

