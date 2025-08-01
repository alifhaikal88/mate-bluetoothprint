/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Base64
 *  dalvik.annotation.MethodParameters
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collections
 *  java.util.Map
 *  net.openid.appauth.ClientAuthentication
 *  net.openid.appauth.internal.UriUtil
 */
package net.openid.appauth;

import android.util.Base64;
import dalvik.annotation.MethodParameters;
import java.util.Collections;
import java.util.Map;
import net.openid.appauth.ClientAuthentication;
import net.openid.appauth.Preconditions;
import net.openid.appauth.internal.UriUtil;

public class ClientSecretBasic
implements ClientAuthentication {
    public static final String NAME = "client_secret_basic";
    private String mClientSecret;

    @MethodParameters(accessFlags={0}, names={"clientSecret"})
    public ClientSecretBasic(String string2) {
        this.mClientSecret = Preconditions.checkNotNull(string2, "mClientSecret cannot be null");
    }

    @MethodParameters(accessFlags={0}, names={"clientId"})
    public final Map<String, String> getRequestHeaders(String string2) {
        String string3 = UriUtil.formUrlEncodeValue((String)string2);
        String string4 = UriUtil.formUrlEncodeValue((String)this.mClientSecret);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(":");
        stringBuilder.append(string4);
        String string5 = Base64.encodeToString((byte[])stringBuilder.toString().getBytes(), (int)2);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Basic ");
        stringBuilder2.append(string5);
        return Collections.singletonMap((Object)"Authorization", (Object)stringBuilder2.toString());
    }

    @MethodParameters(accessFlags={0}, names={"clientId"})
    public final Map<String, String> getRequestParameters(String string2) {
        return null;
    }
}

