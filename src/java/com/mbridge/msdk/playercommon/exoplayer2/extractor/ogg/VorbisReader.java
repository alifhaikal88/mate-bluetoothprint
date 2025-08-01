/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.StreamReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.VorbisUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

final class VorbisReader
extends StreamReader {
    private VorbisUtil.CommentHeader commentHeader;
    private int previousPacketBlockSize;
    private boolean seenFirstAudioPacket;
    private VorbisUtil.VorbisIdHeader vorbisIdHeader;
    private VorbisSetup vorbisSetup;

    VorbisReader() {
    }

    static void appendNumberOfSamples(ParsableByteArray parsableByteArray, long l2) {
        parsableByteArray.setLimit(4 + parsableByteArray.limit());
        parsableByteArray.data[-4 + parsableByteArray.limit()] = (byte)(l2 & 255L);
        parsableByteArray.data[-3 + parsableByteArray.limit()] = (byte)(255L & l2 >>> 8);
        parsableByteArray.data[-2 + parsableByteArray.limit()] = (byte)(255L & l2 >>> 16);
        parsableByteArray.data[-1 + parsableByteArray.limit()] = (byte)(255L & l2 >>> 24);
    }

    private static int decodeBlockSize(byte by, VorbisSetup vorbisSetup) {
        int n2 = VorbisReader.readBits(by, vorbisSetup.iLogModes, 1);
        if (!vorbisSetup.modes[n2].blockFlag) {
            return vorbisSetup.idHeader.blockSize0;
        }
        return vorbisSetup.idHeader.blockSize1;
    }

    static int readBits(byte by, int n2, int n3) {
        return by >> n3 & 255 >>> 8 - n2;
    }

    public static boolean verifyBitstreamType(ParsableByteArray parsableByteArray) {
        try {
            boolean bl = VorbisUtil.verifyVorbisHeaderCapturePattern(1, parsableByteArray, true);
            return bl;
        }
        catch (ParserException parserException) {
            return false;
        }
    }

    @Override
    protected final void onSeekEnd(long l2) {
        super.onSeekEnd(l2);
        boolean bl = l2 != 0L;
        this.seenFirstAudioPacket = bl;
        VorbisUtil.VorbisIdHeader vorbisIdHeader = this.vorbisIdHeader;
        int n2 = 0;
        if (vorbisIdHeader != null) {
            n2 = vorbisIdHeader.blockSize0;
        }
        this.previousPacketBlockSize = n2;
    }

    @Override
    protected final long preparePayload(ParsableByteArray parsableByteArray) {
        if ((1 & parsableByteArray.data[0]) == 1) {
            return -1L;
        }
        int n2 = VorbisReader.decodeBlockSize(parsableByteArray.data[0], this.vorbisSetup);
        boolean bl = this.seenFirstAudioPacket;
        int n3 = 0;
        if (bl) {
            n3 = (n2 + this.previousPacketBlockSize) / 4;
        }
        long l2 = n3;
        VorbisReader.appendNumberOfSamples(parsableByteArray, l2);
        this.seenFirstAudioPacket = true;
        this.previousPacketBlockSize = n2;
        return l2;
    }

    @Override
    protected final boolean readHeaders(ParsableByteArray parsableByteArray, long l2, StreamReader.SetupData setupData) throws IOException, InterruptedException {
        VorbisSetup vorbisSetup;
        if (this.vorbisSetup != null) {
            return false;
        }
        this.vorbisSetup = vorbisSetup = this.readSetupHeaders(parsableByteArray);
        if (vorbisSetup == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)this.vorbisSetup.idHeader.data);
        arrayList.add((Object)this.vorbisSetup.setupHeaderData);
        setupData.format = Format.createAudioSampleFormat(null, (String)"audio/vorbis", null, (int)this.vorbisSetup.idHeader.bitrateNominal, (int)-1, (int)this.vorbisSetup.idHeader.channels, (int)((int)this.vorbisSetup.idHeader.sampleRate), (List)arrayList, null, (int)0, null);
        return true;
    }

    final VorbisSetup readSetupHeaders(ParsableByteArray parsableByteArray) throws IOException {
        if (this.vorbisIdHeader == null) {
            this.vorbisIdHeader = VorbisUtil.readVorbisIdentificationHeader(parsableByteArray);
            return null;
        }
        if (this.commentHeader == null) {
            this.commentHeader = VorbisUtil.readVorbisCommentHeader(parsableByteArray);
            return null;
        }
        byte[] arrby = new byte[parsableByteArray.limit()];
        System.arraycopy((Object)parsableByteArray.data, (int)0, (Object)arrby, (int)0, (int)parsableByteArray.limit());
        VorbisUtil.Mode[] arrmode = VorbisUtil.readVorbisModes(parsableByteArray, this.vorbisIdHeader.channels);
        int n2 = VorbisUtil.iLog(-1 + arrmode.length);
        VorbisSetup vorbisSetup = new VorbisSetup(this.vorbisIdHeader, this.commentHeader, arrby, arrmode, n2);
        return vorbisSetup;
    }

    @Override
    protected final void reset(boolean bl) {
        super.reset(bl);
        if (bl) {
            this.vorbisSetup = null;
            this.vorbisIdHeader = null;
            this.commentHeader = null;
        }
        this.previousPacketBlockSize = 0;
        this.seenFirstAudioPacket = false;
    }

    static final class VorbisSetup {
        public final VorbisUtil.CommentHeader commentHeader;
        public final int iLogModes;
        public final VorbisUtil.VorbisIdHeader idHeader;
        public final VorbisUtil.Mode[] modes;
        public final byte[] setupHeaderData;

        public VorbisSetup(VorbisUtil.VorbisIdHeader vorbisIdHeader, VorbisUtil.CommentHeader commentHeader, byte[] arrby, VorbisUtil.Mode[] arrmode, int n2) {
            this.idHeader = vorbisIdHeader;
            this.commentHeader = commentHeader;
            this.setupHeaderData = arrby;
            this.modes = arrmode;
            this.iLogModes = n2;
        }
    }

}

