/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.protobuf.ByteString
 *  com.google.protobuf.GeneratedMessageLite
 *  gateway.v1.CampaignKtKt
 *  gateway.v1.TimestampsOuterClass
 *  gateway.v1.TimestampsOuterClass$Timestamps
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package gateway.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import gateway.v1.CampaignKtKt;
import gateway.v1.CampaignStateOuterClass;
import gateway.v1.TimestampsOuterClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004"}, d2={"Lgateway/v1/CampaignKt;", "", "()V", "Dsl", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class CampaignKt {
    public static final CampaignKt INSTANCE = new CampaignKt();

    private CampaignKt() {
    }

    @Metadata(d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 32\u00020\u0001:\u00013B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010'\u001a\u00020(H\u0001J\u0006\u0010)\u001a\u00020*J\u0006\u0010+\u001a\u00020*J\u0006\u0010,\u001a\u00020*J\u0006\u0010-\u001a\u00020*J\u0006\u0010.\u001a\u00020*J\u0006\u0010/\u001a\u00020*J\u0006\u00100\u001a\u000201J\u0006\u00102\u001a\u000201R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR$\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00158G@GX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u001b8G@GX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010!\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00158G@GX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010\u001aR\u0017\u0010$\u001a\u0004\u0018\u00010\u0015*\u00020\u00008F\u00a2\u0006\u0006\u001a\u0004\b%\u0010&\u00a8\u00064"}, d2={"Lgateway/v1/CampaignKt$Dsl;", "", "_builder", "Lgateway/v1/CampaignStateOuterClass$Campaign$Builder;", "(Lgateway/v1/CampaignStateOuterClass$Campaign$Builder;)V", "value", "Lcom/google/protobuf/ByteString;", "data", "getData", "()Lcom/google/protobuf/ByteString;", "setData", "(Lcom/google/protobuf/ByteString;)V", "", "dataVersion", "getDataVersion", "()I", "setDataVersion", "(I)V", "impressionOpportunityId", "getImpressionOpportunityId", "setImpressionOpportunityId", "Lgateway/v1/TimestampsOuterClass$Timestamps;", "loadTimestamp", "getLoadTimestamp", "()Lgateway/v1/TimestampsOuterClass$Timestamps;", "setLoadTimestamp", "(Lgateway/v1/TimestampsOuterClass$Timestamps;)V", "", "placementId", "getPlacementId", "()Ljava/lang/String;", "setPlacementId", "(Ljava/lang/String;)V", "showTimestamp", "getShowTimestamp", "setShowTimestamp", "showTimestampOrNull", "getShowTimestampOrNull", "(Lgateway/v1/CampaignKt$Dsl;)Lgateway/v1/TimestampsOuterClass$Timestamps;", "_build", "Lgateway/v1/CampaignStateOuterClass$Campaign;", "clearData", "", "clearDataVersion", "clearImpressionOpportunityId", "clearLoadTimestamp", "clearPlacementId", "clearShowTimestamp", "hasLoadTimestamp", "", "hasShowTimestamp", "Companion", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
    public static final class Dsl {
        public static final Companion Companion = new Companion(null);
        private final CampaignStateOuterClass.Campaign$Builder _builder;

        private Dsl(CampaignStateOuterClass.Campaign$Builder campaign$Builder) {
            this._builder = campaign$Builder;
        }

        public /* synthetic */ Dsl(CampaignStateOuterClass.Campaign$Builder campaign$Builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(campaign$Builder);
        }

        public final /* synthetic */ CampaignStateOuterClass.Campaign _build() {
            GeneratedMessageLite generatedMessageLite = this._builder.build();
            Intrinsics.checkNotNullExpressionValue((Object)generatedMessageLite, (String)"_builder.build()");
            return (CampaignStateOuterClass.Campaign)generatedMessageLite;
        }

        public final void clearData() {
            this._builder.clearData();
        }

        public final void clearDataVersion() {
            this._builder.clearDataVersion();
        }

        public final void clearImpressionOpportunityId() {
            this._builder.clearImpressionOpportunityId();
        }

        public final void clearLoadTimestamp() {
            this._builder.clearLoadTimestamp();
        }

        public final void clearPlacementId() {
            this._builder.clearPlacementId();
        }

        public final void clearShowTimestamp() {
            this._builder.clearShowTimestamp();
        }

        public final ByteString getData() {
            ByteString byteString = this._builder.getData();
            Intrinsics.checkNotNullExpressionValue((Object)byteString, (String)"_builder.getData()");
            return byteString;
        }

        public final int getDataVersion() {
            return this._builder.getDataVersion();
        }

        public final ByteString getImpressionOpportunityId() {
            ByteString byteString = this._builder.getImpressionOpportunityId();
            Intrinsics.checkNotNullExpressionValue((Object)byteString, (String)"_builder.getImpressionOpportunityId()");
            return byteString;
        }

        public final TimestampsOuterClass.Timestamps getLoadTimestamp() {
            TimestampsOuterClass.Timestamps timestamps = this._builder.getLoadTimestamp();
            Intrinsics.checkNotNullExpressionValue((Object)timestamps, (String)"_builder.getLoadTimestamp()");
            return timestamps;
        }

        public final String getPlacementId() {
            String string2 = this._builder.getPlacementId();
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"_builder.getPlacementId()");
            return string2;
        }

        public final TimestampsOuterClass.Timestamps getShowTimestamp() {
            TimestampsOuterClass.Timestamps timestamps = this._builder.getShowTimestamp();
            Intrinsics.checkNotNullExpressionValue((Object)timestamps, (String)"_builder.getShowTimestamp()");
            return timestamps;
        }

        public final TimestampsOuterClass.Timestamps getShowTimestampOrNull(Dsl dsl) {
            Intrinsics.checkNotNullParameter((Object)dsl, (String)"<this>");
            return CampaignKtKt.getShowTimestampOrNull((CampaignStateOuterClass.CampaignOrBuilder)dsl._builder);
        }

        public final boolean hasLoadTimestamp() {
            return this._builder.hasLoadTimestamp();
        }

        public final boolean hasShowTimestamp() {
            return this._builder.hasShowTimestamp();
        }

        public final void setData(ByteString byteString) {
            Intrinsics.checkNotNullParameter((Object)byteString, (String)"value");
            this._builder.setData(byteString);
        }

        public final void setDataVersion(int n2) {
            this._builder.setDataVersion(n2);
        }

        public final void setImpressionOpportunityId(ByteString byteString) {
            Intrinsics.checkNotNullParameter((Object)byteString, (String)"value");
            this._builder.setImpressionOpportunityId(byteString);
        }

        public final void setLoadTimestamp(TimestampsOuterClass.Timestamps timestamps) {
            Intrinsics.checkNotNullParameter((Object)timestamps, (String)"value");
            this._builder.setLoadTimestamp(timestamps);
        }

        public final void setPlacementId(String string2) {
            Intrinsics.checkNotNullParameter((Object)string2, (String)"value");
            this._builder.setPlacementId(string2);
        }

        public final void setShowTimestamp(TimestampsOuterClass.Timestamps timestamps) {
            Intrinsics.checkNotNullParameter((Object)timestamps, (String)"value");
            this._builder.setShowTimestamp(timestamps);
        }

        @Metadata(d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001\u00a8\u0006\u0007"}, d2={"Lgateway/v1/CampaignKt$Dsl$Companion;", "", "()V", "_create", "Lgateway/v1/CampaignKt$Dsl;", "builder", "Lgateway/v1/CampaignStateOuterClass$Campaign$Builder;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final /* synthetic */ Dsl _create(CampaignStateOuterClass.Campaign$Builder campaign$Builder) {
                Intrinsics.checkNotNullParameter((Object)campaign$Builder, (String)"builder");
                return new Dsl(campaign$Builder, null);
            }
        }

    }

}

