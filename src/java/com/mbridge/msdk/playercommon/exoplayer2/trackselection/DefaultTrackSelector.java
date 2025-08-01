/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Point
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  android.text.TextUtils
 *  android.util.Pair
 *  android.util.SparseArray
 *  android.util.SparseBooleanArray
 *  com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.RendererConfiguration
 *  com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection$Factory
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.FixedTrackSelection
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.MappingTrackSelector
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection$Factory
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.BandwidthMeter
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.ClassLoader
 *  java.lang.Comparable
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.atomic.AtomicReference
 */
package com.mbridge.msdk.playercommon.exoplayer2.trackselection;

import android.content.Context;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.RendererConfiguration;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroup;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.FixedTrackSelection;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.MappingTrackSelector;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.BandwidthMeter;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

public class DefaultTrackSelector
extends MappingTrackSelector {
    private static final float FRACTION_TO_CONSIDER_FULLSCREEN = 0.98f;
    private static final int[] NO_TRACKS = new int[0];
    private static final int WITHIN_RENDERER_CAPABILITIES_BONUS = 1000;
    private final TrackSelection.Factory adaptiveTrackSelectionFactory;
    private final AtomicReference<Parameters> parametersReference;

    public DefaultTrackSelector() {
        this((TrackSelection.Factory)null);
    }

    public DefaultTrackSelector(TrackSelection.Factory factory) {
        this.adaptiveTrackSelectionFactory = factory;
        this.parametersReference = new AtomicReference((Object)Parameters.DEFAULT);
    }

    public DefaultTrackSelector(BandwidthMeter bandwidthMeter) {
        this((TrackSelection.Factory)new AdaptiveTrackSelection.Factory(bandwidthMeter));
    }

    private static int compareFormatValues(int n, int n2) {
        int n3 = -1;
        if (n == n3) {
            if (n2 == n3) {
                return 0;
            }
        } else {
            if (n2 == n3) {
                return 1;
            }
            n3 = n - n2;
        }
        return n3;
    }

    private static int compareInts(int n, int n2) {
        if (n > n2) {
            return 1;
        }
        if (n2 > n) {
            return -1;
        }
        return 0;
    }

    private static void filterAdaptiveVideoTrackCountForMimeType(TrackGroup trackGroup, int[] arrn, int n, String string2, int n2, int n3, int n4, List<Integer> list) {
        for (int i = -1 + list.size(); i >= 0; --i) {
            int n5 = (Integer)list.get(i);
            if (DefaultTrackSelector.isSupportedAdaptiveVideoTrack(trackGroup.getFormat(n5), string2, arrn[n5], n, n2, n3, n4)) continue;
            list.remove(i);
        }
    }

    protected static boolean formatHasLanguage(Format format, String string2) {
        return string2 != null && TextUtils.equals((CharSequence)string2, (CharSequence)Util.normalizeLanguageCode((String)format.language));
    }

    protected static boolean formatHasNoLanguage(Format format) {
        return TextUtils.isEmpty((CharSequence)format.language) || DefaultTrackSelector.formatHasLanguage(format, "und");
        {
        }
    }

    private static int getAdaptiveAudioTrackCount(TrackGroup trackGroup, int[] arrn, AudioConfigurationTuple audioConfigurationTuple) {
        int n = 0;
        for (int i = 0; i < trackGroup.length; ++i) {
            if (!DefaultTrackSelector.isSupportedAdaptiveAudioTrack(trackGroup.getFormat(i), arrn[i], audioConfigurationTuple)) continue;
            ++n;
        }
        return n;
    }

    private static int[] getAdaptiveAudioTracks(TrackGroup trackGroup, int[] arrn, boolean bl) {
        HashSet hashSet = new HashSet();
        int n = 0;
        AudioConfigurationTuple audioConfigurationTuple = null;
        int n2 = 0;
        for (int i = 0; i < trackGroup.length; ++i) {
            int n3;
            Format format = trackGroup.getFormat(i);
            int n4 = format.channelCount;
            int n5 = format.sampleRate;
            String string2 = bl ? null : format.sampleMimeType;
            AudioConfigurationTuple audioConfigurationTuple2 = new AudioConfigurationTuple(n4, n5, string2);
            if (!hashSet.add((Object)audioConfigurationTuple2) || (n3 = DefaultTrackSelector.getAdaptiveAudioTrackCount(trackGroup, arrn, audioConfigurationTuple2)) <= n2) continue;
            n2 = n3;
            audioConfigurationTuple = audioConfigurationTuple2;
        }
        if (n2 > 1) {
            int[] arrn2 = new int[n2];
            int n6 = 0;
            while (n < trackGroup.length) {
                if (DefaultTrackSelector.isSupportedAdaptiveAudioTrack(trackGroup.getFormat(n), arrn[n], (AudioConfigurationTuple)Assertions.checkNotNull(audioConfigurationTuple))) {
                    int n7 = n6 + 1;
                    arrn2[n6] = n;
                    n6 = n7;
                }
                ++n;
            }
            return arrn2;
        }
        return NO_TRACKS;
    }

    private static int getAdaptiveVideoTrackCountForMimeType(TrackGroup trackGroup, int[] arrn, int n, String string2, int n2, int n3, int n4, List<Integer> list) {
        int n5 = 0;
        for (int i = 0; i < list.size(); ++i) {
            int n6 = (Integer)list.get(i);
            if (!DefaultTrackSelector.isSupportedAdaptiveVideoTrack(trackGroup.getFormat(n6), string2, arrn[n6], n, n2, n3, n4)) continue;
            ++n5;
        }
        return n5;
    }

    private static int[] getAdaptiveVideoTracksForGroup(TrackGroup trackGroup, int[] arrn, boolean bl, int n, int n2, int n3, int n4, int n5, int n6, boolean bl2) {
        String string2;
        if (trackGroup.length < 2) {
            return NO_TRACKS;
        }
        List<Integer> list = DefaultTrackSelector.getViewportFilteredTrackIndices(trackGroup, n5, n6, bl2);
        if (list.size() < 2) {
            return NO_TRACKS;
        }
        if (!bl) {
            HashSet hashSet = new HashSet();
            String string3 = null;
            int n7 = 0;
            for (int i = 0; i < list.size(); ++i) {
                int n8;
                String string4 = trackGroup.getFormat((int)((Integer)list.get((int)i)).intValue()).sampleMimeType;
                if (!hashSet.add((Object)string4) || (n8 = DefaultTrackSelector.getAdaptiveVideoTrackCountForMimeType(trackGroup, arrn, n, string4, n2, n3, n4, list)) <= n7) continue;
                n7 = n8;
                string3 = string4;
            }
            string2 = string3;
        } else {
            string2 = null;
        }
        DefaultTrackSelector.filterAdaptiveVideoTrackCountForMimeType(trackGroup, arrn, n, string2, n2, n3, n4, list);
        if (list.size() < 2) {
            return NO_TRACKS;
        }
        return Util.toArray(list);
    }

    private static Point getMaxVideoSizeInViewport(boolean bl, int n, int n2, int n3, int n4) {
        block6 : {
            block5 : {
                if (!bl) break block5;
                boolean bl2 = true;
                boolean bl3 = n3 > n4;
                if (n <= n2) {
                    bl2 = false;
                }
                if (bl3 != bl2) break block6;
            }
            int n5 = n2;
            n2 = n;
            n = n5;
        }
        int n6 = n3 * n;
        int n7 = n4 * n2;
        if (n6 >= n7) {
            return new Point(n2, Util.ceilDivide((int)n7, (int)n3));
        }
        return new Point(Util.ceilDivide((int)n6, (int)n4), n);
    }

    private static List<Integer> getViewportFilteredTrackIndices(TrackGroup trackGroup, int n, int n2, boolean bl) {
        ArrayList arrayList = new ArrayList(trackGroup.length);
        int n3 = 0;
        for (int i = 0; i < trackGroup.length; ++i) {
            arrayList.add((Object)i);
        }
        if (n != Integer.MAX_VALUE) {
            if (n2 == Integer.MAX_VALUE) {
                return arrayList;
            }
            int n4 = Integer.MAX_VALUE;
            while (n3 < trackGroup.length) {
                Format format = trackGroup.getFormat(n3);
                if (format.width > 0 && format.height > 0) {
                    Point point = DefaultTrackSelector.getMaxVideoSizeInViewport(bl, n, n2, format.width, format.height);
                    int n5 = format.width * format.height;
                    if (format.width >= (int)(0.98f * (float)point.x) && format.height >= (int)(0.98f * (float)point.y) && n5 < n4) {
                        n4 = n5;
                    }
                }
                ++n3;
            }
            if (n4 != Integer.MAX_VALUE) {
                for (int i = -1 + arrayList.size(); i >= 0; --i) {
                    int n6 = trackGroup.getFormat((Integer)arrayList.get(i)).getPixelCount();
                    if (n6 != -1 && n6 <= n4) continue;
                    arrayList.remove(i);
                }
            }
        }
        return arrayList;
    }

    protected static boolean isSupported(int n, boolean bl) {
        int n2 = n & 7;
        return n2 == 4 || bl && n2 == 3;
        {
        }
    }

    private static boolean isSupportedAdaptiveAudioTrack(Format format, int n, AudioConfigurationTuple audioConfigurationTuple) {
        boolean bl;
        block2 : {
            block3 : {
                boolean bl2 = DefaultTrackSelector.isSupported(n, false);
                bl = false;
                if (!bl2) break block2;
                int n2 = format.channelCount;
                int n3 = audioConfigurationTuple.channelCount;
                bl = false;
                if (n2 != n3) break block2;
                int n4 = format.sampleRate;
                int n5 = audioConfigurationTuple.sampleRate;
                bl = false;
                if (n4 != n5) break block2;
                if (audioConfigurationTuple.mimeType == null) break block3;
                boolean bl3 = TextUtils.equals((CharSequence)audioConfigurationTuple.mimeType, (CharSequence)format.sampleMimeType);
                bl = false;
                if (!bl3) break block2;
            }
            bl = true;
        }
        return bl;
    }

    private static boolean isSupportedAdaptiveVideoTrack(Format format, String string2, int n, int n2, int n3, int n4, int n5) {
        boolean bl;
        block2 : {
            block6 : {
                block5 : {
                    block4 : {
                        block3 : {
                            boolean bl2 = DefaultTrackSelector.isSupported(n, false);
                            bl = false;
                            if (!bl2) break block2;
                            int n6 = n & n2;
                            bl = false;
                            if (n6 == 0) break block2;
                            if (string2 == null) break block3;
                            boolean bl3 = Util.areEqual((Object)format.sampleMimeType, (Object)string2);
                            bl = false;
                            if (!bl3) break block2;
                        }
                        if (format.width == -1) break block4;
                        int n7 = format.width;
                        bl = false;
                        if (n7 > n3) break block2;
                    }
                    if (format.height == -1) break block5;
                    int n8 = format.height;
                    bl = false;
                    if (n8 > n4) break block2;
                }
                if (format.bitrate == -1) break block6;
                int n9 = format.bitrate;
                bl = false;
                if (n9 > n5) break block2;
            }
            bl = true;
        }
        return bl;
    }

    private static void maybeConfigureRenderersForTunneling(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] arrn, RendererConfiguration[] arrrendererConfiguration, TrackSelection[] arrtrackSelection, int n) {
        int n2;
        boolean bl;
        int n3;
        block7 : {
            if (n == 0) {
                return;
            }
            n3 = -1;
            n2 = -1;
            for (int i = 0; i < mappedTrackInfo.getRendererCount(); ++i) {
                block10 : {
                    block9 : {
                        block8 : {
                            int n4 = mappedTrackInfo.getRendererType(i);
                            TrackSelection trackSelection = arrtrackSelection[i];
                            if (n4 != 1 && n4 != 2 || trackSelection == null || !DefaultTrackSelector.rendererSupportsTunneling(arrn[i], mappedTrackInfo.getTrackGroups(i), trackSelection)) continue;
                            if (n4 != 1) break block8;
                            if (n2 == -1) {
                                n2 = i;
                                continue;
                            }
                            break block9;
                        }
                        if (n3 == -1) break block10;
                    }
                    bl = false;
                    break block7;
                }
                n3 = i;
            }
            bl = true;
        }
        boolean bl2 = false;
        if (n2 != -1) {
            bl2 = false;
            if (n3 != -1) {
                bl2 = true;
            }
        }
        if (bl & bl2) {
            RendererConfiguration rendererConfiguration;
            arrrendererConfiguration[n2] = rendererConfiguration = new RendererConfiguration(n);
            arrrendererConfiguration[n3] = rendererConfiguration;
        }
    }

    private static boolean rendererSupportsTunneling(int[][] arrn, TrackGroupArray trackGroupArray, TrackSelection trackSelection) {
        if (trackSelection == null) {
            return false;
        }
        int n = trackGroupArray.indexOf(trackSelection.getTrackGroup());
        for (int i = 0; i < trackSelection.length(); ++i) {
            if ((32 & arrn[n][trackSelection.getIndexInTrackGroup(i)]) == 32) continue;
            return false;
        }
        return true;
    }

    private static TrackSelection selectAdaptiveVideoTrack(TrackGroupArray trackGroupArray, int[][] arrn, int n, Parameters parameters, TrackSelection.Factory factory) throws ExoPlaybackException {
        int n2 = parameters.allowNonSeamlessAdaptiveness ? 24 : 16;
        boolean bl = parameters.allowMixedMimeAdaptiveness && (n & n2) != 0;
        for (int i = 0; i < trackGroupArray.length; ++i) {
            int[] arrn2;
            int n3;
            int n4;
            int n5;
            int n6;
            boolean bl2;
            int n7;
            TrackGroup trackGroup = trackGroupArray.get(i);
            int[] arrn3 = DefaultTrackSelector.getAdaptiveVideoTracksForGroup(trackGroup, arrn2 = arrn[i], bl, n2, n3 = parameters.maxVideoWidth, n6 = parameters.maxVideoHeight, n7 = parameters.maxVideoBitrate, n5 = parameters.viewportWidth, n4 = parameters.viewportHeight, bl2 = parameters.viewportOrientationMayChange);
            if (arrn3.length <= 0) continue;
            return ((TrackSelection.Factory)Assertions.checkNotNull((Object)factory)).createTrackSelection(trackGroup, arrn3);
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static TrackSelection selectFixedVideoTrack(TrackGroupArray trackGroupArray, int[][] arrn, Parameters parameters) {
        TrackGroupArray trackGroupArray2 = trackGroupArray;
        int n = -1;
        int n2 = 0;
        TrackGroup trackGroup = null;
        int n3 = 0;
        int n4 = 0;
        int n5 = -1;
        int n6 = -1;
        do {
            TrackGroup trackGroup2;
            int[] arrn2;
            List<Integer> list;
            if (n2 < trackGroupArray2.length) {
                trackGroup2 = trackGroupArray2.get(n2);
                list = DefaultTrackSelector.getViewportFilteredTrackIndices(trackGroup2, parameters.viewportWidth, parameters.viewportHeight, parameters.viewportOrientationMayChange);
                arrn2 = arrn[n2];
            } else {
                if (trackGroup == null) {
                    return null;
                }
                return new FixedTrackSelection(trackGroup, n3);
            }
            for (int i = 0; i < trackGroup2.length; ++i) {
                block10 : {
                    boolean bl;
                    Format format;
                    int n7;
                    block11 : {
                        boolean bl2;
                        block14 : {
                            block13 : {
                                boolean bl3;
                                boolean bl4;
                                block12 : {
                                    if (!DefaultTrackSelector.isSupported(arrn2[i], parameters.exceedRendererCapabilitiesIfNecessary)) break block10;
                                    format = trackGroup2.getFormat(i);
                                    boolean bl5 = list.contains((Object)i);
                                    bl2 = true;
                                    bl4 = !(!bl5 || format.width != n && format.width > parameters.maxVideoWidth || format.height != n && format.height > parameters.maxVideoHeight || format.bitrate != n && format.bitrate > parameters.maxVideoBitrate);
                                    if (!bl4 && !parameters.exceedVideoConstraintsIfNecessary) break block10;
                                    n7 = bl4 ? 2 : 1;
                                    bl3 = DefaultTrackSelector.isSupported(arrn2[i], false);
                                    if (bl3) {
                                        n7 += 1000;
                                    }
                                    bl = n7 > n4;
                                    if (n7 != n4) break block11;
                                    if (!parameters.forceLowestBitrate) break block12;
                                    if (DefaultTrackSelector.compareFormatValues(format.bitrate, n6) >= 0) break block13;
                                    break block14;
                                }
                                int n8 = format.getPixelCount();
                                int n9 = n8 != n5 ? DefaultTrackSelector.compareFormatValues(n8, n5) : DefaultTrackSelector.compareFormatValues(format.bitrate, n6);
                                if (bl3 && bl4 ? n9 > 0 : n9 < 0) break block14;
                            }
                            bl2 = false;
                        }
                        bl = bl2;
                    }
                    if (bl) {
                        int n10 = format.bitrate;
                        int n11 = format.getPixelCount();
                        n6 = n10;
                        n5 = n11;
                        trackGroup = trackGroup2;
                        n3 = i;
                        n4 = n7;
                    }
                }
                n = -1;
            }
            ++n2;
            trackGroupArray2 = trackGroupArray;
            n = -1;
        } while (true);
    }

    public ParametersBuilder buildUponParameters() {
        return this.getParameters().buildUpon();
    }

    public final void clearSelectionOverride(int n, TrackGroupArray trackGroupArray) {
        this.setParameters(this.buildUponParameters().clearSelectionOverride(n, trackGroupArray));
    }

    public final void clearSelectionOverrides() {
        this.setParameters(this.buildUponParameters().clearSelectionOverrides());
    }

    public final void clearSelectionOverrides(int n) {
        this.setParameters(this.buildUponParameters().clearSelectionOverrides(n));
    }

    public Parameters getParameters() {
        return (Parameters)this.parametersReference.get();
    }

    public final boolean getRendererDisabled(int n) {
        return this.getParameters().getRendererDisabled(n);
    }

    public final SelectionOverride getSelectionOverride(int n, TrackGroupArray trackGroupArray) {
        return this.getParameters().getSelectionOverride(n, trackGroupArray);
    }

    public final boolean hasSelectionOverride(int n, TrackGroupArray trackGroupArray) {
        return this.getParameters().hasSelectionOverride(n, trackGroupArray);
    }

    protected TrackSelection[] selectAllTracks(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] arrn, int[] arrn2, Parameters parameters) throws ExoPlaybackException {
        int n;
        int n2 = mappedTrackInfo.getRendererCount();
        TrackSelection[] arrtrackSelection = new TrackSelection[n2];
        boolean bl = false;
        int n3 = 0;
        boolean bl2 = false;
        do {
            n = 1;
            if (n3 >= n2) break;
            if (2 == mappedTrackInfo.getRendererType(n3)) {
                if (!bl) {
                    arrtrackSelection[n3] = this.selectVideoTrack(mappedTrackInfo.getTrackGroups(n3), arrn[n3], arrn2[n3], parameters, this.adaptiveTrackSelectionFactory);
                    bl = arrtrackSelection[n3] != null;
                }
                if (mappedTrackInfo.getTrackGroups((int)n3).length <= 0) {
                    n = 0;
                }
                bl2 |= n;
            }
            ++n3;
        } while (true);
        boolean bl3 = false;
        boolean bl4 = false;
        for (int i = 0; i < n2; ++i) {
            int n4 = mappedTrackInfo.getRendererType(i);
            if (n4 != n) {
                if (n4 == 2) continue;
                if (n4 != 3) {
                    arrtrackSelection[i] = this.selectOtherTrack(n4, mappedTrackInfo.getTrackGroups(i), arrn[i], parameters);
                    continue;
                }
                if (bl4) continue;
                arrtrackSelection[i] = this.selectTextTrack(mappedTrackInfo.getTrackGroups(i), arrn[i], parameters);
                if (arrtrackSelection[i] != null) {
                    bl4 = true;
                    continue;
                }
                bl4 = false;
                continue;
            }
            if (bl3) continue;
            TrackGroupArray trackGroupArray = mappedTrackInfo.getTrackGroups(i);
            int[][] arrn3 = arrn[i];
            int n5 = arrn2[i];
            TrackSelection.Factory factory = bl2 ? null : this.adaptiveTrackSelectionFactory;
            arrtrackSelection[i] = this.selectAudioTrack(trackGroupArray, arrn3, n5, parameters, factory);
            bl3 = arrtrackSelection[i] != null;
        }
        return arrtrackSelection;
    }

    protected TrackSelection selectAudioTrack(TrackGroupArray trackGroupArray, int[][] arrn, int n, Parameters parameters, TrackSelection.Factory factory) throws ExoPlaybackException {
        int[] arrn2;
        AudioTrackScore audioTrackScore = null;
        int n2 = -1;
        int n3 = -1;
        for (int i = 0; i < trackGroupArray.length; ++i) {
            TrackGroup trackGroup = trackGroupArray.get(i);
            int[] arrn3 = arrn[i];
            for (int j = 0; j < trackGroup.length; ++j) {
                if (!DefaultTrackSelector.isSupported(arrn3[j], parameters.exceedRendererCapabilitiesIfNecessary)) continue;
                AudioTrackScore audioTrackScore2 = new AudioTrackScore(trackGroup.getFormat(j), parameters, arrn3[j]);
                if (audioTrackScore != null && audioTrackScore2.compareTo(audioTrackScore) <= 0) continue;
                n2 = i;
                n3 = j;
                audioTrackScore = audioTrackScore2;
            }
        }
        if (n2 == -1) {
            return null;
        }
        TrackGroup trackGroup = trackGroupArray.get(n2);
        if (!parameters.forceLowestBitrate && factory != null && (arrn2 = DefaultTrackSelector.getAdaptiveAudioTracks(trackGroup, arrn[n2], parameters.allowMixedMimeAdaptiveness)).length > 0) {
            return factory.createTrackSelection(trackGroup, arrn2);
        }
        return new FixedTrackSelection(trackGroup, n3);
    }

    protected TrackSelection selectOtherTrack(int n, TrackGroupArray trackGroupArray, int[][] arrn, Parameters parameters) throws ExoPlaybackException {
        TrackGroup trackGroup = null;
        int n2 = 0;
        int n3 = 0;
        for (int i = 0; i < trackGroupArray.length; ++i) {
            TrackGroup trackGroup2 = trackGroupArray.get(i);
            int[] arrn2 = arrn[i];
            for (int j = 0; j < trackGroup2.length; ++j) {
                if (!DefaultTrackSelector.isSupported(arrn2[j], parameters.exceedRendererCapabilitiesIfNecessary)) continue;
                int n4 = trackGroup2.getFormat((int)j).selectionFlags;
                int n5 = 1;
                boolean bl = (n4 & n5) != 0;
                if (bl) {
                    n5 = 2;
                }
                if (DefaultTrackSelector.isSupported(arrn2[j], false)) {
                    n5 += 1000;
                }
                if (n5 <= n3) continue;
                trackGroup = trackGroup2;
                n2 = j;
                n3 = n5;
            }
        }
        if (trackGroup == null) {
            return null;
        }
        return new FixedTrackSelection(trackGroup, n2);
    }

    protected TrackSelection selectTextTrack(TrackGroupArray trackGroupArray, int[][] arrn, Parameters parameters) throws ExoPlaybackException {
        TrackGroup trackGroup = null;
        int n = 0;
        int n2 = 0;
        for (int i = 0; i < trackGroupArray.length; ++i) {
            TrackGroup trackGroup2 = trackGroupArray.get(i);
            int[] arrn2 = arrn[i];
            for (int j = 0; j < trackGroup2.length; ++j) {
                if (!DefaultTrackSelector.isSupported(arrn2[j], parameters.exceedRendererCapabilitiesIfNecessary)) continue;
                Format format = trackGroup2.getFormat(j);
                int n3 = format.selectionFlags & (-1 ^ parameters.disabledTextTrackSelectionFlags);
                int n4 = n3 & 1;
                int n5 = 1;
                boolean bl = n4 != 0;
                boolean bl2 = (n3 & 2) != 0;
                int n6 = DefaultTrackSelector.formatHasLanguage(format, parameters.preferredTextLanguage) ? 1 : 0;
                if (!(n6 != 0 || parameters.selectUndeterminedTextLanguage && DefaultTrackSelector.formatHasNoLanguage(format))) {
                    if (bl) {
                        n5 = 3;
                    } else {
                        if (!bl2) continue;
                        if (DefaultTrackSelector.formatHasLanguage(format, parameters.preferredAudioLanguage)) {
                            n5 = 2;
                        }
                    }
                } else {
                    int n7 = bl ? 8 : (!bl2 ? 6 : 4);
                    n5 = n7 + n6;
                }
                if (DefaultTrackSelector.isSupported(arrn2[j], false)) {
                    n5 += 1000;
                }
                if (n5 <= n2) continue;
                trackGroup = trackGroup2;
                n = j;
                n2 = n5;
            }
        }
        if (trackGroup == null) {
            return null;
        }
        return new FixedTrackSelection(trackGroup, n);
    }

    protected final Pair<RendererConfiguration[], TrackSelection[]> selectTracks(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] arrn, int[] arrn2) throws ExoPlaybackException {
        Parameters parameters = (Parameters)this.parametersReference.get();
        int n = mappedTrackInfo.getRendererCount();
        TrackSelection[] arrtrackSelection = this.selectAllTracks(mappedTrackInfo, arrn, arrn2, parameters);
        for (int i = 0; i < n; ++i) {
            if (parameters.getRendererDisabled(i)) {
                arrtrackSelection[i] = null;
                continue;
            }
            TrackGroupArray trackGroupArray = mappedTrackInfo.getTrackGroups(i);
            if (!parameters.hasSelectionOverride(i, trackGroupArray)) continue;
            SelectionOverride selectionOverride = parameters.getSelectionOverride(i, trackGroupArray);
            arrtrackSelection[i] = selectionOverride == null ? null : (selectionOverride.length == 1 ? new FixedTrackSelection(trackGroupArray.get(selectionOverride.groupIndex), selectionOverride.tracks[0]) : ((TrackSelection.Factory)Assertions.checkNotNull((Object)this.adaptiveTrackSelectionFactory)).createTrackSelection(trackGroupArray.get(selectionOverride.groupIndex), selectionOverride.tracks));
        }
        RendererConfiguration[] arrrendererConfiguration = new RendererConfiguration[n];
        for (int i = 0; i < n; ++i) {
            boolean bl = !parameters.getRendererDisabled(i) && (mappedTrackInfo.getRendererType(i) == 5 || arrtrackSelection[i] != null);
            Object object = bl ? RendererConfiguration.DEFAULT : null;
            arrrendererConfiguration[i] = object;
        }
        DefaultTrackSelector.maybeConfigureRenderersForTunneling(mappedTrackInfo, arrn, arrrendererConfiguration, arrtrackSelection, parameters.tunnelingAudioSessionId);
        return Pair.create((Object)arrrendererConfiguration, (Object)arrtrackSelection);
    }

    protected TrackSelection selectVideoTrack(TrackGroupArray trackGroupArray, int[][] arrn, int n, Parameters parameters, TrackSelection.Factory factory) throws ExoPlaybackException {
        TrackSelection trackSelection = !parameters.forceLowestBitrate && factory != null ? DefaultTrackSelector.selectAdaptiveVideoTrack(trackGroupArray, arrn, n, parameters, factory) : null;
        if (trackSelection == null) {
            trackSelection = DefaultTrackSelector.selectFixedVideoTrack(trackGroupArray, arrn, parameters);
        }
        return trackSelection;
    }

    public void setParameters(Parameters parameters) {
        Assertions.checkNotNull((Object)parameters);
        if (!((Parameters)this.parametersReference.getAndSet((Object)parameters)).equals(parameters)) {
            this.invalidate();
        }
    }

    public void setParameters(ParametersBuilder parametersBuilder) {
        this.setParameters(parametersBuilder.build());
    }

    public final void setRendererDisabled(int n, boolean bl) {
        this.setParameters(this.buildUponParameters().setRendererDisabled(n, bl));
    }

    public final void setSelectionOverride(int n, TrackGroupArray trackGroupArray, SelectionOverride selectionOverride) {
        this.setParameters(this.buildUponParameters().setSelectionOverride(n, trackGroupArray, selectionOverride));
    }

    public void setTunnelingAudioSessionId(int n) {
        this.setParameters(this.buildUponParameters().setTunnelingAudioSessionId(n));
    }

    private static final class AudioConfigurationTuple {
        public final int channelCount;
        public final String mimeType;
        public final int sampleRate;

        public AudioConfigurationTuple(int n, int n2, String string2) {
            this.channelCount = n;
            this.sampleRate = n2;
            this.mimeType = string2;
        }

        public final boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object != null) {
                if (this.getClass() != object.getClass()) {
                    return false;
                }
                AudioConfigurationTuple audioConfigurationTuple = (AudioConfigurationTuple)object;
                return this.channelCount == audioConfigurationTuple.channelCount && this.sampleRate == audioConfigurationTuple.sampleRate && TextUtils.equals((CharSequence)this.mimeType, (CharSequence)audioConfigurationTuple.mimeType);
            }
            return false;
        }

        public final int hashCode() {
            int n = 31 * (31 * this.channelCount + this.sampleRate);
            String string2 = this.mimeType;
            int n2 = string2 != null ? string2.hashCode() : 0;
            return n + n2;
        }
    }

    private static final class AudioTrackScore
    implements Comparable<AudioTrackScore> {
        private final int bitrate;
        private final int channelCount;
        private final int defaultSelectionFlagScore;
        private final int matchLanguageScore;
        private final Parameters parameters;
        private final int sampleRate;
        private final int withinRendererCapabilitiesScore;

        public AudioTrackScore(Format format, Parameters parameters, int n) {
            this.parameters = parameters;
            this.withinRendererCapabilitiesScore = DefaultTrackSelector.isSupported(n, false) ? 1 : 0;
            this.matchLanguageScore = DefaultTrackSelector.formatHasLanguage(format, parameters.preferredAudioLanguage) ? 1 : 0;
            int n2 = 1 & format.selectionFlags;
            int n3 = 0;
            if (n2 != 0) {
                n3 = 1;
            }
            this.defaultSelectionFlagScore = n3;
            this.channelCount = format.channelCount;
            this.sampleRate = format.sampleRate;
            this.bitrate = format.bitrate;
        }

        /*
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        public final int compareTo(AudioTrackScore audioTrackScore) {
            int n;
            int n2 = this.withinRendererCapabilitiesScore;
            int n3 = audioTrackScore.withinRendererCapabilitiesScore;
            if (n2 != n3) {
                return DefaultTrackSelector.compareInts(n2, n3);
            }
            int n4 = this.matchLanguageScore;
            int n5 = audioTrackScore.matchLanguageScore;
            if (n4 != n5) {
                return DefaultTrackSelector.compareInts(n4, n5);
            }
            int n6 = this.defaultSelectionFlagScore;
            int n7 = audioTrackScore.defaultSelectionFlagScore;
            if (n6 != n7) {
                return DefaultTrackSelector.compareInts(n6, n7);
            }
            if (this.parameters.forceLowestBitrate) {
                return DefaultTrackSelector.compareInts(audioTrackScore.bitrate, this.bitrate);
            }
            int n8 = this.withinRendererCapabilitiesScore;
            int n9 = 1;
            if (n8 != n9) {
                n9 = -1;
            }
            int n10 = this.channelCount;
            int n11 = audioTrackScore.channelCount;
            if (n10 != n11) {
                n = DefaultTrackSelector.compareInts(n10, n11);
                do {
                    return n9 * n;
                    break;
                } while (true);
            }
            int n12 = this.sampleRate;
            int n13 = audioTrackScore.sampleRate;
            if (n12 != n13) {
                n = DefaultTrackSelector.compareInts(n12, n13);
                return n9 * n;
            }
            n = DefaultTrackSelector.compareInts(this.bitrate, audioTrackScore.bitrate);
            return n9 * n;
        }

        public final boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object != null) {
                if (this.getClass() != object.getClass()) {
                    return false;
                }
                AudioTrackScore audioTrackScore = (AudioTrackScore)object;
                return this.withinRendererCapabilitiesScore == audioTrackScore.withinRendererCapabilitiesScore && this.matchLanguageScore == audioTrackScore.matchLanguageScore && this.defaultSelectionFlagScore == audioTrackScore.defaultSelectionFlagScore && this.channelCount == audioTrackScore.channelCount && this.sampleRate == audioTrackScore.sampleRate && this.bitrate == audioTrackScore.bitrate;
            }
            return false;
        }

        public final int hashCode() {
            return 31 * (31 * (31 * (31 * (31 * this.withinRendererCapabilitiesScore + this.matchLanguageScore) + this.defaultSelectionFlagScore) + this.channelCount) + this.sampleRate) + this.bitrate;
        }
    }

    public static final class Parameters
    implements Parcelable {
        public static final Parcelable.Creator<Parameters> CREATOR;
        public static final Parameters DEFAULT;
        public final boolean allowMixedMimeAdaptiveness;
        public final boolean allowNonSeamlessAdaptiveness;
        public final int disabledTextTrackSelectionFlags;
        public final boolean exceedRendererCapabilitiesIfNecessary;
        public final boolean exceedVideoConstraintsIfNecessary;
        public final boolean forceLowestBitrate;
        public final int maxVideoBitrate;
        public final int maxVideoHeight;
        public final int maxVideoWidth;
        public final String preferredAudioLanguage;
        public final String preferredTextLanguage;
        private final SparseBooleanArray rendererDisabledFlags;
        public final boolean selectUndeterminedTextLanguage;
        private final SparseArray<Map<TrackGroupArray, SelectionOverride>> selectionOverrides;
        public final int tunnelingAudioSessionId;
        public final int viewportHeight;
        public final boolean viewportOrientationMayChange;
        public final int viewportWidth;

        static {
            DEFAULT = new Parameters();
            CREATOR = new Parcelable.Creator<Parameters>(){

                public final Parameters createFromParcel(Parcel parcel) {
                    return new Parameters(parcel);
                }

                public final Parameters[] newArray(int n) {
                    return new Parameters[n];
                }
            };
        }

        private Parameters() {
            this((SparseArray<Map<TrackGroupArray, SelectionOverride>>)new SparseArray(), new SparseBooleanArray(), null, null, false, 0, false, false, true, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, true, true, Integer.MAX_VALUE, Integer.MAX_VALUE, true, 0);
        }

        Parameters(Parcel parcel) {
            this.selectionOverrides = Parameters.readSelectionOverrides(parcel);
            this.rendererDisabledFlags = parcel.readSparseBooleanArray();
            this.preferredAudioLanguage = parcel.readString();
            this.preferredTextLanguage = parcel.readString();
            this.selectUndeterminedTextLanguage = Util.readBoolean((Parcel)parcel);
            this.disabledTextTrackSelectionFlags = parcel.readInt();
            this.forceLowestBitrate = Util.readBoolean((Parcel)parcel);
            this.allowMixedMimeAdaptiveness = Util.readBoolean((Parcel)parcel);
            this.allowNonSeamlessAdaptiveness = Util.readBoolean((Parcel)parcel);
            this.maxVideoWidth = parcel.readInt();
            this.maxVideoHeight = parcel.readInt();
            this.maxVideoBitrate = parcel.readInt();
            this.exceedVideoConstraintsIfNecessary = Util.readBoolean((Parcel)parcel);
            this.exceedRendererCapabilitiesIfNecessary = Util.readBoolean((Parcel)parcel);
            this.viewportWidth = parcel.readInt();
            this.viewportHeight = parcel.readInt();
            this.viewportOrientationMayChange = Util.readBoolean((Parcel)parcel);
            this.tunnelingAudioSessionId = parcel.readInt();
        }

        Parameters(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray, SparseBooleanArray sparseBooleanArray, String string2, String string3, boolean bl, int n, boolean bl2, boolean bl3, boolean bl4, int n2, int n3, int n4, boolean bl5, boolean bl6, int n5, int n6, boolean bl7, int n7) {
            this.selectionOverrides = sparseArray;
            this.rendererDisabledFlags = sparseBooleanArray;
            this.preferredAudioLanguage = Util.normalizeLanguageCode((String)string2);
            this.preferredTextLanguage = Util.normalizeLanguageCode((String)string3);
            this.selectUndeterminedTextLanguage = bl;
            this.disabledTextTrackSelectionFlags = n;
            this.forceLowestBitrate = bl2;
            this.allowMixedMimeAdaptiveness = bl3;
            this.allowNonSeamlessAdaptiveness = bl4;
            this.maxVideoWidth = n2;
            this.maxVideoHeight = n3;
            this.maxVideoBitrate = n4;
            this.exceedVideoConstraintsIfNecessary = bl5;
            this.exceedRendererCapabilitiesIfNecessary = bl6;
            this.viewportWidth = n5;
            this.viewportHeight = n6;
            this.viewportOrientationMayChange = bl7;
            this.tunnelingAudioSessionId = n7;
        }

        private static boolean areRendererDisabledFlagsEqual(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int n = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != n) {
                return false;
            }
            for (int i = 0; i < n; ++i) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) >= 0) continue;
                return false;
            }
            return true;
        }

        private static boolean areSelectionOverridesEqual(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray, SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray2) {
            int n = sparseArray.size();
            if (sparseArray2.size() != n) {
                return false;
            }
            for (int i = 0; i < n; ++i) {
                int n2 = sparseArray2.indexOfKey(sparseArray.keyAt(i));
                if (n2 >= 0) {
                    if (Parameters.areSelectionOverridesEqual((Map<TrackGroupArray, SelectionOverride>)((Map)sparseArray.valueAt(i)), (Map<TrackGroupArray, SelectionOverride>)((Map)sparseArray2.valueAt(n2)))) continue;
                    return false;
                }
                return false;
            }
            return true;
        }

        private static boolean areSelectionOverridesEqual(Map<TrackGroupArray, SelectionOverride> map, Map<TrackGroupArray, SelectionOverride> map2) {
            int n = map.size();
            if (map2.size() != n) {
                return false;
            }
            for (Map.Entry entry : map.entrySet()) {
                TrackGroupArray trackGroupArray = (TrackGroupArray)entry.getKey();
                if (map2.containsKey((Object)trackGroupArray) && Util.areEqual((Object)entry.getValue(), (Object)map2.get((Object)trackGroupArray))) continue;
                return false;
            }
            return true;
        }

        private static SparseArray<Map<TrackGroupArray, SelectionOverride>> readSelectionOverrides(Parcel parcel) {
            int n = parcel.readInt();
            SparseArray sparseArray = new SparseArray(n);
            for (int i = 0; i < n; ++i) {
                int n2 = parcel.readInt();
                int n3 = parcel.readInt();
                HashMap hashMap = new HashMap(n3);
                for (int j = 0; j < n3; ++j) {
                    hashMap.put((Object)((TrackGroupArray)parcel.readParcelable(TrackGroupArray.class.getClassLoader())), (Object)((SelectionOverride)parcel.readParcelable(SelectionOverride.class.getClassLoader())));
                }
                sparseArray.put(n2, (Object)hashMap);
            }
            return sparseArray;
        }

        private static void writeSelectionOverridesToParcel(Parcel parcel, SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray) {
            int n = sparseArray.size();
            parcel.writeInt(n);
            for (int i = 0; i < n; ++i) {
                int n2 = sparseArray.keyAt(i);
                Map map = (Map)sparseArray.valueAt(i);
                int n3 = map.size();
                parcel.writeInt(n2);
                parcel.writeInt(n3);
                for (Map.Entry entry : map.entrySet()) {
                    parcel.writeParcelable((Parcelable)entry.getKey(), 0);
                    parcel.writeParcelable((Parcelable)entry.getValue(), 0);
                }
            }
        }

        public final ParametersBuilder buildUpon() {
            return new ParametersBuilder(this);
        }

        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object != null) {
                if (this.getClass() != object.getClass()) {
                    return false;
                }
                Parameters parameters = (Parameters)object;
                return this.selectUndeterminedTextLanguage == parameters.selectUndeterminedTextLanguage && this.disabledTextTrackSelectionFlags == parameters.disabledTextTrackSelectionFlags && this.forceLowestBitrate == parameters.forceLowestBitrate && this.allowMixedMimeAdaptiveness == parameters.allowMixedMimeAdaptiveness && this.allowNonSeamlessAdaptiveness == parameters.allowNonSeamlessAdaptiveness && this.maxVideoWidth == parameters.maxVideoWidth && this.maxVideoHeight == parameters.maxVideoHeight && this.exceedVideoConstraintsIfNecessary == parameters.exceedVideoConstraintsIfNecessary && this.exceedRendererCapabilitiesIfNecessary == parameters.exceedRendererCapabilitiesIfNecessary && this.viewportOrientationMayChange == parameters.viewportOrientationMayChange && this.viewportWidth == parameters.viewportWidth && this.viewportHeight == parameters.viewportHeight && this.maxVideoBitrate == parameters.maxVideoBitrate && this.tunnelingAudioSessionId == parameters.tunnelingAudioSessionId && TextUtils.equals((CharSequence)this.preferredAudioLanguage, (CharSequence)parameters.preferredAudioLanguage) && TextUtils.equals((CharSequence)this.preferredTextLanguage, (CharSequence)parameters.preferredTextLanguage) && Parameters.areRendererDisabledFlagsEqual(this.rendererDisabledFlags, parameters.rendererDisabledFlags) && Parameters.areSelectionOverridesEqual(this.selectionOverrides, parameters.selectionOverrides);
            }
            return false;
        }

        public final boolean getRendererDisabled(int n) {
            return this.rendererDisabledFlags.get(n);
        }

        public final SelectionOverride getSelectionOverride(int n, TrackGroupArray trackGroupArray) {
            Map map = (Map)this.selectionOverrides.get(n);
            if (map != null) {
                return (SelectionOverride)map.get((Object)trackGroupArray);
            }
            return null;
        }

        public final boolean hasSelectionOverride(int n, TrackGroupArray trackGroupArray) {
            Map map = (Map)this.selectionOverrides.get(n);
            return map != null && map.containsKey((Object)trackGroupArray);
        }

        public final int hashCode() {
            int n = 31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * this.selectUndeterminedTextLanguage + this.disabledTextTrackSelectionFlags) + this.forceLowestBitrate) + this.allowMixedMimeAdaptiveness) + this.allowNonSeamlessAdaptiveness) + this.maxVideoWidth) + this.maxVideoHeight) + this.exceedVideoConstraintsIfNecessary) + this.exceedRendererCapabilitiesIfNecessary) + this.viewportOrientationMayChange) + this.viewportWidth) + this.viewportHeight) + this.maxVideoBitrate) + this.tunnelingAudioSessionId);
            String string2 = this.preferredAudioLanguage;
            int n2 = string2 == null ? 0 : string2.hashCode();
            int n3 = 31 * (n + n2);
            String string3 = this.preferredTextLanguage;
            int n4 = string3 == null ? 0 : string3.hashCode();
            return n3 + n4;
        }

        public final void writeToParcel(Parcel parcel, int n) {
            Parameters.writeSelectionOverridesToParcel(parcel, this.selectionOverrides);
            parcel.writeSparseBooleanArray(this.rendererDisabledFlags);
            parcel.writeString(this.preferredAudioLanguage);
            parcel.writeString(this.preferredTextLanguage);
            Util.writeBoolean((Parcel)parcel, (boolean)this.selectUndeterminedTextLanguage);
            parcel.writeInt(this.disabledTextTrackSelectionFlags);
            Util.writeBoolean((Parcel)parcel, (boolean)this.forceLowestBitrate);
            Util.writeBoolean((Parcel)parcel, (boolean)this.allowMixedMimeAdaptiveness);
            Util.writeBoolean((Parcel)parcel, (boolean)this.allowNonSeamlessAdaptiveness);
            parcel.writeInt(this.maxVideoWidth);
            parcel.writeInt(this.maxVideoHeight);
            parcel.writeInt(this.maxVideoBitrate);
            Util.writeBoolean((Parcel)parcel, (boolean)this.exceedVideoConstraintsIfNecessary);
            Util.writeBoolean((Parcel)parcel, (boolean)this.exceedRendererCapabilitiesIfNecessary);
            parcel.writeInt(this.viewportWidth);
            parcel.writeInt(this.viewportHeight);
            Util.writeBoolean((Parcel)parcel, (boolean)this.viewportOrientationMayChange);
            parcel.writeInt(this.tunnelingAudioSessionId);
        }

    }

    public static final class ParametersBuilder {
        private boolean allowMixedMimeAdaptiveness;
        private boolean allowNonSeamlessAdaptiveness;
        private int disabledTextTrackSelectionFlags;
        private boolean exceedRendererCapabilitiesIfNecessary;
        private boolean exceedVideoConstraintsIfNecessary;
        private boolean forceLowestBitrate;
        private int maxVideoBitrate;
        private int maxVideoHeight;
        private int maxVideoWidth;
        private String preferredAudioLanguage;
        private String preferredTextLanguage;
        private final SparseBooleanArray rendererDisabledFlags;
        private boolean selectUndeterminedTextLanguage;
        private final SparseArray<Map<TrackGroupArray, SelectionOverride>> selectionOverrides;
        private int tunnelingAudioSessionId;
        private int viewportHeight;
        private boolean viewportOrientationMayChange;
        private int viewportWidth;

        public ParametersBuilder() {
            this(Parameters.DEFAULT);
        }

        private ParametersBuilder(Parameters parameters) {
            this.selectionOverrides = ParametersBuilder.cloneSelectionOverrides((SparseArray<Map<TrackGroupArray, SelectionOverride>>)parameters.selectionOverrides);
            this.rendererDisabledFlags = parameters.rendererDisabledFlags.clone();
            this.preferredAudioLanguage = parameters.preferredAudioLanguage;
            this.preferredTextLanguage = parameters.preferredTextLanguage;
            this.selectUndeterminedTextLanguage = parameters.selectUndeterminedTextLanguage;
            this.disabledTextTrackSelectionFlags = parameters.disabledTextTrackSelectionFlags;
            this.forceLowestBitrate = parameters.forceLowestBitrate;
            this.allowMixedMimeAdaptiveness = parameters.allowMixedMimeAdaptiveness;
            this.allowNonSeamlessAdaptiveness = parameters.allowNonSeamlessAdaptiveness;
            this.maxVideoWidth = parameters.maxVideoWidth;
            this.maxVideoHeight = parameters.maxVideoHeight;
            this.maxVideoBitrate = parameters.maxVideoBitrate;
            this.exceedVideoConstraintsIfNecessary = parameters.exceedVideoConstraintsIfNecessary;
            this.exceedRendererCapabilitiesIfNecessary = parameters.exceedRendererCapabilitiesIfNecessary;
            this.viewportWidth = parameters.viewportWidth;
            this.viewportHeight = parameters.viewportHeight;
            this.viewportOrientationMayChange = parameters.viewportOrientationMayChange;
            this.tunnelingAudioSessionId = parameters.tunnelingAudioSessionId;
        }

        private static SparseArray<Map<TrackGroupArray, SelectionOverride>> cloneSelectionOverrides(SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray) {
            SparseArray sparseArray2 = new SparseArray();
            for (int i = 0; i < sparseArray.size(); ++i) {
                sparseArray2.put(sparseArray.keyAt(i), (Object)new HashMap((Map)sparseArray.valueAt(i)));
            }
            return sparseArray2;
        }

        public final Parameters build() {
            Parameters parameters = new Parameters(this.selectionOverrides, this.rendererDisabledFlags, this.preferredAudioLanguage, this.preferredTextLanguage, this.selectUndeterminedTextLanguage, this.disabledTextTrackSelectionFlags, this.forceLowestBitrate, this.allowMixedMimeAdaptiveness, this.allowNonSeamlessAdaptiveness, this.maxVideoWidth, this.maxVideoHeight, this.maxVideoBitrate, this.exceedVideoConstraintsIfNecessary, this.exceedRendererCapabilitiesIfNecessary, this.viewportWidth, this.viewportHeight, this.viewportOrientationMayChange, this.tunnelingAudioSessionId);
            return parameters;
        }

        public final ParametersBuilder clearSelectionOverride(int n, TrackGroupArray trackGroupArray) {
            Map map = (Map)this.selectionOverrides.get(n);
            if (map != null) {
                if (!map.containsKey((Object)trackGroupArray)) {
                    return this;
                }
                map.remove((Object)trackGroupArray);
                if (map.isEmpty()) {
                    this.selectionOverrides.remove(n);
                }
            }
            return this;
        }

        public final ParametersBuilder clearSelectionOverrides() {
            if (this.selectionOverrides.size() == 0) {
                return this;
            }
            this.selectionOverrides.clear();
            return this;
        }

        public final ParametersBuilder clearSelectionOverrides(int n) {
            Map map = (Map)this.selectionOverrides.get(n);
            if (map != null) {
                if (map.isEmpty()) {
                    return this;
                }
                this.selectionOverrides.remove(n);
            }
            return this;
        }

        public final ParametersBuilder clearVideoSizeConstraints() {
            return this.setMaxVideoSize(Integer.MAX_VALUE, Integer.MAX_VALUE);
        }

        public final ParametersBuilder clearViewportSizeConstraints() {
            return this.setViewportSize(Integer.MAX_VALUE, Integer.MAX_VALUE, true);
        }

        public final ParametersBuilder setAllowMixedMimeAdaptiveness(boolean bl) {
            this.allowMixedMimeAdaptiveness = bl;
            return this;
        }

        public final ParametersBuilder setAllowNonSeamlessAdaptiveness(boolean bl) {
            this.allowNonSeamlessAdaptiveness = bl;
            return this;
        }

        public final ParametersBuilder setDisabledTextTrackSelectionFlags(int n) {
            this.disabledTextTrackSelectionFlags = n;
            return this;
        }

        public final ParametersBuilder setExceedRendererCapabilitiesIfNecessary(boolean bl) {
            this.exceedRendererCapabilitiesIfNecessary = bl;
            return this;
        }

        public final ParametersBuilder setExceedVideoConstraintsIfNecessary(boolean bl) {
            this.exceedVideoConstraintsIfNecessary = bl;
            return this;
        }

        public final ParametersBuilder setForceLowestBitrate(boolean bl) {
            this.forceLowestBitrate = bl;
            return this;
        }

        public final ParametersBuilder setMaxVideoBitrate(int n) {
            this.maxVideoBitrate = n;
            return this;
        }

        public final ParametersBuilder setMaxVideoSize(int n, int n2) {
            this.maxVideoWidth = n;
            this.maxVideoHeight = n2;
            return this;
        }

        public final ParametersBuilder setMaxVideoSizeSd() {
            return this.setMaxVideoSize(1279, 719);
        }

        public final ParametersBuilder setPreferredAudioLanguage(String string2) {
            this.preferredAudioLanguage = string2;
            return this;
        }

        public final ParametersBuilder setPreferredTextLanguage(String string2) {
            this.preferredTextLanguage = string2;
            return this;
        }

        public final ParametersBuilder setRendererDisabled(int n, boolean bl) {
            if (this.rendererDisabledFlags.get(n) == bl) {
                return this;
            }
            if (bl) {
                this.rendererDisabledFlags.put(n, true);
                return this;
            }
            this.rendererDisabledFlags.delete(n);
            return this;
        }

        public final ParametersBuilder setSelectUndeterminedTextLanguage(boolean bl) {
            this.selectUndeterminedTextLanguage = bl;
            return this;
        }

        public final ParametersBuilder setSelectionOverride(int n, TrackGroupArray trackGroupArray, SelectionOverride selectionOverride) {
            Map map = (Map)this.selectionOverrides.get(n);
            if (map == null) {
                map = new HashMap();
                this.selectionOverrides.put(n, (Object)map);
            }
            if (map.containsKey((Object)trackGroupArray) && Util.areEqual((Object)map.get((Object)trackGroupArray), (Object)selectionOverride)) {
                return this;
            }
            map.put((Object)trackGroupArray, (Object)selectionOverride);
            return this;
        }

        public final ParametersBuilder setTunnelingAudioSessionId(int n) {
            if (this.tunnelingAudioSessionId != n) {
                this.tunnelingAudioSessionId = n;
            }
            return this;
        }

        public final ParametersBuilder setViewportSize(int n, int n2, boolean bl) {
            this.viewportWidth = n;
            this.viewportHeight = n2;
            this.viewportOrientationMayChange = bl;
            return this;
        }

        public final ParametersBuilder setViewportSizeToPhysicalDisplaySize(Context context, boolean bl) {
            Point point = Util.getPhysicalDisplaySize((Context)context);
            return this.setViewportSize(point.x, point.y, bl);
        }
    }

    public static final class SelectionOverride
    implements Parcelable {
        public static final Parcelable.Creator<SelectionOverride> CREATOR = new Parcelable.Creator<SelectionOverride>(){

            public final SelectionOverride createFromParcel(Parcel parcel) {
                return new SelectionOverride(parcel);
            }

            public final SelectionOverride[] newArray(int n) {
                return new SelectionOverride[n];
            }
        };
        public final int groupIndex;
        public final int length;
        public final int[] tracks;

        public /* varargs */ SelectionOverride(int n, int ... arrn) {
            this.groupIndex = n;
            int[] arrn2 = Arrays.copyOf((int[])arrn, (int)arrn.length);
            this.tracks = arrn2;
            this.length = arrn.length;
            Arrays.sort((int[])arrn2);
        }

        SelectionOverride(Parcel parcel) {
            this.groupIndex = parcel.readInt();
            byte by = parcel.readByte();
            this.length = by;
            int[] arrn = new int[by];
            this.tracks = arrn;
            parcel.readIntArray(arrn);
        }

        public final boolean containsTrack(int n) {
            int[] arrn = this.tracks;
            int n2 = arrn.length;
            for (int i = 0; i < n2; ++i) {
                if (arrn[i] != n) continue;
                return true;
            }
            return false;
        }

        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object != null) {
                if (this.getClass() != object.getClass()) {
                    return false;
                }
                SelectionOverride selectionOverride = (SelectionOverride)object;
                return this.groupIndex == selectionOverride.groupIndex && Arrays.equals((int[])this.tracks, (int[])selectionOverride.tracks);
            }
            return false;
        }

        public final int hashCode() {
            return 31 * this.groupIndex + Arrays.hashCode((int[])this.tracks);
        }

        public final void writeToParcel(Parcel parcel, int n) {
            parcel.writeInt(this.groupIndex);
            parcel.writeInt(this.tracks.length);
            parcel.writeIntArray(this.tracks);
        }

    }

}

