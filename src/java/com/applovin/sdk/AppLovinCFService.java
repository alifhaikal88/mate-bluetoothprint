/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  com.applovin.sdk.AppLovinCFError
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.sdk;

import android.app.Activity;
import com.applovin.sdk.AppLovinCFError;

public interface AppLovinCFService {
    public CFType getCFType();

    public void scf(Activity var1, OnCFCompletionCallback var2);

    public static final class CFType
    extends Enum<CFType> {
        public static final /* enum */ CFType DETAILED;
        public static final /* enum */ CFType STANDARD;
        public static final /* enum */ CFType UNKNOWN;
        private static final /* synthetic */ CFType[] a;

        static {
            CFType cFType;
            CFType cFType2;
            CFType cFType3;
            UNKNOWN = cFType2 = new CFType();
            STANDARD = cFType3 = new CFType();
            DETAILED = cFType = new CFType();
            a = new CFType[]{cFType2, cFType3, cFType};
        }

        public static CFType valueOf(String string) {
            return (CFType)Enum.valueOf(CFType.class, (String)string);
        }

        public static CFType[] values() {
            return (CFType[])a.clone();
        }
    }

    public static interface OnCFCompletionCallback {
        public void onFlowCompleted(AppLovinCFError var1);
    }

}

