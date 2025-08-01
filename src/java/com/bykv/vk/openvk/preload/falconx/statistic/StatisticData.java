/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.a.c
 *  com.bykv.vk.openvk.preload.falconx.statistic.Common
 *  com.bykv.vk.openvk.preload.falconx.statistic.InterceptorModel
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.bykv.vk.openvk.preload.falconx.statistic;

import com.bykv.vk.openvk.preload.a.a.c;
import com.bykv.vk.openvk.preload.falconx.statistic.Common;
import com.bykv.vk.openvk.preload.falconx.statistic.InterceptorModel;
import java.util.List;

public class StatisticData {
    public static final String ERROR_CODE_IO_ERROR = "101";
    public static final String ERROR_CODE_NOT_FOUND = "100";
    @c(a="common")
    public Common mCommon;
    @c(a="offline")
    public List<InterceptorModel> offline;
}

