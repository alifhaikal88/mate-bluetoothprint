/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.unity3d.services.core.log.DeviceLogEntry
 *  com.unity3d.services.core.log.DeviceLogLevel
 *  java.io.File
 *  java.lang.Class
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.StackTraceElement
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 *  java.util.HashMap
 */
package com.unity3d.services.core.log;

import android.util.Log;
import com.unity3d.services.core.log.DeviceLogEntry;
import com.unity3d.services.core.log.DeviceLogLevel;
import java.io.File;
import java.lang.reflect.Method;
import java.util.HashMap;

public class DeviceLog {
    private static boolean FORCE_DEBUG_LOG = false;
    public static final int LOGLEVEL_DEBUG = 8;
    private static final int LOGLEVEL_ERROR = 1;
    public static final int LOGLEVEL_INFO = 4;
    private static final int LOGLEVEL_WARNING = 2;
    private static boolean LOG_DEBUG = true;
    private static boolean LOG_ERROR = true;
    private static boolean LOG_INFO = true;
    private static boolean LOG_WARNING = true;
    private static final int MAX_DEBUG_MSG_LENGTH = 3072;
    private static final HashMap<UnityAdsLogLevel, DeviceLogLevel> _deviceLogLevel;

    static {
        HashMap hashMap;
        _deviceLogLevel = hashMap = new HashMap();
        if (hashMap.size() == 0) {
            hashMap.put((Object)UnityAdsLogLevel.INFO, (Object)new DeviceLogLevel("i"));
            hashMap.put((Object)UnityAdsLogLevel.DEBUG, (Object)new DeviceLogLevel("d"));
            hashMap.put((Object)UnityAdsLogLevel.WARNING, (Object)new DeviceLogLevel("w"));
            hashMap.put((Object)UnityAdsLogLevel.ERROR, (Object)new DeviceLogLevel("e"));
        }
        if (new File("/data/local/tmp/UnityAdsForceDebugMode").exists()) {
            FORCE_DEBUG_LOG = true;
        }
    }

    private static String checkMessage(String string) {
        if (string == null || string.length() == 0) {
            string = "DO NOT USE EMPTY MESSAGES, use DeviceLog.entered() instead";
        }
        return string;
    }

    private static DeviceLogEntry createLogEntry(UnityAdsLogLevel unityAdsLogLevel, String string) {
        StackTraceElement[] arrstackTraceElement = Thread.currentThread().getStackTrace();
        DeviceLogLevel deviceLogLevel = DeviceLog.getLogLevel(unityAdsLogLevel);
        DeviceLogEntry deviceLogEntry = null;
        if (deviceLogLevel != null) {
            int n;
            boolean bl = false;
            for (n = 0; n < arrstackTraceElement.length; ++n) {
                StackTraceElement stackTraceElement = arrstackTraceElement[n];
                if (stackTraceElement.getClassName().equals((Object)DeviceLog.class.getName())) {
                    bl = true;
                }
                if (!stackTraceElement.getClassName().equals((Object)DeviceLog.class.getName()) && bl) break;
            }
            StackTraceElement stackTraceElement = n < arrstackTraceElement.length ? arrstackTraceElement[n] : null;
            deviceLogEntry = null;
            if (stackTraceElement != null) {
                deviceLogEntry = new DeviceLogEntry(deviceLogLevel, string, stackTraceElement);
            }
        }
        return deviceLogEntry;
    }

    public static void debug(String string) {
        if (!DeviceLog.isDebugEnabled()) {
            return;
        }
        if (string.length() > 3072) {
            DeviceLog.debug(string.substring(0, 3072));
            if (string.length() < 30720) {
                DeviceLog.debug(string.substring(3072));
            }
            return;
        }
        DeviceLog.write(UnityAdsLogLevel.DEBUG, DeviceLog.checkMessage(string));
    }

    public static /* varargs */ void debug(String string, Object ... arrobject) {
        if (!DeviceLog.isDebugEnabled()) {
            return;
        }
        DeviceLog.debug(String.format((String)string, (Object[])arrobject));
    }

    public static void entered() {
        DeviceLog.debug("ENTERED METHOD");
    }

    public static void error(String string) {
        DeviceLog.write(UnityAdsLogLevel.ERROR, DeviceLog.checkMessage(string));
    }

    public static /* varargs */ void error(String string, Object ... arrobject) {
        DeviceLog.error(String.format((String)string, (Object[])arrobject));
    }

    public static void exception(String string, Exception exception) {
        String string2 = "";
        if (string != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(string);
            string2 = stringBuilder.toString();
        }
        if (exception != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(": ");
            stringBuilder.append(exception.getMessage());
            string2 = stringBuilder.toString();
        }
        if (exception != null && exception.getCause() != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(": ");
            stringBuilder.append(exception.getCause().getMessage());
            string2 = stringBuilder.toString();
        }
        DeviceLog.write(UnityAdsLogLevel.ERROR, string2);
    }

