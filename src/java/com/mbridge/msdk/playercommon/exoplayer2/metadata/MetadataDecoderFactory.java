/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataDecoder
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.emsg.EventMessageDecoder
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Decoder
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35.SpliceInfoDecoder
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.metadata;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataDecoder;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.emsg.EventMessageDecoder;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Decoder;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35.SpliceInfoDecoder;

public interface MetadataDecoderFactory {
    public static final MetadataDecoderFactory DEFAULT = new MetadataDecoderFactory(){

        @Override
        public final MetadataDecoder createDecoder(Format format) {
            String string = format.sampleMimeType;
            string.hashCode();
            int n2 = string.hashCode();
            int n3 = -1;
            switch (n2) {
                default: {
                    break;
                }
                case 1652648887: {
                    if (!string.equals((Object)"application/x-scte35")) break;
                    n3 = 2;
                    break;
                }
                case 1154383568: {
                    if (!string.equals((Object)"application/x-emsg")) break;
                    n3 = 1;
                    break;
                }
                case -1248341703: {
                    if (!string.equals((Object)"application/id3")) break;
                    n3 = 0;
                }
            }
            switch (n3) {
                default: {
                    throw new IllegalArgumentException("Attempted to create decoder for unsupported format");
                }
                case 2: {
                    return new SpliceInfoDecoder();
                }
                case 1: {
                    return new EventMessageDecoder();
                }
                case 0: 
            }
            return new Id3Decoder();
        }

        @Override
        public final boolean supportsFormat(Format format) {
            String string = format.sampleMimeType;
            return "application/id3".equals((Object)string) || "application/x-emsg".equals((Object)string) || "application/x-scte35".equals((Object)string);
            {
            }
        }
    };

    public MetadataDecoder createDecoder(Format var1);

    public boolean supportsFormat(Format var1);

}

