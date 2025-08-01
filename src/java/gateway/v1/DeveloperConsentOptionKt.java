/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.protobuf.GeneratedMessageLite
 *  gateway.v1.DeveloperConsentOuterClass
 *  gateway.v1.DeveloperConsentOuterClass$DeveloperConsentChoice
 *  gateway.v1.DeveloperConsentOuterClass$DeveloperConsentOption
 *  gateway.v1.DeveloperConsentOuterClass$DeveloperConsentOption$Builder
 *  gateway.v1.DeveloperConsentOuterClass$DeveloperConsentType
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package gateway.v1;

import com.google.protobuf.GeneratedMessageLite;
import gateway.v1.DeveloperConsentOuterClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004"}, d2={"Lgateway/v1/DeveloperConsentOptionKt;", "", "()V", "Dsl", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class DeveloperConsentOptionKt {
    public static final DeveloperConsentOptionKt INSTANCE = new DeveloperConsentOptionKt();

    private DeveloperConsentOptionKt() {
    }

    @Metadata(d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0017\u001a\u00020\u0018H\u0001J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u001aJ\u0006\u0010\u001c\u001a\u00020\u001aJ\u0006\u0010\u001d\u001a\u00020\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128G@GX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016\u00a8\u0006 "}, d2={"Lgateway/v1/DeveloperConsentOptionKt$Dsl;", "", "_builder", "Lgateway/v1/DeveloperConsentOuterClass$DeveloperConsentOption$Builder;", "(Lgateway/v1/DeveloperConsentOuterClass$DeveloperConsentOption$Builder;)V", "value", "", "customType", "getCustomType", "()Ljava/lang/String;", "setCustomType", "(Ljava/lang/String;)V", "Lgateway/v1/DeveloperConsentOuterClass$DeveloperConsentType;", "type", "getType", "()Lgateway/v1/DeveloperConsentOuterClass$DeveloperConsentType;", "setType", "(Lgateway/v1/DeveloperConsentOuterClass$DeveloperConsentType;)V", "Lgateway/v1/DeveloperConsentOuterClass$DeveloperConsentChoice;", "getValue", "()Lgateway/v1/DeveloperConsentOuterClass$DeveloperConsentChoice;", "setValue", "(Lgateway/v1/DeveloperConsentOuterClass$DeveloperConsentChoice;)V", "_build", "Lgateway/v1/DeveloperConsentOuterClass$DeveloperConsentOption;", "clearCustomType", "", "clearType", "clearValue", "hasCustomType", "", "Companion", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
    public static final class Dsl {
        public static final Companion Companion = new Companion(null);
        private final DeveloperConsentOuterClass.DeveloperConsentOption.Builder _builder;

        private Dsl(DeveloperConsentOuterClass.DeveloperConsentOption.Builder builder) {
            this._builder = builder;
        }

        public /* synthetic */ Dsl(DeveloperConsentOuterClass.DeveloperConsentOption.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        public final /* synthetic */ DeveloperConsentOuterClass.DeveloperConsentOption _build() {
            GeneratedMessageLite generatedMessageLite = this._builder.build();
            Intrinsics.checkNotNullExpressionValue((Object)generatedMessageLite, (String)"_builder.build()");
            return (DeveloperConsentOuterClass.DeveloperConsentOption)generatedMessageLite;
        }

        public final void clearCustomType() {
            this._builder.clearCustomType();
        }

        public final void clearType() {
            this._builder.clearType();
        }

        public final void clearValue() {
            this._builder.clearValue();
        }

        public final String getCustomType() {
            String string2 = this._builder.getCustomType();
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"_builder.getCustomType()");
            return string2;
        }

        public final DeveloperConsentOuterClass.DeveloperConsentType getType() {
            DeveloperConsentOuterClass.DeveloperConsentType developerConsentType = this._builder.getType();
            Intrinsics.checkNotNullExpressionValue((Object)developerConsentType, (String)"_builder.getType()");
            return developerConsentType;
        }

        public final DeveloperConsentOuterClass.DeveloperConsentChoice getValue() {
            DeveloperConsentOuterClass.DeveloperConsentChoice developerConsentChoice = this._builder.getValue();
            Intrinsics.checkNotNullExpressionValue((Object)developerConsentChoice, (String)"_builder.getValue()");
            return developerConsentChoice;
        }

        public final boolean hasCustomType() {
            return this._builder.hasCustomType();
        }

        public final void setCustomType(String string2) {
            Intrinsics.checkNotNullParameter((Object)string2, (String)"value");
            this._builder.setCustomType(string2);
        }

        public final void setType(DeveloperConsentOuterClass.DeveloperConsentType developerConsentType) {
            Intrinsics.checkNotNullParameter((Object)developerConsentType, (String)"value");
            this._builder.setType(developerConsentType);
        }

        public final void setValue(DeveloperConsentOuterClass.DeveloperConsentChoice developerConsentChoice) {
            Intrinsics.checkNotNullParameter((Object)developerConsentChoice, (String)"value");
            this._builder.setValue(developerConsentChoice);
        }

        @Metadata(d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001\u00a8\u0006\u0007"}, d2={"Lgateway/v1/DeveloperConsentOptionKt$Dsl$Companion;", "", "()V", "_create", "Lgateway/v1/DeveloperConsentOptionKt$Dsl;", "builder", "Lgateway/v1/DeveloperConsentOuterClass$DeveloperConsentOption$Builder;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final /* synthetic */ Dsl _create(DeveloperConsentOuterClass.DeveloperConsentOption.Builder builder) {
                Intrinsics.checkNotNullParameter((Object)builder, (String)"builder");
                return new Dsl(builder, null);
            }
        }

    }

}

