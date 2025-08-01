/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.splunk.mint;

import java.util.concurrent.ConcurrentHashMap;

class ExtraData
extends ConcurrentHashMap<String, Object> {
    private static final long serialVersionUID = -3516111185615801729L;

    public boolean addExtraData(String string2, Object object) {
        if (string2 != null && object != null) {
            this.put((Object)string2, object);
            return true;
        }
        return false;
    }

    public void clearData() {
        this.clear();
    }

    public ConcurrentHashMap<String, Object> getExtraData() {
        return this;
    }

    public boolean removeKey(String string2) {
        if (string2 != null && this.containsKey((Object)string2)) {
            this.remove((Object)string2);
            return true;
        }
        return false;
    }
}

