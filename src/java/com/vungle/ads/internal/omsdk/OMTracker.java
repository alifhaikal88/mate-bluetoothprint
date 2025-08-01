/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.webkit.WebView
 *  com.iab.omid.library.vungle.Omid
 *  com.iab.omid.library.vungle.adsession.AdSession
 *  com.iab.omid.library.vungle.adsession.AdSessionConfiguration
 *  com.iab.omid.library.vungle.adsession.AdSessionContext
 *  com.iab.omid.library.vungle.adsession.CreativeType
 *  com.iab.omid.library.vungle.adsession.ImpressionType
 *  com.iab.omid.library.vungle.adsession.Owner
 *  com.iab.omid.library.vungle.adsession.Partner
 *  com.vungle.ads.internal.omsdk.OMTracker$Companion
 *  com.vungle.ads.internal.omsdk.WebViewObserver
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.TimeUnit
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads.internal.omsdk;

import android.view.View;
import android.webkit.WebView;
import com.iab.omid.library.vungle.Omid;
import com.iab.omid.library.vungle.adsession.AdSession;
import com.iab.omid.library.vungle.adsession.AdSessionConfiguration;
import com.iab.omid.library.vungle.adsession.AdSessionContext;
import com.iab.omid.library.vungle.adsession.CreativeType;
import com.iab.omid.library.vungle.adsession.ImpressionType;
import com.iab.omid.library.vungle.adsession.Owner;
import com.iab.omid.library.vungle.adsession.Partner;
import com.vungle.ads.internal.omsdk.OMTracker;
import com.vungle.ads.internal.omsdk.WebViewObserver;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/*
 * Exception performing whole class analysis.
 */
@Metadata(d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0002\u000f\u0010B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0006\u0010\f\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\u000eR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/vungle/ads/internal/omsdk/OMTracker;", "Lcom/vungle/ads/internal/omsdk/WebViewObserver;", "enabled", "", "(Z)V", "adSession", "Lcom/iab/omid/library/vungle/adsession/AdSession;", "started", "onPageFinished", "", "webView", "Landroid/webkit/WebView;", "start", "stop", "", "Companion", "Factory", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class OMTracker
implements WebViewObserver {
    public static final Companion Companion;
    private static final long DESTROY_DELAY_MS;
    private AdSession adSession;
    private final boolean enabled;
    private boolean started;

    static {
        Companion = new /* Unavailable Anonymous Inner Class!! */;
        DESTROY_DELAY_MS = TimeUnit.SECONDS.toMillis(1L);
    }

    private OMTracker(boolean bl) {
        this.enabled = bl;
    }

    public /* synthetic */ OMTracker(boolean bl, DefaultConstructorMarker defaultConstructorMarker) {
        this(bl);
    }

    public static final /* synthetic */ long access$getDESTROY_DELAY_MS$cp() {
        return DESTROY_DELAY_MS;
    }

    public void onPageFinished(WebView webView) {
        Intrinsics.checkNotNullParameter((Object)webView, (String)"webView");
        if (this.started && this.adSession == null) {
            AdSession adSession;
            AdSession adSession2;
            this.adSession = adSession = AdSession.createAdSession((AdSessionConfiguration)AdSessionConfiguration.createAdSessionConfiguration((CreativeType)CreativeType.DEFINED_BY_JAVASCRIPT, (ImpressionType)ImpressionType.DEFINED_BY_JAVASCRIPT, (Owner)Owner.JAVASCRIPT, (Owner)Owner.JAVASCRIPT, (boolean)false), (AdSessionContext)AdSessionContext.createHtmlAdSessionContext((Partner)Partner.createPartner((String)"Vungle", (String)"7.0.0"), (WebView)webView, null, null));
            if (adSession != null) {
                adSession.registerAdView((View)webView);
            }
            if ((adSession2 = this.adSession) != null) {
                adSession2.start();
            }
        }
    }

    public final void start() {
        if (this.enabled && Omid.isActive()) {
            this.started = true;
        }
    }

    public final long stop() {
        AdSession adSession;
        long l;
        if (this.started && (adSession = this.adSession) != null) {
            if (adSession != null) {
                adSession.finish();
            }
            l = DESTROY_DELAY_MS;
        } else {
            l = 0L;
        }
        this.started = false;
        this.adSession = null;
        return l;
    }

    @Metadata(d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/vungle/ads/internal/omsdk/OMTracker$Factory;", "", "()V", "make", "Lcom/vungle/ads/internal/omsdk/OMTracker;", "enabled", "", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class Factory {
        public final OMTracker make(boolean bl) {
            return new OMTracker(bl, null);
        }
    }

}

