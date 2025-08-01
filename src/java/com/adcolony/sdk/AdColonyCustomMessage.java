/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.h0
 *  com.adcolony.sdk.z0
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.adcolony.sdk;

import com.adcolony.sdk.AdColony;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.z0;

public class AdColonyCustomMessage {
    private String a;
    private String b;

    public AdColonyCustomMessage(String string2, String string3) {
        if (z0.e((String)string2) || z0.e((String)string3)) {
            this.a = string2;
            this.b = string3;
        }
    }

    public String getMessage() {
        return this.b;
    }

    public String getType() {
        return this.a;
    }

    public void send() {
        AdColony.a(new Runnable(){

            public void run() {
                AdColony.b();
                f1 f12 = c0.b();
                c0.a((f1)f12, (String)"type", (String)AdColonyCustomMessage.this.a);
                c0.a((f1)f12, (String)"message", (String)AdColonyCustomMessage.this.b);
                new h0("CustomMessage.native_send", 1, f12).c();
            }
        });
    }

    public AdColonyCustomMessage set(String string2, String string3) {
        this.a = string2;
        this.b = string3;
        return this;
    }

}