    private static DeviceLogLevel getLogLevel(UnityAdsLogLevel unityAdsLogLevel) {
        return (DeviceLogLevel)_deviceLogLevel.get((Object)unityAdsLogLevel);
    }

    public static void info(String string) {
        DeviceLog.write(UnityAdsLogLevel.INFO, DeviceLog.checkMessage(string));
    }

    public static /* varargs */ void info(String string, Object ... arrobject) {
        DeviceLog.info(String.format((String)string, (Object[])arrobject));
    }

    private static boolean isDebugEnabled() {
        return LOG_DEBUG || FORCE_DEBUG_LOG;
        {
        }
    }

    public static void setLogLevel(int n) {
        if (n >= 8) {
            LOG_ERROR = true;
            LOG_WARNING = true;
            LOG_INFO = true;
            LOG_DEBUG = true;
            return;
        }
        if (n >= 4) {
            LOG_ERROR = true;
            LOG_WARNING = true;
            LOG_INFO = true;
            LOG_DEBUG = false;
            return;
        }
        if (n >= 2) {
            LOG_ERROR = true;
            LOG_WARNING = true;
            LOG_INFO = false;
            LOG_DEBUG = false;
            return;
        }
        if (n >= 1) {
            LOG_ERROR = true;
            LOG_WARNING = false;
            LOG_INFO = false;
            LOG_DEBUG = false;
            return;
        }
        LOG_ERROR = false;
        LOG_WARNING = false;
        LOG_INFO = false;
        LOG_DEBUG = false;
    }

    public static void warning(String string) {
        DeviceLog.write(UnityAdsLogLevel.WARNING, DeviceLog.checkMessage(string));
    }

    public static /* varargs */ void warning(String string, Object ... arrobject) {
        DeviceLog.warning(String.format((String)string, (Object[])arrobject));
    }

    private static void write(UnityAdsLogLevel unityAdsLogLevel, String string) {
        int n;
        int n2 = 1.$SwitchMap$com$unity3d$services$core$log$DeviceLog$UnityAdsLogLevel[unityAdsLogLevel.ordinal()];
        boolean bl = n2 != (n = 1) ? (n2 != 2 ? (n2 != 3 ? (n2 != 4 ? true : LOG_ERROR) : LOG_WARNING) : LOG_DEBUG) : LOG_INFO;
        if (!FORCE_DEBUG_LOG) {
            n = bl ? 1 : 0;
        }
        if (n != 0) {
            DeviceLog.writeToLog(DeviceLog.createLogEntry(unityAdsLogLevel, string));
        }
    }

    private static void writeToLog(DeviceLogEntry deviceLogEntry) {
        if (deviceLogEntry != null && deviceLogEntry.getLogLevel() != null) {
            Method method;
            try {
                method = Log.class.getMethod(deviceLogEntry.getLogLevel().getReceivingMethodName(), new Class[]{String.class, String.class});
            }
            catch (Exception exception) {
                Log.e((String)"UnityAds", (String)"Writing to log failed!", (Throwable)exception);
                method = null;
            }
            if (method != null) {
                try {
                    Object[] arrobject = new Object[]{deviceLogEntry.getLogLevel().getLogTag(), deviceLogEntry.getParsedMessage()};
                    method.invoke(null, arrobject);
                    return;
                }
                catch (Exception exception) {
                    Log.e((String)"UnityAds", (String)"Writing to log failed!", (Throwable)exception);
                }
            }
        }
    }

    public static final class UnityAdsLogLevel
    extends Enum<UnityAdsLogLevel> {
        private static final /* synthetic */ UnityAdsLogLevel[] $VALUES;
        public static final /* enum */ UnityAdsLogLevel DEBUG;
        public static final /* enum */ UnityAdsLogLevel ERROR;
        public static final /* enum */ UnityAdsLogLevel INFO;
        public static final /* enum */ UnityAdsLogLevel WARNING;

        static {
            UnityAdsLogLevel unityAdsLogLevel;
            UnityAdsLogLevel unityAdsLogLevel2;
            UnityAdsLogLevel unityAdsLogLevel3;
            UnityAdsLogLevel unityAdsLogLevel4;
            INFO = unityAdsLogLevel3 = new UnityAdsLogLevel();
            DEBUG = unityAdsLogLevel = new UnityAdsLogLevel();
            WARNING = unityAdsLogLevel4 = new UnityAdsLogLevel();
            ERROR = unityAdsLogLevel2 = new UnityAdsLogLevel();
            $VALUES = new UnityAdsLogLevel[]{unityAdsLogLevel3, unityAdsLogLevel, unityAdsLogLevel4, unityAdsLogLevel2};
        }

        public static UnityAdsLogLevel valueOf(String string) {
            return (UnityAdsLogLevel)Enum.valueOf(UnityAdsLogLevel.class, (String)string);
        }

        public static UnityAdsLogLevel[] values() {
            return (UnityAdsLogLevel[])$VALUES.clone();
        }
    }

}

