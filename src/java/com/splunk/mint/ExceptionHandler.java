/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.splunk.mint.ActionError
 *  com.splunk.mint.ActionTransaction
 *  com.splunk.mint.ActionTransactionStart
 *  com.splunk.mint.ActionTransactionStop
 *  java.io.PrintWriter
 *  java.io.StringWriter
 *  java.io.Writer
 *  java.lang.Exception
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Thread
 *  java.lang.Thread$UncaughtExceptionHandler
 *  java.lang.Throwable
 *  java.util.HashMap
 */
package com.splunk.mint;

import com.splunk.mint.ActionError;
import com.splunk.mint.ActionTransaction;
import com.splunk.mint.ActionTransactionStart;
import com.splunk.mint.ActionTransactionStop;
import com.splunk.mint.CrashInfo;
import com.splunk.mint.LastPing;
import com.splunk.mint.Mint;
import com.splunk.mint.MintCallback;
import com.splunk.mint.Properties;
import com.splunk.mint.StartedTransactions;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;

class ExceptionHandler
implements Thread.UncaughtExceptionHandler {
    private Thread.UncaughtExceptionHandler defaultExceptionHandler;

    public ExceptionHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.defaultExceptionHandler = uncaughtExceptionHandler;
    }

    public void uncaughtException(Thread thread, Throwable throwable) {
        StringWriter stringWriter = new StringWriter();
        throwable.printStackTrace(new PrintWriter((Writer)stringWriter));
        String string2 = stringWriter.toString();
        ActionError actionError = new ActionError(0, string2, 1, null);
        ActionTransactionStart[] arractionTransactionStart = Properties.startedTransactions.getAndRemoveAllTransactions();
        int n = arractionTransactionStart.length;
        for (int i = 0; i < n; ++i) {
            new ActionTransactionStop((ActionTransaction)arractionTransactionStart[i], 1, actionError.getErrorHash(), null).save();
        }
        actionError.send(true);
        CrashInfo.saveLastCrashID(String.valueOf((Object)actionError.getErrorHash()));
        CrashInfo.saveCrashCounter();
        LastPing.setForceSendPingOnNextStart();
        if (Mint.mintCallback != null) {
            Mint.mintCallback.lastBreath(new Exception(throwable));
        }
        try {
            Thread.sleep((long)3000L);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
        this.defaultExceptionHandler.uncaughtException(thread, throwable);
    }
}

