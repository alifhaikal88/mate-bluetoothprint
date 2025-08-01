/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.configuration;

public final class ErrorState
extends Enum<ErrorState> {
    private static final /* synthetic */ ErrorState[] $VALUES;
    public static final /* enum */ ErrorState CreateWebApp;
    public static final /* enum */ ErrorState CreateWebview;
    public static final /* enum */ ErrorState CreateWebviewConfigError;
    public static final /* enum */ ErrorState CreateWebviewGameIdDisabled;
    public static final /* enum */ ErrorState CreateWebviewInvalidArgument;
    public static final /* enum */ ErrorState CreateWebviewTimeout;
    public static final /* enum */ ErrorState InitModules;
    public static final /* enum */ ErrorState InvalidHash;
    public static final /* enum */ ErrorState LoadCache;
    public static final /* enum */ ErrorState MalformedWebviewRequest;
    public static final /* enum */ ErrorState NetworkConfigRequest;
    public static final /* enum */ ErrorState NetworkWebviewRequest;
    public static final /* enum */ ErrorState ResetWebApp;
    private String _stateMetricName;

    static {
        ErrorState errorState;
        ErrorState errorState2;
        ErrorState errorState3;
        ErrorState errorState4;
        ErrorState errorState5;
        ErrorState errorState6;
        ErrorState errorState7;
        ErrorState errorState8;
        ErrorState errorState9;
        ErrorState errorState10;
        ErrorState errorState11;
        ErrorState errorState12;
        ErrorState errorState13;
        CreateWebApp = errorState3 = new ErrorState("create_webapp");
        NetworkConfigRequest = errorState5 = new ErrorState("network_config");
        NetworkWebviewRequest = errorState11 = new ErrorState("network_webview");
        InvalidHash = errorState2 = new ErrorState("invalid_hash");
        CreateWebview = errorState7 = new ErrorState("create_webview");
        MalformedWebviewRequest = errorState13 = new ErrorState("malformed_webview");
        ResetWebApp = errorState = new ErrorState("reset_webapp");
        LoadCache = errorState9 = new ErrorState("load_cache");
        InitModules = errorState12 = new ErrorState("init_modules");
        CreateWebviewTimeout = errorState4 = new ErrorState("create_webview_timeout");
        CreateWebviewGameIdDisabled = errorState6 = new ErrorState("create_webview_game_id_disabled");
        CreateWebviewConfigError = errorState10 = new ErrorState("create_webview_config_error");
        CreateWebviewInvalidArgument = errorState8 = new ErrorState("create_webview_invalid_arg");
        $VALUES = new ErrorState[]{errorState3, errorState5, errorState11, errorState2, errorState7, errorState13, errorState, errorState9, errorState12, errorState4, errorState6, errorState10, errorState8};
    }

    private ErrorState(String string2) {
        this._stateMetricName = string2;
    }

    public static ErrorState valueOf(String string) {
        return (ErrorState)Enum.valueOf(ErrorState.class, (String)string);
    }

    public static ErrorState[] values() {
        return (ErrorState[])$VALUES.clone();
    }

    public String getMetricName() {
        return this._stateMetricName;
    }
}

