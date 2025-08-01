/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.SparseArray
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collections
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.TimestampAdjuster;
import java.util.Collections;
import java.util.List;

public interface TsPayloadReader {
    public void consume(ParsableByteArray var1, boolean var2) throws ParserException;

    public void init(TimestampAdjuster var1, ExtractorOutput var2, TrackIdGenerator var3);

    public void seek();

    public static final class DvbSubtitleInfo {
        public final byte[] initializationData;
        public final String language;
        public final int type;

        public DvbSubtitleInfo(String string2, int n2, byte[] arrby) {
            this.language = string2;
            this.type = n2;
            this.initializationData = arrby;
        }
    }

    public static final class EsInfo {
        public final byte[] descriptorBytes;
        public final List<DvbSubtitleInfo> dvbSubtitleInfos;
        public final String language;
        public final int streamType;

        public EsInfo(int n2, String string2, List<DvbSubtitleInfo> list, byte[] arrby) {
            this.streamType = n2;
            this.language = string2;
            List list2 = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
            this.dvbSubtitleInfos = list2;
            this.descriptorBytes = arrby;
        }
    }

    public static interface Factory {
        public SparseArray<TsPayloadReader> createInitialPayloadReaders();

        public TsPayloadReader createPayloadReader(int var1, EsInfo var2);
    }

    public static final class TrackIdGenerator {
        private static final int ID_UNSET = Integer.MIN_VALUE;
        private final int firstTrackId;
        private String formatId;
        private final String formatIdPrefix;
        private int trackId;
        private final int trackIdIncrement;

        public TrackIdGenerator(int n2, int n3) {
            this(Integer.MIN_VALUE, n2, n3);
        }

        public TrackIdGenerator(int n2, int n3, int n4) {
            String string2;
            if (n2 != Integer.MIN_VALUE) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(n2);
                stringBuilder.append("/");
                string2 = stringBuilder.toString();
            } else {
                string2 = "";
            }
            this.formatIdPrefix = string2;
            this.firstTrackId = n3;
            this.trackIdIncrement = n4;
            this.trackId = Integer.MIN_VALUE;
        }

        private void maybeThrowUninitializedError() {
            if (this.trackId != Integer.MIN_VALUE) {
                return;
            }
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }

        public final void generateNewId() {
            int n2 = this.trackId;
            int n3 = n2 == Integer.MIN_VALUE ? this.firstTrackId : n2 + this.trackIdIncrement;
            this.trackId = n3;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.formatIdPrefix);
            stringBuilder.append(this.trackId);
            this.formatId = stringBuilder.toString();
        }

        public final String getFormatId() {
            this.maybeThrowUninitializedError();
            return this.formatId;
        }

        public final int getTrackId() {
            this.maybeThrowUninitializedError();
            return this.trackId;
        }
    }

}

