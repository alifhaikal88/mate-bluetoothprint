/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.SystemClock
 *  com.bykv.vk.openvk.preload.a.a.c
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 */
package com.bykv.vk.openvk.preload.falconx.statistic;

import android.os.SystemClock;
import com.bykv.vk.openvk.preload.a.a.c;

public class InterceptorModel {
    @c(a="ac")
    public String ac;
    @c(a="access_key")
    public String accessKey;
    @c(a="channel")
    public String channel;
    @c(a="err_code")
    public String errCode;
    @c(a="err_msg")
    public String errMsg;
    @c(a="log_id")
    public String logId;
    @c(a="mime_type")
    public String mimeType;
    @c(a="offline_duration")
    public Long offlineDuration;
    @c(a="offline_rule")
    public String offlineRule;
    @c(a="offline_status")
    public Integer offlineStatus;
    @c(a="online_duration")
    public Long onlineDuration;
    @c(a="page_url")
    public String pageUrl;
    @c(a="pkg_version")
    public Long pkgVersion;
    @c(a="res_root_dir")
    public String resRootDir;
    public Long startTime = SystemClock.uptimeMillis();
    @c(a="resource_url")
    public String url;

    public void loadFinish(boolean bl) {
        if (bl) {
            this.offlineDuration = SystemClock.uptimeMillis() - this.startTime;
            this.offlineStatus = 1;
            return;
        }
        this.offlineStatus = 0;
    }

    public void setErrorCode(String string2) {
        this.errCode = string2;
    }

    public void setErrorMsg(String string2) {
        this.errMsg = string2;
    }
}

