/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.ads.adunit.IAdUnitViewHandlerFactory
 *  com.unity3d.services.core.configuration.Configuration
 *  com.unity3d.services.core.configuration.IModuleConfiguration
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 */
package com.unity3d.services.ads.adunit;

import com.unity3d.services.ads.adunit.IAdUnitViewHandler;
import com.unity3d.services.ads.adunit.IAdUnitViewHandlerFactory;
import com.unity3d.services.ads.configuration.IAdsModuleConfiguration;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.IModuleConfiguration;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.webview.WebViewApp;
import java.util.Map;

public class AdUnitViewHandlerFactory
implements IAdUnitViewHandlerFactory {
    public IAdUnitViewHandler createViewHandler(String string) {
        if (WebViewApp.getCurrentApp() != null) {
            Configuration configuration = WebViewApp.getCurrentApp().getConfiguration();
            Class[] arrclass = configuration.getModuleConfigurationList();
            int n2 = arrclass.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                Map<String, Class> map;
                IModuleConfiguration iModuleConfiguration = configuration.getModuleConfiguration(arrclass[i2]);
                if (!(iModuleConfiguration instanceof IAdsModuleConfiguration) || (map = ((IAdsModuleConfiguration)iModuleConfiguration).getAdUnitViewHandlers()) == null || !map.containsKey((Object)string)) continue;
                try {
                    IAdUnitViewHandler iAdUnitViewHandler = (IAdUnitViewHandler)((Class)map.get((Object)string)).newInstance();
                    return iAdUnitViewHandler;
                }
                catch (Exception exception) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Error creating view: ");
                    stringBuilder.append(string);
                    DeviceLog.error(stringBuilder.toString());
                    return null;
                }
            }
        }
        return null;
    }
}

