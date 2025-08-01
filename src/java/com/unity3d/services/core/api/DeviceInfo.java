/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.pm.PackageManager
 *  android.content.pm.PackageManager$NameNotFoundException
 *  android.hardware.Sensor
 *  com.unity3d.services.core.device.Device
 *  com.unity3d.services.core.device.DeviceError
 *  com.unity3d.services.core.device.VolumeChangeMonitor
 *  com.unity3d.services.core.misc.Utilities
 *  com.unity3d.services.core.properties.ClientProperties
 *  com.unity3d.services.core.webview.bridge.WebViewCallback
 *  com.unity3d.services.core.webview.bridge.WebViewExposed
 *  java.io.File
 *  java.lang.Boolean
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Locale
 *  java.util.Map
 *  java.util.TimeZone
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.unity3d.services.core.api;

import android.content.pm.PackageManager;
import android.hardware.Sensor;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.device.DeviceError;
import com.unity3d.services.core.device.VolumeChangeMonitor;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import com.unity3d.services.core.webview.bridge.WebViewExposed;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class DeviceInfo {
    private static final VolumeChangeMonitor volumeChangeMonitor = (VolumeChangeMonitor)Utilities.getService(VolumeChangeMonitor.class);

    @WebViewExposed
    public static void getAdvertisingTrackingId(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getAdvertisingTrackingId()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getApiLevel(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getApiLevel()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getApkDigest(WebViewCallback webViewCallback) {
        try {
            Object[] arrobject = new Object[]{Device.getApkDigest()};
            webViewCallback.invoke(arrobject);
            return;
        }
        catch (Exception exception) {
            DeviceError deviceError = DeviceError.COULDNT_GET_DIGEST;
            Object[] arrobject = new Object[]{exception.toString()};
            webViewCallback.error((Enum)deviceError, arrobject);
            return;
        }
    }

    @WebViewExposed
    public static void getBatteryLevel(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Float.valueOf((float)Device.getBatteryLevel())};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getBatteryStatus(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getBatteryStatus()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getBoard(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getBoard()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getBootloader(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getBootloader()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getBrand(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getBrand()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getBuildId(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getBuildId()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getBuildVersionIncremental(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getBuildVersionIncremental()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getCPUCount(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getCPUCount()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getCertificateFingerprint(WebViewCallback webViewCallback) {
        String string = Device.getCertificateFingerprint();
        if (string != null) {
            webViewCallback.invoke(new Object[]{string});
            return;
        }
        webViewCallback.error((Enum)DeviceError.COULDNT_GET_FINGERPRINT, new Object[0]);
    }

    @WebViewExposed
    public static void getConnectionType(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getConnectionType()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getDevice(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getDevice()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getDeviceMaxVolume(Integer n, WebViewCallback webViewCallback) {
        int n2 = Device.getStreamMaxVolume((int)n);
        if (n2 > -1) {
            Object[] arrobject = new Object[]{n2};
            webViewCallback.invoke(arrobject);
            return;
        }
        if (n2 != -2) {
            if (n2 != -1) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unhandled deviceMaxVolume error: ");
                stringBuilder.append(n2);
                DeviceLog.error(stringBuilder.toString());
                return;
            }
            DeviceError deviceError = DeviceError.APPLICATION_CONTEXT_NULL;
            Object[] arrobject = new Object[]{n2};
            webViewCallback.error((Enum)deviceError, arrobject);
            return;
        }
        DeviceError deviceError = DeviceError.AUDIOMANAGER_NULL;
        Object[] arrobject = new Object[]{n2};
        webViewCallback.error((Enum)deviceError, arrobject);
    }

    @WebViewExposed
    public static void getDeviceVolume(Integer n, WebViewCallback webViewCallback) {
        int n2 = Device.getStreamVolume((int)n);
        if (n2 > -1) {
            Object[] arrobject = new Object[]{n2};
            webViewCallback.invoke(arrobject);
            return;
        }
        if (n2 != -2) {
            if (n2 != -1) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unhandled deviceVolume error: ");
                stringBuilder.append(n2);
                DeviceLog.error(stringBuilder.toString());
                return;
            }
            DeviceError deviceError = DeviceError.APPLICATION_CONTEXT_NULL;
            Object[] arrobject = new Object[]{n2};
            webViewCallback.error((Enum)deviceError, arrobject);
            return;
        }
        DeviceError deviceError = DeviceError.AUDIOMANAGER_NULL;
        Object[] arrobject = new Object[]{n2};
        webViewCallback.error((Enum)deviceError, arrobject);
    }

    @WebViewExposed
    public static void getDisplayMetricDensity(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Float.valueOf((float)Device.getDisplayMetricDensity())};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getElapsedRealtime(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getElapsedRealtime()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getExtensionVersion(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getExtensionVersion()};
        webViewCallback.invoke(arrobject);
    }

    private static File getFileForStorageType(StorageType storageType) {
        int n = 1.$SwitchMap$com$unity3d$services$core$api$DeviceInfo$StorageType[storageType.ordinal()];
        if (n != 1) {
            if (n != 2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unhandled storagetype: ");
                stringBuilder.append((Object)storageType);
                DeviceLog.error(stringBuilder.toString());
                return null;
            }
            return ClientProperties.getApplicationContext().getExternalCacheDir();
        }
        return ClientProperties.getApplicationContext().getCacheDir();
    }

    @WebViewExposed
    public static void getFingerprint(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getFingerprint()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getFreeMemory(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getFreeMemory()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getFreeSpace(String string, WebViewCallback webViewCallback) {
        StorageType storageType = DeviceInfo.getStorageTypeFromString(string);
        if (storageType == null) {
            webViewCallback.error((Enum)DeviceError.INVALID_STORAGETYPE, new Object[]{string});
            return;
        }
        long l = Device.getFreeSpace((File)DeviceInfo.getFileForStorageType(storageType));
        if (l > -1L) {
            Object[] arrobject = new Object[]{l};
            webViewCallback.invoke(arrobject);
            return;
        }
        DeviceError deviceError = DeviceError.COULDNT_GET_STORAGE_LOCATION;
        Object[] arrobject = new Object[]{l};
        webViewCallback.error((Enum)deviceError, arrobject);
    }

    @WebViewExposed
    public static void getGLVersion(WebViewCallback webViewCallback) {
        String string = Device.getGLVersion();
        if (string != null) {
            webViewCallback.invoke(new Object[]{string});
            return;
        }
        webViewCallback.error((Enum)DeviceError.COULDNT_GET_GL_VERSION, new Object[0]);
    }

    @WebViewExposed
    public static void getHardware(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getHardware()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getHeadset(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.isWiredHeadsetOn()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getHost(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getHost()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getLimitAdTrackingFlag(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.isLimitAdTrackingEnabled()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getLimitOpenAdTrackingFlag(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.isLimitOpenAdTrackingEnabled()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getManufacturer(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getManufacturer()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getModel(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getModel()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getNetworkCountryISO(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getNetworkCountryISO()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getNetworkMetered(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getNetworkMetered()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getNetworkOperator(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getNetworkOperator()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getNetworkOperatorName(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getNetworkOperatorName()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getNetworkType(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getNetworkType()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getOpenAdvertisingTrackingId(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getOpenAdvertisingTrackingId()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getOsVersion(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getOsVersion()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getPackageInfo(WebViewCallback webViewCallback) {
        if (ClientProperties.getApplicationContext() != null) {
            String string = ClientProperties.getAppName();
            try {
                webViewCallback.invoke(new Object[]{Device.getPackageInfo((PackageManager)ClientProperties.getApplicationContext().getPackageManager())});
                return;
            }
            catch (JSONException jSONException) {
                DeviceError deviceError = DeviceError.JSON_ERROR;
                Object[] arrobject = new Object[]{jSONException.getMessage()};
                webViewCallback.error((Enum)deviceError, arrobject);
                return;
            }
            catch (PackageManager.NameNotFoundException nameNotFoundException) {
                webViewCallback.error((Enum)DeviceError.APPLICATION_INFO_NOT_AVAILABLE, new Object[]{string});
                return;
            }
        }
        webViewCallback.error((Enum)DeviceError.APPLICATION_CONTEXT_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void getProcessInfo(WebViewCallback webViewCallback) {
        JSONObject jSONObject = new JSONObject();
        Map map = Device.getProcessInfo();
        if (map != null) {
            try {
                if (map.containsKey((Object)"stat")) {
                    jSONObject.put("stat", map.get((Object)"stat"));
                }
                if (map.containsKey((Object)"uptime")) {
                    jSONObject.put("uptime", map.get((Object)"uptime"));
                }
            }
            catch (Exception exception) {
                DeviceLog.exception("Error while constructing process info", exception);
            }
        }
        webViewCallback.invoke(new Object[]{jSONObject});
    }

    @WebViewExposed
    public static void getProduct(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getProduct()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getRingerMode(WebViewCallback webViewCallback) {
        int n = Device.getRingerMode();
        if (n > -1) {
            Object[] arrobject = new Object[]{n};
            webViewCallback.invoke(arrobject);
            return;
        }
        if (n != -2) {
            if (n != -1) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unhandled ringerMode error: ");
                stringBuilder.append(n);
                DeviceLog.error(stringBuilder.toString());
                return;
            }
            DeviceError deviceError = DeviceError.APPLICATION_CONTEXT_NULL;
            Object[] arrobject = new Object[]{n};
            webViewCallback.error((Enum)deviceError, arrobject);
            return;
        }
        DeviceError deviceError = DeviceError.AUDIOMANAGER_NULL;
        Object[] arrobject = new Object[]{n};
        webViewCallback.error((Enum)deviceError, arrobject);
    }

    @WebViewExposed
    public static void getScreenBrightness(WebViewCallback webViewCallback) {
        int n = Device.getScreenBrightness();
        if (n > -1) {
            Object[] arrobject = new Object[]{n};
            webViewCallback.invoke(arrobject);
            return;
        }
        if (n != -1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unhandled screenBrightness error: ");
            stringBuilder.append(n);
            DeviceLog.error(stringBuilder.toString());
            return;
        }
        DeviceError deviceError = DeviceError.APPLICATION_CONTEXT_NULL;
        Object[] arrobject = new Object[]{n};
        webViewCallback.error((Enum)deviceError, arrobject);
    }

    @WebViewExposed
    public static void getScreenDensity(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getScreenDensity()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getScreenHeight(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getScreenHeight()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getScreenLayout(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getScreenLayout()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getScreenWidth(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getScreenWidth()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getSensorList(WebViewCallback webViewCallback) {
        JSONArray jSONArray = new JSONArray();
        List list = Device.getSensorList();
        if (list != null) {
            for (Sensor sensor : list) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("name", (Object)sensor.getName());
                    jSONObject.put("type", sensor.getType());
                    jSONObject.put("vendor", (Object)sensor.getVendor());
                    jSONObject.put("maximumRange", (double)sensor.getMaximumRange());
                    jSONObject.put("power", (double)sensor.getPower());
                    jSONObject.put("version", sensor.getVersion());
                    jSONObject.put("resolution", (double)sensor.getResolution());
                    jSONObject.put("minDelay", sensor.getMinDelay());
                }
                catch (JSONException jSONException) {
                    DeviceError deviceError = DeviceError.JSON_ERROR;
                    Object[] arrobject = new Object[]{jSONException.getMessage()};
                    webViewCallback.error((Enum)deviceError, arrobject);
                    return;
                }
                jSONArray.put((Object)jSONObject);
            }
        }
        webViewCallback.invoke(new Object[]{jSONArray});
    }

    private static StorageType getStorageTypeFromString(String string) {
        try {
            StorageType storageType = StorageType.valueOf(string);
            return storageType;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Illegal argument: ");
            stringBuilder.append(string);
            DeviceLog.exception(stringBuilder.toString(), (Exception)((Object)illegalArgumentException));
            return null;
        }
    }

    @WebViewExposed
    public static void getSupportedAbis(WebViewCallback webViewCallback) {
        JSONArray jSONArray = new JSONArray();
        Iterator iterator = Device.getSupportedAbis().iterator();
        while (iterator.hasNext()) {
            jSONArray.put((Object)((String)iterator.next()));
        }
        webViewCallback.invoke(new Object[]{jSONArray});
    }

    @WebViewExposed
    public static void getSystemLanguage(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Locale.getDefault().toString()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getSystemProperty(String string, String string2, WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getSystemProperty((String)string, (String)string2)};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getTimeZone(Boolean bl, WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{TimeZone.getDefault().getDisplayName(bl.booleanValue(), 0, Locale.US)};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getTimeZoneOffset(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 1000};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getTotalMemory(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getTotalMemory()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getTotalSpace(String string, WebViewCallback webViewCallback) {
        StorageType storageType = DeviceInfo.getStorageTypeFromString(string);
        if (storageType == null) {
            webViewCallback.error((Enum)DeviceError.INVALID_STORAGETYPE, new Object[]{string});
            return;
        }
        long l = Device.getTotalSpace((File)DeviceInfo.getFileForStorageType(storageType));
        if (l > -1L) {
            Object[] arrobject = new Object[]{l};
            webViewCallback.invoke(arrobject);
            return;
        }
        DeviceError deviceError = DeviceError.COULDNT_GET_STORAGE_LOCATION;
        Object[] arrobject = new Object[]{l};
        webViewCallback.error((Enum)deviceError, arrobject);
    }

    @WebViewExposed
    public static void getUniqueEventId(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getUniqueEventId()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getUptime(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getUptime()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void hasAV1HWDecoder(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.hasAV1Decoder()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void hasX264HWDecoder(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.hasX264Decoder()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void hasX265HWDecoder(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.hasX265Decoder()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void isAdbEnabled(WebViewCallback webViewCallback) {
        Boolean bl = Device.isAdbEnabled();
        if (bl != null) {
            webViewCallback.invoke(new Object[]{bl});
            return;
        }
        webViewCallback.error((Enum)DeviceError.COULDNT_GET_ADB_STATUS, new Object[0]);
    }

    @WebViewExposed
    public static void isRooted(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.isRooted()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void isUSBConnected(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.isUSBConnected()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void registerVolumeChangeListener(Integer n, WebViewCallback webViewCallback) {
        volumeChangeMonitor.registerVolumeChangeListener(n.intValue());
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void unregisterVolumeChangeListener(Integer n, WebViewCallback webViewCallback) {
        volumeChangeMonitor.unregisterVolumeChangeListener(n.intValue());
        webViewCallback.invoke(new Object[0]);
    }

    public static final class StorageType
    extends Enum<StorageType> {
        private static final /* synthetic */ StorageType[] $VALUES;
        public static final /* enum */ StorageType EXTERNAL;
        public static final /* enum */ StorageType INTERNAL;

        static {
            StorageType storageType;
            StorageType storageType2;
            EXTERNAL = storageType = new StorageType();
            INTERNAL = storageType2 = new StorageType();
            $VALUES = new StorageType[]{storageType, storageType2};
        }

        public static StorageType valueOf(String string) {
            return (StorageType)Enum.valueOf(StorageType.class, (String)string);
        }

        public static StorageType[] values() {
            return (StorageType[])$VALUES.clone();
        }
    }

}

