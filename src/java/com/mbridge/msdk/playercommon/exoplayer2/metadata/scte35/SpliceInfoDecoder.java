/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata$Entry
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35.SpliceInsertCommand
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35.SpliceNullCommand
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35.SpliceScheduleCommand
 *  com.mbridge.msdk.playercommon.exoplayer2.util.TimestampAdjuster
 *  java.lang.Object
 *  java.nio.ByteBuffer
 */
package com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35;

import com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataDecoder;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35.PrivateCommand;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35.SpliceInsertCommand;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35.SpliceNullCommand;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35.SpliceScheduleCommand;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35.TimeSignalCommand;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableBitArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.TimestampAdjuster;
import java.nio.ByteBuffer;

public final class SpliceInfoDecoder
implements MetadataDecoder {
    private static final int TYPE_PRIVATE_COMMAND = 255;
    private static final int TYPE_SPLICE_INSERT = 5;
    private static final int TYPE_SPLICE_NULL = 0;
    private static final int TYPE_SPLICE_SCHEDULE = 4;
    private static final int TYPE_TIME_SIGNAL = 6;
    private final ParsableByteArray sectionData = new ParsableByteArray();
    private final ParsableBitArray sectionHeader = new ParsableBitArray();
    private TimestampAdjuster timestampAdjuster;

    @Override
    public final Metadata decode(MetadataInputBuffer metadataInputBuffer) throws MetadataDecoderException {
        if (this.timestampAdjuster == null || metadataInputBuffer.subsampleOffsetUs != this.timestampAdjuster.getTimestampOffsetUs()) {
            TimestampAdjuster timestampAdjuster;
            this.timestampAdjuster = timestampAdjuster = new TimestampAdjuster(metadataInputBuffer.timeUs);
            timestampAdjuster.adjustSampleTimestamp(metadataInputBuffer.timeUs - metadataInputBuffer.subsampleOffsetUs);
        }
        ByteBuffer byteBuffer = metadataInputBuffer.data;
        byte[] arrby = byteBuffer.array();
        int n2 = byteBuffer.limit();
        this.sectionData.reset(arrby, n2);
        this.sectionHeader.reset(arrby, n2);
        this.sectionHeader.skipBits(39);
        long l2 = (long)this.sectionHeader.readBits(1) << 32 | (long)this.sectionHeader.readBits(32);
        this.sectionHeader.skipBits(20);
        int n3 = this.sectionHeader.readBits(12);
        int n4 = this.sectionHeader.readBits(8);
        this.sectionData.skipBytes(14);
        Object object = n4 != 0 ? (n4 != 255 ? (n4 != 4 ? (n4 != 5 ? (n4 != 6 ? null : TimeSignalCommand.parseFromSection(this.sectionData, l2, this.timestampAdjuster)) : SpliceInsertCommand.parseFromSection((ParsableByteArray)this.sectionData, (long)l2, (TimestampAdjuster)this.timestampAdjuster)) : SpliceScheduleCommand.parseFromSection((ParsableByteArray)this.sectionData)) : PrivateCommand.parseFromSection(this.sectionData, n3, l2)) : new SpliceNullCommand();
        if (object == null) {
            return new Metadata(new Metadata.Entry[0]);
        }
        return new Metadata(new Metadata.Entry[]{object});
    }
}

