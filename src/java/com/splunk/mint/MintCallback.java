/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Object
 */
package com.splunk.mint;

import com.splunk.mint.DataSaverResponse;
import com.splunk.mint.NetSenderResponse;

public interface MintCallback {
    public void dataSaverResponse(DataSaverResponse var1);

    public void lastBreath(Exception var1);

    public void netSenderResponse(NetSenderResponse var1);
}

