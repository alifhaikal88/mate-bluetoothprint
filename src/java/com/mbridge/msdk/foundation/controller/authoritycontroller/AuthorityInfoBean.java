/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.foundation.controller.authoritycontroller;

import com.mbridge.msdk.foundation.a.a.a;

public class AuthorityInfoBean {
    protected final AuthorityInfoBean a(int n2) {
        a.a().a("authority_general_data", String.valueOf((int)n2));
        a.a().a("authority_device_id", String.valueOf((int)n2));
        a.a().a("authority_serial_id", String.valueOf((int)n2));
        return this;
    }

    protected final AuthorityInfoBean b(int n2) {
        a.a().a("authority_general_data", String.valueOf((int)n2));
        return this;
    }

    protected final AuthorityInfoBean c(int n2) {
        a.a().a("authority_device_id", String.valueOf((int)n2));
        return this;
    }

    protected final AuthorityInfoBean d(int n2) {
        a.a().a("authority_serial_id", String.valueOf((int)n2));
        return this;
    }

    protected final AuthorityInfoBean e(int n2) {
        a.a().a("authority_other", String.valueOf((int)n2));
        return this;
    }

    public int getAuthDeviceIdStatus() {
        if (!a.a().b("authority_device_id").equals((Object)"")) {
            return Integer.parseInt((String)a.a().b("authority_device_id"));
        }
        return 1;
    }

    public int getAuthGenDataStatus() {
        if (!a.a().b("authority_general_data").equals((Object)"")) {
            return Integer.parseInt((String)a.a().b("authority_general_data"));
        }
        return 1;
    }

    public int getAuthSerialIdStatus() {
        if (!a.a().b("authority_serial_id").equals((Object)"")) {
            return Integer.parseInt((String)a.a().b("authority_serial_id"));
        }
        return 1;
    }
}

