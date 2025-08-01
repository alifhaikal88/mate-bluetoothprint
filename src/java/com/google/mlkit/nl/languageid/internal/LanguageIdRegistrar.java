/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.google.android.gms.internal.mlkit_language_id_common.zzu
 *  com.google.firebase.components.Component
 *  com.google.firebase.components.Component$Builder
 *  com.google.firebase.components.ComponentFactory
 *  com.google.firebase.components.ComponentRegistrar
 *  com.google.firebase.components.Dependency
 *  com.google.mlkit.common.sdkinternal.ExecutorSelector
 *  com.google.mlkit.nl.languageid.internal.zzg
 *  java.lang.Object
 *  java.util.List
 */
package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.android.gms.internal.mlkit_language_id_common.zzu;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import com.google.mlkit.nl.languageid.internal.LanguageIdentifierCreatorDelegate;
import com.google.mlkit.nl.languageid.internal.LanguageIdentifierImpl;
import com.google.mlkit.nl.languageid.internal.zza;
import com.google.mlkit.nl.languageid.internal.zzb;
import com.google.mlkit.nl.languageid.internal.zzg;
import java.util.List;

public class LanguageIdRegistrar
implements ComponentRegistrar {
    public static final /* synthetic */ int zza;

    public final List getComponents() {
        return zzu.zzi((Object)Component.builder(zzg.class).add(Dependency.required(Context.class)).add(Dependency.setOf(LanguageIdentifierCreatorDelegate.class)).factory((ComponentFactory)zza.zza).build(), (Object)Component.builder(LanguageIdentifierImpl.Factory.class).add(Dependency.required(zzg.class)).add(Dependency.required(ExecutorSelector.class)).factory((ComponentFactory)zzb.zza).build());
    }
}

