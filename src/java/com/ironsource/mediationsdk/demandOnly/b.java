/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.adunit.a.a
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.List
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 */
package com.ironsource.mediationsdk.demandOnly;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\fJ\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u000bH&\u00a8\u0006\r"}, d2={"Lcom/ironsource/mediationsdk/demandOnly/DemandOnlyAuctionWaterfall;", "", "createWaterfallStringFromAuctionItems", "", "get", "Lcom/ironsource/mediationsdk/AuctionResponseItem;", "index", "", "getAuctionResponseItem", "instanceName", "isEmpty", "", "Base", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public interface b {
    public com.ironsource.mediationsdk.adunit.a.a a(int var1);

    public com.ironsource.mediationsdk.adunit.a.a a(String var1);

    public String a();

    public boolean b();

    @Metadata(d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/ironsource/mediationsdk/demandOnly/DemandOnlyAuctionWaterfall$Base;", "Lcom/ironsource/mediationsdk/demandOnly/DemandOnlyAuctionWaterfall;", "waterfall", "", "Lcom/ironsource/mediationsdk/AuctionResponseItem;", "(Ljava/util/List;)V", "createWaterfallStringFromAuctionItems", "", "get", "index", "", "getAuctionResponseItem", "instanceName", "isEmpty", "", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class a
    implements b {
        private final List<com.ironsource.mediationsdk.adunit.a.a> a;

        public a() {
            this(null, 1);
        }

        public a(List<com.ironsource.mediationsdk.adunit.a.a> list) {
            Intrinsics.checkNotNullParameter(list, (String)"waterfall");
            this.a = list;
        }

        private /* synthetic */ a(List list, int n2) {
            this((List<com.ironsource.mediationsdk.adunit.a.a>)((List)new ArrayList()));
        }

        @Override
        public final com.ironsource.mediationsdk.adunit.a.a a(int n2) {
            return (com.ironsource.mediationsdk.adunit.a.a)this.a.get(0);
        }

        @Override
        public final com.ironsource.mediationsdk.adunit.a.a a(String string2) {
            Object object2;
            block1 : {
                Intrinsics.checkNotNullParameter((Object)string2, (String)"instanceName");
                for (Object object2 : (Iterable)this.a) {
                    if (!Intrinsics.areEqual((Object)((com.ironsource.mediationsdk.adunit.a.a)object2).a(), (Object)string2)) continue;
                    break block1;
                }
                object2 = null;
            }
            return (com.ironsource.mediationsdk.adunit.a.a)object2;
        }

        @Override
        public final String a() {
            if (this.a.isEmpty()) {
                return "";
            }
            StringBuilder stringBuilder = new StringBuilder("1");
            stringBuilder.append(((com.ironsource.mediationsdk.adunit.a.a)CollectionsKt.first(this.a)).a());
            return stringBuilder.toString();
        }

        @Override
        public final boolean b() {
            return this.a.isEmpty();
        }
    }

}

