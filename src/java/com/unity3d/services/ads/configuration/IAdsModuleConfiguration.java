/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.configuration.IModuleConfiguration
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 */
package com.unity3d.services.ads.configuration;

import com.unity3d.services.core.configuration.IModuleConfiguration;
import java.util.Map;

public interface IAdsModuleConfiguration
extends IModuleConfiguration {
    public Map<String, Class> getAdUnitViewHandlers();
}

