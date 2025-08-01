/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Pair
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.bykv.vk.openvk.preload.geckox.net;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import java.util.List;

public interface INetWork {
    public Response doGet(String var1) throws Exception;

    public Response doPost(String var1, String var2) throws Exception;

    public Response doPost(String var1, List<Pair<String, String>> var2) throws Exception;

    public void downloadFile(String var1, long var2, BufferOutputStream var4) throws Exception;
}

