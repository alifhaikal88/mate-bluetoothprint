/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.http.AbstractInputStreamContent
 *  com.google.api.client.util.Preconditions
 *  java.io.InputStream
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.client.http;

import com.google.api.client.http.AbstractInputStreamContent;
import com.google.api.client.util.Preconditions;
import java.io.InputStream;

public final class InputStreamContent
extends AbstractInputStreamContent {
    private final InputStream inputStream;
    private long length = -1L;
    private boolean retrySupported;

    public InputStreamContent(String string2, InputStream inputStream) {
        super(string2);
        this.inputStream = (InputStream)Preconditions.checkNotNull((Object)inputStream);
    }

    public InputStream getInputStream() {
        return this.inputStream;
    }

    public long getLength() {
        return this.length;
    }

    public boolean retrySupported() {
        return this.retrySupported;
    }

    public InputStreamContent setCloseInputStream(boolean bl) {
        return (InputStreamContent)super.setCloseInputStream(bl);
    }

    public InputStreamContent setLength(long l2) {
        this.length = l2;
        return this;
    }

    public InputStreamContent setRetrySupported(boolean bl) {
        this.retrySupported = bl;
        return this;
    }

    public InputStreamContent setType(String string2) {
        return (InputStreamContent)super.setType(string2);
    }
}

