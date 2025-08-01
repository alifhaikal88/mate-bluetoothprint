/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  dalvik.annotation.MethodParameters
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package net.openid.appauth.internal;

import android.util.Log;
import dalvik.annotation.MethodParameters;
import net.openid.appauth.Preconditions;

public final class Logger {
    static final String LOG_TAG = "AppAuth";
    private static Logger sInstance;
    private final LogWrapper mLog;
    private final int mLogLevel;

    @MethodParameters(accessFlags={0}, names={"log"})
    Logger(LogWrapper logWrapper) {
        int n2;
        this.mLog = Preconditions.checkNotNull(logWrapper);
        for (n2 = 7; n2 >= 2 && this.mLog.isLoggable(LOG_TAG, n2); --n2) {
        }
        this.mLogLevel = n2 + 1;
    }

    @MethodParameters(accessFlags={0, 0}, names={"message", "messageParams"})
    public static /* varargs */ void debug(String string2, Object ... arrobject) {
        Logger.getInstance().log(3, null, string2, arrobject);
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"tr", "message", "messageParams"})
    public static /* varargs */ void debugWithStack(Throwable throwable, String string2, Object ... arrobject) {
        Logger.getInstance().log(3, throwable, string2, arrobject);
    }

    @MethodParameters(accessFlags={0, 0}, names={"message", "messageParams"})
    public static /* varargs */ void error(String string2, Object ... arrobject) {
        Logger.getInstance().log(6, null, string2, arrobject);
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"tr", "message", "messageParams"})
    public static /* varargs */ void errorWithStack(Throwable throwable, String string2, Object ... arrobject) {
        Logger.getInstance().log(6, throwable, string2, arrobject);
    }

    public static Logger getInstance() {
        Class<Logger> class_ = Logger.class;
        synchronized (Logger.class) {
            if (sInstance == null) {
                sInstance = new Logger(AndroidLogWrapper.INSTANCE);
            }
            Logger logger = sInstance;
            // ** MonitorExit[var2] (shouldn't be in output)
            return logger;
        }
    }

    @MethodParameters(accessFlags={0, 0}, names={"message", "messageParams"})
    public static /* varargs */ void info(String string2, Object ... arrobject) {
        Logger.getInstance().log(4, null, string2, arrobject);
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"tr", "message", "messageParams"})
    public static /* varargs */ void infoWithStack(Throwable throwable, String string2, Object ... arrobject) {
        Logger.getInstance().log(4, throwable, string2, arrobject);
    }

    @MethodParameters(accessFlags={0}, names={"logger"})
    public static void setInstance(Logger logger) {
        Class<Logger> class_ = Logger.class;
        synchronized (Logger.class) {
            sInstance = logger;
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return;
        }
    }

    @MethodParameters(accessFlags={0, 0}, names={"message", "messageParams"})
    public static /* varargs */ void verbose(String string2, Object ... arrobject) {
        Logger.getInstance().log(2, null, string2, arrobject);
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"tr", "message", "messageParams"})
    public static /* varargs */ void verboseWithStack(Throwable throwable, String string2, Object ... arrobject) {
        Logger.getInstance().log(2, throwable, string2, arrobject);
    }

    @MethodParameters(accessFlags={0, 0}, names={"message", "messageParams"})
    public static /* varargs */ void warn(String string2, Object ... arrobject) {
        Logger.getInstance().log(5, null, string2, arrobject);
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"tr", "message", "messageParams"})
    public static /* varargs */ void warnWithStack(Throwable throwable, String string2, Object ... arrobject) {
        Logger.getInstance().log(5, throwable, string2, arrobject);
    }

    @MethodParameters(accessFlags={0, 0, 0, 0}, names={"level", "tr", "message", "messageParams"})
    public /* varargs */ void log(int n2, Throwable throwable, String string2, Object ... arrobject) {
        if (this.mLogLevel > n2) {
            return;
        }
        if (arrobject != null && arrobject.length >= 1) {
            string2 = String.format((String)string2, (Object[])arrobject);
        }
        if (throwable != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append("\n");
            stringBuilder.append(this.mLog.getStackTraceString(throwable));
            string2 = stringBuilder.toString();
        }
        this.mLog.println(n2, LOG_TAG, string2);
    }

    private static final class AndroidLogWrapper
    implements LogWrapper {
        private static final AndroidLogWrapper INSTANCE = new AndroidLogWrapper();

        private AndroidLogWrapper() {
        }

        @MethodParameters(accessFlags={0}, names={"tr"})
        @Override
        public String getStackTraceString(Throwable throwable) {
            return Log.getStackTraceString((Throwable)throwable);
        }

        @MethodParameters(accessFlags={0, 0}, names={"tag", "level"})
        @Override
        public boolean isLoggable(String string2, int n2) {
            return Log.isLoggable((String)string2, (int)n2);
        }

        @MethodParameters(accessFlags={0, 0, 0}, names={"level", "tag", "message"})
        @Override
        public void println(int n2, String string2, String string3) {
            Log.println((int)n2, (String)string2, (String)string3);
        }
    }

    public static interface LogWrapper {
        @MethodParameters(accessFlags={0}, names={"tr"})
        public String getStackTraceString(Throwable var1);

        @MethodParameters(accessFlags={0, 0}, names={"tag", "level"})
        public boolean isLoggable(String var1, int var2);

        @MethodParameters(accessFlags={0, 0, 0}, names={"level", "tag", "message"})
        public void println(int var1, String var2, String var3);
    }

}

