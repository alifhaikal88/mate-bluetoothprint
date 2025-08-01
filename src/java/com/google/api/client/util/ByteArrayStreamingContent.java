/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.Preconditions
 *  com.google.api.client.util.StreamingContent
 *  java.io.IOException
 *  java.io.OutputStream
 *  java.lang.Deprecated
 *  java.lang.Object
 */
package com.google.api.client.util;

import com.google.api.client.util.Preconditions;
import com.google.api.client.util.StreamingContent;
import java.io.IOException;
import java.io.OutputStream;

@Deprecated
public class ByteArrayStreamingContent
implements StreamingContent {
    private final byte[] byteArray;
    private final int length;
    private final int offset;

    public ByteArrayStreamingContent(byte[] arrby) {
        this(arrby, 0, arrby.length);
    }

    public ByteArrayStreamingContent(byte[] arrby, int n2, int n3) {
        this.byteArray = (byte[])Preconditions.checkNotNull((Object)arrby);
        boolean bl = n2 >= 0 && n3 >= 0 && n2 + n3 <= arrby.length;
        Preconditions.checkArgument((boolean)bl);
        this.offset = n2;
        this.length = n3;
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        outputStream.write(this.byteArray, this.offset, this.length);
        outputStream.flush();
    }
}

