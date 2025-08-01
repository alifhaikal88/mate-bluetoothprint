/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  com.unity3d.services.core.configuration.ExperimentsReader
 *  java.lang.Object
 */
package com.unity3d.services.core.device.reader;

import android.app.Activity;
import com.unity3d.services.core.configuration.ExperimentsReader;

public interface IHdrInfoReader {
    public void captureHDRCapabilityMetrics(Activity var1, ExperimentsReader var2);
}

