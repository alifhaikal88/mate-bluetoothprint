/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.ads.webplayer;

public final class WebPlayerEvent
extends Enum<WebPlayerEvent> {
    private static final /* synthetic */ WebPlayerEvent[] $VALUES;
    public static final /* enum */ WebPlayerEvent CLIENT_CERT_REQUEST;
    public static final /* enum */ WebPlayerEvent CLOSE_WINDOW;
    public static final /* enum */ WebPlayerEvent CONSOLE_MESSAGE;
    public static final /* enum */ WebPlayerEvent CREATE_WINDOW;
    public static final /* enum */ WebPlayerEvent DOWNLOAD_START;
    public static final /* enum */ WebPlayerEvent ERROR;
    public static final /* enum */ WebPlayerEvent FORM_RESUBMISSION;
    public static final /* enum */ WebPlayerEvent FRAME_UPDATE;
    public static final /* enum */ WebPlayerEvent GEOLOCATION_PERMISSIONS_SHOW;
    public static final /* enum */ WebPlayerEvent GET_FRAME_RESPONSE;
    public static final /* enum */ WebPlayerEvent HIDE_CUSTOM_VIEW;
    public static final /* enum */ WebPlayerEvent HTTP_AUTH_REQUEST;
    public static final /* enum */ WebPlayerEvent HTTP_ERROR;
    public static final /* enum */ WebPlayerEvent JS_ALERT;
    public static final /* enum */ WebPlayerEvent JS_CONFIRM;
    public static final /* enum */ WebPlayerEvent JS_PROMPT;
    public static final /* enum */ WebPlayerEvent LOAD_RESOUCE;
    public static final /* enum */ WebPlayerEvent LOGIN_REQUEST;
    public static final /* enum */ WebPlayerEvent PAGE_COMMIT_VISIBLE;
    public static final /* enum */ WebPlayerEvent PAGE_FINISHED;
    public static final /* enum */ WebPlayerEvent PAGE_STARTED;
    public static final /* enum */ WebPlayerEvent PERMISSION_REQUEST;
    public static final /* enum */ WebPlayerEvent PROGRESS_CHANGED;
    public static final /* enum */ WebPlayerEvent RECEIVED_ICON;
    public static final /* enum */ WebPlayerEvent RECEIVED_TITLE;
    public static final /* enum */ WebPlayerEvent RECEIVED_TOUCH_ICON_URL;
    public static final /* enum */ WebPlayerEvent REQUEST_FOCUS;
    public static final /* enum */ WebPlayerEvent SCALE_CHANGED;
    public static final /* enum */ WebPlayerEvent SHOULD_INTERCEPT_REQUEST;
    public static final /* enum */ WebPlayerEvent SHOULD_OVERRIDE_KEY_EVENT;
    public static final /* enum */ WebPlayerEvent SHOULD_OVERRIDE_URL_LOADING;
    public static final /* enum */ WebPlayerEvent SHOW_CUSTOM_VIEW;
    public static final /* enum */ WebPlayerEvent SHOW_FILE_CHOOSER;
    public static final /* enum */ WebPlayerEvent SSL_ERROR;
    public static final /* enum */ WebPlayerEvent UNHANDLED_KEY_EVENT;
    public static final /* enum */ WebPlayerEvent WEBPLAYER_EVENT;

    static {
        WebPlayerEvent webPlayerEvent;
        WebPlayerEvent webPlayerEvent2;
        WebPlayerEvent webPlayerEvent3;
        WebPlayerEvent webPlayerEvent4;
        WebPlayerEvent webPlayerEvent5;
        WebPlayerEvent webPlayerEvent6;
        WebPlayerEvent webPlayerEvent7;
        WebPlayerEvent webPlayerEvent8;
        WebPlayerEvent webPlayerEvent9;
        WebPlayerEvent webPlayerEvent10;
        WebPlayerEvent webPlayerEvent11;
        WebPlayerEvent webPlayerEvent12;
        WebPlayerEvent webPlayerEvent13;
        WebPlayerEvent webPlayerEvent14;
        WebPlayerEvent webPlayerEvent15;
        WebPlayerEvent webPlayerEvent16;
        WebPlayerEvent webPlayerEvent17;
        WebPlayerEvent webPlayerEvent18;
        WebPlayerEvent webPlayerEvent19;
        WebPlayerEvent webPlayerEvent20;
        WebPlayerEvent webPlayerEvent21;
        WebPlayerEvent webPlayerEvent22;
        WebPlayerEvent webPlayerEvent23;
        WebPlayerEvent webPlayerEvent24;
        WebPlayerEvent webPlayerEvent25;
        WebPlayerEvent webPlayerEvent26;
        WebPlayerEvent webPlayerEvent27;
        WebPlayerEvent webPlayerEvent28;
        WebPlayerEvent webPlayerEvent29;
        WebPlayerEvent webPlayerEvent30;
        WebPlayerEvent webPlayerEvent31;
        WebPlayerEvent webPlayerEvent32;
        WebPlayerEvent webPlayerEvent33;
        WebPlayerEvent webPlayerEvent34;
        WebPlayerEvent webPlayerEvent35;
        WebPlayerEvent webPlayerEvent36;
        PAGE_STARTED = webPlayerEvent14 = new WebPlayerEvent();
        PAGE_FINISHED = webPlayerEvent10 = new WebPlayerEvent();
        ERROR = webPlayerEvent27 = new WebPlayerEvent();
        HTTP_ERROR = webPlayerEvent4 = new WebPlayerEvent();
        PERMISSION_REQUEST = webPlayerEvent12 = new WebPlayerEvent();
        LOAD_RESOUCE = webPlayerEvent21 = new WebPlayerEvent();
        SSL_ERROR = webPlayerEvent7 = new WebPlayerEvent();
        CLIENT_CERT_REQUEST = webPlayerEvent19 = new WebPlayerEvent();
        HTTP_AUTH_REQUEST = webPlayerEvent20 = new WebPlayerEvent();
        SCALE_CHANGED = webPlayerEvent8 = new WebPlayerEvent();
        LOGIN_REQUEST = webPlayerEvent11 = new WebPlayerEvent();
        PROGRESS_CHANGED = webPlayerEvent36 = new WebPlayerEvent();
        RECEIVED_TITLE = webPlayerEvent5 = new WebPlayerEvent();
        RECEIVED_ICON = webPlayerEvent26 = new WebPlayerEvent();
        RECEIVED_TOUCH_ICON_URL = webPlayerEvent30 = new WebPlayerEvent();
        SHOW_CUSTOM_VIEW = webPlayerEvent13 = new WebPlayerEvent();
        HIDE_CUSTOM_VIEW = webPlayerEvent35 = new WebPlayerEvent();
        CREATE_WINDOW = webPlayerEvent3 = new WebPlayerEvent();
        CLOSE_WINDOW = webPlayerEvent32 = new WebPlayerEvent();
        REQUEST_FOCUS = webPlayerEvent28 = new WebPlayerEvent();
        JS_ALERT = webPlayerEvent16 = new WebPlayerEvent();
        JS_CONFIRM = webPlayerEvent33 = new WebPlayerEvent();
        JS_PROMPT = webPlayerEvent25 = new WebPlayerEvent();
        CONSOLE_MESSAGE = webPlayerEvent2 = new WebPlayerEvent();
        SHOW_FILE_CHOOSER = webPlayerEvent23 = new WebPlayerEvent();
        GEOLOCATION_PERMISSIONS_SHOW = webPlayerEvent18 = new WebPlayerEvent();
        DOWNLOAD_START = webPlayerEvent34 = new WebPlayerEvent();
        SHOULD_OVERRIDE_URL_LOADING = webPlayerEvent22 = new WebPlayerEvent();
        SHOULD_OVERRIDE_KEY_EVENT = webPlayerEvent9 = new WebPlayerEvent();
        PAGE_COMMIT_VISIBLE = webPlayerEvent31 = new WebPlayerEvent();
        FORM_RESUBMISSION = webPlayerEvent24 = new WebPlayerEvent();
        UNHANDLED_KEY_EVENT = webPlayerEvent6 = new WebPlayerEvent();
        WEBPLAYER_EVENT = webPlayerEvent29 = new WebPlayerEvent();
        SHOULD_INTERCEPT_REQUEST = webPlayerEvent15 = new WebPlayerEvent();
        FRAME_UPDATE = webPlayerEvent = new WebPlayerEvent();
        GET_FRAME_RESPONSE = webPlayerEvent17 = new WebPlayerEvent();
        $VALUES = new WebPlayerEvent[]{webPlayerEvent14, webPlayerEvent10, webPlayerEvent27, webPlayerEvent4, webPlayerEvent12, webPlayerEvent21, webPlayerEvent7, webPlayerEvent19, webPlayerEvent20, webPlayerEvent8, webPlayerEvent11, webPlayerEvent36, webPlayerEvent5, webPlayerEvent26, webPlayerEvent30, webPlayerEvent13, webPlayerEvent35, webPlayerEvent3, webPlayerEvent32, webPlayerEvent28, webPlayerEvent16, webPlayerEvent33, webPlayerEvent25, webPlayerEvent2, webPlayerEvent23, webPlayerEvent18, webPlayerEvent34, webPlayerEvent22, webPlayerEvent9, webPlayerEvent31, webPlayerEvent24, webPlayerEvent6, webPlayerEvent29, webPlayerEvent15, webPlayerEvent, webPlayerEvent17};
    }

    public static WebPlayerEvent valueOf(String string) {
        return (WebPlayerEvent)Enum.valueOf(WebPlayerEvent.class, (String)string);
    }

    public static WebPlayerEvent[] values() {
        return (WebPlayerEvent[])$VALUES.clone();
    }
}

