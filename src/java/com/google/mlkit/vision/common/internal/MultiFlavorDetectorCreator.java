/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.firebase.inject.Provider
 *  com.google.mlkit.common.sdkinternal.MlKitContext
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Object
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Set
 */
package com.google.mlkit.vision.common.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.inject.Provider;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MultiFlavorDetectorCreator {
    private final Map zza = new HashMap();

    MultiFlavorDetectorCreator(Set set) {
        HashMap hashMap = new HashMap();
        for (Registration registration : set) {
            Class class_ = registration.zzc();
            if (this.zza.containsKey((Object)class_) && registration.zza() < (Integer)Preconditions.checkNotNull((Object)((Integer)hashMap.get((Object)class_)))) continue;
            this.zza.put((Object)class_, (Object)registration.zzb());
            hashMap.put((Object)class_, (Object)registration.zza());
        }
    }

    public static MultiFlavorDetectorCreator getInstance() {
        Class<MultiFlavorDetectorCreator> class_ = MultiFlavorDetectorCreator.class;
        synchronized (MultiFlavorDetectorCreator.class) {
            MultiFlavorDetectorCreator multiFlavorDetectorCreator = (MultiFlavorDetectorCreator)MlKitContext.getInstance().get(MultiFlavorDetectorCreator.class);
            // ** MonitorExit[var2] (shouldn't be in output)
            return multiFlavorDetectorCreator;
        }
    }

    public <DetectorT extends MultiFlavorDetector, OptionsT extends DetectorOptions<DetectorT>> DetectorT create(OptionsT OptionsT) {
        return ((DetectorCreator)((Provider)Preconditions.checkNotNull((Object)((Provider)this.zza.get((Object)OptionsT.getClass())))).get()).create(OptionsT);
    }

    public static interface DetectorCreator<DetectorT extends MultiFlavorDetector, OptionsT extends DetectorOptions<DetectorT>> {
        public DetectorT create(OptionsT var1);
    }

    public static interface DetectorOptions<DetectorT> {
    }

    public static interface MultiFlavorDetector {
    }

    public static class Registration {
        private final Class zza;
        private final Provider zzb;
        private final int zzc;

        public <DetectorT extends MultiFlavorDetector, OptionsT extends DetectorOptions<DetectorT>> Registration(Class<? extends OptionsT> class_, Provider<? extends DetectorCreator<DetectorT, OptionsT>> provider) {
            this(class_, provider, 100);
        }

        public <DetectorT extends MultiFlavorDetector, OptionsT extends DetectorOptions<DetectorT>> Registration(Class<? extends OptionsT> class_, Provider<? extends DetectorCreator<DetectorT, OptionsT>> provider, int n2) {
            this.zza = class_;
            this.zzb = provider;
            this.zzc = n2;
        }

        final int zza() {
            return this.zzc;
        }

        final Provider zzb() {
            return this.zzb;
        }

        final Class zzc() {
            return this.zza;
        }
    }

}

