/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  androidx.lifecycle.Lifecycle
 *  androidx.lifecycle.Lifecycle$Event
 *  androidx.lifecycle.OnLifecycleEvent
 *  com.google.android.gms.common.api.OptionalModuleApi
 *  com.google.android.gms.tasks.Task
 *  com.google.android.odml.image.MlImage
 *  com.google.mlkit.vision.text.Text
 *  java.lang.Object
 */
package com.google.mlkit.vision.text;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.android.gms.common.api.OptionalModuleApi;
import com.google.android.gms.tasks.Task;
import com.google.android.odml.image.MlImage;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.interfaces.Detector;
import com.google.mlkit.vision.text.Text;

public interface TextRecognizer
extends Detector<Text>,
OptionalModuleApi {
    @OnLifecycleEvent(value=Lifecycle.Event.ON_DESTROY)
    public void close();

    public Task<Text> process(MlImage var1);

    public Task<Text> process(InputImage var1);
}

