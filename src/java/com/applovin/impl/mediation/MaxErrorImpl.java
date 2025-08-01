/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.mediation.MaxAdWaterfallInfo
 *  com.applovin.mediation.MaxError
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.impl.mediation;

import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.MaxError;

public class MaxErrorImpl
implements MaxError {
    private String adLoadFailureInfo;
    private final int errorCode;
    private final String errorMessage;
    private String loadTag;
    private final int mediatedNetworkErrorCode;
    private final String mediatedNetworkErrorMessage;
    private long requestLatencyMillis;
    private MaxAdWaterfallInfo waterfall;

    public MaxErrorImpl(int n2) {
        this(n2, "");
    }

    public MaxErrorImpl(int n2, String string2) {
        this(n2, string2, -1, "");
    }

    public MaxErrorImpl(int n2, String string2, int n3, String string3) {
        this.errorCode = n2;
        this.errorMessage = StringUtils.emptyIfNull(string2);
        this.mediatedNetworkErrorCode = n3;
        this.mediatedNetworkErrorMessage = StringUtils.emptyIfNull(string3);
    }

    public MaxErrorImpl(String string2) {
        this(-1, string2);
    }

    public String getAdLoadFailureInfo() {
        return this.adLoadFailureInfo;
    }

    public int getCode() {
        return this.errorCode;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public String getLoadTag() {
        return this.loadTag;
    }

    public int getMediatedNetworkErrorCode() {
        return this.mediatedNetworkErrorCode;
    }

    public String getMediatedNetworkErrorMessage() {
        return this.mediatedNetworkErrorMessage;
    }

    public String getMessage() {
        return this.errorMessage;
    }

    public long getRequestLatencyMillis() {
        return this.requestLatencyMillis;
    }

    public MaxAdWaterfallInfo getWaterfall() {
        return this.waterfall;
    }

    public void setAdLoadFailureInfo(String string2) {
        this.adLoadFailureInfo = string2;
    }

    public void setLoadTag(String string2) {
        this.loadTag = string2;
    }

    public void setRequestLatencyMillis(long l2) {
        this.requestLatencyMillis = l2;
    }

    public void setWaterfall(MaxAdWaterfallInfo maxAdWaterfallInfo) {
        this.waterfall = maxAdWaterfallInfo;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MaxError{code=");
        stringBuilder.append(this.getCode());
        stringBuilder.append(", message=\"");
        stringBuilder.append(this.getMessage());
        stringBuilder.append("\", mediatedNetworkErrorCode=");
        stringBuilder.append(this.getMediatedNetworkErrorCode());
        stringBuilder.append(", mediatedNetworkErrorMessage=\"");
        stringBuilder.append(this.getMediatedNetworkErrorMessage());
        stringBuilder.append("\"}");
        return stringBuilder.toString();
    }
}

