/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.splunk.mint;

class EnumActionType {
    public static final byte error = 0;
    public static final byte event = 1;
    public static final byte gnip = 3;
    public static final byte log = 9;
    public static final byte memorytrim = 11;
    public static final byte network = 6;
    public static final byte performance = 7;
    public static final byte ping = 2;
    public static final byte timer = 10;
    public static final byte trstart = 4;
    public static final byte trstop = 5;
    public static final byte view = 8;

    EnumActionType() {
    }

    public static final String getStringFromType(byte by) {
        if (by == 0) {
            return "error";
        }
        if (by == 1) {
            return "event";
        }
        if (by == 2) {
            return "ping";
        }
        if (by == 3) {
            return "gnip";
        }
        if (by == 4) {
            return "trstart";
        }
        if (by == 5) {
            return "trstop";
        }
        if (by == 6) {
            return "network";
        }
        if (by == 7) {
            return "performance";
        }
        if (by == 8) {
            return "view";
        }
        if (by == 9) {
            return "log";
        }
        if (by == 10) {
            return "timer";
        }
        if (by == 11) {
            return "memorytrim";
        }
        return "NA";
    }
}

