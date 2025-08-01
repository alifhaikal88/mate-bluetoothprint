/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.vungle.ads.internal.model.Placement
 *  com.vungle.ads.internal.presenter.AdPlayCallback
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads.internal.presenter;

import android.util.Log;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.model.Placement;
import com.vungle.ads.internal.presenter.AdPlayCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0016\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\"\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/vungle/ads/internal/presenter/AdEventListener;", "", "playAdCallback", "Lcom/vungle/ads/internal/presenter/AdPlayCallback;", "placement", "Lcom/vungle/ads/internal/model/Placement;", "(Lcom/vungle/ads/internal/presenter/AdPlayCallback;Lcom/vungle/ads/internal/model/Placement;)V", "adRewarded", "", "onError", "", "error", "Lcom/vungle/ads/VungleError;", "placementId", "", "onNext", "s", "value", "id", "Companion", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public class AdEventListener {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "AdEventListener";
    private boolean adRewarded;
    private Placement placement;
    private final AdPlayCallback playAdCallback;

    public AdEventListener(AdPlayCallback adPlayCallback, Placement placement) {
        this.playAdCallback = adPlayCallback;
        this.placement = placement;
    }

    public final void onError(VungleError vungleError, String string) {
        Intrinsics.checkNotNullParameter((Object)((Object)vungleError), (String)"error");
        AdPlayCallback adPlayCallback = this.playAdCallback;
        if (adPlayCallback != null) {
            adPlayCallback.onFailure(vungleError);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AdEventListener#PlayAdCallback ");
            stringBuilder.append(string);
            Log.e((String)TAG, (String)stringBuilder.toString(), (Throwable)((Throwable)vungleError));
        }
    }

    public final void onNext(String string, String string2, String string3) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"s");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("s=");
        stringBuilder.append(string);
        stringBuilder.append(", value=");
        stringBuilder.append(string2);
        stringBuilder.append(", id=");
        stringBuilder.append(string3);
        Log.d((String)TAG, (String)stringBuilder.toString());
        switch (string.hashCode()) {
            default: {
                return;
            }
            case 109757538: {
                if (!string.equals((Object)"start")) {
                    return;
                }
                AdPlayCallback adPlayCallback = this.playAdCallback;
                if (adPlayCallback == null) break;
                adPlayCallback.onAdStart(string3);
                return;
            }
            case 3417674: {
                AdPlayCallback adPlayCallback;
                if (!string.equals((Object)"open")) {
                    return;
                }
                if (Intrinsics.areEqual((Object)string2, (Object)"adClick")) {
                    AdPlayCallback adPlayCallback2 = this.playAdCallback;
                    if (adPlayCallback2 == null) break;
                    adPlayCallback2.onAdClick(string3);
                    return;
                }
                if (!Intrinsics.areEqual((Object)string2, (Object)"adLeftApplication") || (adPlayCallback = this.playAdCallback) == null) break;
                adPlayCallback.onAdLeftApplication(string3);
                return;
            }
            case 100571: {
                if (!string.equals((Object)"end")) {
                    return;
                }
                AdPlayCallback adPlayCallback = this.playAdCallback;
                if (adPlayCallback == null) break;
                adPlayCallback.onAdEnd(string3);
                return;
            }
            case -1627831289: {
                if (!string.equals((Object)"adViewed")) {
                    return;
                }
                AdPlayCallback adPlayCallback = this.playAdCallback;
                if (adPlayCallback == null) break;
                adPlayCallback.onAdImpression(string3);
                return;
            }
            case -1912374177: {
                if (!string.equals((Object)"successfulView")) {
                    return;
                }
                Placement placement = this.placement;
                boolean bl = false;
                if (placement != null) {
                    boolean bl2 = placement.isIncentivized();
                    bl = false;
                    if (bl2) {
                        bl = true;
                    }
                }
                if (!bl || this.adRewarded) break;
                this.adRewarded = true;
                AdPlayCallback adPlayCallback = this.playAdCallback;
                if (adPlayCallback == null) break;
                adPlayCallback.onAdRewarded(string3);
            }
        }
    }

    @Metadata(d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/vungle/ads/internal/presenter/AdEventListener$Companion;", "", "()V", "TAG", "", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

}

