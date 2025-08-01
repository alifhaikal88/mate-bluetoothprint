/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.ironsource.mediationsdk.IronSourceSegment
 *  com.ironsource.mediationsdk.h
 *  com.ironsource.mediationsdk.utils.c
 *  java.lang.Object
 *  java.lang.String
 *  java.net.URL
 *  java.util.List
 *  java.util.Map
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk;

import android.content.Context;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.a.b;
import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.e;
import com.ironsource.mediationsdk.f;
import com.ironsource.mediationsdk.h;
import com.ironsource.mediationsdk.k;
import com.ironsource.mediationsdk.utils.c;
import java.net.URL;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/ironsource/mediationsdk/AuctionHelper;", "Lcom/ironsource/mediationsdk/AuctionHelperInterface;", "settings", "Lcom/ironsource/mediationsdk/utils/AuctionSettings;", "isOneToken", "", "sessionId", "", "(Lcom/ironsource/mediationsdk/utils/AuctionSettings;ZLjava/lang/String;)V", "generateRequest", "Lorg/json/JSONObject;", "context", "Landroid/content/Context;", "auctionRequestParams", "Lcom/ironsource/mediationsdk/AuctionRequestParams;", "generateRequestTask", "Lcom/ironsource/mediationsdk/AuctionHandler$AuctionHttpRequestTask;", "auctionListener", "Lcom/ironsource/mediationsdk/AuctionCompletionListener;", "isAuctionEnabled", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class g {
    private final c a;
    private final boolean b;
    private final String c;

    public g(c c2, boolean bl, String string) {
        Intrinsics.checkNotNullParameter((Object)c2, (String)"settings");
        Intrinsics.checkNotNullParameter((Object)string, (String)"sessionId");
        this.a = c2;
        this.b = bl;
        this.c = string;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final f.a a(Context context, k k2, d d2) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter((Object)k2, (String)"auctionRequestParams");
        Intrinsics.checkNotNullParameter((Object)d2, (String)"auctionListener");
        new JSONObject();
        if (this.b) {
            jSONObject = e.a().a(k2);
            Intrinsics.checkNotNullExpressionValue((Object)jSONObject, (String)"getInstance().enrichToke\u2026low(auctionRequestParams)");
        } else {
            IronSourceSegment ironSourceSegment = k2.h;
            JSONObject jSONObject2 = ironSourceSegment != null ? ironSourceSegment.toJson() : null;
            JSONObject jSONObject3 = jSONObject2;
            jSONObject = e.a().a(context, k2.d, k2.e, k2.g, k2.f, this.c, this.a, k2.i, jSONObject3, k2.k, k2.l);
            Intrinsics.checkNotNullExpressionValue((Object)jSONObject, (String)"getInstance().enrichToke\u2026.useTestAds\n            )");
            jSONObject.put("adUnit", (Object)k2.a);
            String string = k2.c ? "false" : "true";
            jSONObject.put("doNotEncryptResponse", (Object)string);
            if (k2.j) {
                jSONObject.put("isDemandOnly", 1);
            }
            if (k2.b) {
                jSONObject.put("isOneFlow", 1);
            }
        }
        JSONObject jSONObject4 = jSONObject;
        String string = this.a.a(k2.j);
        if (!k2.j) {
            return new f.a(d2, new URL(string), jSONObject4, k2.c, this.a.c, this.a.f, this.a.l, this.a.m, this.a.n);
        }
        b b2 = new b(d2, new URL(string), jSONObject4, k2.c, this.a.c, this.a.f, this.a.l, this.a.m, this.a.n);
        return b2;
    }

    public final boolean a() {
        return this.a.c > 0;
    }
}

