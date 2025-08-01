/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.view.View
 *  com.unity3d.services.ads.adunit.AdUnitRelativeLayout
 *  com.unity3d.services.ads.adunit.IAdUnitViewHandlerFactory
 *  com.unity3d.services.core.webview.bridge.IEventSender
 */
package com.unity3d.services.ads.adunit;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.unity3d.services.ads.adunit.AdUnitActivityController;
import com.unity3d.services.ads.adunit.AdUnitRelativeLayout;
import com.unity3d.services.ads.adunit.IAdUnitActivity;
import com.unity3d.services.ads.adunit.IAdUnitViewHandlerFactory;
import com.unity3d.services.core.misc.ViewUtilities;
import com.unity3d.services.core.webview.bridge.IEventSender;

public class AdUnitTransparentActivityController
extends AdUnitActivityController {
    public AdUnitTransparentActivityController(IAdUnitActivity iAdUnitActivity, IEventSender iEventSender, IAdUnitViewHandlerFactory iAdUnitViewHandlerFactory) {
        super(iAdUnitActivity, iEventSender, iAdUnitViewHandlerFactory);
    }

    @Override
    protected void createLayout() {
        super.createLayout();
        ViewUtilities.setBackground((View)this._layout, (Drawable)new ColorDrawable(0));
    }
}

