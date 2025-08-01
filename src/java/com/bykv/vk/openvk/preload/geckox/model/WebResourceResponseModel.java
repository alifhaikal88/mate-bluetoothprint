/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.webkit.WebResourceResponse
 *  java.lang.Object
 */
package com.bykv.vk.openvk.preload.geckox.model;

import android.webkit.WebResourceResponse;

public class WebResourceResponseModel {
    public static final int ERROR_DEFAULT = -1;
    public static final int ERROR_INTERCEPT = 1;
    public static final int ERROR_NOT_FIND_BY_RESOURCE = 2;
    int errorType = -1;
    WebResourceResponse webResourceResponse;

    public WebResourceResponseModel(int n2, WebResourceResponse webResourceResponse) {
        this.errorType = n2;
        this.webResourceResponse = webResourceResponse;
    }

    public int getMsg() {
        return this.errorType;
    }

    public WebResourceResponse getWebResourceResponse() {
        return this.webResourceResponse;
    }

    public void setMsg(int n2) {
        this.errorType = n2;
    }

    public void setWebResourceResponse(WebResourceResponse webResourceResponse) {
        this.webResourceResponse = webResourceResponse;
    }
}

