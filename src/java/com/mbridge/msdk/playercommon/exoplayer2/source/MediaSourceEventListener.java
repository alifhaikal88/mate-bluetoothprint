/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  com.mbridge.msdk.playercommon.exoplayer2.C
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource$MediaPeriodId
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.util.concurrent.CopyOnWriteArrayList
 */
package com.mbridge.msdk.playercommon.exoplayer2.source;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

public interface MediaSourceEventListener {
    public void onDownstreamFormatChanged(int var1, MediaSource.MediaPeriodId var2, MediaLoadData var3);

    public void onLoadCanceled(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4);

    public void onLoadCompleted(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4);

    public void onLoadError(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4, IOException var5, boolean var6);

    public void onLoadStarted(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4);

    public void onMediaPeriodCreated(int var1, MediaSource.MediaPeriodId var2);

    public void onMediaPeriodReleased(int var1, MediaSource.MediaPeriodId var2);

    public void onReadingStarted(int var1, MediaSource.MediaPeriodId var2);

    public void onUpstreamDiscarded(int var1, MediaSource.MediaPeriodId var2, MediaLoadData var3);

    public static final class EventDispatcher {
        private final CopyOnWriteArrayList<ListenerAndHandler> listenerAndHandlers;
        public final MediaSource.MediaPeriodId mediaPeriodId;
        private final long mediaTimeOffsetMs;
        public final int windowIndex;

        public EventDispatcher() {
            this((CopyOnWriteArrayList<ListenerAndHandler>)new CopyOnWriteArrayList(), 0, null, 0L);
        }

        private EventDispatcher(CopyOnWriteArrayList<ListenerAndHandler> copyOnWriteArrayList, int n2, MediaSource.MediaPeriodId mediaPeriodId, long l2) {
            this.listenerAndHandlers = copyOnWriteArrayList;
            this.windowIndex = n2;
            this.mediaPeriodId = mediaPeriodId;
            this.mediaTimeOffsetMs = l2;
        }

        private long adjustMediaTime(long l2) {
            long l3 = C.usToMs((long)l2);
            if (l3 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return l3 + this.mediaTimeOffsetMs;
        }

        private void postOrRun(Handler handler, Runnable runnable) {
            if (handler.getLooper() == Looper.myLooper()) {
                runnable.run();
                return;
            }
            handler.post(runnable);
        }

        public final void addEventListener(Handler handler, MediaSourceEventListener mediaSourceEventListener) {
            boolean bl = handler != null && mediaSourceEventListener != null;
            Assertions.checkArgument((boolean)bl);
            this.listenerAndHandlers.add((Object)new ListenerAndHandler(handler, mediaSourceEventListener));
        }

        public final void downstreamFormatChanged(int n2, Format format, int n3, Object object, long l2) {
            MediaLoadData mediaLoadData = new MediaLoadData(1, n2, format, n3, object, this.adjustMediaTime(l2), -9223372036854775807L);
            this.downstreamFormatChanged(mediaLoadData);
        }

        public final void downstreamFormatChanged(final MediaLoadData mediaLoadData) {
            for (ListenerAndHandler listenerAndHandler : this.listenerAndHandlers) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.listener;
                this.postOrRun(listenerAndHandler.handler, new Runnable(){

                    public void run() {
                        mediaSourceEventListener.onDownstreamFormatChanged(EventDispatcher.this.windowIndex, EventDispatcher.this.mediaPeriodId, mediaLoadData);
                    }
                });
            }
        }

