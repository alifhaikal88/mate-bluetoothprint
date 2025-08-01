/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 */
package com.google.api.client.googleapis.auth.oauth2;

class SystemEnvironmentProvider {
    static final SystemEnvironmentProvider INSTANCE = new SystemEnvironmentProvider();

    SystemEnvironmentProvider() {
    }

    String getEnv(String string) {
        return System.getenv((String)string);
    }

    boolean getEnvEquals(String string, String string2) {
        return System.getenv().containsKey((Object)string) && System.getenv((String)string).equals((Object)string2);
    }
}

