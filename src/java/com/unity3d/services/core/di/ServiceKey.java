/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.reflect.KClass
 */
package com.unity3d.services.core.di;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

@Metadata(d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\r\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0005H\u00c6\u0003J!\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/unity3d/services/core/di/ServiceKey;", "", "named", "", "instanceClass", "Lkotlin/reflect/KClass;", "(Ljava/lang/String;Lkotlin/reflect/KClass;)V", "getInstanceClass", "()Lkotlin/reflect/KClass;", "getNamed", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class ServiceKey {
    private final KClass<?> instanceClass;
    private final String named;

    public ServiceKey(String string, KClass<?> kClass) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"named");
        Intrinsics.checkNotNullParameter(kClass, (String)"instanceClass");
        this.named = string;
        this.instanceClass = kClass;
    }

    public /* synthetic */ ServiceKey(String string, KClass kClass, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 1) != 0) {
            string = "";
        }
        this(string, kClass);
    }

    public static /* synthetic */ ServiceKey copy$default(ServiceKey serviceKey, String string, KClass kClass, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = serviceKey.named;
        }
        if ((n2 & 2) != 0) {
            kClass = serviceKey.instanceClass;
        }
        return serviceKey.copy(string, kClass);
    }

    public final String component1() {
        return this.named;
    }

    public final KClass<?> component2() {
        return this.instanceClass;
    }

    public final ServiceKey copy(String string, KClass<?> kClass) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"named");
        Intrinsics.checkNotNullParameter(kClass, (String)"instanceClass");
        return new ServiceKey(string, kClass);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof ServiceKey)) {
            return false;
        }
        ServiceKey serviceKey = (ServiceKey)object;
        if (!Intrinsics.areEqual((Object)this.named, (Object)serviceKey.named)) {
            return false;
        }
        return Intrinsics.areEqual(this.instanceClass, serviceKey.instanceClass);
    }

    public final KClass<?> getInstanceClass() {
        return this.instanceClass;
    }

    public final String getNamed() {
        return this.named;
    }

    public int hashCode() {
        return 31 * this.named.hashCode() + this.instanceClass.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ServiceKey(named=");
        stringBuilder.append(this.named);
        stringBuilder.append(", instanceClass=");
        stringBuilder.append(this.instanceClass);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}

