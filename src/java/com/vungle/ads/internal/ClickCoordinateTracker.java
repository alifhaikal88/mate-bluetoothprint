/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.DisplayMetrics
 *  android.view.Display
 *  android.view.MotionEvent
 *  android.view.WindowManager
 *  com.vungle.ads.AnalyticsClient
 *  com.vungle.ads.BannerAdSize
 *  com.vungle.ads.internal.ClickCoordinateTracker$special$
 *  com.vungle.ads.internal.ClickCoordinateTracker$special$$inlined
 *  com.vungle.ads.internal.ClickCoordinateTracker$special$$inlined$inject
 *  com.vungle.ads.internal.model.AdPayload
 *  com.vungle.ads.internal.network.TpatSender
 *  com.vungle.ads.internal.network.VungleApiClient
 *  com.vungle.ads.internal.util.ViewUtility
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.CharSequence
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.Executor
 *  java.util.regex.Pattern
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.LazyThreadSafetyMode
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Regex
 */
package com.vungle.ads.internal;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.MotionEvent;
import android.view.WindowManager;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.BannerAdSize;
import com.vungle.ads.internal.ClickCoordinateTracker$special$;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.network.TpatSender;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.util.ViewUtility;
import dalvik.annotation.SourceDebugExtension;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

@SourceDebugExtension(value="SMAP\nClickCoordinateTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClickCoordinateTracker.kt\ncom/vungle/ads/internal/ClickCoordinateTracker\n+ 2 ServiceLocator.kt\ncom/vungle/ads/ServiceLocator$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,148:1\n179#2:149\n1851#3,2:150\n*S KotlinDebug\n*F\n+ 1 ClickCoordinateTracker.kt\ncom/vungle/ads/internal/ClickCoordinateTracker\n*L\n25#1:149\n68#1:150,2\n*E\n")
@Metadata(d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 %2\u00020\u0001:\u0004$%&'B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\u001f\u001a\u00020 H\u0002J\u000e\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u00020\n8\u0000X\u0081\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u00108BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00108BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001c\u00a8\u0006("}, d2={"Lcom/vungle/ads/internal/ClickCoordinateTracker;", "", "context", "Landroid/content/Context;", "advertisement", "Lcom/vungle/ads/internal/model/AdPayload;", "executor", "Ljava/util/concurrent/Executor;", "(Landroid/content/Context;Lcom/vungle/ads/internal/model/AdPayload;Ljava/util/concurrent/Executor;)V", "currentClick", "Lcom/vungle/ads/internal/ClickCoordinateTracker$ClickCoordinate;", "getCurrentClick$vungle_ads_release$annotations", "()V", "getCurrentClick$vungle_ads_release", "()Lcom/vungle/ads/internal/ClickCoordinateTracker$ClickCoordinate;", "deviceHeight", "", "getDeviceHeight", "()I", "deviceWidth", "getDeviceWidth", "requestedHeight", "getRequestedHeight", "requestedWidth", "getRequestedWidth", "vungleApiClient", "Lcom/vungle/ads/internal/network/VungleApiClient;", "getVungleApiClient", "()Lcom/vungle/ads/internal/network/VungleApiClient;", "vungleApiClient$delegate", "Lkotlin/Lazy;", "sendClickCoordinates", "", "trackCoordinate", "event", "Landroid/view/MotionEvent;", "ClickCoordinate", "Companion", "Coordinate", "DeviceScreenInfo", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class ClickCoordinateTracker {
    public static final Companion Companion = new Companion(null);
    private static final String MACRO_DOWN_X;
    private static final String MACRO_DOWN_Y;
    private static final String MACRO_HEIGHT;
    private static final String MACRO_REQ_HEIGHT;
    private static final String MACRO_REQ_WIDTH;
    private static final String MACRO_UP_X;
    private static final String MACRO_UP_Y;
    private static final String MACRO_WIDTH;
    private static final String TAG = "ClickCoordinateTracker";
    private final AdPayload advertisement;
    private final Context context;
    private final ClickCoordinate currentClick;
    private final Executor executor;
    private final Lazy vungleApiClient$delegate;

    static {
        MACRO_REQ_WIDTH = Pattern.quote((String)"{{{req_width}}}");
        MACRO_REQ_HEIGHT = Pattern.quote((String)"{{{req_height}}}");
        MACRO_WIDTH = Pattern.quote((String)"{{{width}}}");
        MACRO_HEIGHT = Pattern.quote((String)"{{{height}}}");
        MACRO_DOWN_X = Pattern.quote((String)"{{{down_x}}}");
        MACRO_DOWN_Y = Pattern.quote((String)"{{{down_y}}}");
        MACRO_UP_X = Pattern.quote((String)"{{{up_x}}}");
        MACRO_UP_Y = Pattern.quote((String)"{{{up_y}}}");
    }

    public ClickCoordinateTracker(Context context, AdPayload adPayload, Executor executor) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter((Object)adPayload, (String)"advertisement");
        Intrinsics.checkNotNullParameter((Object)executor, (String)"executor");
        this.context = context;
        this.advertisement = adPayload;
        this.executor = executor;
        this.vungleApiClient$delegate = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.SYNCHRONIZED, (Function0)((Function0)new Function0<VungleApiClient>(context){
            final /* synthetic */ Context $context;
            {
                this.$context = context;
                super(0);
            }

            public final VungleApiClient invoke() {
                return com.vungle.ads.ServiceLocator.Companion.getInstance(this.$context).getOrBuild$vungle_ads_release(VungleApiClient.class);
            }
        }));
        this.currentClick = new ClickCoordinate(new Coordinate(Integer.MIN_VALUE, Integer.MIN_VALUE), new Coordinate(Integer.MIN_VALUE, Integer.MIN_VALUE));
    }

    public static /* synthetic */ void getCurrentClick$vungle_ads_release$annotations() {
    }

    private final int getDeviceHeight() {
        return new DeviceScreenInfo(this.context).getDeviceHeight();
    }

    private final int getDeviceWidth() {
        return new DeviceScreenInfo(this.context).getDeviceWidth();
    }

    private final int getRequestedHeight() {
        BannerAdSize bannerAdSize = this.advertisement.getAdSize();
        if (bannerAdSize == null) {
            return this.getDeviceHeight();
        }
        return ViewUtility.INSTANCE.dpToPixels(this.context, bannerAdSize.getHeight());
    }

    private final int getRequestedWidth() {
        BannerAdSize bannerAdSize = this.advertisement.getAdSize();
        if (bannerAdSize == null) {
            return this.getDeviceWidth();
        }
        return ViewUtility.INSTANCE.dpToPixels(this.context, bannerAdSize.getWidth());
    }

    private final VungleApiClient getVungleApiClient() {
        return (VungleApiClient)this.vungleApiClient$delegate.getValue();
    }

    private final void sendClickCoordinates() {
        List list = AdPayload.getTpatUrls$default((AdPayload)this.advertisement, (String)"video.clickCoordinates", null, (int)2, null);
        Collection collection = (Collection)list;
        boolean bl = collection == null || collection.isEmpty();
        if (bl) {
            AnalyticsClient.INSTANCE.logError$vungle_ads_release(129, "Empty tpat key: click_coordinate", this.advertisement.placementId(), this.advertisement.getCreativeId(), this.advertisement.eventId());
            return;
        }
        int n = this.getRequestedWidth();
        int n2 = this.getRequestedHeight();
        int n3 = this.getRequestedWidth();
        int n4 = this.getRequestedHeight();
        TpatSender tpatSender = new TpatSender(this.getVungleApiClient(), this.advertisement.placementId(), this.advertisement.getCreativeId(), this.advertisement.eventId());
        Iterator iterator = ((Iterable)list).iterator();
        while (iterator.hasNext()) {
            CharSequence charSequence = (String)iterator.next();
            String string = MACRO_REQ_WIDTH;
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"MACRO_REQ_WIDTH");
            CharSequence charSequence2 = new Regex(string).replace(charSequence, String.valueOf((int)n));
            String string2 = MACRO_REQ_HEIGHT;
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"MACRO_REQ_HEIGHT");
            CharSequence charSequence3 = new Regex(string2).replace(charSequence2, String.valueOf((int)n2));
            String string3 = MACRO_WIDTH;
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"MACRO_WIDTH");
            CharSequence charSequence4 = new Regex(string3).replace(charSequence3, String.valueOf((int)n3));
            String string4 = MACRO_HEIGHT;
            Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"MACRO_HEIGHT");
            CharSequence charSequence5 = new Regex(string4).replace(charSequence4, String.valueOf((int)n4));
            String string5 = MACRO_DOWN_X;
            Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"MACRO_DOWN_X");
            CharSequence charSequence6 = new Regex(string5).replace(charSequence5, String.valueOf((int)this.currentClick.getDownCoordinate().getX()));
            String string6 = MACRO_DOWN_Y;
            Intrinsics.checkNotNullExpressionValue((Object)string6, (String)"MACRO_DOWN_Y");
            CharSequence charSequence7 = new Regex(string6).replace(charSequence6, String.valueOf((int)this.currentClick.getDownCoordinate().getY()));
            String string7 = MACRO_UP_X;
            Intrinsics.checkNotNullExpressionValue((Object)string7, (String)"MACRO_UP_X");
            CharSequence charSequence8 = new Regex(string7).replace(charSequence7, String.valueOf((int)this.currentClick.getUpCoordinate().getX()));
            String string8 = MACRO_UP_Y;
            Intrinsics.checkNotNullExpressionValue((Object)string8, (String)"MACRO_UP_Y");
            tpatSender.sendTpat(new Regex(string8).replace(charSequence8, String.valueOf((int)this.currentClick.getUpCoordinate().getY())), this.executor);
        }
    }

    public final ClickCoordinate getCurrentClick$vungle_ads_release() {
        return this.currentClick;
    }

    public final void trackCoordinate(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter((Object)motionEvent, (String)"event");
        if (!this.advertisement.isClickCoordinatesTrackingEnabled()) {
            return;
        }
        int n = motionEvent.getAction();
        if (n != 0) {
            if (n != 1) {
                return;
            }
            this.currentClick.setUpCoordinate(new Coordinate((int)motionEvent.getX(), (int)motionEvent.getY()));
            if (this.currentClick.ready()) {
                this.sendClickCoordinates();
                return;
            }
        } else {
            this.currentClick.setDownCoordinate(new Coordinate((int)motionEvent.getX(), (int)motionEvent.getY()));
        }
    }

    @Metadata(d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\u0006\u0010\u0014\u001a\u00020\u0010J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t\u00a8\u0006\u0017"}, d2={"Lcom/vungle/ads/internal/ClickCoordinateTracker$ClickCoordinate;", "", "downCoordinate", "Lcom/vungle/ads/internal/ClickCoordinateTracker$Coordinate;", "upCoordinate", "(Lcom/vungle/ads/internal/ClickCoordinateTracker$Coordinate;Lcom/vungle/ads/internal/ClickCoordinateTracker$Coordinate;)V", "getDownCoordinate", "()Lcom/vungle/ads/internal/ClickCoordinateTracker$Coordinate;", "setDownCoordinate", "(Lcom/vungle/ads/internal/ClickCoordinateTracker$Coordinate;)V", "getUpCoordinate", "setUpCoordinate", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "ready", "toString", "", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class ClickCoordinate {
        private Coordinate downCoordinate;
        private Coordinate upCoordinate;

        public ClickCoordinate(Coordinate coordinate, Coordinate coordinate2) {
            Intrinsics.checkNotNullParameter((Object)coordinate, (String)"downCoordinate");
            Intrinsics.checkNotNullParameter((Object)coordinate2, (String)"upCoordinate");
            this.downCoordinate = coordinate;
            this.upCoordinate = coordinate2;
        }

        public static /* synthetic */ ClickCoordinate copy$default(ClickCoordinate clickCoordinate, Coordinate coordinate, Coordinate coordinate2, int n, Object object) {
            if ((n & 1) != 0) {
                coordinate = clickCoordinate.downCoordinate;
            }
            if ((n & 2) != 0) {
                coordinate2 = clickCoordinate.upCoordinate;
            }
            return clickCoordinate.copy(coordinate, coordinate2);
        }

        public final Coordinate component1() {
            return this.downCoordinate;
        }

        public final Coordinate component2() {
            return this.upCoordinate;
        }

        public final ClickCoordinate copy(Coordinate coordinate, Coordinate coordinate2) {
            Intrinsics.checkNotNullParameter((Object)coordinate, (String)"downCoordinate");
            Intrinsics.checkNotNullParameter((Object)coordinate2, (String)"upCoordinate");
            return new ClickCoordinate(coordinate, coordinate2);
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof ClickCoordinate)) {
                return false;
            }
            ClickCoordinate clickCoordinate = (ClickCoordinate)object;
            if (!Intrinsics.areEqual((Object)this.downCoordinate, (Object)clickCoordinate.downCoordinate)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.upCoordinate, (Object)clickCoordinate.upCoordinate);
        }

        public final Coordinate getDownCoordinate() {
            return this.downCoordinate;
        }

        public final Coordinate getUpCoordinate() {
            return this.upCoordinate;
        }

        public int hashCode() {
            return 31 * this.downCoordinate.hashCode() + this.upCoordinate.hashCode();
        }

        public final boolean ready() {
            return this.downCoordinate.getX() != Integer.MIN_VALUE && this.downCoordinate.getY() != Integer.MIN_VALUE && this.upCoordinate.getX() != Integer.MIN_VALUE && this.upCoordinate.getY() != Integer.MIN_VALUE;
        }

        public final void setDownCoordinate(Coordinate coordinate) {
            Intrinsics.checkNotNullParameter((Object)coordinate, (String)"<set-?>");
            this.downCoordinate = coordinate;
        }

        public final void setUpCoordinate(Coordinate coordinate) {
            Intrinsics.checkNotNullParameter((Object)coordinate, (String)"<set-?>");
            this.upCoordinate = coordinate;
        }

        public String toString() {
            Coordinate coordinate = this.downCoordinate;
            Coordinate coordinate2 = this.upCoordinate;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ClickCoordinate(downCoordinate=");
            stringBuilder.append((Object)coordinate);
            stringBuilder.append(", upCoordinate=");
            stringBuilder.append((Object)coordinate2);
            stringBuilder.append(")");
            return stringBuilder.toString();
        }
    }

    @Metadata(d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/vungle/ads/internal/ClickCoordinateTracker$Companion;", "", "()V", "MACRO_DOWN_X", "", "kotlin.jvm.PlatformType", "MACRO_DOWN_Y", "MACRO_HEIGHT", "MACRO_REQ_HEIGHT", "MACRO_REQ_WIDTH", "MACRO_UP_X", "MACRO_UP_Y", "MACRO_WIDTH", "TAG", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/vungle/ads/internal/ClickCoordinateTracker$Coordinate;", "", "x", "", "y", "(II)V", "getX", "()I", "getY", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class Coordinate {
        private final int x;
        private final int y;

        public Coordinate(int n, int n2) {
            this.x = n;
            this.y = n2;
        }

        public static /* synthetic */ Coordinate copy$default(Coordinate coordinate, int n, int n2, int n3, Object object) {
            if ((n3 & 1) != 0) {
                n = coordinate.x;
            }
            if ((n3 & 2) != 0) {
                n2 = coordinate.y;
            }
            return coordinate.copy(n, n2);
        }

        public final int component1() {
            return this.x;
        }

        public final int component2() {
            return this.y;
        }

        public final Coordinate copy(int n, int n2) {
            return new Coordinate(n, n2);
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof Coordinate)) {
                return false;
            }
            Coordinate coordinate = (Coordinate)object;
            if (this.x != coordinate.x) {
                return false;
            }
            return this.y == coordinate.y;
        }

        public final int getX() {
            return this.x;
        }

        public final int getY() {
            return this.y;
        }

        public int hashCode() {
            return 31 * this.x + this.y;
        }

        public String toString() {
            int n = this.x;
            int n2 = this.y;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Coordinate(x=");
            stringBuilder.append(n);
            stringBuilder.append(", y=");
            stringBuilder.append(n2);
            stringBuilder.append(")");
            return stringBuilder.toString();
        }
    }

    @Metadata(d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\bH\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b8F\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\b8F\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/vungle/ads/internal/ClickCoordinateTracker$DeviceScreenInfo;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "deviceHeight", "", "getDeviceHeight", "()I", "deviceWidth", "getDeviceWidth", "dm", "Landroid/util/DisplayMetrics;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class DeviceScreenInfo {
        private final Context context;
        private final DisplayMetrics dm;

        public DeviceScreenInfo(Context context) {
            DisplayMetrics displayMetrics;
            Intrinsics.checkNotNullParameter((Object)context, (String)"context");
            this.context = context;
            this.dm = displayMetrics = new DisplayMetrics();
            Object object = context.getSystemService("window");
            Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type android.view.WindowManager");
            ((WindowManager)object).getDefaultDisplay().getMetrics(displayMetrics);
        }

        public static /* synthetic */ DeviceScreenInfo copy$default(DeviceScreenInfo deviceScreenInfo, Context context, int n, Object object) {
            if ((n & 1) != 0) {
                context = deviceScreenInfo.context;
            }
            return deviceScreenInfo.copy(context);
        }

        public final Context component1() {
            return this.context;
        }

        public final DeviceScreenInfo copy(Context context) {
            Intrinsics.checkNotNullParameter((Object)context, (String)"context");
            return new DeviceScreenInfo(context);
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof DeviceScreenInfo)) {
                return false;
            }
            DeviceScreenInfo deviceScreenInfo = (DeviceScreenInfo)object;
            return Intrinsics.areEqual((Object)this.context, (Object)deviceScreenInfo.context);
        }

        public final Context getContext() {
            return this.context;
        }

        public final int getDeviceHeight() {
            return this.dm.heightPixels;
        }

        public final int getDeviceWidth() {
            return this.dm.widthPixels;
        }

        public int hashCode() {
            return this.context.hashCode();
        }

        public String toString() {
            Context context = this.context;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("DeviceScreenInfo(context=");
            stringBuilder.append((Object)context);
            stringBuilder.append(")");
            return stringBuilder.toString();
        }
    }

}

