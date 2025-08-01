/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.di.IServicesRegistry
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 *  java.util.concurrent.ConcurrentHashMap
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.reflect.KClass
 */
package com.unity3d.services.core.di;

import com.unity3d.services.core.di.IServicesRegistry;
import com.unity3d.services.core.di.ServiceFactoryKt;
import com.unity3d.services.core.di.ServiceKey;
import dalvik.annotation.SourceDebugExtension;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

@SourceDebugExtension(value="SMAP\nServicesRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServicesRegistry.kt\ncom/unity3d/services/core/di/ServicesRegistry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n")
@Metadata(d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0000\u00a2\u0006\u0002\u0010\u0002J.\u0010\u000b\u001a\u00020\u0005\"\u0006\b\u0000\u0010\f\u0018\u00012\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\b\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\f0\u0010H\u0086\b\u00f8\u0001\u0000J \u0010\u0011\u001a\u0002H\f\"\u0006\b\u0000\u0010\f\u0018\u00012\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0086\b\u00a2\u0006\u0002\u0010\u0012J\"\u0010\u0013\u001a\u0004\u0018\u0001H\f\"\u0006\b\u0000\u0010\f\u0018\u00012\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0086\b\u00a2\u0006\u0002\u0010\u0012J'\u0010\u0014\u001a\u0002H\f\"\u0004\b\u0000\u0010\f2\u0006\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0016\u00a2\u0006\u0002\u0010\u0016J\u001b\u0010\u0017\u001a\u0002H\f\"\u0004\b\u0000\u0010\f2\u0006\u0010\u0018\u001a\u00020\u0005H\u0016\u00a2\u0006\u0002\u0010\u0019J\u001d\u0010\u001a\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f2\u0006\u0010\u0018\u001a\u00020\u0005H\u0016\u00a2\u0006\u0002\u0010\u0019J.\u0010\u001b\u001a\u00020\u0005\"\u0006\b\u0000\u0010\f\u0018\u00012\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\b\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\f0\u0010H\u0086\b\u00f8\u0001\u0000J$\u0010\u001c\u001a\u00020\u001d\"\u0004\b\u0000\u0010\f2\u0006\u0010\u0018\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\f0\u0006H\u0016R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006\u001e"}, d2={"Lcom/unity3d/services/core/di/ServicesRegistry;", "Lcom/unity3d/services/core/di/IServicesRegistry;", "()V", "_services", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/unity3d/services/core/di/ServiceKey;", "Lkotlin/Lazy;", "services", "", "getServices", "()Ljava/util/Map;", "factory", "T", "named", "", "instance", "Lkotlin/Function0;", "get", "(Ljava/lang/String;)Ljava/lang/Object;", "getOrNull", "getService", "Lkotlin/reflect/KClass;", "(Ljava/lang/String;Lkotlin/reflect/KClass;)Ljava/lang/Object;", "resolveService", "key", "(Lcom/unity3d/services/core/di/ServiceKey;)Ljava/lang/Object;", "resolveServiceOrNull", "single", "updateService", "", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class ServicesRegistry
implements IServicesRegistry {
    private final ConcurrentHashMap<ServiceKey, Lazy<?>> _services = new ConcurrentHashMap();

    public static /* synthetic */ ServiceKey factory$default(ServicesRegistry servicesRegistry, String string, Function0 function0, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = "";
        }
        Intrinsics.checkNotNullParameter((Object)string, (String)"named");
        Intrinsics.checkNotNullParameter((Object)function0, (String)"instance");
        Intrinsics.reifiedOperationMarker((int)4, (String)"T");
        ServiceKey serviceKey = new ServiceKey(string, Reflection.getOrCreateKotlinClass(Object.class));
        servicesRegistry.updateService(serviceKey, ServiceFactoryKt.factoryOf(function0));
        return serviceKey;
    }

    public static /* synthetic */ Object get$default(ServicesRegistry servicesRegistry, String string, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = "";
        }
        Intrinsics.checkNotNullParameter((Object)string, (String)"named");
        Intrinsics.reifiedOperationMarker((int)4, (String)"T");
        return servicesRegistry.resolveService(new ServiceKey(string, Reflection.getOrCreateKotlinClass(Object.class)));
    }

    public static /* synthetic */ Object getOrNull$default(ServicesRegistry servicesRegistry, String string, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = "";
        }
        Intrinsics.checkNotNullParameter((Object)string, (String)"named");
        Intrinsics.reifiedOperationMarker((int)4, (String)"T");
        return servicesRegistry.resolveServiceOrNull(new ServiceKey(string, Reflection.getOrCreateKotlinClass(Object.class)));
    }

    public static /* synthetic */ ServiceKey single$default(ServicesRegistry servicesRegistry, String string, Function0 function0, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = "";
        }
        Intrinsics.checkNotNullParameter((Object)string, (String)"named");
        Intrinsics.checkNotNullParameter((Object)function0, (String)"instance");
        Intrinsics.reifiedOperationMarker((int)4, (String)"T");
        ServiceKey serviceKey = new ServiceKey(string, Reflection.getOrCreateKotlinClass(Object.class));
        servicesRegistry.updateService(serviceKey, LazyKt.lazy((Function0)function0));
        return serviceKey;
    }

    public final /* synthetic */ <T> ServiceKey factory(String string, Function0<? extends T> function0) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"named");
        Intrinsics.checkNotNullParameter(function0, (String)"instance");
        Intrinsics.reifiedOperationMarker((int)4, (String)"T");
        ServiceKey serviceKey = new ServiceKey(string, Reflection.getOrCreateKotlinClass(Object.class));
        this.updateService(serviceKey, ServiceFactoryKt.factoryOf(function0));
        return serviceKey;
    }

    public final /* synthetic */ <T> T get(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"named");
        Intrinsics.reifiedOperationMarker((int)4, (String)"T");
        return this.resolveService(new ServiceKey(string, Reflection.getOrCreateKotlinClass(Object.class)));
    }

    public final /* synthetic */ <T> T getOrNull(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"named");
        Intrinsics.reifiedOperationMarker((int)4, (String)"T");
        return this.resolveServiceOrNull(new ServiceKey(string, Reflection.getOrCreateKotlinClass(Object.class)));
    }

    public <T> T getService(String string, KClass<?> kClass) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"named");
        Intrinsics.checkNotNullParameter(kClass, (String)"instance");
        return this.resolveService(new ServiceKey(string, kClass));
    }

    public Map<ServiceKey, Lazy<?>> getServices() {
        return (Map)this._services;
    }

    public <T> T resolveService(ServiceKey serviceKey) {
        Intrinsics.checkNotNullParameter((Object)serviceKey, (String)"key");
        Lazy lazy = (Lazy)this.getServices().get((Object)serviceKey);
        if (lazy != null) {
            return (T)lazy.getValue();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("No service instance found for ");
        stringBuilder.append((Object)serviceKey);
        throw new IllegalStateException(stringBuilder.toString());
    }

    public <T> T resolveServiceOrNull(ServiceKey serviceKey) {
        Intrinsics.checkNotNullParameter((Object)serviceKey, (String)"key");
        Lazy lazy = (Lazy)this.getServices().get((Object)serviceKey);
        if (lazy == null) {
            return null;
        }
        return (T)lazy.getValue();
    }

    public final /* synthetic */ <T> ServiceKey single(String string, Function0<? extends T> function0) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"named");
        Intrinsics.checkNotNullParameter(function0, (String)"instance");
        Intrinsics.reifiedOperationMarker((int)4, (String)"T");
        ServiceKey serviceKey = new ServiceKey(string, Reflection.getOrCreateKotlinClass(Object.class));
        this.updateService(serviceKey, LazyKt.lazy(function0));
        return serviceKey;
    }

    public <T> void updateService(ServiceKey serviceKey, Lazy<? extends T> lazy) {
        Intrinsics.checkNotNullParameter((Object)serviceKey, (String)"key");
        Intrinsics.checkNotNullParameter(lazy, (String)"instance");
        if (true ^ this.getServices().containsKey((Object)serviceKey)) {
            ((Map)this._services).put((Object)serviceKey, lazy);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Cannot have multiple identical services: ");
        stringBuilder.append((Object)serviceKey);
        throw new IllegalStateException(stringBuilder.toString().toString());
    }
}