        public final void loadCanceled(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            for (ListenerAndHandler listenerAndHandler : this.listenerAndHandlers) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.listener;
                this.postOrRun(listenerAndHandler.handler, new Runnable(){

                    public void run() {
                        mediaSourceEventListener.onLoadCanceled(EventDispatcher.this.windowIndex, EventDispatcher.this.mediaPeriodId, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        public final void loadCanceled(DataSpec dataSpec, int n2, int n3, Format format, int n4, Object object, long l2, long l3, long l4, long l5, long l6) {
            LoadEventInfo loadEventInfo = new LoadEventInfo(dataSpec, l4, l5, l6);
            MediaLoadData mediaLoadData = new MediaLoadData(n2, n3, format, n4, object, this.adjustMediaTime(l2), this.adjustMediaTime(l3));
            this.loadCanceled(loadEventInfo, mediaLoadData);
        }

        public final void loadCanceled(DataSpec dataSpec, int n2, long l2, long l3, long l4) {
            this.loadCanceled(dataSpec, n2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, l2, l3, l4);
        }

        public final void loadCompleted(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            for (ListenerAndHandler listenerAndHandler : this.listenerAndHandlers) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.listener;
                this.postOrRun(listenerAndHandler.handler, new Runnable(){

                    public void run() {
                        mediaSourceEventListener.onLoadCompleted(EventDispatcher.this.windowIndex, EventDispatcher.this.mediaPeriodId, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        public final void loadCompleted(DataSpec dataSpec, int n2, int n3, Format format, int n4, Object object, long l2, long l3, long l4, long l5, long l6) {
            LoadEventInfo loadEventInfo = new LoadEventInfo(dataSpec, l4, l5, l6);
            MediaLoadData mediaLoadData = new MediaLoadData(n2, n3, format, n4, object, this.adjustMediaTime(l2), this.adjustMediaTime(l3));
            this.loadCompleted(loadEventInfo, mediaLoadData);
        }

        public final void loadCompleted(DataSpec dataSpec, int n2, long l2, long l3, long l4) {
            this.loadCompleted(dataSpec, n2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, l2, l3, l4);
        }

        public final void loadError(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData, final IOException iOException, final boolean bl) {
            for (ListenerAndHandler listenerAndHandler : this.listenerAndHandlers) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.listener;
                Handler handler = listenerAndHandler.handler;
                Runnable runnable = new Runnable(){

                    public void run() {
                        mediaSourceEventListener.onLoadError(EventDispatcher.this.windowIndex, EventDispatcher.this.mediaPeriodId, loadEventInfo, mediaLoadData, iOException, bl);
                    }
                };
                this.postOrRun(handler, runnable);
            }
        }

        public final void loadError(DataSpec dataSpec, int n2, int n3, Format format, int n4, Object object, long l2, long l3, long l4, long l5, long l6, IOException iOException, boolean bl) {
            LoadEventInfo loadEventInfo = new LoadEventInfo(dataSpec, l4, l5, l6);
            MediaLoadData mediaLoadData = new MediaLoadData(n2, n3, format, n4, object, this.adjustMediaTime(l2), this.adjustMediaTime(l3));
            this.loadError(loadEventInfo, mediaLoadData, iOException, bl);
        }

        public final void loadError(DataSpec dataSpec, int n2, long l2, long l3, long l4, IOException iOException, boolean bl) {
            this.loadError(dataSpec, n2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, l2, l3, l4, iOException, bl);
        }

        public final void loadStarted(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            for (ListenerAndHandler listenerAndHandler : this.listenerAndHandlers) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.listener;
                this.postOrRun(listenerAndHandler.handler, new Runnable(){

                    public void run() {
                        mediaSourceEventListener.onLoadStarted(EventDispatcher.this.windowIndex, EventDispatcher.this.mediaPeriodId, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        public final void loadStarted(DataSpec dataSpec, int n2, int n3, Format format, int n4, Object object, long l2, long l3, long l4) {
            LoadEventInfo loadEventInfo = new LoadEventInfo(dataSpec, l4, 0L, 0L);
            MediaLoadData mediaLoadData = new MediaLoadData(n2, n3, format, n4, object, this.adjustMediaTime(l2), this.adjustMediaTime(l3));
            this.loadStarted(loadEventInfo, mediaLoadData);
        }

        public final void loadStarted(DataSpec dataSpec, int n2, long l2) {
            this.loadStarted(dataSpec, n2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, l2);
        }

        public final void mediaPeriodCreated() {
            boolean bl = this.mediaPeriodId != null;
            Assertions.checkState((boolean)bl);
            for (ListenerAndHandler listenerAndHandler : this.listenerAndHandlers) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.listener;
                this.postOrRun(listenerAndHandler.handler, new Runnable(){

                    public void run() {
                        mediaSourceEventListener.onMediaPeriodCreated(EventDispatcher.this.windowIndex, EventDispatcher.this.mediaPeriodId);
                    }
                });
            }
        }

        public final void mediaPeriodReleased() {
            boolean bl = this.mediaPeriodId != null;
            Assertions.checkState((boolean)bl);
            for (ListenerAndHandler listenerAndHandler : this.listenerAndHandlers) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.listener;
                this.postOrRun(listenerAndHandler.handler, new Runnable(){

                    public void run() {
                        mediaSourceEventListener.onMediaPeriodReleased(EventDispatcher.this.windowIndex, EventDispatcher.this.mediaPeriodId);
                    }
                });
            }
        }

        public final void readingStarted() {
            boolean bl = this.mediaPeriodId != null;
            Assertions.checkState((boolean)bl);
            for (ListenerAndHandler listenerAndHandler : this.listenerAndHandlers) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.listener;
                this.postOrRun(listenerAndHandler.handler, new Runnable(){

                    public void run() {
                        mediaSourceEventListener.onReadingStarted(EventDispatcher.this.windowIndex, EventDispatcher.this.mediaPeriodId);
                    }
                });
            }
        }

        public final void removeEventListener(MediaSourceEventListener mediaSourceEventListener) {
            for (ListenerAndHandler listenerAndHandler : this.listenerAndHandlers) {
                if (listenerAndHandler.listener != mediaSourceEventListener) continue;
                this.listenerAndHandlers.remove((Object)listenerAndHandler);
            }
        }

        public final void upstreamDiscarded(int n2, long l2, long l3) {
            MediaLoadData mediaLoadData = new MediaLoadData(1, n2, null, 3, null, this.adjustMediaTime(l2), this.adjustMediaTime(l3));
            this.upstreamDiscarded(mediaLoadData);
        }

        public final void upstreamDiscarded(final MediaLoadData mediaLoadData) {
            for (ListenerAndHandler listenerAndHandler : this.listenerAndHandlers) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.listener;
                this.postOrRun(listenerAndHandler.handler, new Runnable(){

                    public void run() {
                        mediaSourceEventListener.onUpstreamDiscarded(EventDispatcher.this.windowIndex, EventDispatcher.this.mediaPeriodId, mediaLoadData);
                    }
                });
            }
        }

        public final EventDispatcher withParameters(int n2, MediaSource.MediaPeriodId mediaPeriodId, long l2) {
            EventDispatcher eventDispatcher = new EventDispatcher(this.listenerAndHandlers, n2, mediaPeriodId, l2);
            return eventDispatcher;
        }

        private static final class ListenerAndHandler {
            public final Handler handler;
            public final MediaSourceEventListener listener;

            public ListenerAndHandler(Handler handler, MediaSourceEventListener mediaSourceEventListener) {
                this.handler = handler;
                this.listener = mediaSourceEventListener;
            }
        }

    }

    public static final class LoadEventInfo {
        public final long bytesLoaded;
        public final DataSpec dataSpec;
        public final long elapsedRealtimeMs;
        public final long loadDurationMs;

        public LoadEventInfo(DataSpec dataSpec, long l2, long l3, long l4) {
            this.dataSpec = dataSpec;
            this.elapsedRealtimeMs = l2;
            this.loadDurationMs = l3;
            this.bytesLoaded = l4;
        }
    }

    public static final class MediaLoadData {
        public final int dataType;
        public final long mediaEndTimeMs;
        public final long mediaStartTimeMs;
        public final Format trackFormat;
        public final Object trackSelectionData;
        public final int trackSelectionReason;
        public final int trackType;

        public MediaLoadData(int n2, int n3, Format format, int n4, Object object, long l2, long l3) {
            this.dataType = n2;
            this.trackType = n3;
            this.trackFormat = format;
            this.trackSelectionReason = n4;
            this.trackSelectionData = object;
            this.mediaStartTimeMs = l2;
            this.mediaEndTimeMs = l3;
        }
    }

}

