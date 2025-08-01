/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.protobuf.GeneratedMessageLite
 *  com.google.protobuf.GeneratedMessageLite$Builder
 *  dalvik.annotation.SourceDebugExtension
 *  gateway.v1.FeatureFlagsKt
 *  gateway.v1.FeatureFlagsKt$Dsl
 *  gateway.v1.FeatureFlagsKt$Dsl$Companion
 *  gateway.v1.NativeConfigurationOuterClass
 *  gateway.v1.NativeConfigurationOuterClass$FeatureFlags
 *  gateway.v1.NativeConfigurationOuterClass$FeatureFlags$Builder
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 */
package gateway.v1;

import com.google.protobuf.GeneratedMessageLite;
import dalvik.annotation.SourceDebugExtension;
import gateway.v1.FeatureFlagsKt;
import gateway.v1.NativeConfigurationOuterClass;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@SourceDebugExtension(value="SMAP\nFeatureFlagsKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeatureFlagsKt.kt\ngateway/v1/FeatureFlagsKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n")
@Metadata(d1={"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\b\u0006H\u0087\b\u00f8\u0001\u0000\u00a2\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\b\u0006H\u0086\b\u00f8\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006\t"}, d2={"featureFlags", "Lgateway/v1/NativeConfigurationOuterClass$FeatureFlags;", "block", "Lkotlin/Function1;", "Lgateway/v1/FeatureFlagsKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializefeatureFlags", "copy", "unity-ads_release"}, k=2, mv={1, 8, 0}, xi=48)
public final class FeatureFlagsKtKt {
    public static final NativeConfigurationOuterClass.FeatureFlags -initializefeatureFlags(Function1<? super FeatureFlagsKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, (String)"block");
        FeatureFlagsKt.Dsl.Companion companion = FeatureFlagsKt.Dsl.Companion;
        NativeConfigurationOuterClass.FeatureFlags.Builder builder = NativeConfigurationOuterClass.FeatureFlags.newBuilder();
        Intrinsics.checkNotNullExpressionValue((Object)builder, (String)"newBuilder()");
        FeatureFlagsKt.Dsl dsl = companion._create(builder);
        function1.invoke((Object)dsl);
        return dsl._build();
    }

    public static final NativeConfigurationOuterClass.FeatureFlags copy(NativeConfigurationOuterClass.FeatureFlags featureFlags, Function1<? super FeatureFlagsKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter((Object)featureFlags, (String)"<this>");
        Intrinsics.checkNotNullParameter(function1, (String)"block");
        FeatureFlagsKt.Dsl.Companion companion = FeatureFlagsKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = featureFlags.toBuilder();
        Intrinsics.checkNotNullExpressionValue((Object)builder, (String)"this.toBuilder()");
        FeatureFlagsKt.Dsl dsl = companion._create((NativeConfigurationOuterClass.FeatureFlags.Builder)builder);
        function1.invoke((Object)dsl);
        return dsl._build();
    }
}

