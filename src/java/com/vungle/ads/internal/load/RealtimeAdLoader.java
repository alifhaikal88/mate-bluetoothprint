/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.vungle.ads.AnalyticsClient
 *  com.vungle.ads.InternalError
 *  com.vungle.ads.internal.downloader.Downloader
 *  com.vungle.ads.internal.executor.VungleThreadPoolExecutor
 *  com.vungle.ads.internal.load.BaseAdLoader
 *  com.vungle.ads.internal.model.AdPayload
 *  com.vungle.ads.internal.model.BidPayload
 *  com.vungle.ads.internal.model.Placement
 *  com.vungle.ads.internal.network.TpatSender
 *  com.vungle.ads.internal.network.VungleApiClient
 *  com.vungle.ads.internal.util.PathProvider
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.Integer
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Iterator
 *  java.util.List
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads.internal.load;

import android.content.Context;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.InternalError;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.executor.Executors;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.load.AdRequest;
import com.vungle.ads.internal.load.BaseAdLoader;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.model.BidPayload;
import com.vungle.ads.internal.model.Placement;
import com.vungle.ads.internal.network.TpatSender;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.omsdk.OMInjector;
import com.vungle.ads.internal.util.PathProvider;
import dalvik.annotation.SourceDebugExtension;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@SourceDebugExtension(value="SMAP\nRealtimeAdLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealtimeAdLoader.kt\ncom/vungle/ads/internal/load/RealtimeAdLoader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,74:1\n1851#2,2:75\n*S KotlinDebug\n*F\n+ 1 RealtimeAdLoader.kt\ncom/vungle/ads/internal/load/RealtimeAdLoader\n*L\n69#1:75,2\n*E\n")
@Metadata(d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\u0018\u0010\u0012\u001a\u00020\u00102\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0002\u00a8\u0006\u0016"}, d2={"Lcom/vungle/ads/internal/load/RealtimeAdLoader;", "Lcom/vungle/ads/internal/load/BaseAdLoader;", "context", "Landroid/content/Context;", "vungleApiClient", "Lcom/vungle/ads/internal/network/VungleApiClient;", "sdkExecutors", "Lcom/vungle/ads/internal/executor/Executors;", "omInjector", "Lcom/vungle/ads/internal/omsdk/OMInjector;", "downloader", "Lcom/vungle/ads/internal/downloader/Downloader;", "pathProvider", "Lcom/vungle/ads/internal/util/PathProvider;", "(Landroid/content/Context;Lcom/vungle/ads/internal/network/VungleApiClient;Lcom/vungle/ads/internal/executor/Executors;Lcom/vungle/ads/internal/omsdk/OMInjector;Lcom/vungle/ads/internal/downloader/Downloader;Lcom/vungle/ads/internal/util/PathProvider;)V", "onAdLoadReady", "", "requestAd", "sendWinNotification", "notifications", "", "", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class RealtimeAdLoader
extends BaseAdLoader {
    public RealtimeAdLoader(Context context, VungleApiClient vungleApiClient, Executors executors, OMInjector oMInjector, Downloader downloader, PathProvider pathProvider) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter((Object)vungleApiClient, (String)"vungleApiClient");
        Intrinsics.checkNotNullParameter((Object)executors, (String)"sdkExecutors");
        Intrinsics.checkNotNullParameter((Object)oMInjector, (String)"omInjector");
        Intrinsics.checkNotNullParameter((Object)downloader, (String)"downloader");
        Intrinsics.checkNotNullParameter((Object)pathProvider, (String)"pathProvider");
        super(context, vungleApiClient, executors, oMInjector, downloader, pathProvider);
    }

    private final void sendWinNotification(List<String> list) {
        boolean bl = true;
        if (list == null || list.isEmpty() != bl) {
            bl = false;
        }
        if (bl) {
            return;
        }
        VungleApiClient vungleApiClient = this.getVungleApiClient();
        String string = this.getAdRequest().getPlacement().getReferenceId();
        AdPayload adPayload = this.getAdvertisement();
        String string2 = adPayload != null ? adPayload.getCreativeId() : null;
        AdPayload adPayload2 = this.getAdvertisement();
        String string3 = null;
        if (adPayload2 != null) {
            string3 = adPayload2.eventId();
        }
        TpatSender tpatSender = new TpatSender(vungleApiClient, string, string2, string3);
        if (list != null) {
            Iterator iterator = ((Iterable)list).iterator();
            while (iterator.hasNext()) {
                tpatSender.sendWinNotification((String)iterator.next(), this.getSdkExecutors().getJobExecutor());
            }
        }
    }

    public void onAdLoadReady() {
        AdPayload adPayload = this.getAdvertisement();
        List list = adPayload != null ? adPayload.getWinNotifications() : null;
        this.sendWinNotification((List<String>)list);
    }

    protected void requestAd() {
        BidPayload bidPayload = this.getAdRequest().getAdMarkup();
        if (bidPayload == null) {
            AnalyticsClient.logError$vungle_ads_release$default((AnalyticsClient)AnalyticsClient.INSTANCE, (int)208, (String)"Unable to create data object from payload string.", (String)this.getAdRequest().getPlacement().getReferenceId(), null, null, (int)24, null);
            this.onAdLoadFailed((VungleError)new InternalError(10040, null, 2, null));
            return;
        }
        AdPayload adPayload = bidPayload.getAdPayload();
        Integer n2 = bidPayload.getVersion();
        if (n2 != null && n2 == 2 && adPayload != null) {
            this.handleAdMetaData(adPayload);
            return;
        }
        AnalyticsClient.logError$vungle_ads_release$default((AnalyticsClient)AnalyticsClient.INSTANCE, (int)213, (String)"The ad response did not contain valid ad markup.", (String)this.getAdRequest().getPlacement().getReferenceId(), null, (String)bidPayload.getEventId(), (int)8, null);
        this.onAdLoadFailed((VungleError)new InternalError(10040, null, 2, null));
    }
}

