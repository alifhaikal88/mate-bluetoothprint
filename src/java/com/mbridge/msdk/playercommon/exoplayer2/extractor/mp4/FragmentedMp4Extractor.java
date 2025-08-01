/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  android.util.Pair
 *  android.util.SparseArray
 *  com.mbridge.msdk.playercommon.exoplayer2.C
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ChunkIndex
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Atom
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Atom$ContainerAtom
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Atom$LeafAtom
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Sniffer
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Track
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.TrackEncryptionBox
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.io.IOException
 *  java.lang.Integer
 *  java.lang.InterruptedException
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.annotation.Annotation
 *  java.util.ArrayDeque
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collections
 *  java.util.List
 *  java.util.UUID
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ChunkIndex;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorsFactory;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.PositionHolder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Atom;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.DefaultSampleValues;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Sniffer;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Track;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.TrackEncryptionBox;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.TrackFragment;
import com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.NalUnitUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.TimestampAdjuster;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public final class FragmentedMp4Extractor
implements Extractor {
    private static final Format EMSG_FORMAT;
    public static final ExtractorsFactory FACTORY;
    public static final int FLAG_ENABLE_EMSG_TRACK = 4;
    private static final int FLAG_SIDELOADED = 8;
    public static final int FLAG_WORKAROUND_EVERY_VIDEO_FRAME_IS_SYNC_FRAME = 1;
    public static final int FLAG_WORKAROUND_IGNORE_EDIT_LISTS = 16;
    public static final int FLAG_WORKAROUND_IGNORE_TFDT_BOX = 2;
    private static final byte[] PIFF_SAMPLE_ENCRYPTION_BOX_EXTENDED_TYPE;
    private static final int SAMPLE_GROUP_TYPE_seig = 0;
    private static final int STATE_READING_ATOM_HEADER = 0;
    private static final int STATE_READING_ATOM_PAYLOAD = 1;
    private static final int STATE_READING_ENCRYPTION_DATA = 2;
    private static final int STATE_READING_SAMPLE_CONTINUE = 4;
    private static final int STATE_READING_SAMPLE_START = 3;
    private static final String TAG = "FragmentedMp4Extractor";
    private final TrackOutput additionalEmsgTrackOutput;
    private ParsableByteArray atomData;
    private final ParsableByteArray atomHeader;
    private int atomHeaderBytesRead;
    private long atomSize;
    private int atomType;
    private TrackOutput[] cea608TrackOutputs;
    private final List<Format> closedCaptionFormats;
    private final ArrayDeque<Atom.ContainerAtom> containerAtoms;
    private TrackBundle currentTrackBundle;
    private long durationUs;
    private TrackOutput[] emsgTrackOutputs;
    private long endOfMdatPosition;
    private final byte[] extendedTypeScratch;
    private ExtractorOutput extractorOutput;
    private final int flags;
    private boolean haveOutputSeekMap;
    private final ParsableByteArray nalBuffer;
    private final ParsableByteArray nalPrefix;
    private final ParsableByteArray nalStartCode;
    private int parserState;
    private int pendingMetadataSampleBytes;
    private final ArrayDeque<MetadataSampleInfo> pendingMetadataSampleInfos;
    private long pendingSeekTimeUs;
    private boolean processSeiNalUnitPayload;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private int sampleSize;
    private long segmentIndexEarliestPresentationTimeUs;
    private final DrmInitData sideloadedDrmInitData;
    private final Track sideloadedTrack;
    private final TimestampAdjuster timestampAdjuster;
    private final SparseArray<TrackBundle> trackBundles;

    static {
        FACTORY = new ExtractorsFactory(){

            @Override
            public final Extractor[] createExtractors() {
                Extractor[] arrextractor = new Extractor[]{new FragmentedMp4Extractor()};
                return arrextractor;
            }
        };
        SAMPLE_GROUP_TYPE_seig = Util.getIntegerCodeForString("seig");
        PIFF_SAMPLE_ENCRYPTION_BOX_EXTENDED_TYPE = new byte[]{-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
        EMSG_FORMAT = Format.createSampleFormat(null, (String)"application/x-emsg", (long)Long.MAX_VALUE);
    }

    public FragmentedMp4Extractor() {
        this(0);
    }

    public FragmentedMp4Extractor(int n2) {
        this(n2, null);
    }

    public FragmentedMp4Extractor(int n2, TimestampAdjuster timestampAdjuster) {
        this(n2, timestampAdjuster, null, null);
    }

    public FragmentedMp4Extractor(int n2, TimestampAdjuster timestampAdjuster, Track track, DrmInitData drmInitData) {
        this(n2, timestampAdjuster, track, drmInitData, (List<Format>)Collections.emptyList());
    }

    public FragmentedMp4Extractor(int n2, TimestampAdjuster timestampAdjuster, Track track, DrmInitData drmInitData, List<Format> list) {
        this(n2, timestampAdjuster, track, drmInitData, list, null);
    }

    public FragmentedMp4Extractor(int n2, TimestampAdjuster timestampAdjuster, Track track, DrmInitData drmInitData, List<Format> list, TrackOutput trackOutput) {
        int n3 = track != null ? 8 : 0;
        this.flags = n2 | n3;
        this.timestampAdjuster = timestampAdjuster;
        this.sideloadedTrack = track;
        this.sideloadedDrmInitData = drmInitData;
        this.closedCaptionFormats = Collections.unmodifiableList(list);
        this.additionalEmsgTrackOutput = trackOutput;
        this.atomHeader = new ParsableByteArray(16);
        this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
        this.nalPrefix = new ParsableByteArray(5);
        this.nalBuffer = new ParsableByteArray();
        this.extendedTypeScratch = new byte[16];
        this.containerAtoms = new ArrayDeque();
        this.pendingMetadataSampleInfos = new ArrayDeque();
        this.trackBundles = new SparseArray();
        this.durationUs = -9223372036854775807L;
        this.pendingSeekTimeUs = -9223372036854775807L;
        this.segmentIndexEarliestPresentationTimeUs = -9223372036854775807L;
        this.enterReadingAtomHeaderState();
    }

    private void enterReadingAtomHeaderState() {
        this.parserState = 0;
        this.atomHeaderBytesRead = 0;
    }

    private DefaultSampleValues getDefaultSampleValues(SparseArray<DefaultSampleValues> sparseArray, int n2) {
        if (sparseArray.size() == 1) {
            return (DefaultSampleValues)sparseArray.valueAt(0);
        }
        return (DefaultSampleValues)Assertions.checkNotNull((Object)sparseArray.get(n2));
    }

    private static DrmInitData getDrmInitDataFromAtoms(List<Atom.LeafAtom> list) {
        int n2 = list.size();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < n2; ++i2) {
            UUID uUID;
            byte[] arrby;
            Atom.LeafAtom leafAtom = (Atom.LeafAtom)list.get(i2);
            if (leafAtom.type != Atom.TYPE_pssh) continue;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if ((uUID = PsshAtomUtil.parseUuid(arrby = leafAtom.data.data)) == null) {
                Log.w((String)TAG, (String)"Skipped pssh atom (failed to extract uuid)");
                continue;
            }
            arrayList.add((Object)new DrmInitData.SchemeData(uUID, "video/mp4", arrby));
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData((List<DrmInitData.SchemeData>)arrayList);
    }

    private static TrackBundle getNextFragmentRun(SparseArray<TrackBundle> sparseArray) {
        int n2 = sparseArray.size();
        TrackBundle trackBundle = null;
        long l2 = Long.MAX_VALUE;
        for (int i2 = 0; i2 < n2; ++i2) {
            long l3;
            TrackBundle trackBundle2 = (TrackBundle)sparseArray.valueAt(i2);
            if (trackBundle2.currentTrackRunIndex == trackBundle2.fragment.trunCount || (l3 = trackBundle2.fragment.trunDataPosition[trackBundle2.currentTrackRunIndex]) >= l2) continue;
            trackBundle = trackBundle2;
            l2 = l3;
        }
        return trackBundle;
    }

    private static TrackBundle getTrackBundle(SparseArray<TrackBundle> sparseArray, int n2) {
        if (sparseArray.size() == 1) {
            return (TrackBundle)sparseArray.valueAt(0);
        }
        return (TrackBundle)sparseArray.get(n2);
    }

    private void maybeInitExtraTracks() {
        TrackOutput[] arrtrackOutput = this.emsgTrackOutputs;
        int n2 = 0;
        if (arrtrackOutput == null) {
            int n3;
            TrackOutput[] arrtrackOutput2 = new TrackOutput[2];
            this.emsgTrackOutputs = arrtrackOutput2;
            TrackOutput trackOutput = this.additionalEmsgTrackOutput;
            if (trackOutput != null) {
                arrtrackOutput2[0] = trackOutput;
                n3 = 1;
            } else {
                n3 = 0;
            }
            if ((4 & this.flags) != 0) {
                int n4 = n3 + 1;
                arrtrackOutput2[n3] = this.extractorOutput.track(this.trackBundles.size(), 4);
                n3 = n4;
            }
            TrackOutput[] arrtrackOutput3 = (TrackOutput[])Arrays.copyOf((Object[])this.emsgTrackOutputs, (int)n3);
            this.emsgTrackOutputs = arrtrackOutput3;
            int n5 = arrtrackOutput3.length;
            for (int i2 = 0; i2 < n5; ++i2) {
                arrtrackOutput3[i2].format(EMSG_FORMAT);
            }
        }
        if (this.cea608TrackOutputs == null) {
            this.cea608TrackOutputs = new TrackOutput[this.closedCaptionFormats.size()];
            while (n2 < this.cea608TrackOutputs.length) {
                TrackOutput trackOutput = this.extractorOutput.track(n2 + (1 + this.trackBundles.size()), 3);
                trackOutput.format((Format)this.closedCaptionFormats.get(n2));
                this.cea608TrackOutputs[n2] = trackOutput;
                ++n2;
            }
        }
    }

    private void onContainerAtomRead(Atom.ContainerAtom containerAtom) throws ParserException {
        if (containerAtom.type == Atom.TYPE_moov) {
            this.onMoovContainerAtomRead(containerAtom);
            return;
        }
        if (containerAtom.type == Atom.TYPE_moof) {
            this.onMoofContainerAtomRead(containerAtom);
            return;
        }
        if (!this.containerAtoms.isEmpty()) {
            ((Atom.ContainerAtom)this.containerAtoms.peek()).add(containerAtom);
        }
    }

    private void onEmsgLeafAtomRead(ParsableByteArray parsableByteArray) {
        TrackOutput[] arrtrackOutput = this.emsgTrackOutputs;
        if (arrtrackOutput != null) {
            if (arrtrackOutput.length == 0) {
                return;
            }
            parsableByteArray.setPosition(12);
            int n2 = parsableByteArray.bytesLeft();
            parsableByteArray.readNullTerminatedString();
            parsableByteArray.readNullTerminatedString();
            long l2 = parsableByteArray.readUnsignedInt();
            long l3 = Util.scaleLargeTimestamp(parsableByteArray.readUnsignedInt(), 1000000L, l2);
            for (TrackOutput trackOutput : this.emsgTrackOutputs) {
                parsableByteArray.setPosition(12);
                trackOutput.sampleData(parsableByteArray, n2);
            }
            long l4 = this.segmentIndexEarliestPresentationTimeUs;
            if (l4 != -9223372036854775807L) {
                long l5 = l4 + l3;
                TimestampAdjuster timestampAdjuster = this.timestampAdjuster;
                if (timestampAdjuster != null) {
                    l5 = timestampAdjuster.adjustSampleTimestamp(l5);
                }
                long l6 = l5;
                TrackOutput[] arrtrackOutput2 = this.emsgTrackOutputs;
                int n3 = arrtrackOutput2.length;
                for (int i2 = 0; i2 < n3; ++i2) {
                    arrtrackOutput2[i2].sampleMetadata(l6, 1, n2, 0, null);
                }
            } else {
                this.pendingMetadataSampleInfos.addLast((Object)new MetadataSampleInfo(l3, n2));
                this.pendingMetadataSampleBytes = n2 + this.pendingMetadataSampleBytes;
            }
        }
    }

    private void onLeafAtomRead(Atom.LeafAtom leafAtom, long l2) throws ParserException {
        if (!this.containerAtoms.isEmpty()) {
            ((Atom.ContainerAtom)this.containerAtoms.peek()).add(leafAtom);
            return;
        }
        if (leafAtom.type == Atom.TYPE_sidx) {
            Pair<Long, ChunkIndex> pair = FragmentedMp4Extractor.parseSidx(leafAtom.data, l2);
            this.segmentIndexEarliestPresentationTimeUs = (Long)pair.first;
            this.extractorOutput.seekMap((SeekMap)pair.second);
            this.haveOutputSeekMap = true;
            return;
        }
        if (leafAtom.type == Atom.TYPE_emsg) {
            this.onEmsgLeafAtomRead(leafAtom.data);
        }
    }

    private void onMoofContainerAtomRead(Atom.ContainerAtom containerAtom) throws ParserException {
        FragmentedMp4Extractor.parseMoof(containerAtom, this.trackBundles, this.flags, this.extendedTypeScratch);
        DrmInitData drmInitData = this.sideloadedDrmInitData != null ? null : FragmentedMp4Extractor.getDrmInitDataFromAtoms((List<Atom.LeafAtom>)containerAtom.leafChildren);
        int n2 = 0;
        if (drmInitData != null) {
            int n3 = this.trackBundles.size();
            for (int i2 = 0; i2 < n3; ++i2) {
                ((TrackBundle)this.trackBundles.valueAt(i2)).updateDrmInitData(drmInitData);
            }
        }
        if (this.pendingSeekTimeUs != -9223372036854775807L) {
            int n4 = this.trackBundles.size();
            while (n2 < n4) {
                ((TrackBundle)this.trackBundles.valueAt(n2)).seek(this.pendingSeekTimeUs);
                ++n2;
            }
            this.pendingSeekTimeUs = -9223372036854775807L;
        }
    }

    private void onMoovContainerAtomRead(Atom.ContainerAtom containerAtom) throws ParserException {
        int n2;
        Track track = this.sideloadedTrack;
        boolean bl = true;
        boolean bl2 = track == null;
        Assertions.checkState((boolean)bl2, (Object)"Unexpected moov box.");
        DrmInitData drmInitData = this.sideloadedDrmInitData;
        if (drmInitData == null) {
            drmInitData = FragmentedMp4Extractor.getDrmInitDataFromAtoms((List<Atom.LeafAtom>)containerAtom.leafChildren);
        }
        Atom.ContainerAtom containerAtom2 = containerAtom.getContainerAtomOfType(Atom.TYPE_mvex);
        SparseArray sparseArray = new SparseArray();
        int n3 = containerAtom2.leafChildren.size();
        long l2 = -9223372036854775807L;
        for (int i2 = 0; i2 < n3; ++i2) {
            Atom.LeafAtom leafAtom = (Atom.LeafAtom)containerAtom2.leafChildren.get(i2);
            if (leafAtom.type == Atom.TYPE_trex) {
                Pair<Integer, DefaultSampleValues> pair = FragmentedMp4Extractor.parseTrex(leafAtom.data);
                sparseArray.put(((Integer)pair.first).intValue(), pair.second);
                continue;
            }
            if (leafAtom.type != Atom.TYPE_mehd) continue;
            l2 = FragmentedMp4Extractor.parseMehd(leafAtom.data);
        }
        SparseArray sparseArray2 = new SparseArray();
        int n4 = containerAtom.containerChildren.size();
        int n5 = 0;
        while (n5 < n4) {
            int n6;
            int n7;
            Atom.ContainerAtom containerAtom3 = (Atom.ContainerAtom)containerAtom.containerChildren.get(n5);
            if (containerAtom3.type == Atom.TYPE_trak) {
                Atom.LeafAtom leafAtom = containerAtom.getLeafAtomOfType(Atom.TYPE_mvhd);
                boolean bl3 = (16 & this.flags) != 0;
                long l3 = l2;
                DrmInitData drmInitData2 = drmInitData;
                n6 = n5;
                boolean bl4 = bl3;
                n7 = n4;
                Track track2 = AtomParsers.parseTrak(containerAtom3, leafAtom, l3, drmInitData2, bl4, false);
                if (track2 != null) {
                    sparseArray2.put(track2.id, (Object)track2);
                }
            } else {
                n6 = n5;
                n7 = n4;
            }
            n5 = n6 + 1;
            n4 = n7;
        }
        int n8 = sparseArray2.size();
        int n9 = this.trackBundles.size();
        if (n9 == 0) {
            for (n2 = 0; n2 < n8; ++n2) {
                Track track3 = (Track)sparseArray2.valueAt(n2);
                TrackBundle trackBundle = new TrackBundle(this.extractorOutput.track(n2, track3.type));
                trackBundle.init(track3, this.getDefaultSampleValues((SparseArray<DefaultSampleValues>)sparseArray, track3.id));
                this.trackBundles.put(track3.id, (Object)trackBundle);
                this.durationUs = Math.max((long)this.durationUs, (long)track3.durationUs);
            }
            this.maybeInitExtraTracks();
            this.extractorOutput.endTracks();
            return;
        }
        if (this.trackBundles.size() != n8) {
            bl = false;
        }
        Assertions.checkState((boolean)bl);
        while (n2 < n8) {
            Track track4 = (Track)sparseArray2.valueAt(n2);
            ((TrackBundle)this.trackBundles.get(track4.id)).init(track4, this.getDefaultSampleValues((SparseArray<DefaultSampleValues>)sparseArray, track4.id));
            ++n2;
        }
    }

    private void outputPendingMetadataSamples(long l2) {
        while (!this.pendingMetadataSampleInfos.isEmpty()) {
            MetadataSampleInfo metadataSampleInfo = (MetadataSampleInfo)this.pendingMetadataSampleInfos.removeFirst();
            this.pendingMetadataSampleBytes -= metadataSampleInfo.size;
            long l3 = l2 + metadataSampleInfo.presentationTimeDeltaUs;
            TimestampAdjuster timestampAdjuster = this.timestampAdjuster;
            if (timestampAdjuster != null) {
                l3 = timestampAdjuster.adjustSampleTimestamp(l3);
            }
            for (TrackOutput trackOutput : this.emsgTrackOutputs) {
                int n2 = metadataSampleInfo.size;
                int n3 = this.pendingMetadataSampleBytes;
                trackOutput.sampleMetadata(l3, 1, n2, n3, null);
            }
        }
    }

    private static long parseMehd(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        if (Atom.parseFullAtomVersion((int)parsableByteArray.readInt()) == 0) {
            return parsableByteArray.readUnsignedInt();
        }
        return parsableByteArray.readUnsignedLongToLong();
    }

    private static void parseMoof(Atom.ContainerAtom containerAtom, SparseArray<TrackBundle> sparseArray, int n2, byte[] arrby) throws ParserException {
        int n3 = containerAtom.containerChildren.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            Atom.ContainerAtom containerAtom2 = (Atom.ContainerAtom)containerAtom.containerChildren.get(i2);
            if (containerAtom2.type != Atom.TYPE_traf) continue;
            FragmentedMp4Extractor.parseTraf(containerAtom2, sparseArray, n2, arrby);
        }
    }

    private static void parseSaio(ParsableByteArray parsableByteArray, TrackFragment trackFragment) throws ParserException {
        int n2;
        parsableByteArray.setPosition(8);
        int n3 = parsableByteArray.readInt();
        if ((1 & Atom.parseFullAtomFlags((int)n3)) == 1) {
            parsableByteArray.skipBytes(8);
        }
        if ((n2 = parsableByteArray.readUnsignedIntToInt()) == 1) {
            int n4 = Atom.parseFullAtomVersion((int)n3);
            long l2 = trackFragment.auxiliaryDataPosition;
            long l3 = n4 == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
            trackFragment.auxiliaryDataPosition = l2 + l3;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unexpected saio entry count: ");
        stringBuilder.append(n2);
        throw new ParserException(stringBuilder.toString());
    }

    private static void parseSaiz(TrackEncryptionBox trackEncryptionBox, ParsableByteArray parsableByteArray, TrackFragment trackFragment) throws ParserException {
        ParserException parserException;
        int n2 = trackEncryptionBox.initializationVectorSize;
        parsableByteArray.setPosition(8);
        int n3 = Atom.parseFullAtomFlags((int)parsableByteArray.readInt());
        int n4 = 1;
        if ((n3 & n4) == n4) {
            parsableByteArray.skipBytes(8);
        }
        int n5 = parsableByteArray.readUnsignedByte();
        int n6 = parsableByteArray.readUnsignedIntToInt();
        if (n6 == trackFragment.sampleCount) {
            int n7;
            if (n5 == 0) {
                boolean[] arrbl = trackFragment.sampleHasSubsampleEncryptionTable;
                n7 = 0;
                for (int i2 = 0; i2 < n6; ++i2) {
                    int n8 = parsableByteArray.readUnsignedByte();
                    n7 += n8;
                    boolean bl = n8 > n2;
                    arrbl[i2] = bl;
                }
            } else {
                if (n5 <= n2) {
                    n4 = 0;
                }
                n7 = 0 + n5 * n6;
                Arrays.fill((boolean[])trackFragment.sampleHasSubsampleEncryptionTable, (int)0, (int)n6, (boolean)n4);
            }
            trackFragment.initEncryptionData(n7);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Length mismatch: ");
        stringBuilder.append(n6);
        stringBuilder.append(", ");
        stringBuilder.append(trackFragment.sampleCount);
        parserException = new ParserException(stringBuilder.toString());
        throw parserException;
    }

    private static void parseSenc(ParsableByteArray parsableByteArray, int n2, TrackFragment trackFragment) throws ParserException {
        parsableByteArray.setPosition(n2 + 8);
        int n3 = Atom.parseFullAtomFlags((int)parsableByteArray.readInt());
        if ((n3 & 1) == 0) {
            boolean bl = (n3 & 2) != 0;
            int n4 = parsableByteArray.readUnsignedIntToInt();
            if (n4 == trackFragment.sampleCount) {
                Arrays.fill((boolean[])trackFragment.sampleHasSubsampleEncryptionTable, (int)0, (int)n4, (boolean)bl);
                trackFragment.initEncryptionData(parsableByteArray.bytesLeft());
                trackFragment.fillEncryptionData(parsableByteArray);
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Length mismatch: ");
            stringBuilder.append(n4);
            stringBuilder.append(", ");
            stringBuilder.append(trackFragment.sampleCount);
            throw new ParserException(stringBuilder.toString());
        }
        throw new ParserException("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    private static void parseSenc(ParsableByteArray parsableByteArray, TrackFragment trackFragment) throws ParserException {
        FragmentedMp4Extractor.parseSenc(parsableByteArray, 0, trackFragment);
    }

    private static void parseSgpd(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, String string2, TrackFragment trackFragment) throws ParserException {
        parsableByteArray.setPosition(8);
        int n2 = parsableByteArray.readInt();
        int n3 = parsableByteArray.readInt();
        int n4 = SAMPLE_GROUP_TYPE_seig;
        if (n3 != n4) {
            return;
        }
        if (Atom.parseFullAtomVersion((int)n2) == 1) {
            parsableByteArray.skipBytes(4);
        }
        if (parsableByteArray.readInt() == 1) {
            parsableByteArray2.setPosition(8);
            int n5 = parsableByteArray2.readInt();
            if (parsableByteArray2.readInt() != n4) {
                return;
            }
            int n6 = Atom.parseFullAtomVersion((int)n5);
            if (n6 == 1) {
                if (parsableByteArray2.readUnsignedInt() == 0L) {
                    throw new ParserException("Variable length description in sgpd found (unsupported)");
                }
            } else if (n6 >= 2) {
                parsableByteArray2.skipBytes(4);
            }
            if (parsableByteArray2.readUnsignedInt() == 1L) {
                byte[] arrby;
                TrackEncryptionBox trackEncryptionBox;
                parsableByteArray2.skipBytes(1);
                int n7 = parsableByteArray2.readUnsignedByte();
                int n8 = (n7 & 240) >> 4;
                int n9 = n7 & 15;
                boolean bl = parsableByteArray2.readUnsignedByte() == 1;
                if (!bl) {
                    return;
                }
                int n10 = parsableByteArray2.readUnsignedByte();
                byte[] arrby2 = new byte[16];
                parsableByteArray2.readBytes(arrby2, 0, 16);
                if (bl && n10 == 0) {
                    int n11 = parsableByteArray2.readUnsignedByte();
                    byte[] arrby3 = new byte[n11];
                    parsableByteArray2.readBytes(arrby3, 0, n11);
                    arrby = arrby3;
                } else {
                    arrby = null;
                }
                trackFragment.definesEncryptionData = true;
                trackFragment.trackEncryptionBox = trackEncryptionBox = new TrackEncryptionBox(bl, string2, n10, arrby2, n8, n9, arrby);
                return;
            }
            throw new ParserException("Entry count in sgpd != 1 (unsupported).");
        }
        throw new ParserException("Entry count in sbgp != 1 (unsupported).");
    }

    private static Pair<Long, ChunkIndex> parseSidx(ParsableByteArray parsableByteArray, long l2) throws ParserException {
        long l3;
        long l4;
        parsableByteArray.setPosition(8);
        int n2 = Atom.parseFullAtomVersion((int)parsableByteArray.readInt());
        parsableByteArray.skipBytes(4);
        long l5 = parsableByteArray.readUnsignedInt();
        if (n2 == 0) {
            l4 = parsableByteArray.readUnsignedInt();
            l3 = parsableByteArray.readUnsignedInt();
        } else {
            l4 = parsableByteArray.readUnsignedLongToLong();
            l3 = parsableByteArray.readUnsignedLongToLong();
        }
        long l6 = l2 + l3;
        long l7 = l4;
        long l8 = l6;
        long l9 = Util.scaleLargeTimestamp(l7, 1000000L, l5);
        parsableByteArray.skipBytes(2);
        int n3 = parsableByteArray.readUnsignedShort();
        int[] arrn = new int[n3];
        long[] arrl = new long[n3];
        long[] arrl2 = new long[n3];
        long[] arrl3 = new long[n3];
        long l10 = l7;
        long l11 = l9;
        for (int i2 = 0; i2 < n3; ++i2) {
            int n4 = parsableByteArray.readInt();
            if ((n4 & Integer.MIN_VALUE) == 0) {
                long l12 = parsableByteArray.readUnsignedInt();
                arrn[i2] = n4 & Integer.MAX_VALUE;
                arrl[i2] = l8;
                arrl3[i2] = l11;
                long l13 = l10 + l12;
                long[] arrl4 = arrl2;
                long[] arrl5 = arrl3;
                int n5 = n3;
                int[] arrn2 = arrn;
                long[] arrl6 = arrl;
                long l14 = Util.scaleLargeTimestamp(l13, 1000000L, l5);
                arrl4[i2] = l14 - arrl5[i2];
                parsableByteArray.skipBytes(4);
                l8 += (long)arrn2[i2];
                arrn = arrn2;
                arrl3 = arrl5;
                arrl2 = arrl4;
                arrl = arrl6;
                n3 = n5;
                l10 = l13;
                l11 = l14;
                continue;
            }
            throw new ParserException("Unhandled indirect reference");
        }
        long[] arrl7 = arrl2;
        long[] arrl8 = arrl3;
        int[] arrn3 = arrn;
        long[] arrl9 = arrl;
        return Pair.create((Object)l9, (Object)new ChunkIndex(arrn3, arrl9, arrl7, arrl8));
    }

    private static long parseTfdt(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        if (Atom.parseFullAtomVersion((int)parsableByteArray.readInt()) == 1) {
            return parsableByteArray.readUnsignedLongToLong();
        }
        return parsableByteArray.readUnsignedInt();
    }

    private static TrackBundle parseTfhd(ParsableByteArray parsableByteArray, SparseArray<TrackBundle> sparseArray) {
        parsableByteArray.setPosition(8);
        int n2 = Atom.parseFullAtomFlags((int)parsableByteArray.readInt());
        TrackBundle trackBundle = FragmentedMp4Extractor.getTrackBundle(sparseArray, parsableByteArray.readInt());
        if (trackBundle == null) {
            return null;
        }
        if ((n2 & 1) != 0) {
            long l2;
            trackBundle.fragment.dataPosition = l2 = parsableByteArray.readUnsignedLongToLong();
            trackBundle.fragment.auxiliaryDataPosition = l2;
        }
        DefaultSampleValues defaultSampleValues = trackBundle.defaultSampleValues;
        int n3 = (n2 & 2) != 0 ? -1 + parsableByteArray.readUnsignedIntToInt() : defaultSampleValues.sampleDescriptionIndex;
        int n4 = (n2 & 8) != 0 ? parsableByteArray.readUnsignedIntToInt() : defaultSampleValues.duration;
        int n5 = (n2 & 16) != 0 ? parsableByteArray.readUnsignedIntToInt() : defaultSampleValues.size;
        int n6 = (n2 & 32) != 0 ? parsableByteArray.readUnsignedIntToInt() : defaultSampleValues.flags;
        trackBundle.fragment.header = new DefaultSampleValues(n3, n4, n5, n6);
        return trackBundle;
    }

    private static void parseTraf(Atom.ContainerAtom containerAtom, SparseArray<TrackBundle> sparseArray, int n2, byte[] arrby) throws ParserException {
        Atom.LeafAtom leafAtom;
        Atom.LeafAtom leafAtom2;
        TrackBundle trackBundle = FragmentedMp4Extractor.parseTfhd(containerAtom.getLeafAtomOfType((int)Atom.TYPE_tfhd).data, sparseArray);
        if (trackBundle == null) {
            return;
        }
        TrackFragment trackFragment = trackBundle.fragment;
        long l2 = trackFragment.nextFragmentDecodeTime;
        trackBundle.reset();
        if (containerAtom.getLeafAtomOfType(Atom.TYPE_tfdt) != null && (n2 & 2) == 0) {
            l2 = FragmentedMp4Extractor.parseTfdt(containerAtom.getLeafAtomOfType((int)Atom.TYPE_tfdt).data);
        }
        FragmentedMp4Extractor.parseTruns(containerAtom, trackBundle, l2, n2);
        TrackEncryptionBox trackEncryptionBox = trackBundle.track.getSampleDescriptionEncryptionBox(trackFragment.header.sampleDescriptionIndex);
        Atom.LeafAtom leafAtom3 = containerAtom.getLeafAtomOfType(Atom.TYPE_saiz);
        if (leafAtom3 != null) {
            FragmentedMp4Extractor.parseSaiz(trackEncryptionBox, leafAtom3.data, trackFragment);
        }
        if ((leafAtom = containerAtom.getLeafAtomOfType(Atom.TYPE_saio)) != null) {
            FragmentedMp4Extractor.parseSaio(leafAtom.data, trackFragment);
        }
        if ((leafAtom2 = containerAtom.getLeafAtomOfType(Atom.TYPE_senc)) != null) {
            FragmentedMp4Extractor.parseSenc(leafAtom2.data, trackFragment);
        }
        Atom.LeafAtom leafAtom4 = containerAtom.getLeafAtomOfType(Atom.TYPE_sbgp);
        Atom.LeafAtom leafAtom5 = containerAtom.getLeafAtomOfType(Atom.TYPE_sgpd);
        if (leafAtom4 != null && leafAtom5 != null) {
            ParsableByteArray parsableByteArray = leafAtom4.data;
            ParsableByteArray parsableByteArray2 = leafAtom5.data;
            String string2 = trackEncryptionBox != null ? trackEncryptionBox.schemeType : null;
            FragmentedMp4Extractor.parseSgpd(parsableByteArray, parsableByteArray2, string2, trackFragment);
        }
        int n3 = containerAtom.leafChildren.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            Atom.LeafAtom leafAtom6 = (Atom.LeafAtom)containerAtom.leafChildren.get(i2);
            if (leafAtom6.type != Atom.TYPE_uuid) continue;
            FragmentedMp4Extractor.parseUuid(leafAtom6.data, trackFragment, arrby);
        }
    }

    private static Pair<Integer, DefaultSampleValues> parseTrex(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(12);
        int n2 = parsableByteArray.readInt();
        int n3 = -1 + parsableByteArray.readUnsignedIntToInt();
        int n4 = parsableByteArray.readUnsignedIntToInt();
        int n5 = parsableByteArray.readUnsignedIntToInt();
        int n6 = parsableByteArray.readInt();
        return Pair.create((Object)n2, (Object)new DefaultSampleValues(n3, n4, n5, n6));
    }

    private static int parseTrun(TrackBundle trackBundle, int n2, long l2, int n3, ParsableByteArray parsableByteArray, int n4) {
        parsableByteArray.setPosition(8);
        int n5 = Atom.parseFullAtomFlags((int)parsableByteArray.readInt());
        Track track = trackBundle.track;
        TrackFragment trackFragment = trackBundle.fragment;
        DefaultSampleValues defaultSampleValues = trackFragment.header;
        trackFragment.trunLength[n2] = parsableByteArray.readUnsignedIntToInt();
        trackFragment.trunDataPosition[n2] = trackFragment.dataPosition;
        if ((n5 & 1) != 0) {
            long[] arrl = trackFragment.trunDataPosition;
            arrl[n2] = arrl[n2] + (long)parsableByteArray.readInt();
        }
        boolean bl = (n5 & 4) != 0;
        int n6 = defaultSampleValues.flags;
        if (bl) {
            n6 = parsableByteArray.readUnsignedIntToInt();
        }
        boolean bl2 = (n5 & 256) != 0;
        boolean bl3 = (n5 & 512) != 0;
        boolean bl4 = (n5 & 1024) != 0;
        boolean bl5 = (n5 & 2048) != 0;
        long[] arrl = track.editListDurations;
        long l3 = 0L;
        if (arrl != null && track.editListDurations.length == 1 && track.editListDurations[0] == l3) {
            l3 = Util.scaleLargeTimestamp(track.editListMediaTimes[0], 1000L, track.timescale);
        }
        int[] arrn = trackFragment.sampleSizeTable;
        int[] arrn2 = trackFragment.sampleCompositionTimeOffsetTable;
        long[] arrl2 = trackFragment.sampleDecodingTimeTable;
        boolean[] arrbl = trackFragment.sampleIsSyncFrameTable;
        int n7 = track.type;
        int n8 = n6;
        boolean bl6 = n7 == 2 && (n3 & 1) != 0;
        int n9 = n4 + trackFragment.trunLength[n2];
        long l4 = track.timescale;
        long l5 = l3;
        long l6 = n2 > 0 ? trackFragment.nextFragmentDecodeTime : l2;
        long l7 = l6;
        for (int i2 = n4; i2 < n9; ++i2) {
            boolean bl7;
            int n10;
            boolean bl8;
            boolean bl9;
            int n11;
            boolean bl10;
            boolean bl11;
            int n12 = bl2 ? parsableByteArray.readUnsignedIntToInt() : defaultSampleValues.duration;
            if (bl3) {
                int n13 = parsableByteArray.readUnsignedIntToInt();
                bl10 = bl2;
                n10 = n13;
            } else {
                bl10 = bl2;
                n10 = defaultSampleValues.size;
            }
            if (i2 == 0 && bl) {
                bl7 = bl;
                n11 = n8;
            } else if (bl4) {
                int n14 = parsableByteArray.readInt();
                bl7 = bl;
                n11 = n14;
            } else {
                bl7 = bl;
                n11 = defaultSampleValues.flags;
            }
            if (bl5) {
                bl9 = bl5;
                int n15 = parsableByteArray.readInt();
                bl11 = bl3;
                bl8 = bl4;
                arrn2[i2] = (int)(1000L * (long)n15 / l4);
            } else {
                bl9 = bl5;
                bl11 = bl3;
                bl8 = bl4;
                arrn2[i2] = 0;
            }
            arrl2[i2] = Util.scaleLargeTimestamp(l7, 1000L, l4) - l5;
            arrn[i2] = n10;
            boolean bl12 = (1 & n11 >> 16) == 0 && (!bl6 || i2 == 0);
            arrbl[i2] = bl12;
            long l8 = n12;
            long l9 = l4;
            long l10 = l8 + l7;
            l7 = l10;
            l4 = l9;
            bl2 = bl10;
            bl = bl7;
            bl5 = bl9;
            bl3 = bl11;
            bl4 = bl8;
        }
        trackFragment.nextFragmentDecodeTime = l7;
        return n9;
    }

    private static void parseTruns(Atom.ContainerAtom containerAtom, TrackBundle trackBundle, long l2, int n2) {
        List list = containerAtom.leafChildren;
        int n3 = list.size();
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        for (int i2 = 0; i2 < n3; ++i2) {
            Atom.LeafAtom leafAtom = (Atom.LeafAtom)list.get(i2);
            if (leafAtom.type != Atom.TYPE_trun) continue;
            ParsableByteArray parsableByteArray = leafAtom.data;
            parsableByteArray.setPosition(12);
            int n7 = parsableByteArray.readUnsignedIntToInt();
            if (n7 <= 0) continue;
            n6 += n7;
            ++n5;
        }
        trackBundle.currentTrackRunIndex = 0;
        trackBundle.currentSampleInTrackRun = 0;
        trackBundle.currentSampleIndex = 0;
        trackBundle.fragment.initTables(n5, n6);
        int n8 = 0;
        int n9 = 0;
        while (n4 < n3) {
            Atom.LeafAtom leafAtom = (Atom.LeafAtom)list.get(n4);
            if (leafAtom.type == Atom.TYPE_trun) {
                int n10 = n8 + 1;
                n9 = FragmentedMp4Extractor.parseTrun(trackBundle, n8, l2, n2, leafAtom.data, n9);
                n8 = n10;
            }
            ++n4;
        }
    }

    private static void parseUuid(ParsableByteArray parsableByteArray, TrackFragment trackFragment, byte[] arrby) throws ParserException {
        parsableByteArray.setPosition(8);
        parsableByteArray.readBytes(arrby, 0, 16);
        if (!Arrays.equals((byte[])arrby, (byte[])PIFF_SAMPLE_ENCRYPTION_BOX_EXTENDED_TYPE)) {
            return;
        }
        FragmentedMp4Extractor.parseSenc(parsableByteArray, 16, trackFragment);
    }

    private void processAtomEnded(long l2) throws ParserException {
        while (!this.containerAtoms.isEmpty() && ((Atom.ContainerAtom)this.containerAtoms.peek()).endPosition == l2) {
            this.onContainerAtomRead((Atom.ContainerAtom)this.containerAtoms.pop());
        }
        this.enterReadingAtomHeaderState();
    }

    private boolean readAtomHeader(ExtractorInput extractorInput) throws IOException, InterruptedException {
        ParserException parserException;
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
            long l4 = extractorInput.getPosition() - (long)this.atomHeaderBytesRead;
            if (this.atomType == Atom.TYPE_moof) {
                int n2 = this.trackBundles.size();
                for (int i2 = 0; i2 < n2; ++i2) {
                    TrackFragment trackFragment = ((TrackBundle)this.trackBundles.valueAt((int)i2)).fragment;
                    trackFragment.atomPosition = l4;
                    trackFragment.auxiliaryDataPosition = l4;
                    trackFragment.dataPosition = l4;
                }
            }
            if (this.atomType == Atom.TYPE_mdat) {
                this.currentTrackBundle = null;
                this.endOfMdatPosition = l4 + this.atomSize;
                if (!this.haveOutputSeekMap) {
                    this.extractorOutput.seekMap((SeekMap)new SeekMap.Unseekable(this.durationUs, l4));
                    this.haveOutputSeekMap = true;
                }
                this.parserState = 2;
                return true;
            }
            if (FragmentedMp4Extractor.shouldParseContainerAtom(this.atomType)) {
                long l5 = extractorInput.getPosition() + this.atomSize - 8L;
                this.containerAtoms.push((Object)new Atom.ContainerAtom(this.atomType, l5));
                if (this.atomSize == (long)this.atomHeaderBytesRead) {
                    this.processAtomEnded(l5);
                    return true;
                }
                this.enterReadingAtomHeaderState();
                return true;
            }
            if (FragmentedMp4Extractor.shouldParseLeafAtom(this.atomType)) {
                if (this.atomHeaderBytesRead == 8) {
                    long l6 = this.atomSize;
                    if (l6 <= Integer.MAX_VALUE) {
                        this.atomData = new ParsableByteArray((int)l6);
                        System.arraycopy((Object)this.atomHeader.data, (int)0, (Object)this.atomData.data, (int)0, (int)8);
                        this.parserState = 1;
                        return true;
                    }
                    throw new ParserException("Leaf atom with length > 2147483647 (unsupported).");
                }
                throw new ParserException("Leaf atom defines extended atom size (unsupported).");
            }
            if (this.atomSize <= Integer.MAX_VALUE) {
                this.atomData = null;
                this.parserState = 1;
                return true;
            }
            throw new ParserException("Skipping atom with length > 2147483647 (unsupported).");
        }
        parserException = new ParserException("Atom size less than header length (unsupported).");
        throw parserException;
    }

    private void readAtomPayload(ExtractorInput extractorInput) throws IOException, InterruptedException {
        int n2 = (int)this.atomSize - this.atomHeaderBytesRead;
        ParsableByteArray parsableByteArray = this.atomData;
        if (parsableByteArray != null) {
            extractorInput.readFully(parsableByteArray.data, 8, n2);
            this.onLeafAtomRead(new Atom.LeafAtom(this.atomType, this.atomData), extractorInput.getPosition());
        } else {
            extractorInput.skipFully(n2);
        }
        this.processAtomEnded(extractorInput.getPosition());
    }

    private void readEncryptionData(ExtractorInput extractorInput) throws IOException, InterruptedException {
        ParserException parserException;
        int n2 = this.trackBundles.size();
        TrackBundle trackBundle = null;
        long l2 = Long.MAX_VALUE;
        for (int i2 = 0; i2 < n2; ++i2) {
            TrackFragment trackFragment = ((TrackBundle)this.trackBundles.valueAt((int)i2)).fragment;
            if (!trackFragment.sampleEncryptionDataNeedsFill || trackFragment.auxiliaryDataPosition >= l2) continue;
            long l3 = trackFragment.auxiliaryDataPosition;
            trackBundle = (TrackBundle)this.trackBundles.valueAt(i2);
            l2 = l3;
        }
        if (trackBundle == null) {
            this.parserState = 3;
            return;
        }
        int n3 = (int)(l2 - extractorInput.getPosition());
        if (n3 >= 0) {
            extractorInput.skipFully(n3);
            trackBundle.fragment.fillEncryptionData(extractorInput);
            return;
        }
        parserException = new ParserException("Offset to encryption data was negative.");
        throw parserException;
    }

    private boolean readSample(ExtractorInput extractorInput) throws IOException, InterruptedException {
        int n2;
        TrackOutput.CryptoData cryptoData;
        int n3 = this.parserState;
        int n4 = 4;
        int n5 = 1;
        if (n3 == 3) {
            int n6;
            if (this.currentTrackBundle == null) {
                TrackBundle trackBundle = FragmentedMp4Extractor.getNextFragmentRun(this.trackBundles);
                if (trackBundle == null) {
                    int n7 = (int)(this.endOfMdatPosition - extractorInput.getPosition());
                    if (n7 >= 0) {
                        extractorInput.skipFully(n7);
                        this.enterReadingAtomHeaderState();
                        return false;
                    }
                    throw new ParserException("Offset to end of mdat was negative.");
                }
                int n8 = (int)(trackBundle.fragment.trunDataPosition[trackBundle.currentTrackRunIndex] - extractorInput.getPosition());
                if (n8 < 0) {
                    Log.w((String)TAG, (String)"Ignoring negative offset to sample data.");
                    n8 = 0;
                }
                extractorInput.skipFully(n8);
                this.currentTrackBundle = trackBundle;
            }
            this.sampleSize = this.currentTrackBundle.fragment.sampleSizeTable[this.currentTrackBundle.currentSampleIndex];
            if (this.currentTrackBundle.currentSampleIndex < this.currentTrackBundle.firstSampleToOutputIndex) {
                extractorInput.skipFully(this.sampleSize);
                this.currentTrackBundle.skipSampleEncryptionData();
                if (!this.currentTrackBundle.next()) {
                    this.currentTrackBundle = null;
                }
                this.parserState = 3;
                return (boolean)n5;
            }
            if (this.currentTrackBundle.track.sampleTransformation == n5) {
                this.sampleSize -= 8;
                extractorInput.skipFully(8);
            }
            this.sampleBytesWritten = n6 = this.currentTrackBundle.outputSampleEncryptionData();
            this.sampleSize = n6 + this.sampleSize;
            this.parserState = n4;
            this.sampleCurrentNalBytesRemaining = 0;
        }
        TrackFragment trackFragment = this.currentTrackBundle.fragment;
        Track track = this.currentTrackBundle.track;
        TrackOutput trackOutput = this.currentTrackBundle.output;
        int n9 = this.currentTrackBundle.currentSampleIndex;
        long l2 = 1000L * trackFragment.getSamplePresentationTime(n9);
        TimestampAdjuster timestampAdjuster = this.timestampAdjuster;
        if (timestampAdjuster != null) {
            l2 = timestampAdjuster.adjustSampleTimestamp(l2);
        }
        long l3 = l2;
        if (track.nalUnitLengthFieldLength != 0) {
            byte[] arrby = this.nalPrefix.data;
            arrby[0] = 0;
            arrby[n5] = 0;
            arrby[2] = 0;
            int n10 = n5 + track.nalUnitLengthFieldLength;
            int n11 = 4 - track.nalUnitLengthFieldLength;
            while (this.sampleBytesWritten < this.sampleSize) {
                int n12;
                int n13 = this.sampleCurrentNalBytesRemaining;
                if (n13 == 0) {
                    extractorInput.readFully(arrby, n11, n10);
                    this.nalPrefix.setPosition(0);
                    this.sampleCurrentNalBytesRemaining = this.nalPrefix.readUnsignedIntToInt() - n5;
                    this.nalStartCode.setPosition(0);
                    trackOutput.sampleData(this.nalStartCode, n4);
                    trackOutput.sampleData(this.nalPrefix, n5);
                    boolean bl = this.cea608TrackOutputs.length > 0 && NalUnitUtil.isNalUnitSei(track.format.sampleMimeType, arrby[n4]);
                    this.processSeiNalUnitPayload = bl;
                    this.sampleBytesWritten = 5 + this.sampleBytesWritten;
                    this.sampleSize = n11 + this.sampleSize;
                    continue;
                }
                if (this.processSeiNalUnitPayload) {
                    this.nalBuffer.reset(n13);
                    extractorInput.readFully(this.nalBuffer.data, 0, this.sampleCurrentNalBytesRemaining);
                    trackOutput.sampleData(this.nalBuffer, this.sampleCurrentNalBytesRemaining);
                    n12 = this.sampleCurrentNalBytesRemaining;
                    int n14 = NalUnitUtil.unescapeStream(this.nalBuffer.data, this.nalBuffer.limit());
                    this.nalBuffer.setPosition((int)"video/hevc".equals((Object)track.format.sampleMimeType));
                    this.nalBuffer.setLimit(n14);
                    CeaUtil.consume(l3, this.nalBuffer, this.cea608TrackOutputs);
                } else {
                    n12 = trackOutput.sampleData(extractorInput, n13, false);
                }
                this.sampleBytesWritten = n12 + this.sampleBytesWritten;
                this.sampleCurrentNalBytesRemaining -= n12;
                n4 = 4;
                n5 = 1;
            }
        } else {
            int n15;
            int n16;
            while ((n16 = this.sampleBytesWritten) < (n15 = this.sampleSize)) {
                this.sampleBytesWritten = trackOutput.sampleData(extractorInput, n15 - n16, false) + this.sampleBytesWritten;
            }
        }
        int n17 = trackFragment.sampleIsSyncFrameTable[n9];
        if (trackFragment.definesEncryptionData) {
            int n18 = n17 | 1073741824;
            TrackEncryptionBox trackEncryptionBox = trackFragment.trackEncryptionBox != null ? trackFragment.trackEncryptionBox : track.getSampleDescriptionEncryptionBox(trackFragment.header.sampleDescriptionIndex);
            TrackOutput.CryptoData cryptoData2 = trackEncryptionBox.cryptoData;
            n2 = n18;
            cryptoData = cryptoData2;
        } else {
            n2 = n17;
            cryptoData = null;
        }
        trackOutput.sampleMetadata(l3, n2, this.sampleSize, 0, cryptoData);
        this.outputPendingMetadataSamples(l3);
        if (!this.currentTrackBundle.next()) {
            this.currentTrackBundle = null;
        }
        this.parserState = 3;
        return true;
    }

    private static boolean shouldParseContainerAtom(int n2) {
        return n2 == Atom.TYPE_moov || n2 == Atom.TYPE_trak || n2 == Atom.TYPE_mdia || n2 == Atom.TYPE_minf || n2 == Atom.TYPE_stbl || n2 == Atom.TYPE_moof || n2 == Atom.TYPE_traf || n2 == Atom.TYPE_mvex || n2 == Atom.TYPE_edts;
        {
        }
    }

    private static boolean shouldParseLeafAtom(int n2) {
        return n2 == Atom.TYPE_hdlr || n2 == Atom.TYPE_mdhd || n2 == Atom.TYPE_mvhd || n2 == Atom.TYPE_sidx || n2 == Atom.TYPE_stsd || n2 == Atom.TYPE_tfdt || n2 == Atom.TYPE_tfhd || n2 == Atom.TYPE_tkhd || n2 == Atom.TYPE_trex || n2 == Atom.TYPE_trun || n2 == Atom.TYPE_pssh || n2 == Atom.TYPE_saiz || n2 == Atom.TYPE_saio || n2 == Atom.TYPE_senc || n2 == Atom.TYPE_uuid || n2 == Atom.TYPE_sbgp || n2 == Atom.TYPE_sgpd || n2 == Atom.TYPE_elst || n2 == Atom.TYPE_mehd || n2 == Atom.TYPE_emsg;
        {
        }
    }

    public final void init(ExtractorOutput extractorOutput) {
        this.extractorOutput = extractorOutput;
        Track track = this.sideloadedTrack;
        if (track != null) {
            TrackBundle trackBundle = new TrackBundle(extractorOutput.track(0, track.type));
            trackBundle.init(this.sideloadedTrack, new DefaultSampleValues(0, 0, 0, 0));
            this.trackBundles.put(0, (Object)trackBundle);
            this.maybeInitExtraTracks();
            this.extractorOutput.endTracks();
        }
    }

    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException, InterruptedException {
        do {
            int n2;
            if ((n2 = this.parserState) != 0) {
                if (n2 != 1) {
                    if (n2 != 2) {
                        if (!this.readSample(extractorInput)) continue;
                        return 0;
                    }
                    this.readEncryptionData(extractorInput);
                    continue;
                }
                this.readAtomPayload(extractorInput);
                continue;
            }
            if (!this.readAtomHeader(extractorInput)) break;
        } while (true);
        return -1;
    }

    public final void release() {
    }

    public final void seek(long l2, long l3) {
        int n2 = this.trackBundles.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            ((TrackBundle)this.trackBundles.valueAt(i2)).reset();
        }
        this.pendingMetadataSampleInfos.clear();
        this.pendingMetadataSampleBytes = 0;
        this.pendingSeekTimeUs = l3;
        this.containerAtoms.clear();
        this.enterReadingAtomHeaderState();
    }

    public final boolean sniff(ExtractorInput extractorInput) throws IOException, InterruptedException {
        return Sniffer.sniffFragmented((ExtractorInput)extractorInput);
    }

    public static @interface Flags {
    }

    private static final class MetadataSampleInfo {
        public final long presentationTimeDeltaUs;
        public final int size;

        public MetadataSampleInfo(long l2, int n2) {
            this.presentationTimeDeltaUs = l2;
            this.size = n2;
        }
    }

    private static final class TrackBundle {
        public int currentSampleInTrackRun;
        public int currentSampleIndex;
        public int currentTrackRunIndex;
        private final ParsableByteArray defaultInitializationVector;
        public DefaultSampleValues defaultSampleValues;
        private final ParsableByteArray encryptionSignalByte;
        public int firstSampleToOutputIndex;
        public final TrackFragment fragment;
        public final TrackOutput output;
        public Track track;

        public TrackBundle(TrackOutput trackOutput) {
            this.output = trackOutput;
            this.fragment = new TrackFragment();
            this.encryptionSignalByte = new ParsableByteArray(1);
            this.defaultInitializationVector = new ParsableByteArray();
        }

        private TrackEncryptionBox getEncryptionBox() {
            int n2 = this.fragment.header.sampleDescriptionIndex;
            if (this.fragment.trackEncryptionBox != null) {
                return this.fragment.trackEncryptionBox;
            }
            return this.track.getSampleDescriptionEncryptionBox(n2);
        }

        private void skipSampleEncryptionData() {
            if (!this.fragment.definesEncryptionData) {
                return;
            }
            ParsableByteArray parsableByteArray = this.fragment.sampleEncryptionData;
            TrackEncryptionBox trackEncryptionBox = this.getEncryptionBox();
            if (trackEncryptionBox.initializationVectorSize != 0) {
                parsableByteArray.skipBytes(trackEncryptionBox.initializationVectorSize);
            }
            if (this.fragment.sampleHasSubsampleEncryptionTable[this.currentSampleIndex]) {
                parsableByteArray.skipBytes(6 * parsableByteArray.readUnsignedShort());
            }
        }

        public final void init(Track track, DefaultSampleValues defaultSampleValues) {
            this.track = (Track)Assertions.checkNotNull((Object)track);
            this.defaultSampleValues = (DefaultSampleValues)Assertions.checkNotNull((Object)defaultSampleValues);
            this.output.format(track.format);
            this.reset();
        }

        public final boolean next() {
            int n2;
            this.currentSampleIndex = 1 + this.currentSampleIndex;
            this.currentSampleInTrackRun = n2 = 1 + this.currentSampleInTrackRun;
            int[] arrn = this.fragment.trunLength;
            int n3 = this.currentTrackRunIndex;
            if (n2 == arrn[n3]) {
                this.currentTrackRunIndex = n3 + 1;
                this.currentSampleInTrackRun = 0;
                return false;
            }
            return true;
        }

        public final int outputSampleEncryptionData() {
            int n2;
            ParsableByteArray parsableByteArray;
            if (!this.fragment.definesEncryptionData) {
                return 0;
            }
            TrackEncryptionBox trackEncryptionBox = this.getEncryptionBox();
            if (trackEncryptionBox.initializationVectorSize != 0) {
                parsableByteArray = this.fragment.sampleEncryptionData;
                n2 = trackEncryptionBox.initializationVectorSize;
            } else {
                byte[] arrby = trackEncryptionBox.defaultInitializationVector;
                this.defaultInitializationVector.reset(arrby, arrby.length);
                parsableByteArray = this.defaultInitializationVector;
                n2 = arrby.length;
            }
            boolean bl = this.fragment.sampleHasSubsampleEncryptionTable[this.currentSampleIndex];
            byte[] arrby = this.encryptionSignalByte.data;
            int n3 = bl ? 128 : 0;
            arrby[0] = (byte)(n3 | n2);
            this.encryptionSignalByte.setPosition(0);
            this.output.sampleData(this.encryptionSignalByte, 1);
            this.output.sampleData(parsableByteArray, n2);
            if (!bl) {
                return n2 + 1;
            }
            ParsableByteArray parsableByteArray2 = this.fragment.sampleEncryptionData;
            int n4 = parsableByteArray2.readUnsignedShort();
            parsableByteArray2.skipBytes(-2);
            int n5 = 2 + n4 * 6;
            this.output.sampleData(parsableByteArray2, n5);
            return n5 + (n2 + 1);
        }

        public final void reset() {
            this.fragment.reset();
            this.currentSampleIndex = 0;
            this.currentTrackRunIndex = 0;
            this.currentSampleInTrackRun = 0;
            this.firstSampleToOutputIndex = 0;
        }

        public final void seek(long l2) {
            long l3 = C.usToMs((long)l2);
            for (int i2 = this.currentSampleIndex; i2 < this.fragment.sampleCount && this.fragment.getSamplePresentationTime(i2) < l3; ++i2) {
                if (!this.fragment.sampleIsSyncFrameTable[i2]) continue;
                this.firstSampleToOutputIndex = i2;
            }
        }

        public final void updateDrmInitData(DrmInitData drmInitData) {
            TrackEncryptionBox trackEncryptionBox = this.track.getSampleDescriptionEncryptionBox(this.fragment.header.sampleDescriptionIndex);
            String string2 = trackEncryptionBox != null ? trackEncryptionBox.schemeType : null;
            this.output.format(this.track.format.copyWithDrmInitData(drmInitData.copyWithSchemeType(string2)));
        }
    }

}

