/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.CloneNotSupportedException
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.client.json.rpc2;

import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

public class JsonRpcRequest
extends GenericData {
    @Key
    private Object id;
    @Key
    private final String jsonrpc = "2.0";
    @Key
    private String method;
    @Key
    private Object params;

    @Override
    public JsonRpcRequest clone() {
        return (JsonRpcRequest)super.clone();
    }

    public Object getId() {
        return this.id;
    }

    public String getMethod() {
        return this.method;
    }

    public Object getParameters() {
        return this.params;
    }

    public String getVersion() {
        return "2.0";
    }

    @Override
    public JsonRpcRequest set(String string, Object object) {
        return (JsonRpcRequest)super.set(string, object);
    }

    public void setId(Object object) {
        this.id = object;
    }

    public void setMethod(String string) {
        this.method = string;
    }

    public void setParameters(Object object) {
        this.params = object;
    }
}

