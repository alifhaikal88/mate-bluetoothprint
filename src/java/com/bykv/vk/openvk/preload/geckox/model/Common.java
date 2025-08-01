/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  com.bykv.vk.openvk.preload.a.a.c
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bykv.vk.openvk.preload.geckox.model;

import android.os.Build;
import com.bykv.vk.openvk.preload.a.a.c;

public class Common {
    @c(a="ac")
    public String ac;
    @c(a="aid")
    public long aid;
    @c(a="app_name")
    public String appName;
    @c(a="app_version")
    public String appVersion;
    @c(a="device_id")
    public String deviceId;
    @c(a="device_model")
    public String deviceModel;
    @c(a="device_platform")
    public String devicePlatform;
    @c(a="os")
    public int os = 0;
    @c(a="os_version")
    public String osVersion;
    @c(a="region")
    public String region;
    @c(a="sdk_version")
    public String sdkVersion;
    @c(a="uid")
    public String uid;

    public Common(long l2, String string2, String string3, String string4, String string5) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Build.VERSION.SDK_INT);
        this.osVersion = stringBuilder.toString();
        this.deviceModel = Build.MODEL;
        this.devicePlatform = "android";
        this.sdkVersion = "2.0.3-rc.9-pangle";
        this.aid = l2;
        this.appVersion = string2;
        this.deviceId = string3;
        this.appName = string4;
        this.ac = string5;
    }

    public Common(long l2, String string2, String string3, String string4, String string5, String string6, String string7) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Build.VERSION.SDK_INT);
        this.osVersion = stringBuilder.toString();
        this.deviceModel = Build.MODEL;
        this.devicePlatform = "android";
        this.sdkVersion = "2.0.3-rc.9-pangle";
        this.aid = l2;
        this.appVersion = string2;
        this.deviceId = string3;
        this.appName = string4;
        this.ac = string5;
        this.uid = string6;
        this.region = string7;
    }
}

