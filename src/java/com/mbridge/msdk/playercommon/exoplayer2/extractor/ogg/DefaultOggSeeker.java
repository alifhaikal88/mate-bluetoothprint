/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap$SeekPoints
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggSeeker
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.StreamReader
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.io.EOFException
 *  java.io.IOException
 *  java.lang.IllegalStateException
 *  java.lang.InterruptedException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekPoint;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggSeeker;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.StreamReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.EOFException;
import java.io.IOException;

final class DefaultOggSeeker
implements OggSeeker {
    private static final int DEFAULT_OFFSET = 30000;
    public static final int MATCH_BYTE_RANGE = 100000;
    public static final int MATCH_RANGE = 72000;
    private static final int STATE_IDLE = 3;
    private static final int STATE_READ_LAST_PAGE = 1;
    private static final int STATE_SEEK = 2;
    private static final int STATE_SEEK_TO_END;
    private long end;
    private long endGranule;
    private final long endPosition;
    private final OggPageHeader pageHeader = new OggPageHeader();
    private long positionBeforeSeekToEnd;
    private long start;
    private long startGranule;
    private final long startPosition;
    private int state;
    private final StreamReader streamReader;
    private long targetGranule;
    private long totalGranules;

    public DefaultOggSeeker(long l2, long l3, StreamReader streamReader, int n2, long l4) {
        boolean bl = l2 >= 0L && l3 > l2;
        Assertions.checkArgument((boolean)bl);
        this.streamReader = streamReader;
        this.startPosition = l2;
        this.endPosition = l3;
        if ((long)n2 == l3 - l2) {
            this.totalGranules = l4;
            this.state = 3;
            return;
        }
        this.state = 0;
    }

    private long getEstimatedPosition(long l2, long l3, long l4) {
        long l5 = this.endPosition;
        long l6 = this.startPosition;
        long l7 = l2 + (l3 * (l5 - l6) / this.totalGranules - l4);
        if (l7 >= l6) {
            l6 = l7;
        }
        if (l6 >= l5) {
            l6 = l5 - 1L;
        }
        return l6;
    }

    public final OggSeekMap createSeekMap() {
        long l2 = this.totalGranules LCMP 0L;
        OggSeekMap oggSeekMap = null;
        if (l2 != false) {
            oggSeekMap = new OggSeekMap();
        }
        return oggSeekMap;
    }

    public final long getNextSeekPosition(long l2, ExtractorInput extractorInput) throws IOException, InterruptedException {
        long l3 = this.start;
        long l4 = this.end;
        long l5 = 2L;
        if (l3 == l4) {
            return -(l5 + this.startGranule);
        }
        long l6 = extractorInput.getPosition();
        if (!this.skipToNextPage(extractorInput, this.end)) {
            long l7 = this.start;
            if (l7 != l6) {
                return l7;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.pageHeader.populate(extractorInput, false);
        extractorInput.resetPeekPosition();
        long l8 = l2 - this.pageHeader.granulePosition;
        int n2 = this.pageHeader.headerSize + this.pageHeader.bodySize;
        if (l8 >= 0L && l8 <= 72000L) {
            extractorInput.skipFully(n2);
            return -(l5 + this.pageHeader.granulePosition);
        }
        if (l8 < 0L) {
            this.end = l6;
            this.endGranule = this.pageHeader.granulePosition;
        } else {
            long l9 = extractorInput.getPosition();
            long l10 = n2;
            this.start = l9 + l10;
            this.startGranule = this.pageHeader.granulePosition;
            if (l10 + (this.end - this.start) < 100000L) {
                extractorInput.skipFully(n2);
                return -(l5 + this.startGranule);
            }
        }
        long l11 = this.end;
        long l12 = this.start;
        if (l11 - l12 < 100000L) {
            this.end = l12;
            return l12;
        }
        long l13 = n2;
        if (l8 > 0L) {
            l5 = 1L;
        }
        long l14 = l13 * l5;
        long l15 = extractorInput.getPosition() - l14;
        long l16 = this.end;
        long l17 = this.start;
        return Math.min((long)Math.max((long)(l15 + l8 * (l16 - l17) / (this.endGranule - this.startGranule)), (long)l17), (long)(this.end - 1L));
    }

    public final long read(ExtractorInput extractorInput) throws IOException, InterruptedException {
        int n2 = this.state;
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 == 3) {
                        return -1L;
                    }
                    throw new IllegalStateException();
                }
                long l2 = this.targetGranule;
                long l3 = 0L;
                if (l2 != l3) {
                    long l4 = this.getNextSeekPosition(l2, extractorInput);
                    if (l4 >= l3) {
                        return l4;
                    }
                    l3 = this.skipToPageOfGranule(extractorInput, this.targetGranule, -(l4 + 2L));
                }
                this.state = 3;
                return -(l3 + 2L);
            }
        } else {
            long l5;
            this.positionBeforeSeekToEnd = l5 = extractorInput.getPosition();
            this.state = 1;
            long l6 = this.endPosition - 65307L;
            if (l6 > l5) {
                return l6;
            }
        }
        this.totalGranules = this.readGranuleOfLastPage(extractorInput);
        this.state = 3;
        return this.positionBeforeSeekToEnd;
    }

    final long readGranuleOfLastPage(ExtractorInput extractorInput) throws IOException, InterruptedException {
        this.skipToNextPage(extractorInput);
        this.pageHeader.reset();
        while ((4 & this.pageHeader.type) != 4 && extractorInput.getPosition() < this.endPosition) {
            this.pageHeader.populate(extractorInput, false);
            extractorInput.skipFully(this.pageHeader.headerSize + this.pageHeader.bodySize);
        }
        return this.pageHeader.granulePosition;
    }

    public final void resetSeeking() {
        this.start = this.startPosition;
        this.end = this.endPosition;
        this.startGranule = 0L;
        this.endGranule = this.totalGranules;
    }

    final void skipToNextPage(ExtractorInput extractorInput) throws IOException, InterruptedException {
        if (this.skipToNextPage(extractorInput, this.endPosition)) {
            return;
        }
        throw new EOFException();
    }

    final boolean skipToNextPage(ExtractorInput extractorInput, long l2) throws IOException, InterruptedException {
        long l3 = Math.min((long)(l2 + 3L), (long)this.endPosition);
        int n2 = 2048;
        byte[] arrby = new byte[n2];
        do {
            int n3;
            long l4 = extractorInput.getPosition() + (long)n2;
            if (l4 > l3 && (n2 = (int)(l3 - extractorInput.getPosition())) < 4) {
                return false;
            }
            extractorInput.peekFully(arrby, 0, n2, false);
            for (int i2 = 0; i2 < (n3 = n2 - 3); ++i2) {
                if (arrby[i2] != 79 || arrby[i2 + 1] != 103 || arrby[i2 + 2] != 103 || arrby[i2 + 3] != 83) continue;
                extractorInput.skipFully(i2);
                return true;
            }
            extractorInput.skipFully(n3);
        } while (true);
    }

    final long skipToPageOfGranule(ExtractorInput extractorInput, long l2, long l3) throws IOException, InterruptedException {
        this.pageHeader.populate(extractorInput, false);
        while (this.pageHeader.granulePosition < l2) {
            extractorInput.skipFully(this.pageHeader.headerSize + this.pageHeader.bodySize);
            l3 = this.pageHeader.granulePosition;
            this.pageHeader.populate(extractorInput, false);
        }
        extractorInput.resetPeekPosition();
        return l3;
    }

    public final long startSeek(long l2) {
        int n2 = this.state;
        boolean bl = n2 == 3 || n2 == 2;
        Assertions.checkArgument((boolean)bl);
        long l3 = 0L;
        if (l2 != l3) {
            l3 = this.streamReader.convertTimeToGranule(l2);
        }
        this.targetGranule = l3;
        this.state = 2;
        this.resetSeeking();
        return this.targetGranule;
    }

    private class OggSeekMap
    implements SeekMap {
        private OggSeekMap() {
        }

        public long getDurationUs() {
            return DefaultOggSeeker.this.streamReader.convertGranuleToTime(DefaultOggSeeker.this.totalGranules);
        }

        public SeekMap.SeekPoints getSeekPoints(long l2) {
            if (l2 == 0L) {
                return new SeekMap.SeekPoints(new SeekPoint(0L, DefaultOggSeeker.this.startPosition));
            }
            long l3 = DefaultOggSeeker.this.streamReader.convertTimeToGranule(l2);
            DefaultOggSeeker defaultOggSeeker = DefaultOggSeeker.this;
            return new SeekMap.SeekPoints(new SeekPoint(l2, defaultOggSeeker.getEstimatedPosition(defaultOggSeeker.startPosition, l3, 30000L)));
        }

        public boolean isSeekable() {
            return true;
        }
    }

}

