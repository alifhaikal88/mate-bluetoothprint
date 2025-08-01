/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.adunit.d.a.c
 *  com.ironsource.mediationsdk.adunit.e.a
 *  com.ironsource.mediationsdk.adunit.e.b
 *  com.ironsource.mediationsdk.adunit.e.e
 *  com.ironsource.mediationsdk.adunit.e.g
 *  com.ironsource.mediationsdk.logger.IronLog
 *  java.lang.Comparable
 *  java.lang.Integer
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collection
 *  java.util.Comparator
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.collections.CollectionsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.jvm.internal.Intrinsics
 */
package com.ironsource.mediationsdk.adunit.e;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.d.a.c;
import com.ironsource.mediationsdk.adunit.e.b;
import com.ironsource.mediationsdk.adunit.e.e;
import com.ironsource.mediationsdk.adunit.e.g;
import com.ironsource.mediationsdk.adunit.e.h;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/*
 * Exception performing whole class analysis.
 */
@Metadata(d1={"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u00022\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nJ4\u0010\u000b\u001a\u00020\b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fJ.\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0013J/\u0010\u0014\u001a\u0004\u0018\u00018\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0013\u00a2\u0006\u0002\u0010\u0015J.\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00172\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lcom/ironsource/mediationsdk/adunit/waterfall/WaterfallSelector;", "Smash", "Lcom/ironsource/mediationsdk/adunit/smash/bases/BaseAdUnitSmash;", "", "managerData", "Lcom/ironsource/mediationsdk/adunit/manager/adManagerData/AdManagerData;", "(Lcom/ironsource/mediationsdk/adunit/manager/adManagerData/AdManagerData;)V", "didReachLoadedSmashesLimit", "", "waterfall", "", "isBestSmashToShow", "smash", "", "waterfallFromServer", "", "", "Lcom/ironsource/mediationsdk/AuctionResponseItem;", "orderedWaterfallToShow", "", "selectSmashToShow", "(Ljava/util/List;Ljava/util/Map;)Lcom/ironsource/mediationsdk/adunit/smash/bases/BaseAdUnitSmash;", "selectSmashesToLoad", "Lcom/ironsource/mediationsdk/adunit/waterfall/WaterfallSelectorResult;", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class f<Smash extends c<?>> {
    private final com.ironsource.mediationsdk.adunit.c.a.a a;

    public f(com.ironsource.mediationsdk.adunit.c.a.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"managerData");
        this.a = a2;
    }

    public static List<Smash> a(List<? extends Smash> list, Map<String, ? extends com.ironsource.mediationsdk.adunit.a.a> map) {
        Intrinsics.checkNotNullParameter(list, (String)"waterfall");
        Intrinsics.checkNotNullParameter(map, (String)"waterfallFromServer");
        return CollectionsKt.sortedWith((Iterable)((Iterable)list), (Comparator)}
    java.lang.IllegalStateException: Inner class got unexpected class file - revert this change
    
    