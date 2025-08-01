/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.thrid.okhttp.Response
 *  java.io.IOException
 *  java.lang.Object
 */
package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.Call;
import com.mbridge.msdk.thrid.okhttp.Response;
import java.io.IOException;

public interface Callback {
    public void onFailure(Call var1, IOException var2);

    public void onResponse(Call var1, Response var2) throws IOException;
}

