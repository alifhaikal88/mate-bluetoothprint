/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata$Entry
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataDecoder
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataInputBuffer
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.emsg.EventMessage
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.ByteBuffer
 *  java.util.Arrays
 */
package com.mbridge.msdk.playercommon.exoplayer2.metadata.emsg;

import com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataDecoder;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.emsg.EventMessage;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.util.Arrays;

public final class EventMessageDecoder
implements MetadataDecoder {
    public final Metadata decode(MetadataInputBuffer metadataInputBuffer) {
        ByteBuffer byteBuffer = metadataInputBuffer.data;
        byte[] arrby = byteBuffer.array();
        int n = byteBuffer.limit();
        ParsableByteArray parsableByteArray = new ParsableByteArray(arrby, n);
        String string2 = parsableByteArray.readNullTerminatedString();
        String string3 = parsableByteArray.readNullTerminatedString();
        long l = parsableByteArray.readUnsignedInt();
        long l2 = Util.scaleLargeTimestamp((long)parsableByteArray.readUnsignedInt(), (long)1000000L, (long)l);
        long l3 = Util.scaleLargeTimestamp((long)parsableByteArray.readUnsignedInt(), (long)1000L, (long)l);
        long l4 = parsableByteArray.readUnsignedInt();
        byte[] arrby2 = Arrays.copyOfRange((byte[])arrby, (int)parsableByteArray.getPosition(), (int)n);
        Metadata.Entry[] arrentry = new Metadata.Entry[1];
        EventMessage eventMessage = new EventMessage(string2, string3, l3, l4, arrby2, l2);
        arrentry[0] = eventMessage;
        return new Metadata(arrentry);
    }
}

