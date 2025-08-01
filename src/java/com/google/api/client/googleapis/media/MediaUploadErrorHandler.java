/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.http.HttpRequest
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.logging.Level
 *  java.util.logging.Logger
 */
package com.google.api.client.googleapis.media;

import com.google.api.client.googleapis.media.MediaHttpUploader;
import com.google.api.client.http.HttpIOExceptionHandler;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpUnsuccessfulResponseHandler;
import com.google.api.client.util.Preconditions;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

class MediaUploadErrorHandler
implements HttpUnsuccessfulResponseHandler,
HttpIOExceptionHandler {
    static final Logger LOGGER = Logger.getLogger((String)MediaUploadErrorHandler.class.getName());
    private final HttpIOExceptionHandler originalIOExceptionHandler;
    private final HttpUnsuccessfulResponseHandler originalUnsuccessfulHandler;
    private final MediaHttpUploader uploader;

    public MediaUploadErrorHandler(MediaHttpUploader mediaHttpUploader, HttpRequest httpRequest) {
        this.uploader = Preconditions.checkNotNull(mediaHttpUploader);
        this.originalIOExceptionHandler = httpRequest.getIOExceptionHandler();
        this.originalUnsuccessfulHandler = httpRequest.getUnsuccessfulResponseHandler();
        httpRequest.setIOExceptionHandler((HttpIOExceptionHandler)this);
        httpRequest.setUnsuccessfulResponseHandler((HttpUnsuccessfulResponseHandler)this);
    }

    @Override
    public boolean handleIOException(HttpRequest httpRequest, boolean bl) throws IOException {
        HttpIOExceptionHandler httpIOExceptionHandler = this.originalIOExceptionHandler;
        boolean bl2 = httpIOExceptionHandler != null && httpIOExceptionHandler.handleIOException(httpRequest, bl);
        if (bl2) {
            try {
                this.uploader.serverErrorCallback();
                return bl2;
            }
            catch (IOException iOException) {
                LOGGER.log(Level.WARNING, "exception thrown while calling server callback", (Throwable)iOException);
            }
        }
        return bl2;
    }

    @Override
    public boolean handleResponse(HttpRequest httpRequest, HttpResponse httpResponse, boolean bl) throws IOException {
        HttpUnsuccessfulResponseHandler httpUnsuccessfulResponseHandler = this.originalUnsuccessfulHandler;
        boolean bl2 = httpUnsuccessfulResponseHandler != null && httpUnsuccessfulResponseHandler.handleResponse(httpRequest, httpResponse, bl);
        if (bl2 && bl && httpResponse.getStatusCode() / 100 == 5) {
            try {
                this.uploader.serverErrorCallback();
                return bl2;
            }
            catch (IOException iOException) {
                LOGGER.log(Level.WARNING, "exception thrown while calling server callback", (Throwable)iOException);
            }
        }
        return bl2;
    }
}

