/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Atom
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Atom$ContainerAtom
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Atom$LeafAtom
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Sniffer
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Track
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.io.IOException
 *  java.lang.IllegalStateException
 *  java.lang.InterruptedException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.annotation.Annotation
 *  java.util.ArrayDeque
 *  java.util.ArrayList
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorsFactory;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.GaplessInfoHolder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.PositionHolder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekPoint;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Atom;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Sniffer;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Track;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.TrackSampleTable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.NalUnitUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public final class Mp4Extractor
implements Extractor,
SeekMap {
    private static final int BRAND_QUICKTIME = 0;
    public static final ExtractorsFactory FACTORY = new ExtractorsFactory(){

        @Override
        public final Extractor[] createExtractors() {
            Extractor[] arrextractor = new Extractor[]{new Mp4Extractor()};
            return arrextractor;
        }
    };
    public static final int FLAG_WORKAROUND_IGNORE_EDIT_LISTS = 1;
    private static final long MAXIMUM_READ_AHEAD_BYTES_STREAM = 0xA00000L;
    private static final long RELOAD_MINIMUM_SEEK_DISTANCE = 262144L;
    private static final int STATE_READING_ATOM_HEADER = 0;
    private static final int STATE_READING_ATOM_PAYLOAD = 1;
    private static final int STATE_READING_SAMPLE = 2;
    private long[][] accumulatedSampleSizes;
    private ParsableByteArray atomData;
    private final ParsableByteArray atomHeader;
    private int atomHeaderBytesRead;
    private long atomSize;
    private int atomType;
    private final ArrayDeque<Atom.ContainerAtom> containerAtoms;
    private long durationUs;
    private ExtractorOutput extractorOutput;
    private int firstVideoTrackIndex;
    private final int flags;
    private boolean isQuickTime;
    private final ParsableByteArray nalLength;
    private final ParsableByteArray nalStartCode;
    private int parserState;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private int sampleTrackIndex;
    private Mp4Track[] tracks;

    static {
        BRAND_QUICKTIME = Util.getIntegerCodeForString("qt  ");
    }

    public Mp4Extractor() {
        this(0);
    }

    public Mp4Extractor(int n2) {
        this.flags = n2;
        this.atomHeader = new ParsableByteArray(16);
        this.containerAtoms = new ArrayDeque();
        this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
        this.nalLength = new ParsableByteArray(4);
        this.sampleTrackIndex = -1;
    }

    private static long[][] calculateAccumulatedSampleSizes(Mp4Track[] arrmp4Track) {
        long[][] arrarrl = new long[arrmp4Track.length][];
        int[] arrn = new int[arrmp4Track.length];
        long[] arrl = new long[arrmp4Track.length];
        boolean[] arrbl = new boolean[arrmp4Track.length];
        for (int i2 = 0; i2 < arrmp4Track.length; ++i2) {
            arrarrl[i2] = new long[arrmp4Track[i2].sampleTable.sampleCount];
            arrl[i2] = arrmp4Track[i2].sampleTable.timestampsUs[0];
        }
        long l2 = 0L;
        int n2 = 0;
        while (n2 < arrmp4Track.length) {
            int n3;
            long l3 = Long.MAX_VALUE;
            int n4 = -1;
            for (int i3 = 0; i3 < arrmp4Track.length; ++i3) {
                if (arrbl[i3] || arrl[i3] > l3) continue;
                l3 = arrl[i3];
                n4 = i3;
            }
            int n5 = arrn[n4];
            arrarrl[n4][n5] = l2;
            l2 += (long)arrmp4Track[n4].sampleTable.sizes[n5];
            arrn[n4] = n3 = n5 + 1;
            if (n3 < arrarrl[n4].length) {
                arrl[n4] = arrmp4Track[n4].sampleTable.timestampsUs[n3];
                continue;
            }
            arrbl[n4] = true;
            ++n2;
        }
        return arrarrl;
    }

    private void enterReadingAtomHeaderState() {
        this.parserState = 0;
        this.atomHeaderBytesRead = 0;
    }

    private static int getSynchronizationSampleIndex(TrackSampleTable trackSampleTable, long l2) {
        int n2 = trackSampleTable.getIndexOfEarlierOrEqualSynchronizationSample(l2);
        if (n2 == -1) {
            n2 = trackSampleTable.getIndexOfLaterOrEqualSynchronizationSample(l2);
        }
        return n2;
    }

    private int getTrackIndexOfNextReadSample(long l2) {
        Mp4Track[] arrmp4Track;
        int n2 = -1;
        int n3 = -1;
        long l3 = Long.MAX_VALUE;
        boolean bl = true;
        long l4 = Long.MAX_VALUE;
        boolean bl2 = true;
        long l5 = Long.MAX_VALUE;
        for (int i2 = 0; i2 < (arrmp4Track = this.tracks).length; ++i2) {
            Mp4Track mp4Track = arrmp4Track[i2];
            int n4 = mp4Track.sampleIndex;
            if (n4 == mp4Track.sampleTable.sampleCount) continue;
            long l6 = mp4Track.sampleTable.offsets[n4];
            long l7 = this.accumulatedSampleSizes[i2][n4];
            long l8 = l6 - l2;
            boolean bl3 = l8 < 0L || l8 >= 262144L;
            if (!bl3 && bl2 || bl3 == bl2 && l8 < l5) {
                bl2 = bl3;
                l5 = l8;
                n3 = i2;
                l4 = l7;
            }
            if (l7 >= l3) continue;
            bl = bl3;
            n2 = i2;
            l3 = l7;
        }
        if (l3 == Long.MAX_VALUE || !bl || l4 < l3 + 0xA00000L) {
            n2 = n3;
        }
        return n2;
    }

    private ArrayList<TrackSampleTable> getTrackSampleTables(Atom.ContainerAtom containerAtom, GaplessInfoHolder gaplessInfoHolder, boolean bl) throws ParserException {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < containerAtom.containerChildren.size(); ++i2) {
            Track track;
            Atom.ContainerAtom containerAtom2 = (Atom.ContainerAtom)containerAtom.containerChildren.get(i2);
            if (containerAtom2.type != Atom.TYPE_trak || (track = AtomParsers.parseTrak(containerAtom2, containerAtom.getLeafAtomOfType(Atom.TYPE_mvhd), -9223372036854775807L, null, bl, this.isQuickTime)) == null) continue;
            TrackSampleTable trackSampleTable = AtomParsers.parseStbl(track, containerAtom2.getContainerAtomOfType(Atom.TYPE_mdia).getContainerAtomOfType(Atom.TYPE_minf).getContainerAtomOfType(Atom.TYPE_stbl), gaplessInfoHolder);
            if (trackSampleTable.sampleCount == 0) continue;
            arrayList.add((Object)trackSampleTable);
        }
        return arrayList;
    }

    private static long maybeAdjustSeekOffset(TrackSampleTable trackSampleTable, long l2, long l3) {
        int n2 = Mp4Extractor.getSynchronizationSampleIndex(trackSampleTable, l2);
        if (n2 == -1) {
            return l3;
        }
        return Math.min((long)trackSampleTable.offsets[n2], (long)l3);
    }

    private void processAtomEnded(long l2) throws ParserException {
        while (!this.containerAtoms.isEmpty() && ((Atom.ContainerAtom)this.containerAtoms.peek()).endPosition == l2) {
            Atom.ContainerAtom containerAtom = (Atom.ContainerAtom)this.containerAtoms.pop();
            if (containerAtom.type == Atom.TYPE_moov) {
                this.processMoovAtom(containerAtom);
                this.containerAtoms.clear();
                this.parserState = 2;
                continue;
            }
            if (this.containerAtoms.isEmpty()) continue;
            ((Atom.ContainerAtom)this.containerAtoms.peek()).add(containerAtom);
        }
        if (this.parserState != 2) {
            this.enterReadingAtomHeaderState();
        }
    }

    private static boolean processFtypAtom(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        if (parsableByteArray.readInt() == BRAND_QUICKTIME) {
            return true;
        }
        parsableByteArray.skipBytes(4);
        while (parsableByteArray.bytesLeft() > 0) {
            if (parsableByteArray.readInt() != BRAND_QUICKTIME) continue;
            return true;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    private void processMoovAtom(Atom.ContainerAtom var1) throws ParserException {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl64 : ALOAD : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    private boolean readAtomHeader(ExtractorInput extractorInput) throws IOException, InterruptedException {
        long l2;
        if (this.atomHeaderBytesRead == 0) {
            if (!extractorInput.readFully(this.atomHeader.data, 0, 8, true)) {
                return false;
            }
            this.atomHeaderBytesRead = 8;
            this.atomHeader.setPosition(0);
            this.atomSize = this.atomHeader.readUnsignedInt();
            this.atomType = this.atomHeader.readInt();
        }
        if ((l2 = this.atomSize) == 1L) {
            extractorInput.readFully(this.atomHeader.data, 8, 8);
            this.atomHeaderBytesRead = 8 + this.atomHeaderBytesRead;
            this.atomSize = this.atomHeader.readUnsignedLongToLong();
        } else if (l2 == 0L) {
            long l3 = extractorInput.getLength();
            if (l3 == -1L && !this.containerAtoms.isEmpty()) {
                l3 = ((Atom.ContainerAtom)this.containerAtoms.peek()).endPosition;
            }
            if (l3 != -1L) {
                this.atomSize = l3 - extractorInput.getPosition() + (long)this.atomHeaderBytesRead;
            }
        }
        if (this.atomSize >= (long)this.atomHeaderBytesRead) {
            if (Mp4Extractor.shouldParseContainerAtom(this.atomType)) {
                long l4 = extractorInput.getPosition() + this.atomSize - (long)this.atomHeaderBytesRead;
                this.containerAtoms.push((Object)new Atom.ContainerAtom(this.atomType, l4));
                if (this.atomSize == (long)this.atomHeaderBytesRead) {
                    this.processAtomEnded(l4);
                    return true;
                }
                this.enterReadingAtomHeaderState();
                return true;
            }
            if (Mp4Extractor.shouldParseLeafAtom(this.atomType)) {
                boolean bl = this.atomHeaderBytesRead == 8;
                Assertions.checkState((boolean)bl);
                boolean bl2 = this.atomSize <= Integer.MAX_VALUE;
                Assertions.checkState((boolean)bl2);
                this.atomData = new ParsableByteArray((int)this.atomSize);
                System.arraycopy((Object)this.atomHeader.data, (int)0, (Object)this.atomData.data, (int)0, (int)8);
                this.parserState = 1;
                return true;
            }
            this.atomData = null;
            this.parserState = 1;
            return true;
        }
        throw new ParserException("Atom size less than header length (unsupported).");
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private boolean readAtomPayload(ExtractorInput var1_1, PositionHolder var2_2) throws IOException, InterruptedException {
        block5 : {
            var3_3 = this.atomSize - (long)this.atomHeaderBytesRead;
            var5_4 = var3_3 + var1_1.getPosition();
            var7_5 = this.atomData;
            if (var7_5 == null) break block5;
            var1_1.readFully(var7_5.data, this.atomHeaderBytesRead, (int)var3_3);
            if (this.atomType == Atom.TYPE_ftyp) {
                this.isQuickTime = Mp4Extractor.processFtypAtom(this.atomData);
            } else if (!this.containerAtoms.isEmpty()) {
                ((Atom.ContainerAtom)this.containerAtoms.peek()).add(new Atom.LeafAtom(this.atomType, this.atomData));
            }
            ** GOTO lbl15
        }
        if (var3_3 < 262144L) {
            var1_1.skipFully((int)var3_3);
lbl15: // 3 sources:
            var8_6 = false;
        } else {
            var2_2.position = var3_3 + var1_1.getPosition();
            var8_6 = true;
        }
        this.processAtomEnded(var5_4);
        if (var8_6 == false) return false;
        if (this.parserState == 2) return false;
        return true;
    }

    private int readSample(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException, InterruptedException {
        long l2 = extractorInput.getPosition();
        if (this.sampleTrackIndex == -1) {
            int n2;
            this.sampleTrackIndex = n2 = this.getTrackIndexOfNextReadSample(l2);
            if (n2 == -1) {
                return -1;
            }
        }
        Mp4Track mp4Track = this.tracks[this.sampleTrackIndex];
        TrackOutput trackOutput = mp4Track.trackOutput;
        int n3 = mp4Track.sampleIndex;
        long l3 = mp4Track.sampleTable.offsets[n3];
        int n4 = mp4Track.sampleTable.sizes[n3];
        long l4 = l3 - l2 + (long)this.sampleBytesWritten;
        if (l4 >= 0L && l4 < 262144L) {
            if (mp4Track.track.sampleTransformation == 1) {
                l4 += 8L;
                n4 -= 8;
            }
            extractorInput.skipFully((int)l4);
            if (mp4Track.track.nalUnitLengthFieldLength != 0) {
                byte[] arrby = this.nalLength.data;
                arrby[0] = 0;
                arrby[1] = 0;
                arrby[2] = 0;
                int n5 = mp4Track.track.nalUnitLengthFieldLength;
                int n6 = 4 - mp4Track.track.nalUnitLengthFieldLength;
                while (this.sampleBytesWritten < n4) {
                    int n7 = this.sampleCurrentNalBytesRemaining;
                    if (n7 == 0) {
                        extractorInput.readFully(this.nalLength.data, n6, n5);
                        this.nalLength.setPosition(0);
                        this.sampleCurrentNalBytesRemaining = this.nalLength.readUnsignedIntToInt();
                        this.nalStartCode.setPosition(0);
                        trackOutput.sampleData(this.nalStartCode, 4);
                        this.sampleBytesWritten = 4 + this.sampleBytesWritten;
                        n4 += n6;
                        continue;
                    }
                    int n8 = trackOutput.sampleData(extractorInput, n7, false);
                    this.sampleBytesWritten = n8 + this.sampleBytesWritten;
                    this.sampleCurrentNalBytesRemaining -= n8;
                }
            } else {
                int n9;
                while ((n9 = this.sampleBytesWritten) < n4) {
                    int n10 = trackOutput.sampleData(extractorInput, n4 - n9, false);
                    this.sampleBytesWritten = n10 + this.sampleBytesWritten;
                    this.sampleCurrentNalBytesRemaining -= n10;
                }
            }
            int n11 = n4;
            trackOutput.sampleMetadata(mp4Track.sampleTable.timestampsUs[n3], mp4Track.sampleTable.flags[n3], n11, 0, null);
            mp4Track.sampleIndex = 1 + mp4Track.sampleIndex;
            this.sampleTrackIndex = -1;
            this.sampleBytesWritten = 0;
            this.sampleCurrentNalBytesRemaining = 0;
            return 0;
        }
        positionHolder.position = l3;
        return 1;
    }

    private static boolean shouldParseContainerAtom(int n2) {
        return n2 == Atom.TYPE_moov || n2 == Atom.TYPE_trak || n2 == Atom.TYPE_mdia || n2 == Atom.TYPE_minf || n2 == Atom.TYPE_stbl || n2 == Atom.TYPE_edts;
        {
        }
    }

    private static boolean shouldParseLeafAtom(int n2) {
        return n2 == Atom.TYPE_mdhd || n2 == Atom.TYPE_mvhd || n2 == Atom.TYPE_hdlr || n2 == Atom.TYPE_stsd || n2 == Atom.TYPE_stts || n2 == Atom.TYPE_stss || n2 == Atom.TYPE_ctts || n2 == Atom.TYPE_elst || n2 == Atom.TYPE_stsc || n2 == Atom.TYPE_stsz || n2 == Atom.TYPE_stz2 || n2 == Atom.TYPE_stco || n2 == Atom.TYPE_co64 || n2 == Atom.TYPE_tkhd || n2 == Atom.TYPE_ftyp || n2 == Atom.TYPE_udta;
        {
        }
    }

    private void updateSampleIndices(long l2) {
        for (Mp4Track mp4Track : this.tracks) {
            TrackSampleTable trackSampleTable = mp4Track.sampleTable;
            int n2 = trackSampleTable.getIndexOfEarlierOrEqualSynchronizationSample(l2);
            if (n2 == -1) {
                n2 = trackSampleTable.getIndexOfLaterOrEqualSynchronizationSample(l2);
            }
            mp4Track.sampleIndex = n2;
        }
    }

    @Override
    public final long getDurationUs() {
        return this.durationUs;
    }

    @Override
    public final SeekMap.SeekPoints getSeekPoints(long l2) {
        Mp4Track[] arrmp4Track;
        long l3;
        long l4;
        long l5;
        Mp4Track[] arrmp4Track2 = this.tracks;
        if (arrmp4Track2.length == 0) {
            return new SeekMap.SeekPoints(SeekPoint.START);
        }
        int n2 = this.firstVideoTrackIndex;
        if (n2 != -1) {
            int n3;
            long l6;
            TrackSampleTable trackSampleTable = arrmp4Track2[n2].sampleTable;
            int n4 = Mp4Extractor.getSynchronizationSampleIndex(trackSampleTable, l2);
            if (n4 == -1) {
                return new SeekMap.SeekPoints(SeekPoint.START);
            }
            long l7 = trackSampleTable.timestampsUs[n4];
            l3 = trackSampleTable.offsets[n4];
            if (l7 < l2 && n4 < -1 + trackSampleTable.sampleCount && (n3 = trackSampleTable.getIndexOfLaterOrEqualSynchronizationSample(l2)) != -1 && n3 != n4) {
                l5 = trackSampleTable.timestampsUs[n3];
                l6 = trackSampleTable.offsets[n3];
            } else {
                l6 = -1L;
                l5 = -9223372036854775807L;
            }
            l4 = l6;
            l2 = l7;
        } else {
            l3 = Long.MAX_VALUE;
            l4 = -1L;
            l5 = -9223372036854775807L;
        }
        for (int i2 = 0; i2 < (arrmp4Track = this.tracks).length; ++i2) {
            if (i2 == this.firstVideoTrackIndex) continue;
            TrackSampleTable trackSampleTable = arrmp4Track[i2].sampleTable;
            long l8 = Mp4Extractor.maybeAdjustSeekOffset(trackSampleTable, l2, l3);
            if (l5 != -9223372036854775807L) {
                l4 = Mp4Extractor.maybeAdjustSeekOffset(trackSampleTable, l5, l4);
            }
            l3 = l8;
        }
        SeekPoint seekPoint = new SeekPoint(l2, l3);
        if (l5 == -9223372036854775807L) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(l5, l4));
    }

    public final void init(ExtractorOutput extractorOutput) {
        this.extractorOutput = extractorOutput;
    }

    @Override
    public final boolean isSeekable() {
        return true;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public final int read(ExtractorInput var1_1, PositionHolder var2_2) throws IOException, InterruptedException {
        do lbl-1000: // 3 sources:
        {
            if ((var3_3 = this.parserState) == 0) continue;
            if (var3_3 != 1) {
                if (var3_3 != 2) throw new IllegalStateException();
                return this.readSample(var1_1, var2_2);
            }
            if (!this.readAtomPayload(var1_1, var2_2)) ** GOTO lbl-1000
            return 1;
        } while (this.readAtomHeader(var1_1));
        return -1;
    }

    public final void release() {
    }

    public final void seek(long l2, long l3) {
        this.containerAtoms.clear();
        this.atomHeaderBytesRead = 0;
        this.sampleTrackIndex = -1;
        this.sampleBytesWritten = 0;
        this.sampleCurrentNalBytesRemaining = 0;
        if (l2 == 0L) {
            this.enterReadingAtomHeaderState();
            return;
        }
        if (this.tracks != null) {
            this.updateSampleIndices(l3);
        }
    }

    public final boolean sniff(ExtractorInput extractorInput) throws IOException, InterruptedException {
        return Sniffer.sniffUnfragmented((ExtractorInput)extractorInput);
    }

    public static @interface Flags {
    }

    private static final class Mp4Track {
        public int sampleIndex;
        public final TrackSampleTable sampleTable;
        public final Track track;
        public final TrackOutput trackOutput;

        public Mp4Track(Track track, TrackSampleTable trackSampleTable, TrackOutput trackOutput) {
            this.track = track;
            this.sampleTable = trackSampleTable;
            this.trackOutput = trackOutput;
        }
    }

    private static @interface State {
    }

}

