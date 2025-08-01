/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.vungle.ads.internal.model.BidPayload
 *  com.vungle.ads.internal.model.Placement
 *  java.io.Serializable
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads.internal.load;

import com.vungle.ads.internal.model.BidPayload;
import com.vungle.ads.internal.model.Placement;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0013"}, d2={"Lcom/vungle/ads/internal/load/AdRequest;", "Ljava/io/Serializable;", "placement", "Lcom/vungle/ads/internal/model/Placement;", "adMarkup", "Lcom/vungle/ads/internal/model/BidPayload;", "(Lcom/vungle/ads/internal/model/Placement;Lcom/vungle/ads/internal/model/BidPayload;)V", "getAdMarkup", "()Lcom/vungle/ads/internal/model/BidPayload;", "getPlacement", "()Lcom/vungle/ads/internal/model/Placement;", "equals", "", "other", "", "hashCode", "", "toString", "", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class AdRequest
implements Serializable {
    private final BidPayload adMarkup;
    private final Placement placement;

    public AdRequest(Placement placement, BidPayload bidPayload) {
        Intrinsics.checkNotNullParameter((Object)placement, (String)"placement");
        this.placement = placement;
        this.adMarkup = bidPayload;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (!Intrinsics.areEqual((Object)this.getClass(), (Object)object.getClass())) {
                return false;
            }
            AdRequest adRequest = (AdRequest)object;
            if (!Intrinsics.areEqual((Object)this.placement.getReferenceId(), (Object)adRequest.placement.getReferenceId())) {
                return false;
            }
            BidPayload bidPayload = this.adMarkup;
            BidPayload bidPayload2 = adRequest.adMarkup;
            if (bidPayload != null) {
                return Intrinsics.areEqual((Object)bidPayload, (Object)bidPayload2);
            }
            return bidPayload2 == null;
        }
        return false;
    }

    public final BidPayload getAdMarkup() {
        return this.adMarkup;
    }

    public final Placement getPlacement() {
        return this.placement;
    }

    public int hashCode() {
        int n = 31 * this.placement.getReferenceId().hashCode();
        BidPayload bidPayload = this.adMarkup;
        int n2 = bidPayload != null ? bidPayload.hashCode() : 0;
        return n + n2;
    }

    public String toString() {
        String string = this.placement.getReferenceId();
        BidPayload bidPayload = this.adMarkup;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AdRequest{placementId='");
        stringBuilder.append(string);
        stringBuilder.append("', adMarkup=");
        stringBuilder.append((Object)bidPayload);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}

