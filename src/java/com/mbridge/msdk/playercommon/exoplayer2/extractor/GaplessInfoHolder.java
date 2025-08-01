/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata$Entry
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.CommentFrame
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Decoder
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Decoder$FramePredicate
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.InternalFrame
 *  java.lang.Object
 *  java.lang.String
 *  java.util.regex.Pattern
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.CommentFrame;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Decoder;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.InternalFrame;
import java.util.regex.Pattern;

public final class GaplessInfoHolder {
    private static final Pattern GAPLESS_COMMENT_PATTERN;
    private static final String GAPLESS_DESCRIPTION = "iTunSMPB";
    private static final String GAPLESS_DOMAIN = "com.apple.iTunes";
    public static final Id3Decoder.FramePredicate GAPLESS_INFO_ID3_FRAME_PREDICATE;
    public int encoderDelay = -1;
    public int encoderPadding = -1;

    static {
        GAPLESS_INFO_ID3_FRAME_PREDICATE = new Id3Decoder.FramePredicate(){

            public final boolean evaluate(int n2, int n3, int n4, int n5, int n6) {
                return n3 == 67 && n4 == 79 && n5 == 77 && (n6 == 77 || n2 == 2);
            }
        };
        GAPLESS_COMMENT_PATTERN = Pattern.compile((String)"^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    }

    /*
     * Exception decompiling
     */
    private boolean setFromComment(String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl32.1 : ICONST_0 : trying to set 1 previously set to 0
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

    public final boolean hasGaplessInfo() {
        return this.encoderDelay != -1 && this.encoderPadding != -1;
    }

    public final boolean setFromMetadata(Metadata metadata) {
        for (int i2 = 0; i2 < metadata.length(); ++i2) {
            Metadata.Entry entry = metadata.get(i2);
            if (entry instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame)entry;
                if (!GAPLESS_DESCRIPTION.equals((Object)commentFrame.description) || !this.setFromComment(commentFrame.text)) continue;
                return true;
            }
            if (!(entry instanceof InternalFrame)) continue;
            InternalFrame internalFrame = (InternalFrame)entry;
            if (!GAPLESS_DOMAIN.equals((Object)internalFrame.domain) || !GAPLESS_DESCRIPTION.equals((Object)internalFrame.description) || !this.setFromComment(internalFrame.text)) continue;
            return true;
        }
        return false;
    }

    public final boolean setFromXingHeaderValue(int n2) {
        int n3 = n2 >> 12;
        int n4 = n2 & 4095;
        if (n3 <= 0 && n4 <= 0) {
            return false;
        }
        this.encoderDelay = n3;
        this.encoderPadding = n4;
        return true;
    }

}

