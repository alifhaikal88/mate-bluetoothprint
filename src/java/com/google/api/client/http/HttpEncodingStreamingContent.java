/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.Preconditions
 *  com.google.api.client.util.StreamingContent
 *  java.io.IOException
 *  java.io.OutputStream
 *  java.lang.Object
 */
package com.google.api.client.http;

import com.google.api.client.http.HttpEncoding;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.StreamingContent;
import java.io.IOException;
import java.io.OutputStream;

public final class HttpEncodingStreamingContent
implements StreamingContent {
    private final StreamingContent content;
    private final HttpEncoding encoding;

    public HttpEncodingStreamingContent(StreamingContent streamingContent, HttpEncoding httpEncoding) {
        this.content = (StreamingContent)Preconditions.checkNotNull((Object)streamingContent);
        this.encoding = (HttpEncoding)Preconditions.checkNotNull((Object)httpEncoding);
    }

    public StreamingContent getContent() {
        return this.content;
    }

    public HttpEncoding getEncoding() {
        return this.encoding;
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        this.encoding.encode(this.content, outputStream);
    }
}

