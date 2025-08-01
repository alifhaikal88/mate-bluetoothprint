/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.store.gpbl;

public final class BillingResultResponseCode
extends Enum<BillingResultResponseCode> {
    private static final /* synthetic */ BillingResultResponseCode[] $VALUES;
    public static final /* enum */ BillingResultResponseCode BILLING_UNAVAILABLE;
    public static final /* enum */ BillingResultResponseCode DEVELOPER_ERROR;
    public static final /* enum */ BillingResultResponseCode ERROR;
    public static final /* enum */ BillingResultResponseCode FEATURE_NOT_SUPPORTED;
    public static final /* enum */ BillingResultResponseCode ITEM_ALREADY_OWNED;
    public static final /* enum */ BillingResultResponseCode ITEM_NOT_OWNED;
    public static final /* enum */ BillingResultResponseCode ITEM_UNAVAILABLE;
    public static final /* enum */ BillingResultResponseCode OK;
    public static final /* enum */ BillingResultResponseCode SERVICE_DISCONNECTED;
    public static final /* enum */ BillingResultResponseCode SERVICE_TIMEOUT;
    public static final /* enum */ BillingResultResponseCode SERVICE_UNAVAILABLE;
    public static final /* enum */ BillingResultResponseCode USER_CANCELED;
    private final int _responseCode;

    static {
        BillingResultResponseCode billingResultResponseCode;
        BillingResultResponseCode billingResultResponseCode2;
        BillingResultResponseCode billingResultResponseCode3;
        BillingResultResponseCode billingResultResponseCode4;
        BillingResultResponseCode billingResultResponseCode5;
        BillingResultResponseCode billingResultResponseCode6;
        BillingResultResponseCode billingResultResponseCode7;
        BillingResultResponseCode billingResultResponseCode8;
        BillingResultResponseCode billingResultResponseCode9;
        BillingResultResponseCode billingResultResponseCode10;
        BillingResultResponseCode billingResultResponseCode11;
        BillingResultResponseCode billingResultResponseCode12;
        SERVICE_TIMEOUT = billingResultResponseCode12 = new BillingResultResponseCode(-3);
        FEATURE_NOT_SUPPORTED = billingResultResponseCode4 = new BillingResultResponseCode(-2);
        SERVICE_DISCONNECTED = billingResultResponseCode8 = new BillingResultResponseCode(-1);
        OK = billingResultResponseCode11 = new BillingResultResponseCode(0);
        USER_CANCELED = billingResultResponseCode2 = new BillingResultResponseCode(1);
        SERVICE_UNAVAILABLE = billingResultResponseCode5 = new BillingResultResponseCode(2);
        BILLING_UNAVAILABLE = billingResultResponseCode9 = new BillingResultResponseCode(3);
        ITEM_UNAVAILABLE = billingResultResponseCode7 = new BillingResultResponseCode(4);
        DEVELOPER_ERROR = billingResultResponseCode = new BillingResultResponseCode(5);
        ERROR = billingResultResponseCode6 = new BillingResultResponseCode(6);
        ITEM_ALREADY_OWNED = billingResultResponseCode3 = new BillingResultResponseCode(7);
        ITEM_NOT_OWNED = billingResultResponseCode10 = new BillingResultResponseCode(8);
        $VALUES = new BillingResultResponseCode[]{billingResultResponseCode12, billingResultResponseCode4, billingResultResponseCode8, billingResultResponseCode11, billingResultResponseCode2, billingResultResponseCode5, billingResultResponseCode9, billingResultResponseCode7, billingResultResponseCode, billingResultResponseCode6, billingResultResponseCode3, billingResultResponseCode10};
    }

    private BillingResultResponseCode(int n3) {
        this._responseCode = n3;
    }

    public static BillingResultResponseCode fromResponseCode(int n2) {
        for (BillingResultResponseCode billingResultResponseCode : BillingResultResponseCode.values()) {
            if (billingResultResponseCode.getResponseCode() != n2) continue;
            return billingResultResponseCode;
        }
        return null;
    }

    public static BillingResultResponseCode valueOf(String string) {
        return (BillingResultResponseCode)Enum.valueOf(BillingResultResponseCode.class, (String)string);
    }

    public static BillingResultResponseCode[] values() {
        return (BillingResultResponseCode[])$VALUES.clone();
    }

    public int getResponseCode() {
        return this._responseCode;
    }
}

