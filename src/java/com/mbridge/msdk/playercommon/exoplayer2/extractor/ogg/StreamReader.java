/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggSeeker
 *  java.io.IOException
 *  java.lang.IllegalStateException
 *  java.lang.InterruptedException
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.PositionHolder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPacket;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggSeeker;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

abstract class StreamReader {
    private static final int STATE_END_OF_INPUT = 3;
    private static final int STATE_READ_HEADERS = 0;
    private static final int STATE_READ_PAYLOAD = 2;
    private static final int STATE_SKIP_HEADERS = 1;
    private long currentGranule;
    private ExtractorOutput extractorOutput;
    private boolean formatSet;
    private long lengthOfReadPacket;
    private final OggPacket oggPacket = new OggPacket();
    private OggSeeker oggSeeker;
    private long payloadStartPosition;
    private int sampleRate;
    private boolean seekMapSet;
    private SetupData setupData;
    private int state;
    private long targetGranule;
    private TrackOutput trackOutput;

    private int readHeaders(ExtractorInput extractorInput) throws IOException, InterruptedException {
        boolean bl = true;
        while (bl) {
            if (!this.oggPacket.populate(extractorInput)) {
                this.state = 3;
                return -1;
            }
            this.lengthOfReadPacket = extractorInput.getPosition() - this.payloadStartPosition;
            bl = this.readHeaders(this.oggPacket.getPayload(), this.payloadStartPosition, this.setupData);
            if (!bl) continue;
            this.payloadStartPosition = extractorInput.getPosition();
        }
        this.sampleRate = this.setupData.format.sampleRate;
        if (!this.formatSet) {
            this.trackOutput.format(this.setupData.format);
            this.formatSet = true;
        }
        if (this.setupData.oggSeeker != null) {
            this.oggSeeker = this.setupData.oggSeeker;
        } else if (extractorInput.getLength() == -1L) {
            this.oggSeeker = new UnseekableOggSeeker();
        } else {
            OggPageHeader oggPageHeader = this.oggPacket.getPageHeader();
            DefaultOggSeeker defaultOggSeeker = new DefaultOggSeeker(this.payloadStartPosition, extractorInput.getLength(), this, oggPageHeader.headerSize + oggPageHeader.bodySize, oggPageHeader.granulePosition);
            this.oggSeeker = defaultOggSeeker;
        }
        this.setupData = null;
        this.state = 2;
        this.oggPacket.trimPayload();
        return 0;
    }

    private int readPayload(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException, InterruptedException {
        long l2;
        long l3 = this.oggSeeker.read(extractorInput);
        if (l3 >= 0L) {
            positionHolder.position = l3;
            return 1;
        }
        if (l3 < -1L) {
            this.onSeekEnd(-(l3 + 2L));
        }
        if (!this.seekMapSet) {
            SeekMap seekMap = this.oggSeeker.createSeekMap();
            this.extractorOutput.seekMap(seekMap);
            this.seekMapSet = true;
        }
        if (this.lengthOfReadPacket <= 0L && !this.oggPacket.populate(extractorInput)) {
            this.state = 3;
            return -1;
        }
        this.lengthOfReadPacket = 0L;
        ParsableByteArray parsableByteArray = this.oggPacket.getPayload();
        long l4 = this.preparePayload(parsableByteArray);
        if (l4 >= 0L && (l2 = this.currentGranule) + l4 >= this.targetGranule) {
            long l5 = this.convertGranuleToTime(l2);
            this.trackOutput.sampleData(parsableByteArray, parsableByteArray.limit());
            this.trackOutput.sampleMetadata(l5, 1, parsableByteArray.limit(), 0, null);
            this.targetGranule = -1L;
        }
        this.currentGranule = l4 + this.currentGranule;
        return 0;
    }

    protected long convertGranuleToTime(long l2) {
        return l2 * 1000000L / (long)this.sampleRate;
    }

    protected long convertTimeToGranule(long l2) {
        return l2 * (long)this.sampleRate / 1000000L;
    }

    void init(ExtractorOutput extractorOutput, TrackOutput trackOutput) {
        this.extractorOutput = extractorOutput;
        this.trackOutput = trackOutput;
        this.reset(true);
    }

    protected void onSeekEnd(long l2) {
        this.currentGranule = l2;
    }

    protected abstract long preparePayload(ParsableByteArray var1);

    final int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException, InterruptedException {
        int n2 = this.state;
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 == 2) {
                    return this.readPayload(extractorInput, positionHolder);
                }
                throw new IllegalStateException();
            }
            extractorInput.skipFully((int)this.payloadStartPosition);
            this.state = 2;
            return 0;
        }
        return this.readHeaders(extractorInput);
    }

    protected abstract boolean readHeaders(ParsableByteArray var1, long var2, SetupData var4) throws IOException, InterruptedException;

    protected void reset(boolean bl) {
        if (bl) {
            this.setupData = new SetupData();
            this.payloadStartPosition = 0L;
            this.state = 0;
        } else {
            this.state = 1;
        }
        this.targetGranule = -1L;
        this.currentGranule = 0L;
    }

    final void seek(long l2, long l3) {
        this.oggPacket.reset();
        if (l2 == 0L) {
            this.reset(true ^ this.seekMapSet);
            return;
        }
        if (this.state != 0) {
            this.targetGranule = this.oggSeeker.startSeek(l3);
            this.state = 2;
        }
    }

    static class SetupData {
        Format format;
        OggSeeker oggSeeker;

        SetupData() {
        }
    }

    private static final class UnseekableOggSeeker
    implements OggSeeker {
        private UnseekableOggSeeker() {
        }

        public final SeekMap createSeekMap() {
            return new SeekMap.Unseekable(-9223372036854775807L);
        }

        public final long read(ExtractorInput extractorInput) throws IOException, InterruptedException {
            return -1L;
        }

        public final long startSeek(long l2) {
            return 0L;
        }
    }

}

