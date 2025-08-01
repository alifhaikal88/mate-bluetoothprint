/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  androidx.lifecycle.Lifecycle
 *  androidx.lifecycle.Lifecycle$Event
 *  androidx.lifecycle.LifecycleObserver
 *  androidx.lifecycle.OnLifecycleEvent
 *  com.google.android.gms.common.api.OptionalModuleApi
 *  com.google.android.gms.tasks.Task
 *  com.google.mlkit.nl.languageid.IdentifiedLanguage
 *  java.io.Closeable
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.google.mlkit.nl.languageid;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.android.gms.common.api.OptionalModuleApi;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
import java.io.Closeable;
import java.util.List;

public interface LanguageIdentifier
extends Closeable,
LifecycleObserver,
OptionalModuleApi {
    public static final float DEFAULT_IDENTIFY_LANGUAGE_CONFIDENCE_THRESHOLD = 0.5f;
    public static final float DEFAULT_IDENTIFY_POSSIBLE_LANGUAGES_CONFIDENCE_THRESHOLD = 0.01f;
    public static final String UNDETERMINED_LANGUAGE_TAG = "und";

    @OnLifecycleEvent(value=Lifecycle.Event.ON_DESTROY)
    public void close();

    public Task<String> identifyLanguage(String var1);

    public Task<List<IdentifiedLanguage>> identifyPossibleLanguages(String var1);
}

