/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.foundation.download;

import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.utils.Objects;

public class DownloadResponse {
    private static final String UN_KNOWN = "unknown";
    private DownloadError _error;
    private boolean _isCancelled;
    private boolean _isSuccessful;

    public DownloadError getError() {
        return this._error;
    }

    public String getErrorMessage() {
        if (!Objects.isNull(this.getError()) && !Objects.isNull((Object)this.getError().getException())) {
            return this.getError().getException().getMessage();
        }
        return UN_KNOWN;
    }

    public boolean isCancelled() {
        return this._isCancelled;
    }

    public boolean isSuccessful() {
        return this._isSuccessful;
    }

    public void setCancelled(boolean bl) {
        this._isCancelled = bl;
    }

    public void setError(DownloadError downloadError) {
        this._error = downloadError;
        this.setSuccessful(false);
    }

    public void setError(Exception exception) {
        this.setError(new DownloadError(exception));
    }

    public void setSuccessful(boolean bl) {
        this._isSuccessful = bl;
    }
}

