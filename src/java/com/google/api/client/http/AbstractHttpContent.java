/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.IOUtils
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.charset.Charset
 *  java.nio.charset.StandardCharsets
 */
package com.google.api.client.http;

import com.google.api.client.http.HttpContent;
import com.google.api.client.http.HttpMediaType;
import com.google.api.client.util.IOUtils;
import com.google.api.client.util.StreamingContent;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public abstract class AbstractHttpContent
implements HttpContent {
    private long computedLength;
    private HttpMediaType mediaType;

    protected AbstractHttpContent(HttpMediaType httpMediaType) {
        this.computedLength = -1L;
        this.mediaType = httpMediaType;
    }

    protected AbstractHttpContent(String string) {
        HttpMediaType httpMediaType = string == null ? null : new HttpMediaType(string);
        this(httpMediaType);
    }

    public static long computeLength(HttpContent httpContent) throws IOException {
        if (!httpContent.retrySupported()) {
            return -1L;
        }
        return IOUtils.computeLength((StreamingContent)httpContent);
    }

    protected long computeLength() throws IOException {
        return AbstractHttpContent.computeLength(this);
    }

    protected final Charset getCharset() {
        HttpMediaType httpMediaType = this.mediaType;
        if (httpMediaType != null && httpMediaType.getCharsetParameter() != null) {
            return this.mediaType.getCharsetParameter();
        }
        return StandardCharsets.ISO_8859_1;
    }

    @Override
    public long getLength() throws IOException {
        if (this.computedLength == -1L) {
            this.computedLength = this.computeLength();
        }
        return this.computedLength;
    }

    public final HttpMediaType getMediaType() {
        return this.mediaType;
    }

    @Override
    public String getType() {
        HttpMediaType httpMediaType = this.mediaType;
        if (httpMediaType == null) {
            return null;
        }
        return httpMediaType.build();
    }

    @Override
    public boolean retrySupported() {
        return true;
    }

    public AbstractHttpContent setMediaType(HttpMediaType httpMediaType) {
        this.mediaType = httpMediaType;
        return this;
    }
}

