/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.accounts.Account
 *  android.accounts.AccountManager
 *  android.content.Context
 *  com.google.api.client.util.Preconditions
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.client.googleapis.extensions.android.accounts;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import com.google.api.client.util.Preconditions;

public final class GoogleAccountManager {
    public static final String ACCOUNT_TYPE = "com.google";
    private final AccountManager manager;

    public GoogleAccountManager(AccountManager accountManager) {
        this.manager = (AccountManager)Preconditions.checkNotNull((Object)accountManager);
    }

    public GoogleAccountManager(Context context) {
        this(AccountManager.get((Context)context));
    }

    public Account getAccountByName(String string) {
        if (string != null) {
            for (Account account : this.getAccounts()) {
                if (!string.equals((Object)account.name)) continue;
                return account;
            }
        }
        return null;
    }

    public AccountManager getAccountManager() {
        return this.manager;
    }

    public Account[] getAccounts() {
        return this.manager.getAccountsByType(ACCOUNT_TYPE);
    }

    public void invalidateAuthToken(String string) {
        this.manager.invalidateAuthToken(ACCOUNT_TYPE, string);
    }
}

