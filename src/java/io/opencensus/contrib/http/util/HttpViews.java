/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.UnmodifiableIterator
 *  io.opencensus.contrib.http.util.HttpViewConstants
 *  io.opencensus.stats.Stats
 *  io.opencensus.stats.View
 *  io.opencensus.stats.ViewManager
 *  java.lang.Object
 */
package io.opencensus.contrib.http.util;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.UnmodifiableIterator;
import io.opencensus.contrib.http.util.HttpViewConstants;
import io.opencensus.stats.Stats;
import io.opencensus.stats.View;
import io.opencensus.stats.ViewManager;

public final class HttpViews {
    static final ImmutableSet<View> HTTP_CLIENT_VIEWS_SET;
    static final ImmutableSet<View> HTTP_SERVER_VIEWS_SET;

    static {
        HTTP_SERVER_VIEWS_SET = ImmutableSet.of((Object)HttpViewConstants.HTTP_SERVER_COMPLETED_COUNT_VIEW, (Object)HttpViewConstants.HTTP_SERVER_SENT_BYTES_VIEW, (Object)HttpViewConstants.HTTP_SERVER_RECEIVED_BYTES_VIEW, (Object)HttpViewConstants.HTTP_SERVER_LATENCY_VIEW);
        HTTP_CLIENT_VIEWS_SET = ImmutableSet.of((Object)HttpViewConstants.HTTP_CLIENT_COMPLETED_COUNT_VIEW, (Object)HttpViewConstants.HTTP_CLIENT_RECEIVED_BYTES_VIEW, (Object)HttpViewConstants.HTTP_CLIENT_SENT_BYTES_VIEW, (Object)HttpViewConstants.HTTP_CLIENT_ROUNDTRIP_LATENCY_VIEW);
    }

    private HttpViews() {
    }

    public static final void registerAllClientViews() {
        HttpViews.registerAllClientViews(Stats.getViewManager());
    }

    static void registerAllClientViews(ViewManager viewManager) {
        UnmodifiableIterator unmodifiableIterator = HTTP_CLIENT_VIEWS_SET.iterator();
        while (unmodifiableIterator.hasNext()) {
            viewManager.registerView((View)unmodifiableIterator.next());
        }
    }

    public static final void registerAllServerViews() {
        HttpViews.registerAllServerViews(Stats.getViewManager());
    }

    static void registerAllServerViews(ViewManager viewManager) {
        UnmodifiableIterator unmodifiableIterator = HTTP_SERVER_VIEWS_SET.iterator();
        while (unmodifiableIterator.hasNext()) {
            viewManager.registerView((View)unmodifiableIterator.next());
        }
    }

    public static final void registerAllViews() {
        HttpViews.registerAllViews(Stats.getViewManager());
    }

    static void registerAllViews(ViewManager viewManager) {
        HttpViews.registerAllClientViews(viewManager);
        HttpViews.registerAllServerViews(viewManager);
    }
}

