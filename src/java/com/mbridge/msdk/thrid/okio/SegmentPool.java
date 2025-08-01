/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.thrid.okio.Segment
 *  java.lang.Class
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 */
package com.mbridge.msdk.thrid.okio;

import com.mbridge.msdk.thrid.okio.Segment;

final class SegmentPool {
    static final long MAX_SIZE = 65536L;
    static long byteCount;
    static Segment next;

    private SegmentPool() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static void recycle(Segment segment) {
        if (segment.next == null && segment.prev == null) {
            if (segment.shared) {
                return;
            }
            Class<SegmentPool> class_ = SegmentPool.class;
            synchronized (SegmentPool.class) {
                long l2 = byteCount;
                if (l2 + 8192L > 65536L) {
                    // ** MonitorExit[var4_1] (shouldn't be in output)
                    return;
                }
                byteCount = l2 + 8192L;
                segment.next = next;
                segment.limit = 0;
                segment.pos = 0;
                next = segment;
                // ** MonitorExit[var4_1] (shouldn't be in output)
                return;
            }
        }
        throw new IllegalArgumentException();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static Segment take() {
        Class<SegmentPool> class_ = SegmentPool.class;
        synchronized (SegmentPool.class) {
            Segment segment = next;
            if (segment != null) {
                next = segment.next;
                segment.next = null;
                byteCount -= 8192L;
                // ** MonitorExit[var2] (shouldn't be in output)
                return segment;
            }
            // ** MonitorExit[var2] (shouldn't be in output)
            return new Segment();
        }
    }
}

