/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.nio.ByteBuffer
 */
package com.mbridge.msdk.playercommon.exoplayer2.audio;

import com.mbridge.msdk.playercommon.exoplayer2.PlaybackParameters;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioAttributes;
import java.nio.ByteBuffer;

public interface AudioSink {
    public static final long CURRENT_POSITION_NOT_SET = Long.MIN_VALUE;

    public void configure(int var1, int var2, int var3, int var4, int[] var5, int var6, int var7) throws ConfigurationException;

    public void disableTunneling();

    public void enableTunnelingV21(int var1);

    public long getCurrentPositionUs(boolean var1);

    public PlaybackParameters getPlaybackParameters();

    public boolean handleBuffer(ByteBuffer var1, long var2) throws InitializationException, WriteException;

    public void handleDiscontinuity();

    public boolean hasPendingData();

    public boolean isEncodingSupported(int var1);

    public boolean isEnded();

    public void pause();

    public void play();

    public void playToEndOfStream() throws WriteException;

    public void release();

    public void reset();

    public void setAudioAttributes(AudioAttributes var1);

    public void setAudioSessionId(int var1);

    public void setListener(Listener var1);

    public PlaybackParameters setPlaybackParameters(PlaybackParameters var1);

    public void setVolume(float var1);

    public static final class ConfigurationException
    extends Exception {
        public ConfigurationException(String string) {
            super(string);
        }

        public ConfigurationException(Throwable throwable) {
            super(throwable);
        }
    }

    public static final class InitializationException
    extends Exception {
        public final int audioTrackState;

        public InitializationException(int n2, int n3, int n4, int n5) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AudioTrack init failed: ");
            stringBuilder.append(n2);
            stringBuilder.append(", Config(");
            stringBuilder.append(n3);
            stringBuilder.append(", ");
            stringBuilder.append(n4);
            stringBuilder.append(", ");
            stringBuilder.append(n5);
            stringBuilder.append(")");
            super(stringBuilder.toString());
            this.audioTrackState = n2;
        }
    }

    public static interface Listener {
        public void onAudioSessionId(int var1);

        public void onPositionDiscontinuity();

        public void onUnderrun(int var1, long var2, long var4);
    }

    public static final class WriteException
    extends Exception {
        public final int errorCode;

        public WriteException(int n2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AudioTrack write failed: ");
            stringBuilder.append(n2);
            super(stringBuilder.toString());
            this.errorCode = n2;
        }
    }

}

