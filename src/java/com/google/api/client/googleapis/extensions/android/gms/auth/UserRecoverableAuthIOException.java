/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  com.google.android.gms.auth.GoogleAuthException
 *  com.google.android.gms.auth.UserRecoverableAuthException
 *  com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAuthIOException
 *  java.lang.Throwable
 */
package com.google.api.client.googleapis.extensions.android.gms.auth;

import android.content.Intent;
import com.google.android.gms.auth.GoogleAuthException;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAuthIOException;

public class UserRecoverableAuthIOException
extends GoogleAuthIOException {
    private static final long serialVersionUID = 1L;

    public UserRecoverableAuthIOException(UserRecoverableAuthException userRecoverableAuthException) {
        super((GoogleAuthException)userRecoverableAuthException);
    }

    public UserRecoverableAuthException getCause() {
        return (UserRecoverableAuthException)super.getCause();
    }

    public final Intent getIntent() {
        return this.getCause().getIntent();
    }
}

