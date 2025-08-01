/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 */
package com.bytedance.sdk.openadsdk.api;

import android.os.Bundle;
import java.util.Map;

public class PAGRequest {
    private String a;
    private Map<String, Object> b;
    private Bundle c = null;

    public final void addNetworkExtrasBundle(Class<?> class_, Bundle bundle) {
        if (this.c == null) {
            this.c = new Bundle();
        }
        this.c.putBundle(class_.getName(), bundle);
    }

    public String getAdString() {
        return this.a;
    }

    public Map<String, Object> getExtraInfo() {
        return this.b;
    }

    public Bundle getNetworkExtrasBundle() {
        return this.c;
    }

    public void setAdString(String string) {
        this.a = string;
    }

    public void setExtraInfo(Map<String, Object> map) {
        this.b = map;
    }
}

