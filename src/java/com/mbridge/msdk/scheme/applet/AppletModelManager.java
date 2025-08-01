/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.mbridge.msdk.scheme.applet;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.scheme.applet.AppletsModel;
import java.util.concurrent.ConcurrentHashMap;

public class AppletModelManager {
    private static final String TAG = "AppletModelManager";
    private ConcurrentHashMap<String, AppletsModel> appletsModels = new ConcurrentHashMap();

    private AppletModelManager() {
    }

    public static AppletModelManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public AppletsModel get(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return null;
        }
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(campaignEx.getRequestId());
            stringBuilder.append("_");
            stringBuilder.append(campaignEx.getId());
            stringBuilder.append("_");
            stringBuilder.append(campaignEx.getCampaignUnitId());
            String string2 = stringBuilder.toString();
            if (this.appletsModels.containsKey((Object)string2)) {
                return (AppletsModel)this.appletsModels.get((Object)string2);
            }
            AppletsModel appletsModel = new AppletsModel(campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getRequestId());
            this.appletsModels.put((Object)string2, (Object)appletsModel);
            return appletsModel;
        }
        catch (Exception exception) {
            if (MBridgeConstans.DEBUG) {
                aa.d(TAG, exception.getMessage());
            }
            return null;
        }
    }

    public void remove(CampaignEx campaignEx) {
        block4 : {
            if (campaignEx == null) {
                return;
            }
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(campaignEx.getRequestId());
                stringBuilder.append("_");
                stringBuilder.append(campaignEx.getId());
                stringBuilder.append("_");
                stringBuilder.append(campaignEx.getCampaignUnitId());
                String string2 = stringBuilder.toString();
                if (this.appletsModels.containsKey((Object)string2)) {
                    this.appletsModels.remove((Object)string2);
                    return;
                }
            }
            catch (Exception exception) {
                if (!MBridgeConstans.DEBUG) break block4;
                aa.d(TAG, exception.getMessage());
            }
        }
    }

    public void replace(AppletsModel appletsModel, CampaignEx campaignEx) {
        block5 : {
            if (campaignEx != null) {
                if (appletsModel == null) {
                    return;
                }
                try {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(campaignEx.getRequestId());
                    stringBuilder.append("_");
                    stringBuilder.append(campaignEx.getId());
                    stringBuilder.append("_");
                    stringBuilder.append(campaignEx.getCampaignUnitId());
                    String string2 = stringBuilder.toString();
                    if (this.appletsModels.containsKey((Object)string2)) {
                        this.appletsModels.remove((Object)string2);
                    }
                    this.appletsModels.put((Object)string2, (Object)appletsModel);
                    return;
                }
                catch (Exception exception) {
                    if (!MBridgeConstans.DEBUG) break block5;
                    aa.d(TAG, exception.getMessage());
                }
            }
        }
    }

    private static class SingletonHolder {
        private static final AppletModelManager INSTANCE = new AppletModelManager();

        private SingletonHolder() {
        }
    }

}

