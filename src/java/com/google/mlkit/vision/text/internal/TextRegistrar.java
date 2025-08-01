/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzbn
 *  com.google.firebase.components.Component
 *  com.google.firebase.components.Component$Builder
 *  com.google.firebase.components.ComponentFactory
 *  com.google.firebase.components.ComponentRegistrar
 *  com.google.firebase.components.Dependency
 *  java.lang.Object
 *  java.util.List
 */
package com.google.mlkit.vision.text.internal;

import com.google.android.gms.internal.mlkit_vision_text_common.zzbn;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.vision.text.internal.zzm;
import com.google.mlkit.vision.text.internal.zzn;
import com.google.mlkit.vision.text.internal.zzq;
import com.google.mlkit.vision.text.internal.zzr;
import java.util.List;

public class TextRegistrar
implements ComponentRegistrar {
    public static final /* synthetic */ int zza;

    public final List getComponents() {
        return zzbn.zzi((Object)Component.builder(zzn.class).add(Dependency.required(MlKitContext.class)).factory((ComponentFactory)zzq.zza).build(), (Object)Component.builder(zzm.class).add(Dependency.required(zzn.class)).add(Dependency.required(ExecutorSelector.class)).factory((ComponentFactory)zzr.zza).build());
    }
}

