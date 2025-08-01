/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.scar.adapter.common.GMAAdsError
 *  com.unity3d.scar.adapter.common.IScarAdapter
 *  com.unity3d.scar.adapter.common.WebViewAdsError
 *  com.unity3d.scar.adapter.v2000.ScarAdapter
 *  com.unity3d.scar.adapter.v2100.ScarAdapter
 *  com.unity3d.services.ads.gmascar.finder.ScarAdapterVersion
 *  com.unity3d.services.core.properties.SdkProperties
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.ads.gmascar.adapters;

import com.unity3d.scar.adapter.common.GMAAdsError;
import com.unity3d.scar.adapter.common.IAdsErrorHandler;
import com.unity3d.scar.adapter.common.IScarAdapter;
import com.unity3d.scar.adapter.common.WebViewAdsError;
import com.unity3d.scar.adapter.v2000.ScarAdapter;
import com.unity3d.services.ads.gmascar.finder.ScarAdapterVersion;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.properties.SdkProperties;

public class ScarAdapterFactory {
    private void reportAdapterFailure(ScarAdapterVersion scarAdapterVersion, IAdsErrorHandler<WebViewAdsError> iAdsErrorHandler) {
        Object[] arrobject = new Object[]{scarAdapterVersion.name()};
        String string = String.format((String)"SCAR version %s is not supported.", (Object[])arrobject);
        iAdsErrorHandler.handleError((WebViewAdsError)GMAAdsError.AdapterCreationError((String)string));
        DeviceLog.debug(string);
    }

    public IScarAdapter createScarAdapter(ScarAdapterVersion scarAdapterVersion, IAdsErrorHandler<WebViewAdsError> iAdsErrorHandler) {
        int n = 1.$SwitchMap$com$unity3d$services$ads$gmascar$finder$ScarAdapterVersion[scarAdapterVersion.ordinal()];
        if (n != 1) {
            if (n != 2) {
                this.reportAdapterFailure(scarAdapterVersion, iAdsErrorHandler);
                return null;
            }
            return new com.unity3d.scar.adapter.v2100.ScarAdapter(iAdsErrorHandler, SdkProperties.getVersionName());
        }
        return new ScarAdapter(iAdsErrorHandler);
    }

}

