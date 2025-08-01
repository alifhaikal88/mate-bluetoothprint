/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 */
package com.ironsource.mediationsdk.config;

public class ConfigFile {
    private static ConfigFile mInstance;
    private String mPluginFrameworkVersion;
    private String mPluginType;
    private String mPluginVersion;
    private String[] mSupportedPlugins = new String[]{"AdobeAir", "Cocos2dx", "Cordova", "Corona", "Defold", "Flutter", "ReactNative", "Unity", "Unreal", "Xamarin", "Other"};

    public static ConfigFile getConfigFile() {
        Class<ConfigFile> class_ = ConfigFile.class;
        synchronized (ConfigFile.class) {
            if (mInstance == null) {
                mInstance = new ConfigFile();
            }
            ConfigFile configFile = mInstance;
            // ** MonitorExit[var2] (shouldn't be in output)
            return configFile;
        }
    }

    public String getPluginFrameworkVersion() {
        return this.mPluginFrameworkVersion;
    }

    public String getPluginType() {
        return this.mPluginType;
    }

    public String getPluginVersion() {
        return this.mPluginVersion;
    }

    public void setPluginData(String string, String string2, String string3) {
        this.mPluginType = null;
        if (string != null) {
            for (String string4 : this.mSupportedPlugins) {
                if (!string.equalsIgnoreCase(string4)) continue;
                this.mPluginType = string4;
                break;
            }
        }
        if (string2 != null) {
            this.mPluginVersion = string2;
        }
        if (string3 != null) {
            this.mPluginFrameworkVersion = string3;
        }
    }
}

