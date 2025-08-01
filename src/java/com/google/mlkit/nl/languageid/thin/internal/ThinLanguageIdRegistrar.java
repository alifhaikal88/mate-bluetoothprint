/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.internal.mlkit_language_id.zzs
 *  com.google.firebase.components.Component
 *  com.google.firebase.components.Component$Builder
 *  com.google.firebase.components.ComponentFactory
 *  com.google.firebase.components.ComponentRegistrar
 *  java.lang.Object
 *  java.util.List
 */
package com.google.mlkit.nl.languageid.thin.internal;

import com.google.android.gms.internal.mlkit_language_id.zzs;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.mlkit.nl.languageid.internal.LanguageIdentifierCreatorDelegate;
import com.google.mlkit.nl.languageid.thin.internal.zza;
import java.util.List;

public class ThinLanguageIdRegistrar
implements ComponentRegistrar {
    public static final /* synthetic */ int zza;

    public final List getComponents() {
        return zzs.zzi((Object)Component.intoSetBuilder(LanguageIdentifierCreatorDelegate.class).factory((ComponentFactory)zza.zza).build());
    }
}

