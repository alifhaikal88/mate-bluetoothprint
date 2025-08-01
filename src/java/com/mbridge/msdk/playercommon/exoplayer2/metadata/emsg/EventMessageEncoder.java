/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.emsg.EventMessage
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.io.ByteArrayOutputStream
 *  java.io.DataOutputStream
 *  java.io.IOException
 *  java.io.OutputStream
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.mbridge.msdk.playercommon.exoplayer2.metadata.emsg;

import com.mbridge.msdk.playercommon.exoplayer2.metadata.emsg.EventMessage;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public final class EventMessageEncoder {
    private final ByteArrayOutputStream byteArrayOutputStream;
    private final DataOutputStream dataOutputStream;

    public EventMessageEncoder() {
        ByteArrayOutputStream byteArrayOutputStream;
        this.byteArrayOutputStream = byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.dataOutputStream = new DataOutputStream((OutputStream)byteArrayOutputStream);
    }

    private static void writeNullTerminatedString(DataOutputStream dataOutputStream, String string2) throws IOException {
        dataOutputStream.writeBytes(string2);
        dataOutputStream.writeByte(0);
    }

    private static void writeUnsignedInt(DataOutputStream dataOutputStream, long l) throws IOException {
        dataOutputStream.writeByte(255 & (int)(l >>> 24));
        dataOutputStream.writeByte(255 & (int)(l >>> 16));
        dataOutputStream.writeByte(255 & (int)(l >>> 8));
        dataOutputStream.writeByte(255 & (int)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final byte[] encode(EventMessage eventMessage, long l) {
        boolean bl = l >= 0L;
        Assertions.checkArgument((boolean)bl);
        this.byteArrayOutputStream.reset();
        try {
            EventMessageEncoder.writeNullTerminatedString(this.dataOutputStream, eventMessage.schemeIdUri);
            String string2 = eventMessage.value != null ? eventMessage.value : "";
            EventMessageEncoder.writeNullTerminatedString(this.dataOutputStream, string2);
            EventMessageEncoder.writeUnsignedInt(this.dataOutputStream, l);
            long l2 = Util.scaleLargeTimestamp((long)eventMessage.presentationTimeUs, (long)l, (long)1000000L);
            EventMessageEncoder.writeUnsignedInt(this.dataOutputStream, l2);
            long l3 = Util.scaleLargeTimestamp((long)eventMessage.durationMs, (long)l, (long)1000L);
            EventMessageEncoder.writeUnsignedInt(this.dataOutputStream, l3);
            EventMessageEncoder.writeUnsignedInt(this.dataOutputStream, eventMessage.id);
            this.dataOutputStream.write(eventMessage.messageData);
            this.dataOutputStream.flush();
            return this.byteArrayOutputStream.toByteArray();
        }
        catch (IOException iOException) {
            throw new RuntimeException((Throwable)iOException);
        }
    }
}

