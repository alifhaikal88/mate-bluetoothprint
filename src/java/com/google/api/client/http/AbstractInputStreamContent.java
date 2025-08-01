/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.IOUtils
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.client.http;

import com.google.api.client.http.HttpContent;
import com.google.api.client.util.IOUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public abstract class AbstractInputStreamContent
implements HttpContent {
    private boolean closeInputStream = true;
    private String type;

    public AbstractInputStreamContent(String string) {
        this.setType(string);
    }

    public final boolean getCloseInputStream() {
        return this.closeInputStream;
    }

    public abstract InputStream getInputStream() throws IOException;

    @Override
    public String getType() {
        return this.type;
    }

    public AbstractInputStreamContent setCloseInputStream(boolean bl) {
        this.closeInputStream = bl;
        return this;
    }

    public AbstractInputStreamContent setType(String string) {
        this.type = string;
        return this;
    }

    @Override
    public void writeTo(OutputStream outputStream) throws IOException {
        IOUtils.copy((InputStream)this.getInputStream(), (OutputStream)outputStream, (boolean)this.closeInputStream);
        outputStream.flush();
    }
}

