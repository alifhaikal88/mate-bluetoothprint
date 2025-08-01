/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.scar.adapter.common.scarads;

public class ScarAdMetadata {
    private String _adString;
    private String _adUnitId;
    private String _placementId;
    private String _queryId;
    private Integer _videoLengthMs;

    public ScarAdMetadata(String string, String string2) {
        this(string, string2, null, null, null);
    }

    public ScarAdMetadata(String string, String string2, String string3, String string4, Integer n2) {
        this._placementId = string;
        this._queryId = string2;
        this._adUnitId = string3;
        this._adString = string4;
        this._videoLengthMs = n2;
    }

    public String getAdString() {
        return this._adString;
    }

    public String getAdUnitId() {
        return this._adUnitId;
    }

    public String getPlacementId() {
        return this._placementId;
    }

    public String getQueryId() {
        return this._queryId;
    }

    public Integer getVideoLengthMs() {
        return this._videoLengthMs;
    }
}

