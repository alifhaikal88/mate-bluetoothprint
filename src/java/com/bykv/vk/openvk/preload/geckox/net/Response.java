/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 */
package com.bykv.vk.openvk.preload.geckox.net;

import java.util.Map;

public class Response {
    public final String body;
    public final int code;
    public final Map<String, String> headers;
    public final String msg;

    public Response(Map<String, String> map, String string, int n2, String string2) {
        this.headers = map;
        this.body = string;
        this.code = n2;
        this.msg = string2;
    }
}

