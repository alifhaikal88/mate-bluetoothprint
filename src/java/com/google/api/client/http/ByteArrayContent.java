/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.http.AbstractInputStreamContent
 *  com.google.api.client.util.Preconditions
 *  com.google.api.client.util.StringUtils
 *  java.io.ByteArrayInputStream
 *  java.io.InputStream
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.client.http;

import com.google.api.client.http.AbstractInputStreamContent;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.StringUtils;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

public final class ByteArrayContent
extends AbstractInputStreamContent {
    private final byte[] byteArray;
    private final int length;
    private final int offset;

    public ByteArrayContent(String string, byte[] arrby) {
        this(string, arrby, 0, arrby.length);
    }

    public ByteArrayContent(String string, byte[] arrby, int n2, int n3) {
        super(string);
        this.byteArray = (byte[])Preconditions.checkNotNull((Object)arrby);
        boolean bl = n2 >= 0 && n3 >= 0 && n2 + n3 <= arrby.length;
        Object[] arrobject = new Object[]{n2, n3, arrby.length};
        Preconditions.checkArgument((boolean)bl, (String)"offset %s, length %s, array length %s", (Object[])arrobject);
        this.offset = n2;
        this.length = n3;
    }

    public static ByteArrayContent fromString(String string, String string2) {
        return new ByteArrayContent(string, StringUtils.getBytesUtf8((String)string2));
    }

    public InputStream getInputStream() {
        return new ByteArrayInputStream(this.byteArray, this.offset, this.length);
    }

    public long getLength() {
        return this.length;
    }

    public boolean retrySupported() {
        return true;
    }

    public ByteArrayContent setCloseInputStream(boolean bl) {
        return (ByteArrayContent)super.setCloseInputStream(bl);
    }

    public ByteArrayContent setType(String string) {
        return (ByteArrayContent)super.setType(string);
    }
}

