/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  dalvik.annotation.MethodParameters
 *  java.lang.Object
 *  net.openid.appauth.browser.BrowserDescriptor
 *  net.openid.appauth.browser.BrowserMatcher
 */
package net.openid.appauth.browser;

import dalvik.annotation.MethodParameters;
import net.openid.appauth.browser.BrowserDescriptor;
import net.openid.appauth.browser.BrowserMatcher;

public final class AnyBrowserMatcher
implements BrowserMatcher {
    public static final AnyBrowserMatcher INSTANCE = new AnyBrowserMatcher();

    private AnyBrowserMatcher() {
    }

    @MethodParameters(accessFlags={0}, names={"descriptor"})
    public boolean matches(BrowserDescriptor browserDescriptor) {
        return true;
    }
}

