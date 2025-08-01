/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.di.IServiceComponent
 *  com.unity3d.services.core.di.IServiceComponentKt$inject
 *  com.unity3d.services.core.di.IServicesRegistry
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

import com.unity3d.services.core.di.IServiceComponent;
import com.unity3d.services.core.di.IServiceComponentKt;
import com.unity3d.services.core.di.IServiceProvider;
import com.unity3d.services.core.di.IServicesRegistry;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

@Metadata(d1={"\u0000\"\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0000\u001a\u0002H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0086\b\u00a2\u0006\u0002\u0010\u0006\u001a3\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00010\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\nH\u0086\b\u00a8\u0006\u000b"}, d2={"get", "T", "", "Lcom/unity3d/services/core/di/IServiceComponent;", "named", "", "(Lcom/unity3d/services/core/di/IServiceComponent;Ljava/lang/String;)Ljava/lang/Object;", "inject", "Lkotlin/Lazy;", "mode", "Lkotlin/LazyThreadSafetyMode;", "unity-ads_release"}, k=2, mv={1, 8, 0}, xi=48)
public final class IServiceComponentKt {
    public static final /* synthetic */ <T> T get(IServiceComponent iServiceComponent, String string2) {
        Intrinsics.checkNotNullParameter((Object)iServiceComponent, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"named");
        IServicesRegistry iServicesRegistry = iServiceComponent.getServiceProvider().getRegistry();
        Intrinsics.reifiedOperationMarker((int)4, (String)"T");
        return (T)iServicesRegistry.getService(string2, Reflection.getOrCreateKotlinClass(Object.class));
    }

    public static /* synthetic */ Object get$default(IServiceComponent iServiceComponent, String string2, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string2 = "";
        }
        Intrinsics.checkNotNullParameter((Object)iServiceComponent, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"named");
        IServicesRegistry iServicesRegistry = iServiceComponent.getServiceProvider().getRegistry();
        Intrinsics.reifiedOperationMarker((int)4, (String)"T");
        return iServicesRegistry.getService(string2, Reflection.getOrCreateKotlinClass(Object.class));
    }

    public static final /* synthetic */ <T> Lazy<T> inject(IServiceComponent iServiceComponent, String string2, LazyThreadSafetyMode lazyThreadSafetyMode) {
        Intrinsics.checkNotNullParameter((Object)iServiceComponent, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"named");
        Intrinsics.checkNotNullParameter((Object)lazyThreadSafetyMode, (String)"mode");
        Intrinsics.needClassReification();
        return LazyKt.lazy((LazyThreadSafetyMode)lazyThreadSafetyMode, (Function0)new Function0<T>(iServiceComponent, string2){
            final /* synthetic */ String $named;
            final /* synthetic */ IServiceComponent $this_inject;
            {
                this.$this_inject = iServiceComponent;
                this.$named = string2;
                super(0);
            }

            public final T invoke() {
                IServiceComponent iServiceComponent = this.$this_inject;
                String string2 = this.$named;
                IServicesRegistry iServicesRegistry = iServiceComponent.getServiceProvider().getRegistry();
                Intrinsics.reifiedOperationMarker((int)4, (String)"T");
                return (T)iServicesRegistry.getService(string2, Reflection.getOrCreateKotlinClass(Object.class));
            }
        });
    }

    public static /* synthetic */ Lazy inject$default(IServiceComponent iServiceComponent, String string2, LazyThreadSafetyMode lazyThreadSafetyMode, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string2 = "";
        }
        if ((n2 & 2) != 0) {
            lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        }
        Intrinsics.checkNotNullParameter((Object)iServiceComponent, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"named");
        Intrinsics.checkNotNullParameter((Object)lazyThreadSafetyMode, (String)"mode");
        Intrinsics.needClassReification();
        return LazyKt.lazy((LazyThreadSafetyMode)lazyThreadSafetyMode, (Function0)new /* invalid duplicate definition of identical inner class */);
    }
}

