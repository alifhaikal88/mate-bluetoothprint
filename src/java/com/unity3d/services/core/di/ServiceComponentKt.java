/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.di.IServicesRegistry
 *  com.unity3d.services.core.di.ServiceComponentKt$inject
 *  com.unity3d.services.core.di.ServiceProvider
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.LazyThreadSafetyMode
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.reflect.KClass
 */
package com.unity3d.services.core.di;

import com.unity3d.services.core.di.IServicesRegistry;
import com.unity3d.services.core.di.ServiceComponent;
import com.unity3d.services.core.di.ServiceComponentKt;
import com.unity3d.services.core.di.ServiceProvider;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

@Metadata(d1={"\u0000\"\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0000\u001a\u0002H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0086\b\u00a2\u0006\u0002\u0010\u0006\u001a3\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00010\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\nH\u0086\b\u00a8\u0006\u000b"}, d2={"get", "T", "", "Lcom/unity3d/services/core/di/ServiceComponent;", "named", "", "(Lcom/unity3d/services/core/di/ServiceComponent;Ljava/lang/String;)Ljava/lang/Object;", "inject", "Lkotlin/Lazy;", "mode", "Lkotlin/LazyThreadSafetyMode;", "unity-ads_release"}, k=2, mv={1, 8, 0}, xi=48)
public final class ServiceComponentKt {
    public static final /* synthetic */ <T> T get(ServiceComponent serviceComponent, String string) {
        Intrinsics.checkNotNullParameter((Object)serviceComponent, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)string, (String)"named");
        IServicesRegistry iServicesRegistry = serviceComponent.getServiceProvider().getRegistry();
        Intrinsics.reifiedOperationMarker((int)4, (String)"T");
        return (T)iServicesRegistry.getService(string, Reflection.getOrCreateKotlinClass(Object.class));
    }

    public static /* synthetic */ Object get$default(ServiceComponent serviceComponent, String string, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = "";
        }
        Intrinsics.checkNotNullParameter((Object)serviceComponent, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)string, (String)"named");
        IServicesRegistry iServicesRegistry = serviceComponent.getServiceProvider().getRegistry();
        Intrinsics.reifiedOperationMarker((int)4, (String)"T");
        return iServicesRegistry.getService(string, Reflection.getOrCreateKotlinClass(Object.class));
    }

    public static final /* synthetic */ <T> Lazy<T> inject(ServiceComponent serviceComponent, String string, LazyThreadSafetyMode lazyThreadSafetyMode) {
        Intrinsics.checkNotNullParameter((Object)serviceComponent, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)string, (String)"named");
        Intrinsics.checkNotNullParameter((Object)lazyThreadSafetyMode, (String)"mode");
        Intrinsics.needClassReification();
        return LazyKt.lazy((LazyThreadSafetyMode)lazyThreadSafetyMode, (Function0)new Function0<T>(serviceComponent, string){
            final /* synthetic */ String $named;
            final /* synthetic */ ServiceComponent $this_inject;
            {
                this.$this_inject = serviceComponent;
                this.$named = string;
                super(0);
            }

            public final T invoke() {
                ServiceComponent serviceComponent = this.$this_inject;
                String string = this.$named;
                IServicesRegistry iServicesRegistry = serviceComponent.getServiceProvider().getRegistry();
                Intrinsics.reifiedOperationMarker((int)4, (String)"T");
                return (T)iServicesRegistry.getService(string, Reflection.getOrCreateKotlinClass(Object.class));
            }
        });
    }

    public static /* synthetic */ Lazy inject$default(ServiceComponent serviceComponent, String string, LazyThreadSafetyMode lazyThreadSafetyMode, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = "";
        }
        if ((n2 & 2) != 0) {
            lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        }
        Intrinsics.checkNotNullParameter((Object)serviceComponent, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)string, (String)"named");
        Intrinsics.checkNotNullParameter((Object)lazyThreadSafetyMode, (String)"mode");
        Intrinsics.needClassReification();
        return LazyKt.lazy((LazyThreadSafetyMode)lazyThreadSafetyMode, (Function0)new /* invalid duplicate definition of identical inner class */);
    }
}

