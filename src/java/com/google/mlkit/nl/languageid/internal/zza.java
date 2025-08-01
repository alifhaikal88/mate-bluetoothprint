/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.firebase.components.ComponentContainer
 *  com.google.firebase.components.ComponentFactory
 *  com.google.mlkit.nl.languageid.internal.LanguageIdentifierCreatorDelegate
 *  com.google.mlkit.nl.languageid.internal.zzg
 *  java.lang.Class
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.List
 *  java.util.Set
 */
package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.mlkit.nl.languageid.internal.LanguageIdentifierCreatorDelegate;
import com.google.mlkit.nl.languageid.internal.zzc;
import com.google.mlkit.nl.languageid.internal.zzg;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

public final class zza
implements ComponentFactory {
    public static final /* synthetic */ zza zza;

    static /* synthetic */ {
        zza = new zza();
    }

    private /* synthetic */ zza() {
    }

    public final Object create(ComponentContainer componentContainer) {
        ArrayList arrayList = new ArrayList((Collection)componentContainer.setOf(LanguageIdentifierCreatorDelegate.class));
        Preconditions.checkState((boolean)(true ^ arrayList.isEmpty()), (Object)"No delegate creator registered.");
        Collections.sort((List)arrayList, (Comparator)zzc.zza);
        return new zzg((Context)componentContainer.get(Context.class), (LanguageIdentifierCreatorDelegate)arrayList.get(0));
    }
}

