/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.configuration;

public final class ConfigurationFailure
extends Enum<ConfigurationFailure> {
    private static final /* synthetic */ ConfigurationFailure[] $VALUES;
    public static final /* enum */ ConfigurationFailure INVALID_DATA;
    public static final /* enum */ ConfigurationFailure NETWORK_FAILURE;

    static {
        ConfigurationFailure configurationFailure;
        ConfigurationFailure configurationFailure2;
        NETWORK_FAILURE = configurationFailure2 = new ConfigurationFailure();
        INVALID_DATA = configurationFailure = new ConfigurationFailure();
        $VALUES = new ConfigurationFailure[]{configurationFailure2, configurationFailure};
    }

    public static ConfigurationFailure valueOf(String string2) {
        return (ConfigurationFailure)Enum.valueOf(ConfigurationFailure.class, (String)string2);
    }

    public static ConfigurationFailure[] values() {
        return (ConfigurationFailure[])$VALUES.clone();
    }
}

