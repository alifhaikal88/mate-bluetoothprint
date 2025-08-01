/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.splunk.mint;

public class DataSaverResponse {
    private String data;
    private Exception exception;
    private String filepath;
    private Boolean savedSuccessfully;

    protected DataSaverResponse(String string2, String string3) {
        this.data = string2;
        this.filepath = string3;
    }

    public String getData() {
        return this.data;
    }

    public Exception getException() {
        return this.exception;
    }

    public String getFilepath() {
        return this.filepath;
    }

    public Boolean getSavedSuccessfully() {
        return this.savedSuccessfully;
    }

    protected void setException(Exception exception) {
        this.exception = exception;
    }

    protected void setSavedSuccessfully(Boolean bl) {
        this.savedSuccessfully = bl;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DataSaverResponse [data=");
        stringBuilder.append(this.data);
        stringBuilder.append(", filepath=");
        stringBuilder.append(this.filepath);
        stringBuilder.append(", exception=");
        stringBuilder.append((Object)this.exception);
        stringBuilder.append(", savedSuccessfully=");
        stringBuilder.append((Object)this.savedSuccessfully);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

