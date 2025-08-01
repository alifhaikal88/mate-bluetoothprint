/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  com.applovin.mediation.MaxAdFormat
 *  java.lang.Boolean
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.mediation.adapter;

import android.app.Activity;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;

public interface MaxAdapter {
    public String getAdapterVersion();

    public String getSdkVersion();

    public void initialize(MaxAdapterInitializationParameters var1, Activity var2, OnCompletionListener var3);

    public boolean isBeta();

    public void onDestroy();

    public Boolean shouldCollectSignalsOnUiThread();

    public Boolean shouldInitializeOnUiThread();

    public Boolean shouldLoadAdsOnUiThread(MaxAdFormat var1);

    public Boolean shouldShowAdsOnUiThread(MaxAdFormat var1);

    public static final class InitializationStatus
    extends Enum<InitializationStatus> {
        private static final /* synthetic */ InitializationStatus[] $VALUES;
        public static final /* enum */ InitializationStatus DOES_NOT_APPLY;
        public static final /* enum */ InitializationStatus INITIALIZED_FAILURE;
        public static final /* enum */ InitializationStatus INITIALIZED_SUCCESS;
        public static final /* enum */ InitializationStatus INITIALIZED_UNKNOWN;
        public static final /* enum */ InitializationStatus INITIALIZING;
        public static final /* enum */ InitializationStatus NOT_INITIALIZED;
        private final int code;

        static {
            InitializationStatus initializationStatus;
            InitializationStatus initializationStatus2;
            InitializationStatus initializationStatus3;
            InitializationStatus initializationStatus4;
            InitializationStatus initializationStatus5;
            InitializationStatus initializationStatus6;
            NOT_INITIALIZED = initializationStatus5 = new InitializationStatus(-4);
            DOES_NOT_APPLY = initializationStatus6 = new InitializationStatus(-3);
            INITIALIZING = initializationStatus3 = new InitializationStatus(-2);
            INITIALIZED_UNKNOWN = initializationStatus4 = new InitializationStatus(-1);
            INITIALIZED_FAILURE = initializationStatus = new InitializationStatus(0);
            INITIALIZED_SUCCESS = initializationStatus2 = new InitializationStatus(1);
            $VALUES = new InitializationStatus[]{initializationStatus5, initializationStatus6, initializationStatus3, initializationStatus4, initializationStatus, initializationStatus2};
        }

        private InitializationStatus(int n3) {
            this.code = n3;
        }

        public static InitializationStatus valueOf(String string2) {
            return (InitializationStatus)Enum.valueOf(InitializationStatus.class, (String)string2);
        }

        public static InitializationStatus[] values() {
            return (InitializationStatus[])$VALUES.clone();
        }

        public int getCode() {
            return this.code;
        }
    }

    public static interface OnCompletionListener {
        public void onCompletion(InitializationStatus var1, String var2);
    }

}

