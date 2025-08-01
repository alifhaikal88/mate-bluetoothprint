/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.FormatHolder
 *  com.mbridge.msdk.playercommon.exoplayer2.decoder.CryptoInfo
 *  com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
 *  com.mbridge.msdk.playercommon.exoplayer2.source.SampleMetadataQueue
 *  com.mbridge.msdk.playercommon.exoplayer2.source.SampleMetadataQueue$SampleExtrasHolder
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocation
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
 *  java.io.EOFException
 *  java.io.IOException
 *  java.lang.IllegalStateException
 *  java.lang.InterruptedException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 *  java.nio.ByteBuffer
 */
package com.mbridge.msdk.playercommon.exoplayer2.source;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.FormatHolder;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.CryptoInfo;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.source.SampleMetadataQueue;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocation;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;

public final class SampleQueue
implements TrackOutput {
    public static final int ADVANCE_FAILED = -1;
    private static final int INITIAL_SCRATCH_SIZE = 32;
    private final int allocationLength;
    private final Allocator allocator;
    private Format downstreamFormat;
    private final SampleMetadataQueue.SampleExtrasHolder extrasHolder;
    private AllocationNode firstAllocationNode;
    private Format lastUnadjustedFormat;
    private final SampleMetadataQueue metadataQueue;
    private boolean pendingFormatAdjustment;
    private boolean pendingSplice;
    private AllocationNode readAllocationNode;
    private long sampleOffsetUs;
    private final ParsableByteArray scratch;
    private long totalBytesWritten;
    private UpstreamFormatChangedListener upstreamFormatChangeListener;
    private AllocationNode writeAllocationNode;

    public SampleQueue(Allocator allocator) {
        int n2;
        AllocationNode allocationNode;
        this.allocator = allocator;
        this.allocationLength = n2 = allocator.getIndividualAllocationLength();
        this.metadataQueue = new SampleMetadataQueue();
        this.extrasHolder = new SampleMetadataQueue.SampleExtrasHolder();
        this.scratch = new ParsableByteArray(32);
        this.firstAllocationNode = allocationNode = new AllocationNode(0L, n2);
        this.readAllocationNode = allocationNode;
        this.writeAllocationNode = allocationNode;
    }

    private void advanceReadTo(long l2) {
        while (l2 >= this.readAllocationNode.endPosition) {
            this.readAllocationNode = this.readAllocationNode.next;
        }
    }

    private void clearAllocationNodes(AllocationNode allocationNode) {
        if (!allocationNode.wasInitialized) {
            return;
        }
        int n2 = this.writeAllocationNode.wasInitialized + (int)(this.writeAllocationNode.startPosition - allocationNode.startPosition) / this.allocationLength;
        Allocation[] arrallocation = new Allocation[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            arrallocation[i2] = allocationNode.allocation;
            allocationNode = allocationNode.clear();
        }
        this.allocator.release(arrallocation);
    }

    private void discardDownstreamTo(long l2) {
        if (l2 == -1L) {
            return;
        }
        while (l2 >= this.firstAllocationNode.endPosition) {
            this.allocator.release(this.firstAllocationNode.allocation);
            this.firstAllocationNode = this.firstAllocationNode.clear();
        }
        if (this.readAllocationNode.startPosition < this.firstAllocationNode.startPosition) {
            this.readAllocationNode = this.firstAllocationNode;
        }
    }

    private static Format getAdjustedSampleFormat(Format format, long l2) {
        if (format == null) {
            return null;
        }
        if (l2 != 0L && format.subsampleOffsetUs != Long.MAX_VALUE) {
            format = format.copyWithSubsampleOffsetUs(l2 + format.subsampleOffsetUs);
        }
        return format;
    }

    private void postAppend(int n2) {
        long l2;
        this.totalBytesWritten = l2 = this.totalBytesWritten + (long)n2;
        if (l2 == this.writeAllocationNode.endPosition) {
            this.writeAllocationNode = this.writeAllocationNode.next;
        }
    }

    private int preAppend(int n2) {
        if (!this.writeAllocationNode.wasInitialized) {
            this.writeAllocationNode.initialize(this.allocator.allocate(), new AllocationNode(this.writeAllocationNode.endPosition, this.allocationLength));
        }
        return Math.min((int)n2, (int)((int)(this.writeAllocationNode.endPosition - this.totalBytesWritten)));
    }

    private void readData(long l2, ByteBuffer byteBuffer, int n2) {
        this.advanceReadTo(l2);
        while (n2 > 0) {
            int n3 = Math.min((int)n2, (int)((int)(this.readAllocationNode.endPosition - l2)));
            byteBuffer.put(this.readAllocationNode.allocation.data, this.readAllocationNode.translateOffset(l2), n3);
            n2 -= n3;
            if ((l2 += (long)n3) != this.readAllocationNode.endPosition) continue;
            this.readAllocationNode = this.readAllocationNode.next;
        }
    }

    private void readData(long l2, byte[] arrby, int n2) {
        int n3;
        this.advanceReadTo(l2);
        for (int i2 = n2; i2 > 0; i2 -= n3) {
            n3 = Math.min((int)i2, (int)((int)(this.readAllocationNode.endPosition - l2)));
            System.arraycopy((Object)this.readAllocationNode.allocation.data, (int)this.readAllocationNode.translateOffset(l2), (Object)arrby, (int)(n2 - i2), (int)n3);
            if ((l2 += (long)n3) != this.readAllocationNode.endPosition) continue;
            this.readAllocationNode = this.readAllocationNode.next;
        }
    }

    private void readEncryptionData(DecoderInputBuffer decoderInputBuffer, SampleMetadataQueue.SampleExtrasHolder sampleExtrasHolder) {
        int n2;
        long l2 = sampleExtrasHolder.offset;
        this.scratch.reset(1);
        this.readData(l2, this.scratch.data, 1);
        long l3 = l2 + 1L;
        byte[] arrby = this.scratch.data;
        int n3 = 0;
        byte by = arrby[0];
        boolean bl = (by & 128) != 0;
        int n4 = by & 127;
        if (decoderInputBuffer.cryptoInfo.iv == null) {
            decoderInputBuffer.cryptoInfo.iv = new byte[16];
        }
        this.readData(l3, decoderInputBuffer.cryptoInfo.iv, n4);
        long l4 = l3 + (long)n4;
        if (bl) {
            this.scratch.reset(2);
            this.readData(l4, this.scratch.data, 2);
            l4 += 2L;
            n2 = this.scratch.readUnsignedShort();
        } else {
            n2 = 1;
        }
        int[] arrn = decoderInputBuffer.cryptoInfo.numBytesOfClearData;
        if (arrn == null || arrn.length < n2) {
            arrn = new int[n2];
        }
        int[] arrn2 = arrn;
        int[] arrn3 = decoderInputBuffer.cryptoInfo.numBytesOfEncryptedData;
        if (arrn3 == null || arrn3.length < n2) {
            arrn3 = new int[n2];
        }
        int[] arrn4 = arrn3;
        if (bl) {
            int n5 = n2 * 6;
            this.scratch.reset(n5);
            this.readData(l4, this.scratch.data, n5);
            l4 += (long)n5;
            this.scratch.setPosition(0);
            while (n3 < n2) {
                arrn2[n3] = this.scratch.readUnsignedShort();
                arrn4[n3] = this.scratch.readUnsignedIntToInt();
                ++n3;
            }
        } else {
            arrn2[0] = 0;
            arrn4[0] = sampleExtrasHolder.size - (int)(l4 - sampleExtrasHolder.offset);
        }
        TrackOutput.CryptoData cryptoData = sampleExtrasHolder.cryptoData;
        decoderInputBuffer.cryptoInfo.set(n2, arrn2, arrn4, cryptoData.encryptionKey, decoderInputBuffer.cryptoInfo.iv, cryptoData.cryptoMode, cryptoData.encryptedBlocks, cryptoData.clearBlocks);
        int n6 = (int)(l4 - sampleExtrasHolder.offset);
        sampleExtrasHolder.offset += (long)n6;
        sampleExtrasHolder.size -= n6;
    }

    public final int advanceTo(long l2, boolean bl, boolean bl2) {
        return this.metadataQueue.advanceTo(l2, bl, bl2);
    }

    public final int advanceToEnd() {
        return this.metadataQueue.advanceToEnd();
    }

    public final void discardTo(long l2, boolean bl, boolean bl2) {
        this.discardDownstreamTo(this.metadataQueue.discardTo(l2, bl, bl2));
    }

    public final void discardToEnd() {
        this.discardDownstreamTo(this.metadataQueue.discardToEnd());
    }

    public final void discardToRead() {
        this.discardDownstreamTo(this.metadataQueue.discardToRead());
    }

    public final void discardUpstreamSamples(int n2) {
        long l2;
        this.totalBytesWritten = l2 = this.metadataQueue.discardUpstreamSamples(n2);
        if (l2 != 0L && l2 != this.firstAllocationNode.startPosition) {
            AllocationNode allocationNode = this.firstAllocationNode;
            while (this.totalBytesWritten > allocationNode.endPosition) {
                allocationNode = allocationNode.next;
            }
            AllocationNode allocationNode2 = allocationNode.next;
            this.clearAllocationNodes(allocationNode2);
            allocationNode.next = new AllocationNode(allocationNode.endPosition, this.allocationLength);
            AllocationNode allocationNode3 = this.totalBytesWritten == allocationNode.endPosition ? allocationNode.next : allocationNode;
            this.writeAllocationNode = allocationNode3;
            if (this.readAllocationNode == allocationNode2) {
                this.readAllocationNode = allocationNode.next;
                return;
            }
        } else {
            AllocationNode allocationNode;
            this.clearAllocationNodes(this.firstAllocationNode);
            this.firstAllocationNode = allocationNode = new AllocationNode(this.totalBytesWritten, this.allocationLength);
            this.readAllocationNode = allocationNode;
            this.writeAllocationNode = allocationNode;
        }
    }

    @Override
    public final void format(Format format) {
        Format format2 = SampleQueue.getAdjustedSampleFormat(format, this.sampleOffsetUs);
        boolean bl = this.metadataQueue.format(format2);
        this.lastUnadjustedFormat = format;
        this.pendingFormatAdjustment = false;
        UpstreamFormatChangedListener upstreamFormatChangedListener = this.upstreamFormatChangeListener;
        if (upstreamFormatChangedListener != null && bl) {
            upstreamFormatChangedListener.onUpstreamFormatChanged(format2);
        }
    }

    public final int getFirstIndex() {
        return this.metadataQueue.getFirstIndex();
    }

    public final long getFirstTimestampUs() {
        return this.metadataQueue.getFirstTimestampUs();
    }

    public final long getLargestQueuedTimestampUs() {
        return this.metadataQueue.getLargestQueuedTimestampUs();
    }

    public final int getReadIndex() {
        return this.metadataQueue.getReadIndex();
    }

    public final Format getUpstreamFormat() {
        return this.metadataQueue.getUpstreamFormat();
    }

    public final int getWriteIndex() {
        return this.metadataQueue.getWriteIndex();
    }

    public final boolean hasNextSample() {
        return this.metadataQueue.hasNextSample();
    }

    public final int peekSourceId() {
        return this.metadataQueue.peekSourceId();
    }

    public final int read(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, boolean bl, boolean bl2, long l2) {
        int n2 = this.metadataQueue.read(formatHolder, decoderInputBuffer, bl, bl2, this.downstreamFormat, this.extrasHolder);
        if (n2 != -5) {
            if (n2 != -4) {
                if (n2 == -3) {
                    return -3;
                }
                throw new IllegalStateException();
            }
            if (!decoderInputBuffer.isEndOfStream()) {
                if (decoderInputBuffer.timeUs < l2) {
                    decoderInputBuffer.addFlag(Integer.MIN_VALUE);
                }
                if (decoderInputBuffer.isEncrypted()) {
                    this.readEncryptionData(decoderInputBuffer, this.extrasHolder);
                }
                decoderInputBuffer.ensureSpaceForWrite(this.extrasHolder.size);
                this.readData(this.extrasHolder.offset, decoderInputBuffer.data, this.extrasHolder.size);
            }
            return -4;
        }
        this.downstreamFormat = formatHolder.format;
        return -5;
    }

    public final void reset() {
        this.reset(false);
    }

    public final void reset(boolean bl) {
        AllocationNode allocationNode;
        this.metadataQueue.reset(bl);
        this.clearAllocationNodes(this.firstAllocationNode);
        this.firstAllocationNode = allocationNode = new AllocationNode(0L, this.allocationLength);
        this.readAllocationNode = allocationNode;
        this.writeAllocationNode = allocationNode;
        this.totalBytesWritten = 0L;
        this.allocator.trim();
    }

    public final void rewind() {
        this.metadataQueue.rewind();
        this.readAllocationNode = this.firstAllocationNode;
    }

    @Override
    public final int sampleData(ExtractorInput extractorInput, int n2, boolean bl) throws IOException, InterruptedException {
        int n3 = this.preAppend(n2);
        int n4 = extractorInput.read(this.writeAllocationNode.allocation.data, this.writeAllocationNode.translateOffset(this.totalBytesWritten), n3);
        if (n4 == -1) {
            if (bl) {
                return -1;
            }
            throw new EOFException();
        }
        this.postAppend(n4);
        return n4;
    }

    @Override
    public final void sampleData(ParsableByteArray parsableByteArray, int n2) {
        while (n2 > 0) {
            int n3 = this.preAppend(n2);
            parsableByteArray.readBytes(this.writeAllocationNode.allocation.data, this.writeAllocationNode.translateOffset(this.totalBytesWritten), n3);
            n2 -= n3;
            this.postAppend(n3);
        }
    }

    @Override
    public final void sampleMetadata(long l2, int n2, int n3, int n4, TrackOutput.CryptoData cryptoData) {
        if (this.pendingFormatAdjustment) {
            this.format(this.lastUnadjustedFormat);
        }
        if (this.pendingSplice) {
            if ((n2 & 1) != 0) {
                if (!this.metadataQueue.attemptSplice(l2)) {
                    return;
                }
                this.pendingSplice = false;
            } else {
                return;
            }
        }
        long l3 = l2 + this.sampleOffsetUs;
        long l4 = this.totalBytesWritten - (long)n3 - (long)n4;
        this.metadataQueue.commitSample(l3, n2, l4, n3, cryptoData);
    }

    public final boolean setReadPosition(int n2) {
        return this.metadataQueue.setReadPosition(n2);
    }

    public final void setSampleOffsetUs(long l2) {
        if (this.sampleOffsetUs != l2) {
            this.sampleOffsetUs = l2;
            this.pendingFormatAdjustment = true;
        }
    }

    public final void setUpstreamFormatChangeListener(UpstreamFormatChangedListener upstreamFormatChangedListener) {
        this.upstreamFormatChangeListener = upstreamFormatChangedListener;
    }

    public final void sourceId(int n2) {
        this.metadataQueue.sourceId(n2);
    }

    public final void splice() {
        this.pendingSplice = true;
    }

    private static final class AllocationNode {
        public Allocation allocation;
        public final long endPosition;
        public AllocationNode next;
        public final long startPosition;
        public boolean wasInitialized;

        public AllocationNode(long l2, int n2) {
            this.startPosition = l2;
            this.endPosition = l2 + (long)n2;
        }

        public final AllocationNode clear() {
            this.allocation = null;
            AllocationNode allocationNode = this.next;
            this.next = null;
            return allocationNode;
        }

        public final void initialize(Allocation allocation, AllocationNode allocationNode) {
            this.allocation = allocation;
            this.next = allocationNode;
            this.wasInitialized = true;
        }

        public final int translateOffset(long l2) {
            return (int)(l2 - this.startPosition) + this.allocation.offset;
        }
    }

    public static interface UpstreamFormatChangedListener {
        public void onUpstreamFormatChanged(Format var1);
    }

}

