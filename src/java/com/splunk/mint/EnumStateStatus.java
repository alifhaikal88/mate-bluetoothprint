/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.splunk.mint;

class EnumStateStatus {
    public static final byte NA = 2;
    public static final byte OFF = 1;
    public static final byte ON;

    EnumStateStatus() {
    }

    public static final String getStringFromStatus(byte by) {
        if (by == 0) {
            return "ON";
        }
        if (by == 1) {
            return "OFF";
        }
        if (by == 2) {
            // empty if block
        }
        return "NA";
    }
}

