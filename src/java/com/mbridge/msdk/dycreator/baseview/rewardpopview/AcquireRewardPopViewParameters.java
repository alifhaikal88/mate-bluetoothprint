/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.List
 */
package com.mbridge.msdk.dycreator.baseview.rewardpopview;

import android.text.TextUtils;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewBehaviourListener;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewConst;
import com.mbridge.msdk.foundation.tools.aa;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AcquireRewardPopViewParameters {
    public int autoDismissTime = 5;
    public AcquireRewardPopViewBehaviourListener behaviourListener;
    public int buttonBackgroundDarkColor = 871331329;
    public int buttonBackgroundLightColor = -29952;
    public int buttonTextDarkColor = -2988288;
    public int buttonTextLightColor = -1;
    public boolean canClickMaskArea = true;
    public int containerBackgroundColor = -939524096;
    public String failTip;
    public int failTipTextColor = -1;
    public String failTitle;
    public int failTitleGradientEndColor = -7640251;
    public int failTitleGradientStartColor = -1;
    public int failTitleShadowColor = -12898009;
    public float failTitleShadowDx = 1.5f;
    public float failTitleShadowDy = 1.8f;
    public float failTitleShadowRadius = 3.0f;
    public int failTitleTextSize = 40;
    public String language;
    public String placementId;
    public int reduceTime = 0;
    public List<String> rightAnswerList;
    public String slideSuccessTitle;
    public String slideTip;
    public String slideTitle;
    public String successTip;
    public int successTipTextColor = -1;
    public String successTitle;
    public int successTitleGradientEndColor = -17041;
    public int successTitleGradientStartColor = -1043;
    public int successTitleShadowColor = -1280767;
    public float successTitleShadowDx = 1.5f;
    public float successTitleShadowDy = 1.8f;
    public float successTitleShadowRadius = 3.0f;
    public int successTitleTextSize = 40;
    public int tipTextColor = -7772596;
    public String tips;
    public String title;
    public int titleTextColor = -1741031;
    public String unitId;
    public int viewBackLayerBottomColor = -27861;
    public int viewBackLayerTopColor = -15750;
    public int viewForegroundBottomColor = -8011;
    public int viewForegroundTopColor = -1054;
    public int viewType;
    public List<String> wrongAnswerList;

    public static Builder builder(String string, String string2, int n2, String string3) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            aa.d("AcquireRewardPopViewParameters", "Unit id must not null.");
            return null;
        }
        if (n2 == 0) {
            n2 = 1;
        }
        if (TextUtils.isEmpty((CharSequence)string3)) {
            string3 = "EN";
        }
        return new Builder(string, string2, n2, string3);
    }

    public static class Builder {
        private AcquireRewardPopViewParameters a;

        /*
         * Unable to fully structure code
         * Enabled aggressive block sorting
         * Lifted jumps to return sites
         */
        public Builder(String var1_1, String var2_2, int var3_3, String var4_4) {
            block8 : {
                block7 : {
                    super();
                    this.a = var5_5 = new AcquireRewardPopViewParameters();
                    var5_5.placementId = var1_1;
                    this.a.unitId = var2_2;
                    this.a.viewType = var3_3;
                    this.a.language = var4_4;
                    if (TextUtils.isEmpty((CharSequence)var4_4)) ** GOTO lbl-1000
                    if (!var4_4.equalsIgnoreCase("CN")) break block7;
                    var6_6 = "ZH";
                    break block8;
                }
                if (var4_4.equalsIgnoreCase("UK")) ** GOTO lbl-1000
                if (var4_4.equalsIgnoreCase("JP")) {
                    var6_6 = "JA";
                } else if (var4_4.equalsIgnoreCase("KR")) {
                    var6_6 = "KO";
                } else lbl-1000: // 3 sources:
                {
                    var6_6 = "EN";
                }
            }
            if (var6_6.equalsIgnoreCase("ZH")) {
                this.a.title = "\u73b0\u5728\u64ad\u653e\u7684\u662f\u4ee5\u4e0b\u4f55\u5e7f\u544a?";
                this.a.tips = "\u7b54\u5bf9\u95ee\u9898\u5373\u53ef\u63d0\u524d%1$s\u79d2\u8df3\u8fc7\u89c6\u9891\u64ad\u653e\u5e76\u83b7\u5f97\u5956\u52b1";
                this.a.successTitle = "\u56de\u7b54\u6b63\u786e!";
                this.a.successTip = "\u606d\u559c\u60a8\u53ef\u63d0\u524d%1$s\u79d2\u8df3\u8fc7\u89c6\u9891\u5e76\u83b7\u5f97\u5956\u52b1";
                this.a.failTitle = "\u56de\u7b54\u9519\u8bef!";
                this.a.failTip = "\u4e0b\u6b21\u518d\u63a5\u518d\u5389";
                this.a.slideTitle = "\u6ed1\u52a8\u89c6\u9891 \u83b7\u5f97\u5956\u52b1";
                this.a.slideTip = "\u5b8c\u6210\u6ed1\u52a8\u5373\u53ef\u63d0\u524d%1$s\u79d2\u8df3\u8fc7\u89c6\u9891\u64ad\u653e";
                this.a.slideSuccessTitle = "\u5b8c\u6210\u6ed1\u52a8!";
                this.a.wrongAnswerList = Arrays.asList((Object[])AcquireRewardPopViewConst.DEFAULT_RANDOM_ANSWERS_CN);
                return;
            }
            if (var6_6.equalsIgnoreCase("EN")) {
                this.a.title = "Which of the following ads is currently playing?";
                this.a.tips = "Answer the question correctly to skip the video %1$ss early and get reward.";
                this.a.successTitle = "Correct!";
                this.a.successTip = "Congrats!You can skip the video %1$ss earlier and get the reward";
                this.a.failTitle = "Wrong answer!";
                this.a.failTip = "Try again next time";
                this.a.slideTitle = "Scroll the video to get reward";
                this.a.slideTip = "Scroll the video to skip the video %1$ss early.";
                this.a.slideSuccessTitle = "Finish scrolling!";
                this.a.wrongAnswerList = Arrays.asList((Object[])AcquireRewardPopViewConst.DEFAULT_RANDOM_ANSWERS_EN);
                return;
            }
            if (var6_6.equalsIgnoreCase("JA")) {
                this.a.title = "\u73fe\u5728\u6d41\u308c\u3066\u3044\u308b\u5e83\u544a\u306f\u3069\u308c\u3067\u3059\u304b?";
                this.a.tips = "\u8cea\u554f\u306b\u6b63\u3057\u304f\u7b54\u3048\u307e\u3059\u3068\u30d3\u30c7\u30aa\u3092%1$s\u79d2\u65e9\u3081\u306b\u30b9\u30ad\u30c3\u30d7\u3067\u304d\u307e\u3059\u3002";
                this.a.successTitle = "\u6b63\u89e3\u3067\u3059!";
                this.a.successTip = "\u304a\u3081\u3067\u3068\u3046\uff01\u30d3\u30c7\u30aa%1$s\u79d2\u3092\u65e9\u304f\u30b9\u30ad\u30c3\u30d7\u3057\u3066\u30ea\u30ef\u30fc\u30c9\u3092\u5f97\u308b\u3053\u3068\u304c\u3067\u304d\u307e\u3059\u3002";
                this.a.failTitle = "\u9593\u9055\u3048\u307e\u3057\u305f\uff01";
                this.a.failTip = "\u4eca\u5ea6\u307e\u305f\u6311\u6226\u3057\u3066\u307f\u3066\u304f\u3060\u3055\u3044";
                this.a.slideTitle = "\u52d5\u753b\u3092\u30b9\u30af\u30ed\u30fc\u30eb\u3057\u3066\u30ea\u30ef\u30fc\u30c9\u3092\u7372\u5f97\u3057\u307e\u3057\u3087\u3046";
                this.a.slideTip = "\u30b9\u30af\u30ed\u30fc\u30eb\u3057\u307e\u3059\u3068\u30d3\u30c7\u30aa\u3092%1$s\u79d2\u65e9\u3081\u306b\u30b9\u30ad\u30c3\u30d7\u3067\u304d\u307e\u3059\u3002";
                this.a.slideSuccessTitle = "\u30b9\u30af\u30ed\u30fc\u30eb\u3148\u5b8c\u4e86\uff01";
                this.a.wrongAnswerList = Arrays.asList((Object[])AcquireRewardPopViewConst.DEFAULT_RANDOM_ANSWERS_JP);
                return;
            }
            if (var6_6.equalsIgnoreCase("KO") == false) return;
            this.a.title = "\uc9c0\uae08  \uc7ac\uc0dd \uc911\uc778 \uad11\uace0\ub294 \uc5b4\ub290\uac83\uc785\ub2c8\uae4c?";
            this.a.tips = "\uc815\ub2f5\uc744 \uc62c\ub9ac\uba74 \ube44\ub514\uc624\ub97c %1$s\ucd08 \uc77c\ucc0d \uac74\ub108\ub6f8 \uc218 \uc788\uc2b5\ub2c8\ub2e4.";
            this.a.successTitle = "\uc815\ub2f5\uc785\ub2c8\ub2e4\uff01";
            this.a.successTip = "\ucd95\ud558\ud569\ub2c8\ub2e4! \ube44\ub514\uc624 %1$s\ucd08\ub97c  \uc77c\ucc0d \uac74\ub108\ub6f0\uace0 \ubcf4\uc0c1\uc744 \ubc1b\uc744 \uc218 \uc788\uc2b5\ub2c8\ub2e4.";
            this.a.failTitle = "\ud2c0\ub838\uc2b5\ub2c8\ub2e4\uff01";
            this.a.failTip = "\ub2e4\uc74c\uc5d0 \ub2e4\uc2dc \ub3c4\uc804\ud574\ubcf4\uc138\uc694";
            this.a.slideTitle = "\ube44\ub514\uc624\ub97c \uc2a4\ud06c\ub864\ud574\uc11c \ubcf4\uc0c1\uc744 \ubc1b\uc73c\uc138\uc694";
            this.a.slideTip = "\uc2a4\ud06c\ub864\ud558\uc2dc\uba74 \ube44\ub514\uc624\ub97c %1$s\ucd08 \uc77c\ucc0d \uac74\ub108\ub6f8 \uc218 \uc788\uc2b5\ub2c8\ub2e4.";
            this.a.slideSuccessTitle = "\uc2a4\ud06c\ub864 \uc644\uc131!";
            this.a.wrongAnswerList = Arrays.asList((Object[])AcquireRewardPopViewConst.DEFAULT_RANDOM_ANSWERS_KR);
        }

        public AcquireRewardPopViewParameters build() {
            return this.a;
        }

        public Builder setAutoDismissTime(int n2) {
            this.a.autoDismissTime = n2;
            return this;
        }

        public Builder setBehaviourListener(AcquireRewardPopViewBehaviourListener acquireRewardPopViewBehaviourListener) {
            this.a.behaviourListener = acquireRewardPopViewBehaviourListener;
            return this;
        }

        public Builder setButtonBackgroundDarkColor(int n2) {
            this.a.buttonBackgroundDarkColor = n2;
            return this;
        }

        public Builder setButtonBackgroundLightColor(int n2) {
            this.a.buttonBackgroundLightColor = n2;
            return this;
        }

        public Builder setButtonTextDarkColor(int n2) {
            this.a.buttonTextDarkColor = n2;
            return this;
        }

        public Builder setButtonTextLightColor(int n2) {
            this.a.buttonTextLightColor = n2;
            return this;
        }

        public Builder setCanClickMaskArea(boolean bl) {
            this.a.canClickMaskArea = bl;
            return this;
        }

        public Builder setContainerBackgroundColor(int n2) {
            this.a.containerBackgroundColor = n2;
            return this;
        }

        public Builder setFailTip(String string) {
            this.a.failTip = string;
            return this;
        }

        public Builder setFailTipTextColor(int n2) {
            this.a.failTipTextColor = n2;
            return this;
        }

        public Builder setFailTitle(String string) {
            this.a.failTitle = string;
            return this;
        }

        public Builder setFailTitleGradientEndColor(int n2) {
            this.a.failTitleGradientEndColor = n2;
            return this;
        }

        public Builder setFailTitleGradientStartColor(int n2) {
            this.a.failTitleGradientStartColor = n2;
            return this;
        }

        public Builder setFailTitleShadowColor(int n2) {
            this.a.failTitleShadowColor = n2;
            return this;
        }

        public Builder setFailTitleShadowDx(float f2) {
            this.a.failTitleShadowDx = f2;
            return this;
        }

        public Builder setFailTitleShadowDy(float f2) {
            this.a.failTitleShadowDy = f2;
            return this;
        }

        public Builder setFailTitleShadowRadius(float f2) {
            this.a.failTitleShadowRadius = f2;
            return this;
        }

        public Builder setFailTitleTextSize(int n2) {
            this.a.failTitleTextSize = n2;
            return this;
        }

        public Builder setReduceTime(int n2) {
            this.a.reduceTime = n2;
            return this;
        }

        public Builder setRightAnswerList(ArrayList<String> arrayList) {
            this.a.rightAnswerList = arrayList;
            return this;
        }

        public Builder setSlideSuccessTitle(String string) {
            this.a.slideSuccessTitle = string;
            return this;
        }

        public Builder setSlideTip(String string) {
            this.a.slideTip = string;
            return this;
        }

        public Builder setSlideTitle(String string) {
            this.a.slideTitle = string;
            return this;
        }

        public Builder setSuccessTip(String string) {
            this.a.successTip = string;
            return this;
        }

        public Builder setSuccessTipTextColor(int n2) {
            this.a.successTipTextColor = n2;
            return this;
        }

        public Builder setSuccessTitle(String string) {
            this.a.successTitle = string;
            return this;
        }

        public Builder setSuccessTitleGradientEndColor(int n2) {
            this.a.successTitleGradientEndColor = n2;
            return this;
        }

        public Builder setSuccessTitleGradientStartColor(int n2) {
            this.a.successTitleGradientStartColor = n2;
            return this;
        }

        public Builder setSuccessTitleShadowColor(int n2) {
            this.a.successTitleShadowColor = n2;
            return this;
        }

        public Builder setSuccessTitleShadowDx(float f2) {
            this.a.successTitleShadowDx = f2;
            return this;
        }

        public Builder setSuccessTitleShadowDy(float f2) {
            this.a.successTitleShadowDy = f2;
            return this;
        }

        public Builder setSuccessTitleShadowRadius(float f2) {
            this.a.successTitleShadowRadius = f2;
            return this;
        }

        public Builder setSuccessTitleTextSize(int n2) {
            this.a.successTitleTextSize = n2;
            return this;
        }

        public Builder setTipTextColor(int n2) {
            this.a.tipTextColor = n2;
            return this;
        }

        public Builder setTips(String string) {
            this.a.tips = string;
            return this;
        }

        public Builder setTitle(String string) {
            this.a.title = string;
            return this;
        }

        public Builder setTitleTextColor(int n2) {
            this.a.titleTextColor = n2;
            return this;
        }

        public Builder setViewBackLayerBottomColor(int n2) {
            this.a.viewBackLayerBottomColor = n2;
            return this;
        }

        public Builder setViewBackLayerTopColor(int n2) {
            this.a.viewBackLayerTopColor = n2;
            return this;
        }

        public Builder setViewForegroundBottomColor(int n2) {
            this.a.viewForegroundBottomColor = n2;
            return this;
        }

        public Builder setViewForegroundTopColor(int n2) {
            this.a.viewForegroundTopColor = n2;
            return this;
        }

        public Builder setWrongAnswerList(ArrayList<String> arrayList) {
            this.a.wrongAnswerList = arrayList;
            return this;
        }
    }

}

