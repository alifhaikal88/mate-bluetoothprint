/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.os.Handler
 *  android.os.Looper
 *  android.view.ViewGroup
 *  com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer
 *  com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource
 *  com.mbridge.msdk.playercommon.exoplayer2.source.DeferredMediaPeriod
 *  com.mbridge.msdk.playercommon.exoplayer2.source.DeferredMediaPeriod$PrepareErrorListener
 *  com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource
 *  com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource$Factory
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource$MediaPeriodId
 *  com.mbridge.msdk.playercommon.exoplayer2.source.ads.AdPlaybackState
 *  com.mbridge.msdk.playercommon.exoplayer2.source.ads.AdPlaybackState$AdGroup
 *  com.mbridge.msdk.playercommon.exoplayer2.source.ads.AdsLoader
 *  com.mbridge.msdk.playercommon.exoplayer2.source.ads.AdsLoader$EventListener
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.io.IOException
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.annotation.Annotation
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.mbridge.msdk.playercommon.exoplayer2.source.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.DeferredMediaPeriod;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener;
import com.mbridge.msdk.playercommon.exoplayer2.source.ads.AdPlaybackState;
import com.mbridge.msdk.playercommon.exoplayer2.source.ads.AdsLoader;
import com.mbridge.msdk.playercommon.exoplayer2.source.ads.SinglePeriodAdTimeline;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdsMediaSource
extends CompositeMediaSource<MediaSource.MediaPeriodId> {
    private static final String TAG = "AdsMediaSource";
    private long[][] adDurationsUs;
    private MediaSource[][] adGroupMediaSources;
    private final MediaSourceFactory adMediaSourceFactory;
    private AdPlaybackState adPlaybackState;
    private final ViewGroup adUiViewGroup;
    private final AdsLoader adsLoader;
    private ComponentListener componentListener;
    private Object contentManifest;
    private final MediaSource contentMediaSource;
    private Timeline contentTimeline;
    private final Map<MediaSource, List<DeferredMediaPeriod>> deferredMediaPeriodByAdMediaSource;
    private final Handler eventHandler;
    private final EventListener eventListener;
    private final Handler mainHandler;
    private final Timeline.Period period;

    public AdsMediaSource(MediaSource mediaSource, MediaSourceFactory mediaSourceFactory, AdsLoader adsLoader, ViewGroup viewGroup) {
        this(mediaSource, mediaSourceFactory, adsLoader, viewGroup, null, null);
    }

    public AdsMediaSource(MediaSource mediaSource, MediaSourceFactory mediaSourceFactory, AdsLoader adsLoader, ViewGroup viewGroup, Handler handler, EventListener eventListener) {
        this.contentMediaSource = mediaSource;
        this.adMediaSourceFactory = mediaSourceFactory;
        this.adsLoader = adsLoader;
        this.adUiViewGroup = viewGroup;
        this.eventHandler = handler;
        this.eventListener = eventListener;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.deferredMediaPeriodByAdMediaSource = new HashMap();
        this.period = new Timeline.Period();
        this.adGroupMediaSources = new MediaSource[0][];
        this.adDurationsUs = new long[0][];
        adsLoader.setSupportedContentTypes(mediaSourceFactory.getSupportedTypes());
    }

    public AdsMediaSource(MediaSource mediaSource, DataSource.Factory factory, AdsLoader adsLoader, ViewGroup viewGroup) {
        this(mediaSource, (MediaSourceFactory)new ExtractorMediaSource.Factory(factory), adsLoader, viewGroup, null, null);
    }

    public AdsMediaSource(MediaSource mediaSource, DataSource.Factory factory, AdsLoader adsLoader, ViewGroup viewGroup, Handler handler, EventListener eventListener) {
        this(mediaSource, (MediaSourceFactory)new ExtractorMediaSource.Factory(factory), adsLoader, viewGroup, handler, eventListener);
    }

    private void maybeUpdateSourceInfo() {
        AdPlaybackState adPlaybackState = this.adPlaybackState;
        if (adPlaybackState != null && this.contentTimeline != null) {
            AdPlaybackState adPlaybackState2;
            this.adPlaybackState = adPlaybackState2 = adPlaybackState.withAdDurationsUs(this.adDurationsUs);
            Timeline timeline = adPlaybackState2.adGroupCount == 0 ? this.contentTimeline : new SinglePeriodAdTimeline(this.contentTimeline, this.adPlaybackState);
            this.refreshSourceInfo(timeline, this.contentManifest);
        }
    }

    private void onAdPlaybackState(AdPlaybackState adPlaybackState) {
        if (this.adPlaybackState == null) {
            MediaSource[][] arrarrmediaSource = new MediaSource[adPlaybackState.adGroupCount][];
            this.adGroupMediaSources = arrarrmediaSource;
            Arrays.fill((Object[])arrarrmediaSource, (Object)new MediaSource[0]);
            long[][] arrarrl = new long[adPlaybackState.adGroupCount][];
            this.adDurationsUs = arrarrl;
            Arrays.fill((Object[])arrarrl, (Object)new long[0]);
        }
        this.adPlaybackState = adPlaybackState;
        this.maybeUpdateSourceInfo();
    }

    private void onAdSourceInfoRefreshed(MediaSource mediaSource, int n2, int n3, Timeline timeline) {
        boolean bl = timeline.getPeriodCount();
        int n4 = 0;
        boolean bl2 = true;
        if (bl != bl2) {
            bl2 = false;
        }
        Assertions.checkArgument((boolean)bl2);
        this.adDurationsUs[n2][n3] = timeline.getPeriod(0, this.period).getDurationUs();
        if (this.deferredMediaPeriodByAdMediaSource.containsKey((Object)mediaSource)) {
            List list = (List)this.deferredMediaPeriodByAdMediaSource.get((Object)mediaSource);
            while (n4 < list.size()) {
                ((DeferredMediaPeriod)list.get(n4)).createPeriod();
                ++n4;
            }
            this.deferredMediaPeriodByAdMediaSource.remove((Object)mediaSource);
        }
        this.maybeUpdateSourceInfo();
    }

    private void onContentSourceInfoRefreshed(Timeline timeline, Object object) {
        this.contentTimeline = timeline;
        this.contentManifest = object;
        this.maybeUpdateSourceInfo();
    }

    public final MediaPeriod createPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator) {
        if (this.adPlaybackState.adGroupCount > 0 && mediaPeriodId.isAd()) {
            int n2 = mediaPeriodId.adGroupIndex;
            int n3 = mediaPeriodId.adIndexInAdGroup;
            Uri uri = this.adPlaybackState.adGroups[n2].uris[n3];
            if (this.adGroupMediaSources[n2].length <= n3) {
                MediaSource mediaSource = this.adMediaSourceFactory.createMediaSource(uri);
                MediaSource[][] arrmediaSource = this.adGroupMediaSources;
                int n4 = arrmediaSource[n2].length;
                if (n3 >= n4) {
                    int n5 = n3 + 1;
                    arrmediaSource[n2] = (MediaSource[])Arrays.copyOf((Object[])arrmediaSource[n2], (int)n5);
                    long[][] arrl = this.adDurationsUs;
                    arrl[n2] = Arrays.copyOf((long[])arrl[n2], (int)n5);
                    Arrays.fill((long[])this.adDurationsUs[n2], (int)n4, (int)n5, (long)-9223372036854775807L);
                }
                this.adGroupMediaSources[n2][n3] = mediaSource;
                this.deferredMediaPeriodByAdMediaSource.put((Object)mediaSource, (Object)new ArrayList());
                this.prepareChildSource((Object)mediaPeriodId, mediaSource);
            }
            MediaSource mediaSource = this.adGroupMediaSources[n2][n3];
            DeferredMediaPeriod deferredMediaPeriod = new DeferredMediaPeriod(mediaSource, new MediaSource.MediaPeriodId(0, mediaPeriodId.windowSequenceNumber), allocator);
            deferredMediaPeriod.setPrepareErrorListener((DeferredMediaPeriod.PrepareErrorListener)new AdPrepareErrorListener(uri, n2, n3));
            List list = (List)this.deferredMediaPeriodByAdMediaSource.get((Object)mediaSource);
            if (list == null) {
                deferredMediaPeriod.createPeriod();
                return deferredMediaPeriod;
            }
            list.add((Object)deferredMediaPeriod);
            return deferredMediaPeriod;
        }
        DeferredMediaPeriod deferredMediaPeriod = new DeferredMediaPeriod(this.contentMediaSource, mediaPeriodId, allocator);
        deferredMediaPeriod.createPeriod();
        return deferredMediaPeriod;
    }

    protected final MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(MediaSource.MediaPeriodId mediaPeriodId, MediaSource.MediaPeriodId mediaPeriodId2) {
        if (mediaPeriodId.isAd()) {
            return mediaPeriodId;
        }
        return mediaPeriodId2;
    }

    protected final void onChildSourceInfoRefreshed(MediaSource.MediaPeriodId mediaPeriodId, MediaSource mediaSource, Timeline timeline, Object object) {
        if (mediaPeriodId.isAd()) {
            this.onAdSourceInfoRefreshed(mediaSource, mediaPeriodId.adGroupIndex, mediaPeriodId.adIndexInAdGroup, timeline);
            return;
        }
        this.onContentSourceInfoRefreshed(timeline, object);
    }

    public final void prepareSourceInternal(final ExoPlayer exoPlayer, boolean bl) {
        ComponentListener componentListener;
        super.prepareSourceInternal(exoPlayer, bl);
        Assertions.checkArgument((boolean)bl);
        this.componentListener = componentListener = new ComponentListener();
        this.prepareChildSource((Object)new MediaSource.MediaPeriodId(0), this.contentMediaSource);
        this.mainHandler.post(new Runnable(){

            public void run() {
                AdsMediaSource.this.adsLoader.attachPlayer(exoPlayer, (AdsLoader.EventListener)componentListener, AdsMediaSource.this.adUiViewGroup);
            }
        });
    }

    public final void releasePeriod(MediaPeriod mediaPeriod) {
        DeferredMediaPeriod deferredMediaPeriod = (DeferredMediaPeriod)mediaPeriod;
        List list = (List)this.deferredMediaPeriodByAdMediaSource.get((Object)deferredMediaPeriod.mediaSource);
        if (list != null) {
            list.remove((Object)deferredMediaPeriod);
        }
        deferredMediaPeriod.releasePeriod();
    }

    public final void releaseSourceInternal() {
        super.releaseSourceInternal();
        this.componentListener.release();
        this.componentListener = null;
        this.deferredMediaPeriodByAdMediaSource.clear();
        this.contentTimeline = null;
        this.contentManifest = null;
        this.adPlaybackState = null;
        this.adGroupMediaSources = new MediaSource[0][];
        this.adDurationsUs = new long[0][];
        this.mainHandler.post(new Runnable(){

            public void run() {
                AdsMediaSource.this.adsLoader.detachPlayer();
            }
        });
    }

    public static final class AdLoadException
    extends IOException {
        public static final int TYPE_AD = 0;
        public static final int TYPE_AD_GROUP = 1;
        public static final int TYPE_ALL_ADS = 2;
        public static final int TYPE_UNEXPECTED = 3;
        public final int type;

        private AdLoadException(int n2, Exception exception) {
            super((Throwable)exception);
            this.type = n2;
        }

        public static AdLoadException createForAd(Exception exception) {
            return new AdLoadException(0, exception);
        }

        public static AdLoadException createForAdGroup(Exception exception, int n2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to load ad group ");
            stringBuilder.append(n2);
            return new AdLoadException(1, (Exception)((Object)new IOException(stringBuilder.toString(), (Throwable)exception)));
        }

        public static AdLoadException createForAllAds(Exception exception) {
            return new AdLoadException(2, exception);
        }

        public static AdLoadException createForUnexpected(RuntimeException runtimeException) {
            return new AdLoadException(3, (Exception)((Object)runtimeException));
        }

        public final RuntimeException getRuntimeExceptionForUnexpected() {
            boolean bl = this.type == 3;
            Assertions.checkState((boolean)bl);
            return (RuntimeException)this.getCause();
        }

        public static @interface Type {
        }

    }

    private final class AdPrepareErrorListener
    implements DeferredMediaPeriod.PrepareErrorListener {
        private final int adGroupIndex;
        private final int adIndexInAdGroup;
        private final Uri adUri;

        public AdPrepareErrorListener(Uri uri, int n2, int n3) {
            this.adUri = uri;
            this.adGroupIndex = n2;
            this.adIndexInAdGroup = n3;
        }

        public final void onPrepareError(MediaSource.MediaPeriodId mediaPeriodId, final IOException iOException) {
            AdsMediaSource.this.createEventDispatcher(mediaPeriodId).loadError(new DataSpec(this.adUri), 6, -1L, 0L, 0L, AdLoadException.createForAd((Exception)((Object)iOException)), true);
            AdsMediaSource.this.mainHandler.post(new Runnable(){

                public void run() {
                    AdsMediaSource.this.adsLoader.handlePrepareError(AdPrepareErrorListener.this.adGroupIndex, AdPrepareErrorListener.this.adIndexInAdGroup, iOException);
                }
            });
        }

    }

    private final class ComponentListener
    implements AdsLoader.EventListener {
        private final Handler playerHandler = new Handler();
        private volatile boolean released;

        public final void onAdClicked() {
            if (this.released) {
                return;
            }
            if (AdsMediaSource.this.eventHandler != null && AdsMediaSource.this.eventListener != null) {
                AdsMediaSource.this.eventHandler.post(new Runnable(){

                    public void run() {
                        if (!ComponentListener.this.released) {
                            AdsMediaSource.this.eventListener.onAdClicked();
                        }
                    }
                });
            }
        }

        public final void onAdLoadError(final AdLoadException adLoadException, DataSpec dataSpec) {
            if (this.released) {
                return;
            }
            AdsMediaSource.this.createEventDispatcher(null).loadError(dataSpec, 6, -1L, 0L, 0L, adLoadException, true);
            if (AdsMediaSource.this.eventHandler != null && AdsMediaSource.this.eventListener != null) {
                AdsMediaSource.this.eventHandler.post(new Runnable(){

                    public void run() {
                        if (!ComponentListener.this.released) {
                            if (adLoadException.type == 3) {
                                AdsMediaSource.this.eventListener.onInternalAdLoadError(adLoadException.getRuntimeExceptionForUnexpected());
                                return;
                            }
                            AdsMediaSource.this.eventListener.onAdLoadError(adLoadException);
                        }
                    }
                });
            }
        }

        public final void onAdPlaybackState(final AdPlaybackState adPlaybackState) {
            if (this.released) {
                return;
            }
            this.playerHandler.post(new Runnable(){

                public void run() {
                    if (ComponentListener.this.released) {
                        return;
                    }
                    AdsMediaSource.this.onAdPlaybackState(adPlaybackState);
                }
            });
        }

        public final void onAdTapped() {
            if (this.released) {
                return;
            }
            if (AdsMediaSource.this.eventHandler != null && AdsMediaSource.this.eventListener != null) {
                AdsMediaSource.this.eventHandler.post(new Runnable(){

                    public void run() {
                        if (!ComponentListener.this.released) {
                            AdsMediaSource.this.eventListener.onAdTapped();
                        }
                    }
                });
            }
        }

        public final void release() {
            this.released = true;
            this.playerHandler.removeCallbacksAndMessages(null);
        }

    }

    public static interface EventListener {
        public void onAdClicked();

        public void onAdLoadError(IOException var1);

        public void onAdTapped();

        public void onInternalAdLoadError(RuntimeException var1);
    }

    public static interface MediaSourceFactory {
        public MediaSource createMediaSource(Uri var1);

        public int[] getSupportedTypes();
    }

}

