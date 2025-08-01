/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.SparseArray
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.DummyTrackOutput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.source.chunk;

import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.DummyTrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

public final class ChunkExtractorWrapper
implements ExtractorOutput {
    private final SparseArray<BindingTrackOutput> bindingTrackOutputs;
    public final Extractor extractor;
    private boolean extractorInitialized;
    private final Format primaryTrackManifestFormat;
    private final int primaryTrackType;
    private Format[] sampleFormats;
    private SeekMap seekMap;
    private TrackOutputProvider trackOutputProvider;

    public ChunkExtractorWrapper(Extractor extractor, int n2, Format format) {
        this.extractor = extractor;
        this.primaryTrackType = n2;
        this.primaryTrackManifestFormat = format;
        this.bindingTrackOutputs = new SparseArray();
    }

    public final void endTracks() {
        Format[] arrformat = new Format[this.bindingTrackOutputs.size()];
        for (int i2 = 0; i2 < this.bindingTrackOutputs.size(); ++i2) {
            arrformat[i2] = ((BindingTrackOutput)this.bindingTrackOutputs.valueAt((int)i2)).sampleFormat;
        }
        this.sampleFormats = arrformat;
    }

    public final Format[] getSampleFormats() {
        return this.sampleFormats;
    }

    public final SeekMap getSeekMap() {
        return this.seekMap;
    }

    public final void init(TrackOutputProvider trackOutputProvider, long l2) {
        this.trackOutputProvider = trackOutputProvider;
        if (!this.extractorInitialized) {
            this.extractor.init((ExtractorOutput)this);
            if (l2 != -9223372036854775807L) {
                this.extractor.seek(0L, l2);
            }
            this.extractorInitialized = true;
            return;
        }
        Extractor extractor = this.extractor;
        if (l2 == -9223372036854775807L) {
            l2 = 0L;
        }
        extractor.seek(0L, l2);
        for (int i2 = 0; i2 < this.bindingTrackOutputs.size(); ++i2) {
            ((BindingTrackOutput)this.bindingTrackOutputs.valueAt(i2)).bind(trackOutputProvider);
        }
    }

    public final void seekMap(SeekMap seekMap) {
        this.seekMap = seekMap;
    }

    public final TrackOutput track(int n2, int n3) {
        BindingTrackOutput bindingTrackOutput = (BindingTrackOutput)this.bindingTrackOutputs.get(n2);
        if (bindingTrackOutput == null) {
            boolean bl = this.sampleFormats == null;
            Assertions.checkState((boolean)bl);
            Format format = n3 == this.primaryTrackType ? this.primaryTrackManifestFormat : null;
            bindingTrackOutput = new BindingTrackOutput(n2, n3, format);
            bindingTrackOutput.bind(this.trackOutputProvider);
            this.bindingTrackOutputs.put(n2, (Object)bindingTrackOutput);
        }
        return bindingTrackOutput;
    }

    private static final class BindingTrackOutput
    implements TrackOutput {
        private final int id;
        private final Format manifestFormat;
        public Format sampleFormat;
        private TrackOutput trackOutput;
        private final int type;

        public BindingTrackOutput(int n2, int n3, Format format) {
            this.id = n2;
            this.type = n3;
            this.manifestFormat = format;
        }

        public final void bind(TrackOutputProvider trackOutputProvider) {
            TrackOutput trackOutput;
            if (trackOutputProvider == null) {
                this.trackOutput = new DummyTrackOutput();
                return;
            }
            this.trackOutput = trackOutput = trackOutputProvider.track(this.id, this.type);
            Format format = this.sampleFormat;
            if (format != null) {
                trackOutput.format(format);
            }
        }

        @Override
        public final void format(Format format) {
            Format format2 = this.manifestFormat;
            if (format2 != null) {
                format = format.copyWithManifestFormatInfo(format2);
            }
            this.sampleFormat = format;
            this.trackOutput.format(format);
        }

        @Override
        public final int sampleData(ExtractorInput extractorInput, int n2, boolean bl) throws IOException, InterruptedException {
            return this.trackOutput.sampleData(extractorInput, n2, bl);
        }

        @Override
        public final void sampleData(ParsableByteArray parsableByteArray, int n2) {
            this.trackOutput.sampleData(parsableByteArray, n2);
        }

        @Override
        public final void sampleMetadata(long l2, int n2, int n3, int n4, TrackOutput.CryptoData cryptoData) {
            this.trackOutput.sampleMetadata(l2, n2, n3, n4, cryptoData);
        }
    }

    public static interface TrackOutputProvider {
        public TrackOutput track(int var1, int var2);
    }

}

