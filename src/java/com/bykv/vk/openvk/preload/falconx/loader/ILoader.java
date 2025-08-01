/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.InputStream
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 */
package com.bykv.vk.openvk.preload.falconx.loader;

import java.io.InputStream;
import java.util.Map;

public interface ILoader {
    public boolean exist(String var1) throws Exception;

    public Map<String, Long> getChannelVersion();

    public InputStream getInputStream(String var1) throws Exception;

    public String getResRootDir();

    public void release() throws Exception;
}

