/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.download.DownloadResourceType
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.net.MalformedURLException
 *  java.net.URL
 *  java.util.HashMap
 *  java.util.Map
 */
package com.mbridge.msdk.foundation.download;

import com.mbridge.msdk.foundation.download.DownloadResourceType;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class DownloadMessage<T> {
    private T campaign;
    private boolean checkMD5 = false;
    private int downloadRate = 100;
    private DownloadResourceType downloadResourceType;
    private String downloadUrl;
    private Map<String, Object> extraData;
    private String md5 = "";
    private String resourceUrl;
    private String saveFileName;
    private String saveFilePath;

    public DownloadMessage(T t2, String string2, String string3, int n2, DownloadResourceType downloadResourceType) {
        this.campaign = t2;
        this.downloadUrl = string2;
        this.saveFileName = string3;
        this.downloadRate = n2;
        this.downloadResourceType = downloadResourceType;
        try {
            URL uRL = new URL(string2);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(uRL.getProtocol());
            stringBuilder.append("://");
            stringBuilder.append(uRL.getHost());
            stringBuilder.append(uRL.getPath());
            this.resourceUrl = stringBuilder.toString();
            return;
        }
        catch (MalformedURLException malformedURLException) {
            this.resourceUrl = "";
            return;
        }
    }

    public void addExtra(String string2, Object object) {
        if (this.extraData == null) {
            this.extraData = new HashMap(4);
        }
        this.extraData.put((Object)string2, object);
    }

    public T getCampaign() {
        return this.campaign;
    }

    public int getDownloadRate() {
        return this.downloadRate;
    }

    public DownloadResourceType getDownloadResourceType() {
        return this.downloadResourceType;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public Object getExtra(String string2) {
        Map<String, Object> map = this.extraData;
        if (map != null && map.containsKey((Object)string2)) {
            return this.extraData.get((Object)string2);
        }
        return null;
    }

    public String getMd5() {
        return this.md5;
    }

    public String getResourceUrl() {
        return this.resourceUrl;
    }

    public String getSaveFileName() {
        return this.saveFileName;
    }

    public String getSaveFilePath() {
        return this.saveFilePath;
    }

    public boolean isCheckMD5() {
        return this.checkMD5;
    }

    public void setCheckMD5(boolean bl) {
        this.checkMD5 = bl;
    }

    public void setDownloadRate(int n2) {
        this.downloadRate = n2;
    }

    public void setMd5(String string2) {
        this.md5 = string2;
    }

    public void setSaveFilePath(String string2) {
        this.saveFilePath = string2;
    }
}

