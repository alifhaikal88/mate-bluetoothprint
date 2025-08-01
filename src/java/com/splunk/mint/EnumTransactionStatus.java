/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.splunk.mint;

class EnumTransactionStatus {
    public static final byte CANCEL = 2;
    public static final byte FAIL = 1;
    public static final byte SUCCESS;

    EnumTransactionStatus() {
    }

    public static final String getStringFromEnum(byte by) {
        if (by == 0) {
            return "SUCCESS";
        }
        if (by == 1) {
            return "FAIL";
        }
        if (by == 2) {
            return "CANCEL";
        }
        return "NA";
    }
}

