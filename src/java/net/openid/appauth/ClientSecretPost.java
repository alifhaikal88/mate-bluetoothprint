/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  dalvik.annotation.MethodParameters
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 *  net.openid.appauth.ClientAuthentication
 */
package net.openid.appauth;

import dalvik.annotation.MethodParameters;
import java.util.HashMap;
import java.util.Map;
import net.openid.appauth.ClientAuthentication;
import net.openid.appauth.Preconditions;

public class ClientSecretPost
implements ClientAuthentication {
    public static final String NAME = "client_secret_post";
    static final String PARAM_CLIENT_ID = "client_id";
    static final String PARAM_CLIENT_SECRET = "client_secret";
    private String mClientSecret;

    @MethodParameters(accessFlags={0}, names={"clientSecret"})
    public ClientSecretPost(String string2) {
        this.mClientSecret = Preconditions.checkNotNull(string2, "clientSecret cannot be null");
    }

    @MethodParameters(accessFlags={0}, names={"clientId"})
    public final Map<String, String> getRequestHeaders(String string2) {
        return null;
    }

    @MethodParameters(accessFlags={0}, names={"clientId"})
    public final Map<String, String> getRequestParameters(String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)PARAM_CLIENT_ID, (Object)string2);
        hashMap.put((Object)PARAM_CLIENT_SECRET, (Object)this.mClientSecret);
        return hashMap;
    }
}

