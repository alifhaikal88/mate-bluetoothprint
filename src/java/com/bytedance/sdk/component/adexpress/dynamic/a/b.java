/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicVerticalScrollWidgetImp
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.dynamic.a;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.dynamic.b.e;
import com.bytedance.sdk.component.adexpress.dynamic.b.f;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseInternalScrollWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseScrollWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicButton;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicClose;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicDislike;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicDislikeFeedBack;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicImageView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicLeisureWidget;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicLogoAd;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicLogoUnion;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicMutedView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicPrivacyView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRoot;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicSkipCountDown;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicSkipCountDownBtn;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicSkipCountDownContainer;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicSplitLineView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicStarView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicTextView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicTimeOuter;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicTimeOuterContainerWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicTimeOuterRewardFullSkip;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicTimeOuterSkip;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicUnKnowView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicVerticalScrollWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicVideoView;

public class b {
    public static DynamicBaseWidget a(Context context, DynamicRootView dynamicRootView, h h2) {
        DynamicUnKnowView dynamicUnKnowView = null;
        if (context != null) {
            dynamicUnKnowView = null;
            if (dynamicRootView != null) {
                dynamicUnKnowView = null;
                if (h2 != null) {
                    if (h2.j() == null) {
                        return null;
                    }
                    switch (h2.j().a()) {
                        default: {
                            return null;
                        }
                        case 27: {
                            return new DynamicTimeOuterSkip(context, dynamicRootView, h2);
                        }
                        case 26: {
                            if ("vertical".equals((Object)h2.j().e().al())) {
                                return new DynamicVerticalScrollWidgetImp(context, dynamicRootView, h2);
                            }
                            return new DynamicBaseInternalScrollWidgetImp(context, dynamicRootView, h2);
                        }
                        case 25: {
                            return new DynamicLeisureWidget(context, dynamicRootView, h2);
                        }
                        case 24: {
                            return new DynamicBaseScrollWidgetImp(context, dynamicRootView, h2);
                        }
                        case 23: {
                            return new DynamicPrivacyView(context, dynamicRootView, h2);
                        }
                        case 22: {
                            return new DynamicClose(context, dynamicRootView, h2);
                        }
                        case 21: {
                            return new DynamicSkipCountDownBtn(context, dynamicRootView, h2);
                        }
                        case 20: {
                            return new DynamicSkipCountDown(context, dynamicRootView, h2);
                        }
                        case 19: {
                            return new DynamicSkipCountDownContainer(context, dynamicRootView, h2);
                        }
                        case 18: {
                            return new DynamicSplitLineView(context, dynamicRootView, h2);
                        }
                        case 16: {
                            return new DynamicImageView(context, dynamicRootView, h2);
                        }
                        case 15: {
                            if (d.b()) {
                                return new DynamicTimeOuterRewardFullSkip(context, dynamicRootView, h2);
                            }
                            return new DynamicTimeOuterSkip(context, dynamicRootView, h2);
                        }
                        case 14: {
                            return new DynamicTimeOuterContainerWidgetImp(context, dynamicRootView, h2);
                        }
                        case 13: {
                            return new DynamicTimeOuter(context, dynamicRootView, h2);
                        }
                        case 12: {
                            return new DynamicDislikeFeedBack(context, dynamicRootView, h2);
                        }
                        case 11: {
                            return new DynamicStarView(context, dynamicRootView, h2);
                        }
                        case 10: {
                            return new DynamicMutedView(context, dynamicRootView, h2);
                        }
                        case 8: {
                            return new DynamicRoot(context, dynamicRootView, h2);
                        }
                        case 7: {
                            return new DynamicVideoView(context, dynamicRootView, h2);
                        }
                        case 6: 
                        case 9: 
                        case 17: {
                            return new DynamicBaseWidgetImp(context, dynamicRootView, h2);
                        }
                        case 5: {
                            return new DynamicLogoUnion(context, dynamicRootView, h2);
                        }
                        case 4: {
                            return new DynamicLogoAd(context, dynamicRootView, h2);
                        }
                        case 3: {
                            return new DynamicDislike(context, dynamicRootView, h2);
                        }
                        case 2: {
                            return new DynamicButton(context, dynamicRootView, h2);
                        }
                        case 1: {
                            return new DynamicImageView(context, dynamicRootView, h2);
                        }
                        case 0: {
                            return new DynamicTextView(context, dynamicRootView, h2);
                        }
                        case -1: 
                    }
                    dynamicUnKnowView = new DynamicUnKnowView(context, dynamicRootView, h2);
                }
            }
        }
        return dynamicUnKnowView;
    }
}

