/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.playercommon.exoplayer2.source.chunk;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource;

public final class ChunkedTrackBlacklistUtil {
    public static final long DEFAULT_TRACK_BLACKLIST_MS = 60000L;
    private static final String TAG = "ChunkedTrackBlacklist";

    private ChunkedTrackBlacklistUtil() {
    }

    public static boolean maybeBlacklistTrack(TrackSelection trackSelection, int n2, Exception exception) {
        return ChunkedTrackBlacklistUtil.maybeBlacklistTrack(trackSelection, n2, exception, 60000L);
    }

    public static boolean maybeBlacklistTrack(TrackSelection trackSelection, int n2, Exception exception, long l2) {
        if (ChunkedTrackBlacklistUtil.shouldBlacklist(exception)) {
            boolean bl = trackSelection.blacklist(n2, l2);
            int n3 = ((HttpDataSource.InvalidResponseCodeException)exception).responseCode;
            if (bl) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Blacklisted: duration=");
                stringBuilder.append(l2);
                stringBuilder.append(", responseCode=");
                stringBuilder.append(n3);
                stringBuilder.append(", format=");
                stringBuilder.append((Object)trackSelection.getFormat(n2));
                Log.w((String)TAG, (String)stringBuilder.toString());
                return bl;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Blacklisting failed (cannot blacklist last enabled track): responseCode=");
            stringBuilder.append(n3);
            stringBuilder.append(", format=");
            stringBuilder.append((Object)trackSelection.getFormat(n2));
            Log.w((String)TAG, (String)stringBuilder.toString());
            return bl;
        }
        return false;
    }

    public static boolean shouldBlacklist(Exception exception) {
        boolean bl;
        block2 : {
            block3 : {
                boolean bl2 = exception instanceof HttpDataSource.InvalidResponseCodeException;
                bl = false;
                if (!bl2) break block2;
                int n2 = ((HttpDataSource.InvalidResponseCodeException)exception).responseCode;
                if (n2 == 404) break block3;
                bl = false;
                if (n2 != 410) break block2;
            }
            bl = true;
        }
        return bl;
    }
}

