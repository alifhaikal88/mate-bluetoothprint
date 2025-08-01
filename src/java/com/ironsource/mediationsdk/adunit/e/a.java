/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.logger.IronLog
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  java.util.Map
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.ironsource.mediationsdk.adunit.e;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.d.a.c;
import com.ironsource.mediationsdk.adunit.e.h;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B9\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00028\u0000H\u0016\u00a2\u0006\u0002\u0010\u0012J\b\u0010\u0013\u001a\u00020\rH\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/ironsource/mediationsdk/adunit/waterfall/BidderSensitiveSmashPicker;", "Smash", "Lcom/ironsource/mediationsdk/adunit/smash/bases/BaseAdUnitSmash;", "Lcom/ironsource/mediationsdk/adunit/waterfall/WaterfallSmashPicker;", "maxSmashesToLoad", "", "waterfall", "", "waterfallFromServer", "", "", "Lcom/ironsource/mediationsdk/AuctionResponseItem;", "isBidderReached", "", "(ILjava/util/List;Ljava/util/Map;Z)V", "pickEligibleSmash", "", "smash", "(Lcom/ironsource/mediationsdk/adunit/smash/bases/BaseAdUnitSmash;)V", "shouldStopPicking", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class a<Smash extends c<?>>
extends h<Smash> {
    private boolean e;

    private a(int n2, List<? extends Smash> list, Map<String, ? extends com.ironsource.mediationsdk.adunit.a.a> map, boolean bl) {
        Intrinsics.checkNotNullParameter(list, (String)"waterfall");
        Intrinsics.checkNotNullParameter(map, (String)"waterfallFromServer");
        super(n2, list, map);
        this.e = bl;
    }

    public /* synthetic */ a(int n2, List list, Map map, boolean bl, int n3) {
        this(n2, list, (Map<String, ? extends com.ironsource.mediationsdk.adunit.a.a>)map, false);
    }

    @Override
    public final void a(Smash Smash) {
        String string;
        Intrinsics.checkNotNullParameter(Smash, (String)"smash");
        if (!((c)Smash).k()) {
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(((c)Smash).r().name());
            stringBuilder.append(" - Smash ");
            stringBuilder.append(((c)Smash).n());
            stringBuilder.append(" (non-bidder) is ready to load");
            ironLog.verbose(stringBuilder.toString());
            this.b.add(Smash);
            return;
        }
        this.e = true;
        if (this.b() == 0) {
            StringBuilder stringBuilder = new StringBuilder("Advanced Loading: Starting to load bidder ");
            stringBuilder.append(((c)Smash).n());
            stringBuilder.append(". No other instances will be loaded at the same time.");
            string = stringBuilder.toString();
            this.b.add(Smash);
        } else {
            StringBuilder stringBuilder = new StringBuilder("Advanced Loading: Won't start loading bidder ");
            stringBuilder.append(((c)Smash).n());
            stringBuilder.append(" as a non bidder is being loaded");
            string = stringBuilder.toString();
        }
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(((c)Smash).r().name());
        stringBuilder.append(" - ");
        stringBuilder.append(string);
        ironLog.verbose(stringBuilder.toString());
        IronSourceUtils.sendAutomationLog(string);
    }

    @Override
    public final boolean a() {
        return super.a() || this.e;
        {
        }
    }
}

