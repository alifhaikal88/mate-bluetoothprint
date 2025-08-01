/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.store;

public final class StoreEvent
extends Enum<StoreEvent> {
    private static final /* synthetic */ StoreEvent[] $VALUES;
    public static final /* enum */ StoreEvent DISCONNECTED_RESULT;
    public static final /* enum */ StoreEvent INITIALIZATION_REQUEST_FAILED;
    public static final /* enum */ StoreEvent INITIALIZATION_REQUEST_RESULT;
    public static final /* enum */ StoreEvent IS_FEATURE_SUPPORTED_REQUEST_ERROR;
    public static final /* enum */ StoreEvent IS_FEATURE_SUPPORTED_REQUEST_RESULT;
    public static final /* enum */ StoreEvent PURCHASES_ON_RESUME_ERROR;
    public static final /* enum */ StoreEvent PURCHASES_ON_RESUME_RESULT;
    public static final /* enum */ StoreEvent PURCHASES_REQUEST_ERROR;
    public static final /* enum */ StoreEvent PURCHASES_REQUEST_RESULT;
    public static final /* enum */ StoreEvent PURCHASES_UPDATED_ERROR;
    public static final /* enum */ StoreEvent PURCHASES_UPDATED_RESULT;
    public static final /* enum */ StoreEvent PURCHASE_HISTORY_LIST_REQUEST_ERROR;
    public static final /* enum */ StoreEvent PURCHASE_HISTORY_LIST_REQUEST_RESULT;
    public static final /* enum */ StoreEvent SKU_DETAILS_LIST_REQUEST_ERROR;
    public static final /* enum */ StoreEvent SKU_DETAILS_LIST_REQUEST_RESULT;

    static {
        StoreEvent storeEvent;
        StoreEvent storeEvent2;
        StoreEvent storeEvent3;
        StoreEvent storeEvent4;
        StoreEvent storeEvent5;
        StoreEvent storeEvent6;
        StoreEvent storeEvent7;
        StoreEvent storeEvent8;
        StoreEvent storeEvent9;
        StoreEvent storeEvent10;
        StoreEvent storeEvent11;
        StoreEvent storeEvent12;
        StoreEvent storeEvent13;
        StoreEvent storeEvent14;
        StoreEvent storeEvent15;
        INITIALIZATION_REQUEST_RESULT = storeEvent8 = new StoreEvent();
        INITIALIZATION_REQUEST_FAILED = storeEvent11 = new StoreEvent();
        DISCONNECTED_RESULT = storeEvent13 = new StoreEvent();
        PURCHASES_ON_RESUME_RESULT = storeEvent4 = new StoreEvent();
        PURCHASES_ON_RESUME_ERROR = storeEvent7 = new StoreEvent();
        PURCHASES_UPDATED_RESULT = storeEvent15 = new StoreEvent();
        PURCHASES_UPDATED_ERROR = storeEvent3 = new StoreEvent();
        PURCHASES_REQUEST_RESULT = storeEvent5 = new StoreEvent();
        PURCHASES_REQUEST_ERROR = storeEvent = new StoreEvent();
        PURCHASE_HISTORY_LIST_REQUEST_RESULT = storeEvent9 = new StoreEvent();
        PURCHASE_HISTORY_LIST_REQUEST_ERROR = storeEvent10 = new StoreEvent();
        SKU_DETAILS_LIST_REQUEST_RESULT = storeEvent6 = new StoreEvent();
        SKU_DETAILS_LIST_REQUEST_ERROR = storeEvent2 = new StoreEvent();
        IS_FEATURE_SUPPORTED_REQUEST_RESULT = storeEvent12 = new StoreEvent();
        IS_FEATURE_SUPPORTED_REQUEST_ERROR = storeEvent14 = new StoreEvent();
        $VALUES = new StoreEvent[]{storeEvent8, storeEvent11, storeEvent13, storeEvent4, storeEvent7, storeEvent15, storeEvent3, storeEvent5, storeEvent, storeEvent9, storeEvent10, storeEvent6, storeEvent2, storeEvent12, storeEvent14};
    }

    public static StoreEvent valueOf(String string) {
        return (StoreEvent)Enum.valueOf(StoreEvent.class, (String)string);
    }

    public static StoreEvent[] values() {
        return (StoreEvent[])$VALUES.clone();
    }
}

