/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.log.DeviceLogLevel
 *  java.lang.Object
 *  java.lang.StackTraceElement
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.unity3d.services.core.log;

import com.unity3d.services.core.log.DeviceLogLevel;

class DeviceLogEntry {
    private DeviceLogLevel _logLevel = null;
    private String _originalMessage = null;
    private StackTraceElement _stackTraceElement = null;

    public DeviceLogEntry(DeviceLogLevel deviceLogLevel, String string, StackTraceElement stackTraceElement) {
        this._logLevel = deviceLogLevel;
        this._originalMessage = string;
        this._stackTraceElement = stackTraceElement;
    }

    public DeviceLogLevel getLogLevel() {
        return this._logLevel;
    }

    public String getParsedMessage() {
        int n2;
        String string;
        String string2;
        String string3 = this._originalMessage;
        StackTraceElement stackTraceElement = this._stackTraceElement;
        if (stackTraceElement != null) {
            string = stackTraceElement.getClassName();
            string2 = this._stackTraceElement.getMethodName();
            n2 = this._stackTraceElement.getLineNumber();
        } else {
            string = "UnknownClass";
            string2 = "unknownMethod";
            n2 = -1;
        }
        if (string3 != null && !string3.isEmpty()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(" :: ");
            stringBuilder.append(string3);
            string3 = stringBuilder.toString();
        }
        if (string3 == null) {
            string3 = "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" (line:");
        stringBuilder.append(n2);
        stringBuilder.append(")");
        String string4 = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(string);
        stringBuilder2.append(".");
        stringBuilder2.append(string2);
        stringBuilder2.append("()");
        stringBuilder2.append(string4);
        stringBuilder2.append(string3);
        return stringBuilder2.toString();
    }
}

