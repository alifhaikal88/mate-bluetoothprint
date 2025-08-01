/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.ironsource.mediationsdk.logger;

public abstract class IronSourceLogger {
    int a;
    String b;

    IronSourceLogger(String string2) {
        this.b = string2;
        this.a = 0;
    }

    IronSourceLogger(String string2, int n2) {
        this.b = string2;
        this.a = n2;
    }

    public boolean equals(Object object) {
        if (object != null && object instanceof IronSourceLogger) {
            IronSourceLogger ironSourceLogger = (IronSourceLogger)object;
            String string2 = this.b;
            if (string2 != null && string2.equals((Object)ironSourceLogger.b)) {
                return true;
            }
        }
        return false;
    }

    public abstract void log(IronSourceTag var1, String var2, int var3);

    public abstract void logException(IronSourceTag var1, String var2, Throwable var3);

    public void setDebugLevel(int n2) {
        this.a = n2;
    }

    public class IronSourceLogLevel {
        public static final int ERROR = 3;
        public static final int INFO = 1;
        public static final int VERBOSE = 0;
        public static final int WARNING = 2;
        private /* synthetic */ IronSourceLogger a;

        public IronSourceLogLevel(IronSourceLogger ironSourceLogger) {
            this.a = ironSourceLogger;
        }
    }

    public static final class IronSourceTag
    extends Enum<IronSourceTag> {
        public static final /* enum */ IronSourceTag ADAPTER_API;
        public static final /* enum */ IronSourceTag ADAPTER_CALLBACK;
        public static final /* enum */ IronSourceTag API;
        public static final /* enum */ IronSourceTag CALLBACK;
        public static final /* enum */ IronSourceTag EVENT;
        public static final /* enum */ IronSourceTag INTERNAL;
        public static final /* enum */ IronSourceTag NATIVE;
        public static final /* enum */ IronSourceTag NETWORK;
        private static final /* synthetic */ IronSourceTag[] a;

        static {
            IronSourceTag ironSourceTag;
            IronSourceTag ironSourceTag2;
            IronSourceTag ironSourceTag3;
            IronSourceTag ironSourceTag4;
            IronSourceTag ironSourceTag5;
            IronSourceTag ironSourceTag6;
            IronSourceTag ironSourceTag7;
            IronSourceTag ironSourceTag8;
            API = ironSourceTag2 = new IronSourceTag();
            ADAPTER_API = ironSourceTag4 = new IronSourceTag();
            CALLBACK = ironSourceTag8 = new IronSourceTag();
            ADAPTER_CALLBACK = ironSourceTag7 = new IronSourceTag();
            NETWORK = ironSourceTag6 = new IronSourceTag();
            INTERNAL = ironSourceTag = new IronSourceTag();
            NATIVE = ironSourceTag3 = new IronSourceTag();
            EVENT = ironSourceTag5 = new IronSourceTag();
            a = new IronSourceTag[]{ironSourceTag2, ironSourceTag4, ironSourceTag8, ironSourceTag7, ironSourceTag6, ironSourceTag, ironSourceTag3, ironSourceTag5};
        }

        public static IronSourceTag valueOf(String string2) {
            return (IronSourceTag)Enum.valueOf(IronSourceTag.class, (String)string2);
        }

        public static IronSourceTag[] values() {
            return (IronSourceTag[])a.clone();
        }
    }

}

