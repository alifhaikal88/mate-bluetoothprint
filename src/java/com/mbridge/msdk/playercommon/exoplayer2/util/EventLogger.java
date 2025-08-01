/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.NetworkInfo
 *  android.os.SystemClock
 *  android.util.Log
 *  android.view.Surface
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.analytics.AnalyticsListener
 *  com.mbridge.msdk.playercommon.exoplayer2.analytics.AnalyticsListener$EventTime
 *  com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderCounters
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource$MediaPeriodId
 *  com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.MappingTrackSelector
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo
 *  java.io.IOException
 *  java.lang.Boolean
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.text.NumberFormat
 *  java.util.Locale
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.net.NetworkInfo;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.PlaybackParameters;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.analytics.AnalyticsListener;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderCounters;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroup;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.MappingTrackSelector;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelectionArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;

public class EventLogger
implements AnalyticsListener {
    private static final int MAX_TIMELINE_ITEM_LINES = 3;
    private static final String TAG = "EventLogger";
    private static final NumberFormat TIME_FORMAT;
    private final Timeline.Period period;
    private final long startTimeMs;
    private final MappingTrackSelector trackSelector;
    private final Timeline.Window window;

    static {
        NumberFormat numberFormat;
        TIME_FORMAT = numberFormat = NumberFormat.getInstance((Locale)Locale.US);
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    public EventLogger(MappingTrackSelector mappingTrackSelector) {
        this.trackSelector = mappingTrackSelector;
        this.window = new Timeline.Window();
        this.period = new Timeline.Period();
        this.startTimeMs = SystemClock.elapsedRealtime();
    }

    private static String getAdaptiveSupportString(int n2, int n3) {
        if (n2 < 2) {
            return "N/A";
        }
        if (n3 != 0) {
            if (n3 != 8) {
                if (n3 != 16) {
                    return "?";
                }
                return "YES";
            }
            return "YES_NOT_SEAMLESS";
        }
        return "NO";
    }

    private static String getDiscontinuityReasonString(int n2) {
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        if (n2 != 4) {
                            return "?";
                        }
                        return "INTERNAL";
                    }
                    return "AD_INSERTION";
                }
                return "SEEK_ADJUSTMENT";
            }
            return "SEEK";
        }
        return "PERIOD_TRANSITION";
    }

    private String getEventString(AnalyticsListener.EventTime eventTime, String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" [");
        stringBuilder.append(this.getEventTimeString(eventTime));
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    private String getEventString(AnalyticsListener.EventTime eventTime, String string2, String string3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" [");
        stringBuilder.append(this.getEventTimeString(eventTime));
        stringBuilder.append(", ");
        stringBuilder.append(string3);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    private String getEventTimeString(AnalyticsListener.EventTime eventTime) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("window=");
        stringBuilder.append(eventTime.windowIndex);
        String string2 = stringBuilder.toString();
        if (eventTime.mediaPeriodId != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(string2);
            stringBuilder2.append(", period=");
            stringBuilder2.append(eventTime.mediaPeriodId.periodIndex);
            string2 = stringBuilder2.toString();
            if (eventTime.mediaPeriodId.isAd()) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(string2);
                stringBuilder3.append(", adGroup=");
                stringBuilder3.append(eventTime.mediaPeriodId.adGroupIndex);
                String string3 = stringBuilder3.toString();
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append(string3);
                stringBuilder4.append(", ad=");
                stringBuilder4.append(eventTime.mediaPeriodId.adIndexInAdGroup);
                string2 = stringBuilder4.toString();
            }
        }
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append(EventLogger.getTimeString(eventTime.realtimeMs - this.startTimeMs));
        stringBuilder5.append(", ");
        stringBuilder5.append(EventLogger.getTimeString(eventTime.currentPlaybackPositionMs));
        stringBuilder5.append(", ");
        stringBuilder5.append(string2);
        return stringBuilder5.toString();
    }

    private static String getFormatSupportString(int n2) {
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        if (n2 != 4) {
                            return "?";
                        }
                        return "YES";
                    }
                    return "NO_EXCEEDS_CAPABILITIES";
                }
                return "NO_UNSUPPORTED_DRM";
            }
            return "NO_UNSUPPORTED_TYPE";
        }
        return "NO";
    }

    private static String getRepeatModeString(int n2) {
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    return "?";
                }
                return "ALL";
            }
            return "ONE";
        }
        return "OFF";
    }

    private static String getStateString(int n2) {
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    if (n2 != 4) {
                        return "?";
                    }
                    return "ENDED";
                }
                return "READY";
            }
            return "BUFFERING";
        }
        return "IDLE";
    }

    private static String getTimeString(long l2) {
        if (l2 == -9223372036854775807L) {
            return "?";
        }
        return TIME_FORMAT.format((double)((float)l2 / 1000.0f));
    }

    private static String getTimelineChangeReasonString(int n2) {
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    return "?";
                }
                return "DYNAMIC";
            }
            return "RESET";
        }
        return "PREPARED";
    }

    private static String getTrackStatusString(TrackSelection trackSelection, TrackGroup trackGroup, int n2) {
        boolean bl = trackSelection != null && trackSelection.getTrackGroup() == trackGroup && trackSelection.indexOf(n2) != -1;
        return EventLogger.getTrackStatusString(bl);
    }

    private static String getTrackStatusString(boolean bl) {
        if (bl) {
            return "[X]";
        }
        return "[ ]";
    }

    private static String getTrackTypeString(int n2) {
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        if (n2 != 4) {
                            if (n2 != 5) {
                                if (n2 >= 10000) {
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append("custom (");
                                    stringBuilder.append(n2);
                                    stringBuilder.append(")");
                                    return stringBuilder.toString();
                                }
                                return "?";
                            }
                            return "none";
                        }
                        return "metadata";
                    }
                    return "text";
                }
                return "video";
            }
            return "audio";
        }
        return "default";
    }

    private void logd(AnalyticsListener.EventTime eventTime, String string2) {
        this.logd(this.getEventString(eventTime, string2));
    }

    private void logd(AnalyticsListener.EventTime eventTime, String string2, String string3) {
        this.logd(this.getEventString(eventTime, string2, string3));
    }

    private void loge(AnalyticsListener.EventTime eventTime, String string2, String string3, Throwable throwable) {
        this.loge(this.getEventString(eventTime, string2, string3), throwable);
    }

    private void loge(AnalyticsListener.EventTime eventTime, String string2, Throwable throwable) {
        this.loge(this.getEventString(eventTime, string2), throwable);
    }

    private void printInternalError(AnalyticsListener.EventTime eventTime, String string2, Exception exception) {
        this.loge(eventTime, "internalError", string2, exception);
    }

    private void printMetadata(Metadata metadata, String string2) {
        for (int i2 = 0; i2 < metadata.length(); ++i2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append((Object)metadata.get(i2));
            this.logd(stringBuilder.toString());
        }
    }

    protected void logd(String string2) {
        Log.d((String)TAG, (String)string2);
    }

    protected void loge(String string2, Throwable throwable) {
        Log.e((String)TAG, (String)string2, (Throwable)throwable);
    }

    public void onAudioSessionId(AnalyticsListener.EventTime eventTime, int n2) {
        this.logd(eventTime, "audioSessionId", Integer.toString((int)n2));
    }

    public void onAudioUnderrun(AnalyticsListener.EventTime eventTime, int n2, long l2, long l3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n2);
        stringBuilder.append(", ");
        stringBuilder.append(l2);
        stringBuilder.append(", ");
        stringBuilder.append(l3);
        stringBuilder.append("]");
        this.loge(eventTime, "audioTrackUnderrun", stringBuilder.toString(), null);
    }

    public void onBandwidthEstimate(AnalyticsListener.EventTime eventTime, int n2, long l2, long l3) {
    }

    public void onDecoderDisabled(AnalyticsListener.EventTime eventTime, int n2, DecoderCounters decoderCounters) {
        this.logd(eventTime, "decoderDisabled", EventLogger.getTrackTypeString(n2));
    }

    public void onDecoderEnabled(AnalyticsListener.EventTime eventTime, int n2, DecoderCounters decoderCounters) {
        this.logd(eventTime, "decoderEnabled", EventLogger.getTrackTypeString(n2));
    }

    public void onDecoderInitialized(AnalyticsListener.EventTime eventTime, int n2, String string2, long l2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(EventLogger.getTrackTypeString(n2));
        stringBuilder.append(", ");
        stringBuilder.append(string2);
        this.logd(eventTime, "decoderInitialized", stringBuilder.toString());
    }

    public void onDecoderInputFormatChanged(AnalyticsListener.EventTime eventTime, int n2, Format format) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(EventLogger.getTrackTypeString(n2));
        stringBuilder.append(", ");
        stringBuilder.append(Format.toLogString((Format)format));
        this.logd(eventTime, "decoderInputFormatChanged", stringBuilder.toString());
    }

    public void onDownstreamFormatChanged(AnalyticsListener.EventTime eventTime, MediaSourceEventListener.MediaLoadData mediaLoadData) {
        this.logd(eventTime, "downstreamFormatChanged", Format.toLogString((Format)mediaLoadData.trackFormat));
    }

    public void onDrmKeysLoaded(AnalyticsListener.EventTime eventTime) {
        this.logd(eventTime, "drmKeysLoaded");
    }

    public void onDrmKeysRemoved(AnalyticsListener.EventTime eventTime) {
        this.logd(eventTime, "drmKeysRemoved");
    }

    public void onDrmKeysRestored(AnalyticsListener.EventTime eventTime) {
        this.logd(eventTime, "drmKeysRestored");
    }

    public void onDrmSessionManagerError(AnalyticsListener.EventTime eventTime, Exception exception) {
        this.printInternalError(eventTime, "drmSessionManagerError", exception);
    }

    public void onDroppedVideoFrames(AnalyticsListener.EventTime eventTime, int n2, long l2) {
        this.logd(eventTime, "droppedFrames", Integer.toString((int)n2));
    }

    public void onLoadCanceled(AnalyticsListener.EventTime eventTime, MediaSourceEventListener.LoadEventInfo loadEventInfo, MediaSourceEventListener.MediaLoadData mediaLoadData) {
    }

    public void onLoadCompleted(AnalyticsListener.EventTime eventTime, MediaSourceEventListener.LoadEventInfo loadEventInfo, MediaSourceEventListener.MediaLoadData mediaLoadData) {
    }

    public void onLoadError(AnalyticsListener.EventTime eventTime, MediaSourceEventListener.LoadEventInfo loadEventInfo, MediaSourceEventListener.MediaLoadData mediaLoadData, IOException iOException, boolean bl) {
        this.printInternalError(eventTime, "loadError", (Exception)((Object)iOException));
    }

    public void onLoadStarted(AnalyticsListener.EventTime eventTime, MediaSourceEventListener.LoadEventInfo loadEventInfo, MediaSourceEventListener.MediaLoadData mediaLoadData) {
    }

    public void onLoadingChanged(AnalyticsListener.EventTime eventTime, boolean bl) {
        this.logd(eventTime, "loading", Boolean.toString((boolean)bl));
    }

    public void onMediaPeriodCreated(AnalyticsListener.EventTime eventTime) {
        this.logd(eventTime, "mediaPeriodCreated");
    }

    public void onMediaPeriodReleased(AnalyticsListener.EventTime eventTime) {
        this.logd(eventTime, "mediaPeriodReleased");
    }

    public void onMetadata(AnalyticsListener.EventTime eventTime, Metadata metadata) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("metadata [");
        stringBuilder.append(this.getEventTimeString(eventTime));
        stringBuilder.append(", ");
        this.logd(stringBuilder.toString());
        this.printMetadata(metadata, "  ");
        this.logd("]");
    }

    public void onNetworkTypeChanged(AnalyticsListener.EventTime eventTime, NetworkInfo networkInfo) {
        String string2 = networkInfo == null ? "none" : networkInfo.toString();
        this.logd(eventTime, "networkTypeChanged", string2);
    }

    public void onPlaybackParametersChanged(AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
        Object[] arrobject = new Object[]{Float.valueOf((float)playbackParameters.speed), Float.valueOf((float)playbackParameters.pitch), playbackParameters.skipSilence};
        this.logd(eventTime, "playbackParameters", Util.formatInvariant("speed=%.2f, pitch=%.2f, skipSilence=%s", arrobject));
    }

    public void onPlayerError(AnalyticsListener.EventTime eventTime, ExoPlaybackException exoPlaybackException) {
        this.loge(eventTime, "playerFailed", (Throwable)exoPlaybackException);
    }

    public void onPlayerStateChanged(AnalyticsListener.EventTime eventTime, boolean bl, int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(bl);
        stringBuilder.append(", ");
        stringBuilder.append(EventLogger.getStateString(n2));
        this.logd(eventTime, "state", stringBuilder.toString());
    }

    public void onPositionDiscontinuity(AnalyticsListener.EventTime eventTime, int n2) {
        this.logd(eventTime, "positionDiscontinuity", EventLogger.getDiscontinuityReasonString(n2));
    }

    public void onReadingStarted(AnalyticsListener.EventTime eventTime) {
        this.logd(eventTime, "mediaPeriodReadingStarted");
    }

    public void onRenderedFirstFrame(AnalyticsListener.EventTime eventTime, Surface surface) {
        this.logd(eventTime, "renderedFirstFrame", surface.toString());
    }

    public void onRepeatModeChanged(AnalyticsListener.EventTime eventTime, int n2) {
        this.logd(eventTime, "repeatMode", EventLogger.getRepeatModeString(n2));
    }

    public void onSeekProcessed(AnalyticsListener.EventTime eventTime) {
        this.logd(eventTime, "seekProcessed");
    }

    public void onSeekStarted(AnalyticsListener.EventTime eventTime) {
        this.logd(eventTime, "seekStarted");
    }

    public void onShuffleModeChanged(AnalyticsListener.EventTime eventTime, boolean bl) {
        this.logd(eventTime, "shuffleModeEnabled", Boolean.toString((boolean)bl));
    }

    public void onTimelineChanged(AnalyticsListener.EventTime eventTime, int n2) {
        int n3 = eventTime.timeline.getPeriodCount();
        int n4 = eventTime.timeline.getWindowCount();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("timelineChanged [");
        stringBuilder.append(this.getEventTimeString(eventTime));
        stringBuilder.append(", periodCount=");
        stringBuilder.append(n3);
        stringBuilder.append(", windowCount=");
        stringBuilder.append(n4);
        stringBuilder.append(", reason=");
        stringBuilder.append(EventLogger.getTimelineChangeReasonString(n2));
        this.logd(stringBuilder.toString());
        for (int i2 = 0; i2 < Math.min((int)n3, (int)3); ++i2) {
            eventTime.timeline.getPeriod(i2, this.period);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("  period [");
            stringBuilder2.append(EventLogger.getTimeString(this.period.getDurationMs()));
            stringBuilder2.append("]");
            this.logd(stringBuilder2.toString());
        }
        int n5 = 0;
        if (n3 > 3) {
            this.logd("  ...");
        }
        while (n5 < Math.min((int)n4, (int)3)) {
            eventTime.timeline.getWindow(n5, this.window);
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("  window [");
            stringBuilder3.append(EventLogger.getTimeString(this.window.getDurationMs()));
            stringBuilder3.append(", ");
            stringBuilder3.append(this.window.isSeekable);
            stringBuilder3.append(", ");
            stringBuilder3.append(this.window.isDynamic);
            stringBuilder3.append("]");
            this.logd(stringBuilder3.toString());
            ++n5;
        }
        if (n4 > 3) {
            this.logd("  ...");
        }
        this.logd("]");
    }

    public void onTracksChanged(AnalyticsListener.EventTime eventTime, TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
        String string2;
        String string3;
        MappingTrackSelector mappingTrackSelector = this.trackSelector;
        MappingTrackSelector.MappedTrackInfo mappedTrackInfo = mappingTrackSelector != null ? mappingTrackSelector.getCurrentMappedTrackInfo() : null;
        if (mappedTrackInfo == null) {
            this.logd(eventTime, "tracksChanged", "[]");
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("tracksChanged [");
        stringBuilder.append(this.getEventTimeString(eventTime));
        stringBuilder.append(", ");
        this.logd(stringBuilder.toString());
        int n2 = mappedTrackInfo.getRendererCount();
        int n3 = 0;
        do {
            int n4;
            string2 = "  ]";
            string3 = " [";
            if (n3 >= n2) break;
            TrackGroupArray trackGroupArray2 = mappedTrackInfo.getTrackGroups(n3);
            TrackSelection trackSelection = trackSelectionArray.get(n3);
            if (trackGroupArray2.length > 0) {
                StringBuilder stringBuilder2 = new StringBuilder();
                n4 = n2;
                stringBuilder2.append("  Renderer:");
                stringBuilder2.append(n3);
                stringBuilder2.append(string3);
                this.logd(stringBuilder2.toString());
                for (int i2 = 0; i2 < trackGroupArray2.length; ++i2) {
                    TrackGroup trackGroup = trackGroupArray2.get(i2);
                    TrackGroupArray trackGroupArray3 = trackGroupArray2;
                    int n5 = trackGroup.length;
                    String string4 = string2;
                    String string5 = EventLogger.getAdaptiveSupportString(n5, mappedTrackInfo.getAdaptiveSupport(n3, i2, false));
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("    Group:");
                    stringBuilder3.append(i2);
                    stringBuilder3.append(", adaptive_supported=");
                    stringBuilder3.append(string5);
                    stringBuilder3.append(string3);
                    this.logd(stringBuilder3.toString());
                    for (int i3 = 0; i3 < trackGroup.length; ++i3) {
                        String string6 = EventLogger.getTrackStatusString(trackSelection, trackGroup, i3);
                        String string7 = EventLogger.getFormatSupportString(mappedTrackInfo.getTrackSupport(n3, i2, i3));
                        String string8 = string3;
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append("      ");
                        stringBuilder4.append(string6);
                        stringBuilder4.append(" Track:");
                        stringBuilder4.append(i3);
                        stringBuilder4.append(", ");
                        stringBuilder4.append(Format.toLogString((Format)trackGroup.getFormat(i3)));
                        stringBuilder4.append(", supported=");
                        stringBuilder4.append(string7);
                        this.logd(stringBuilder4.toString());
                        string3 = string8;
                    }
                    this.logd("    ]");
                    trackGroupArray2 = trackGroupArray3;
                    string2 = string4;
                }
                String string9 = string2;
                if (trackSelection != null) {
                    for (int i4 = 0; i4 < trackSelection.length(); ++i4) {
                        Metadata metadata = trackSelection.getFormat((int)i4).metadata;
                        if (metadata == null) continue;
                        this.logd("    Metadata [");
                        this.printMetadata(metadata, "      ");
                        this.logd("    ]");
                        break;
                    }
                }
                this.logd(string9);
            } else {
                n4 = n2;
            }
            ++n3;
            n2 = n4;
        } while (true);
        String string10 = string2;
        String string11 = string3;
        TrackGroupArray trackGroupArray4 = mappedTrackInfo.getUnmappedTrackGroups();
        if (trackGroupArray4.length > 0) {
            this.logd("  Renderer:None [");
            for (int i5 = 0; i5 < trackGroupArray4.length; ++i5) {
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append("    Group:");
                stringBuilder5.append(i5);
                String string12 = string11;
                stringBuilder5.append(string12);
                this.logd(stringBuilder5.toString());
                TrackGroup trackGroup = trackGroupArray4.get(i5);
                for (int i6 = 0; i6 < trackGroup.length; ++i6) {
                    String string13 = EventLogger.getTrackStatusString(false);
                    String string14 = EventLogger.getFormatSupportString(0);
                    StringBuilder stringBuilder6 = new StringBuilder();
                    stringBuilder6.append("      ");
                    stringBuilder6.append(string13);
                    stringBuilder6.append(" Track:");
                    stringBuilder6.append(i6);
                    stringBuilder6.append(", ");
                    stringBuilder6.append(Format.toLogString((Format)trackGroup.getFormat(i6)));
                    stringBuilder6.append(", supported=");
                    stringBuilder6.append(string14);
                    this.logd(stringBuilder6.toString());
                }
                this.logd("    ]");
                string11 = string12;
            }
            this.logd(string10);
        }
        this.logd("]");
    }

    public void onUpstreamDiscarded(AnalyticsListener.EventTime eventTime, MediaSourceEventListener.MediaLoadData mediaLoadData) {
        this.logd(eventTime, "upstreamDiscarded", Format.toLogString((Format)mediaLoadData.trackFormat));
    }

    public void onVideoSizeChanged(AnalyticsListener.EventTime eventTime, int n2, int n3, int n4, float f2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n2);
        stringBuilder.append(", ");
        stringBuilder.append(n3);
        this.logd(eventTime, "videoSizeChanged", stringBuilder.toString());
    }

    public void onViewportSizeChange(AnalyticsListener.EventTime eventTime, int n2, int n3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n2);
        stringBuilder.append(", ");
        stringBuilder.append(n3);
        this.logd(eventTime, "viewportSizeChanged", stringBuilder.toString());
    }
}

