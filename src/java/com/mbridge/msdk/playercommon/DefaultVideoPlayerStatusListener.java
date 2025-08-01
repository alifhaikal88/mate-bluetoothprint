/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.playercommon.VideoPlayerStatusListener
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.playercommon;

import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.playercommon.VideoPlayerStatusListener;

public class DefaultVideoPlayerStatusListener
implements VideoPlayerStatusListener {
    protected static final String TAG = "DefaultVideoPlayerStatusListener";

    public void onBufferingEnd() {
        aa.a((String)TAG, (String)"OnBufferingEnd");
    }

    public void onBufferingStart(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OnBufferingStart:");
        stringBuilder.append(string);
        aa.a((String)TAG, (String)stringBuilder.toString());
    }

    public void onPlayCompleted() {
        aa.a((String)TAG, (String)"onPlayCompleted");
    }

    public void onPlayError(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onPlayError:");
        stringBuilder.append(string);
        aa.a((String)TAG, (String)stringBuilder.toString());
    }

    public void onPlayProgress(int n2, int n3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onPlayProgress:");
        stringBuilder.append(n2);
        stringBuilder.append(",allDuration:");
        stringBuilder.append(n3);
        aa.a((String)TAG, (String)stringBuilder.toString());
    }

    public void onPlayProgressMS(int n2, int n3) {
        aa.a((String)TAG, (String)"onPlayProgressMS:");
    }

    public void onPlaySetDataSourceError(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onPlaySetDataSourceError:");
        stringBuilder.append(string);
        aa.a((String)TAG, (String)stringBuilder.toString());
    }

    public void onPlayStarted(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onPlayStarted:");
        stringBuilder.append(n2);
        aa.a((String)TAG, (String)stringBuilder.toString());
    }
}

