/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.extensions.android.AndroidUtils
 *  com.google.api.client.http.HttpTransport
 *  com.google.api.client.http.javanet.NetHttpTransport
 *  java.lang.Object
 */
package com.google.api.client.extensions.android.http;

import com.google.api.client.extensions.android.AndroidUtils;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.apache.ApacheHttpTransport;
import com.google.api.client.http.javanet.NetHttpTransport;

public class AndroidHttp {
    private AndroidHttp() {
    }

    public static HttpTransport newCompatibleTransport() {
        if (AndroidUtils.isMinimumSdkLevel((int)9)) {
            return new NetHttpTransport();
        }
        return new ApacheHttpTransport();
    }
}

