/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.ads.operation.load.BaseLoadModule
 *  com.unity3d.services.ads.operation.load.LoadModuleDecoratorInitializationBuffer
 *  com.unity3d.services.ads.operation.load.LoadModuleDecoratorTimeout
 *  com.unity3d.services.core.configuration.ExperimentsReader
 *  com.unity3d.services.core.configuration.InitializationNotificationCenter
 *  com.unity3d.services.core.misc.Utilities
 *  com.unity3d.services.core.request.metrics.SDKMetricsSender
 *  java.lang.Object
 *  org.json.JSONObject
 */
package com.unity3d.services.ads.operation.load;

import com.unity3d.services.ads.operation.load.BaseLoadModule;
import com.unity3d.services.ads.operation.load.ILoadModule;
import com.unity3d.services.ads.operation.load.LoadModuleDecoratorInitializationBuffer;
import com.unity3d.services.ads.operation.load.LoadModuleDecoratorTimeout;
import com.unity3d.services.ads.operation.load.LoadOperationState;
import com.unity3d.services.core.configuration.ExperimentsReader;
import com.unity3d.services.core.configuration.IInitializationNotificationCenter;
import com.unity3d.services.core.configuration.InitializationNotificationCenter;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import org.json.JSONObject;

public class LoadModule
extends BaseLoadModule {
    static ILoadModule _instance;

    public LoadModule(SDKMetricsSender sDKMetricsSender) {
        super(sDKMetricsSender);
    }

    public static ILoadModule getInstance() {
        if (_instance == null) {
            _instance = new LoadModuleDecoratorTimeout((ILoadModule)new LoadModuleDecoratorInitializationBuffer((ILoadModule)((Object)new LoadModule((SDKMetricsSender)Utilities.getService(SDKMetricsSender.class))), (IInitializationNotificationCenter)InitializationNotificationCenter.getInstance()), new ExperimentsReader());
        }
        return _instance;
    }

    void addOptionalParameters(LoadOperationState loadOperationState, JSONObject jSONObject) {
    }
}

