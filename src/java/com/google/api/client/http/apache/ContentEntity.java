/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.Preconditions
 *  com.google.api.client.util.StreamingContent
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.Object
 *  java.lang.UnsupportedOperationException
 *  org.apache.http.entity.AbstractHttpEntity
 */
package com.google.api.client.http.apache;

import com.google.api.client.util.Preconditions;
import com.google.api.client.util.StreamingContent;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.entity.AbstractHttpEntity;

final class ContentEntity
extends AbstractHttpEntity {
    private final long contentLength;
    private final StreamingContent streamingContent;

    ContentEntity(long l2, StreamingContent streamingContent) {
        this.contentLength = l2;
        this.streamingContent = (StreamingContent)Preconditions.checkNotNull((Object)streamingContent);
    }

    public InputStream getContent() {
        throw new UnsupportedOperationException();
    }

    public long getContentLength() {
        return this.contentLength;
    }

    public boolean isRepeatable() {
        return false;
    }

    public boolean isStreaming() {
        return true;
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        if (this.contentLength != 0L) {
            this.streamingContent.writeTo(outputStream);
        }
    }
}

