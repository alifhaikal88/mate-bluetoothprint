/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.util.Base64
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.net.URLDecoder
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.net.Uri;
import android.util.Base64;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;
import java.net.URLDecoder;

public final class DataSchemeDataSource
implements DataSource {
    public static final String SCHEME_DATA = "data";
    private int bytesRead;
    private byte[] data;
    private DataSpec dataSpec;

    @Override
    public final void close() throws IOException {
        this.dataSpec = null;
        this.data = null;
    }

    @Override
    public final Uri getUri() {
        DataSpec dataSpec = this.dataSpec;
        if (dataSpec != null) {
            return dataSpec.uri;
        }
        return null;
    }

    @Override
    public final long open(DataSpec dataSpec) throws IOException {
        this.dataSpec = dataSpec;
        Uri uri = dataSpec.uri;
        String string = uri.getScheme();
        if (SCHEME_DATA.equals((Object)string)) {
            String[] arrstring = Util.split((String)uri.getSchemeSpecificPart(), (String)",");
            if (arrstring.length == 2) {
                String string2 = arrstring[1];
                if (arrstring[0].contains((CharSequence)";base64")) {
                    try {
                        this.data = Base64.decode((String)string2, (int)0);
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Error while parsing Base64 encoded string: ");
                        stringBuilder.append(string2);
                        throw new ParserException(stringBuilder.toString(), (Throwable)illegalArgumentException);
                    }
                } else {
                    this.data = URLDecoder.decode((String)string2, (String)"US-ASCII").getBytes();
                }
                return this.data.length;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unexpected URI format: ");
            stringBuilder.append((Object)uri);
            throw new ParserException(stringBuilder.toString());
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unsupported scheme: ");
        stringBuilder.append(string);
        throw new ParserException(stringBuilder.toString());
    }

    @Override
    public final int read(byte[] arrby, int n2, int n3) {
        if (n3 == 0) {
            return 0;
        }
        int n4 = this.data.length - this.bytesRead;
        if (n4 == 0) {
            return -1;
        }
        int n5 = Math.min((int)n3, (int)n4);
        System.arraycopy((Object)this.data, (int)this.bytesRead, (Object)arrby, (int)n2, (int)n5);
        this.bytesRead = n5 + this.bytesRead;
        return n5;
    }
}

