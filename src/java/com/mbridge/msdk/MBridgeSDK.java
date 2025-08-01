/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Application
 *  android.content.Context
 *  com.mbridge.msdk.foundation.controller.authoritycontroller.CallBackForDeveloper
 *  com.mbridge.msdk.out.DeveloperTransferIdInfo
 *  com.mbridge.msdk.out.SDKInitStatusListener
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.ref.WeakReference
 *  java.util.Map
 */
package com.mbridge.msdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.mbridge.msdk.foundation.controller.authoritycontroller.AuthorityInfoBean;
import com.mbridge.msdk.foundation.controller.authoritycontroller.CallBackForDeveloper;
import com.mbridge.msdk.out.DeveloperTransferIdInfo;
import com.mbridge.msdk.out.SDKInitStatusListener;
import java.lang.ref.WeakReference;
import java.util.Map;

public interface MBridgeSDK {
    public boolean getConsentStatus(Context var1);

    public Map<String, String> getMBConfigurationMap(String var1, String var2);

    public Map<String, String> getMBConfigurationMap(String var1, String var2, String var3);

    public Map<String, String> getMBConfigurationMap(String var1, String var2, String var3, boolean var4);

    public Map<String, String> getMBConfigurationMap(String var1, String var2, boolean var3);

    public PLUGIN_LOAD_STATUS getStatus();

    public void init(Map<String, String> var1, Application var2);

    public void init(Map<String, String> var1, Application var2, SDKInitStatusListener var3);

    public void init(Map<String, String> var1, Context var2);

    public void init(Map<String, String> var1, Context var2, SDKInitStatusListener var3);

    public void initAsync(Map<String, String> var1, Application var2);

    public void initAsync(Map<String, String> var1, Application var2, SDKInitStatusListener var3);

    public void initAsync(Map<String, String> var1, Context var2);

    public void initAsync(Map<String, String> var1, Context var2, SDKInitStatusListener var3);

    public void preload(Map<String, Object> var1);

    public void preloadFrame(Map<String, Object> var1);

    public void release();

    public void setAllowAcquireIds(boolean var1);

    public void setAllowTransferIdsIfLimit(boolean var1);

    public void setConsentStatus(Context var1, int var2);

    public void setCoppaStatus(Context var1, boolean var2);

    public void setDeveloperIds(DeveloperTransferIdInfo var1);

    public void setDoNotTrackStatus(Context var1, boolean var2);

    public void setDoNotTrackStatus(boolean var1);

    public void setThirdPartyFeatures(Map<String, Object> var1);

    public void setUserPrivateInfoType(Context var1, String var2, int var3);

    public void showUserPrivateInfoTips(Context var1, CallBackForDeveloper var2);

    public void updateDialogWeakActivity(WeakReference<Activity> var1);

    public AuthorityInfoBean userPrivateInfo(Context var1);

    public static final class PLUGIN_LOAD_STATUS
    extends Enum<PLUGIN_LOAD_STATUS> {
        private static final /* synthetic */ PLUGIN_LOAD_STATUS[] $VALUES;
        public static final /* enum */ PLUGIN_LOAD_STATUS COMPLETED;
        public static final /* enum */ PLUGIN_LOAD_STATUS INCOMPLETED;
        public static final /* enum */ PLUGIN_LOAD_STATUS INITIAL;

        static {
            PLUGIN_LOAD_STATUS pLUGIN_LOAD_STATUS;
            PLUGIN_LOAD_STATUS pLUGIN_LOAD_STATUS2;
            PLUGIN_LOAD_STATUS pLUGIN_LOAD_STATUS3;
            INITIAL = pLUGIN_LOAD_STATUS2 = new PLUGIN_LOAD_STATUS();
            INCOMPLETED = pLUGIN_LOAD_STATUS3 = new PLUGIN_LOAD_STATUS();
            COMPLETED = pLUGIN_LOAD_STATUS = new PLUGIN_LOAD_STATUS();
            $VALUES = new PLUGIN_LOAD_STATUS[]{pLUGIN_LOAD_STATUS2, pLUGIN_LOAD_STATUS3, pLUGIN_LOAD_STATUS};
        }

        public static PLUGIN_LOAD_STATUS valueOf(String string) {
            return (PLUGIN_LOAD_STATUS)Enum.valueOf(PLUGIN_LOAD_STATUS.class, (String)string);
        }

        public static PLUGIN_LOAD_STATUS[] values() {
            return (PLUGIN_LOAD_STATUS[])$VALUES.clone();
        }
    }

}

