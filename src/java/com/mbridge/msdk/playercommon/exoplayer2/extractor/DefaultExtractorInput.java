/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.io.EOFException
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.Arrays
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

public final class DefaultExtractorInput
implements ExtractorInput {
    private static final int PEEK_MAX_FREE_SPACE = 524288;
    private static final int PEEK_MIN_FREE_SPACE_AFTER_RESIZE = 65536;
    private static final int SCRATCH_SPACE_SIZE = 4096;
    private final DataSource dataSource;
    private byte[] peekBuffer;
    private int peekBufferLength;
    private int peekBufferPosition;
    private long position;
    private final byte[] scratchSpace;
    private final long streamLength;

    public DefaultExtractorInput(DataSource dataSource, long l2, long l3) {
        this.dataSource = dataSource;
        this.position = l2;
        this.streamLength = l3;
        this.peekBuffer = new byte[65536];
        this.scratchSpace = new byte[4096];
    }

    private void commitBytesRead(int n2) {
        if (n2 != -1) {
            this.position += (long)n2;
        }
    }

    private void ensureSpaceForPeek(int n2) {
        int n3 = n2 + this.peekBufferPosition;
        byte[] arrby = this.peekBuffer;
        if (n3 > arrby.length) {
            int n4 = Util.constrainValue((int)(2 * arrby.length), (int)(65536 + n3), (int)(n3 + 524288));
            this.peekBuffer = Arrays.copyOf((byte[])this.peekBuffer, (int)n4);
        }
    }

    private int readFromDataSource(byte[] arrby, int n2, int n3, int n4, boolean bl) throws InterruptedException, IOException {
        if (!Thread.interrupted()) {
            int n5 = this.dataSource.read(arrby, n2 + n4, n3 - n4);
            if (n5 == -1) {
                if (n4 == 0 && bl) {
                    return -1;
                }
                throw new EOFException();
            }
            return n4 + n5;
        }
        throw new InterruptedException();
    }

    private int readFromPeekBuffer(byte[] arrby, int n2, int n3) {
        int n4 = this.peekBufferLength;
        if (n4 == 0) {
            return 0;
        }
        int n5 = Math.min((int)n4, (int)n3);
        System.arraycopy((Object)this.peekBuffer, (int)0, (Object)arrby, (int)n2, (int)n5);
        this.updatePeekBuffer(n5);
        return n5;
    }

    private int skipFromPeekBuffer(int n2) {
        int n3 = Math.min((int)this.peekBufferLength, (int)n2);
        this.updatePeekBuffer(n3);
        return n3;
    }

    private void updatePeekBuffer(int n2) {
        int n3;
        this.peekBufferLength = n3 = this.peekBufferLength - n2;
        this.peekBufferPosition = 0;
        byte[] arrby = this.peekBuffer;
        byte[] arrby2 = n3 < arrby.length - 524288 ? new byte[65536 + n3] : arrby;
        System.arraycopy((Object)arrby, (int)n2, (Object)arrby2, (int)0, (int)n3);
        this.peekBuffer = arrby2;
    }

    public final void advancePeekPosition(int n2) throws IOException, InterruptedException {
        this.advancePeekPosition(n2, false);
    }

    public final boolean advancePeekPosition(int n2, boolean bl) throws IOException, InterruptedException {
        int n3;
        this.ensureSpaceForPeek(n2);
        int n4 = Math.min((int)(this.peekBufferLength - this.peekBufferPosition), (int)n2);
        while (n4 < n2) {
            if ((n4 = this.readFromDataSource(this.peekBuffer, this.peekBufferPosition, n2, n4, bl)) != -1) continue;
            return false;
        }
        this.peekBufferPosition = n3 = n2 + this.peekBufferPosition;
        this.peekBufferLength = Math.max((int)this.peekBufferLength, (int)n3);
        return true;
    }

    public final long getLength() {
        return this.streamLength;
    }

    public final long getPeekPosition() {
        return this.position + (long)this.peekBufferPosition;
    }

    public final long getPosition() {
        return this.position;
    }

    public final void peekFully(byte[] arrby, int n2, int n3) throws IOException, InterruptedException {
        this.peekFully(arrby, n2, n3, false);
    }

    public final boolean peekFully(byte[] arrby, int n2, int n3, boolean bl) throws IOException, InterruptedException {
        if (!this.advancePeekPosition(n3, bl)) {
            return false;
        }
        System.arraycopy((Object)this.peekBuffer, (int)(this.peekBufferPosition - n3), (Object)arrby, (int)n2, (int)n3);
        return true;
    }

    public final int read(byte[] arrby, int n2, int n3) throws IOException, InterruptedException {
        int n4 = this.readFromPeekBuffer(arrby, n2, n3);
        if (n4 == 0) {
            n4 = this.readFromDataSource(arrby, n2, n3, 0, true);
        }
        this.commitBytesRead(n4);
        return n4;
    }

    public final void readFully(byte[] arrby, int n2, int n3) throws IOException, InterruptedException {
        this.readFully(arrby, n2, n3, false);
    }

    public final boolean readFully(byte[] arrby, int n2, int n3, boolean bl) throws IOException, InterruptedException {
        int n4 = this.readFromPeekBuffer(arrby, n2, n3);
        while (n4 < n3 && n4 != -1) {
            n4 = this.readFromDataSource(arrby, n2, n3, n4, bl);
        }
        this.commitBytesRead(n4);
        return n4 != -1;
    }

    public final void resetPeekPosition() {
        this.peekBufferPosition = 0;
    }

    public final <E extends Throwable> void setRetryPosition(long l2, E e2) throws Throwable {
        boolean bl = l2 >= 0L;
        Assertions.checkArgument((boolean)bl);
        this.position = l2;
        throw e2;
    }

    public final int skip(int n2) throws IOException, InterruptedException {
        int n3 = this.skipFromPeekBuffer(n2);
        if (n3 == 0) {
            byte[] arrby = this.scratchSpace;
            n3 = this.readFromDataSource(arrby, 0, Math.min((int)n2, (int)arrby.length), 0, true);
        }
        this.commitBytesRead(n3);
        return n3;
    }

    public final void skipFully(int n2) throws IOException, InterruptedException {
        this.skipFully(n2, false);
    }

    public final boolean skipFully(int n2, boolean bl) throws IOException, InterruptedException {
        int n3 = this.skipFromPeekBuffer(n2);
        while (n3 < n2 && n3 != -1) {
            int n4 = Math.min((int)n2, (int)(n3 + this.scratchSpace.length));
            n3 = this.readFromDataSource(this.scratchSpace, -n3, n4, n3, bl);
        }
        this.commitBytesRead(n3);
        return n3 != -1;
    }
}

