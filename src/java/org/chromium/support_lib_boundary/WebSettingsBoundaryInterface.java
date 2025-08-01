/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.annotation.Annotation
 *  java.lang.annotation.Retention
 *  java.lang.annotation.RetentionPolicy
 *  java.util.Set
 */
package org.chromium.support_lib_boundary;

import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Set;

public interface WebSettingsBoundaryInterface {
    public int getDisabledActionModeMenuItems();

    public boolean getEnterpriseAuthenticationAppLinkPolicyEnabled();

    public int getForceDark();

    public int getForceDarkBehavior();

    public boolean getOffscreenPreRaster();

    public Set<String> getRequestedWithHeaderOriginAllowList();

    public boolean getSafeBrowsingEnabled();

    public int getWebAuthnSupport();

    public boolean getWillSuppressErrorPage();

    public boolean isAlgorithmicDarkeningAllowed();

    public void setAlgorithmicDarkeningAllowed(boolean var1);

    public void setDisabledActionModeMenuItems(int var1);

    public void setEnterpriseAuthenticationAppLinkPolicyEnabled(boolean var1);

    public void setForceDark(int var1);

    public void setForceDarkBehavior(int var1);

    public void setOffscreenPreRaster(boolean var1);

    public void setRequestedWithHeaderOriginAllowList(Set<String> var1);

    public void setSafeBrowsingEnabled(boolean var1);

    public void setWebAuthnSupport(int var1);

    public void setWillSuppressErrorPage(boolean var1);

    @Retention(value=RetentionPolicy.SOURCE)
    public static @interface ForceDarkBehavior {
        public static final int FORCE_DARK_ONLY = 0;
        public static final int MEDIA_QUERY_ONLY = 1;
        public static final int PREFER_MEDIA_QUERY_OVER_FORCE_DARK = 2;
    }

    @Retention(value=RetentionPolicy.SOURCE)
    public static @interface WebAuthnSupport {
        public static final int APP = 1;
        public static final int BROWSER = 2;
        public static final int NONE;
    }

}

