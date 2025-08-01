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

public class NetSenderResponse {
    private String data;
    private Exception exception;
    private int responseCode;
    private Boolean sentSuccessfully;
    private String serverResponse;
    private String url;

    protected NetSenderResponse(String string2, String string3) {
        this.url = string2;
        this.data = string3;
        this.sentSuccessfully = false;
    }

    public String getData() {
        return this.data;
    }

    public Exception getException() {
        return this.exception;
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public Boolean getSentSuccessfully() {
        return this.sentSuccessfully;
    }

    public String getServerResponse() {
        return this.serverResponse;
    }

    public String getUrl() {
        return this.url;
    }

    protected void setData(String string2) {
        this.data = string2;
    }

    protected void setException(Exception exception) {
        this.exception = exception;
    }

    protected void setResponseCode(int n) {
        this.responseCode = n;
    }

    protected void setSentSuccessfully(Boolean bl) {
        this.sentSuccessfully = bl;
    }

    protected void setServerResponse(String string2) {
        this.serverResponse = string2;
    }

    public void setUrl(String string2) {
        this.url = string2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NetSenderResponse [exception=");
        stringBuilder.append((Object)this.exception);
        stringBuilder.append(", sendSuccessfully=");
        stringBuilder.append((Object)this.sentSuccessfully);
        stringBuilder.append(", serverResponse=");
        stringBuilder.append(this.serverResponse);
        stringBuilder.append(", data=");
        stringBuilder.append(this.data);
        stringBuilder.append(", url=");
        stringBuilder.append(this.url);
        stringBuilder.append(", responseCode=");
        stringBuilder.append(this.responseCode);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

