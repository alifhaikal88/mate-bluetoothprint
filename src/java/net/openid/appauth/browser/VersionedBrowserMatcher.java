/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  dalvik.annotation.MethodParameters
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collections
 *  java.util.Set
 *  net.openid.appauth.browser.BrowserDescriptor
 *  net.openid.appauth.browser.BrowserMatcher
 *  net.openid.appauth.browser.Browsers
 *  net.openid.appauth.browser.Browsers$Chrome
 *  net.openid.appauth.browser.Browsers$Firefox
 *  net.openid.appauth.browser.Browsers$SBrowser
 *  net.openid.appauth.browser.DelimitedVersion
 *  net.openid.appauth.browser.VersionRange
 */
package net.openid.appauth.browser;

import dalvik.annotation.MethodParameters;
import java.util.Collections;
import java.util.Set;
import net.openid.appauth.browser.BrowserDescriptor;
import net.openid.appauth.browser.BrowserMatcher;
import net.openid.appauth.browser.Browsers;
import net.openid.appauth.browser.DelimitedVersion;
import net.openid.appauth.browser.VersionRange;

public class VersionedBrowserMatcher
implements BrowserMatcher {
    public static final VersionedBrowserMatcher CHROME_BROWSER;
    public static final VersionedBrowserMatcher CHROME_CUSTOM_TAB;
    public static final VersionedBrowserMatcher FIREFOX_BROWSER;
    public static final VersionedBrowserMatcher FIREFOX_CUSTOM_TAB;
    public static final VersionedBrowserMatcher SAMSUNG_BROWSER;
    public static final VersionedBrowserMatcher SAMSUNG_CUSTOM_TAB;
    private String mPackageName;
    private Set<String> mSignatureHashes;
    private boolean mUsingCustomTab;
    private VersionRange mVersionRange;

    static {
        CHROME_CUSTOM_TAB = new VersionedBrowserMatcher("com.android.chrome", (Set<String>)Browsers.Chrome.SIGNATURE_SET, true, VersionRange.atLeast((DelimitedVersion)Browsers.Chrome.MINIMUM_VERSION_FOR_CUSTOM_TAB));
        CHROME_BROWSER = new VersionedBrowserMatcher("com.android.chrome", (Set<String>)Browsers.Chrome.SIGNATURE_SET, false, VersionRange.ANY_VERSION);
        FIREFOX_CUSTOM_TAB = new VersionedBrowserMatcher("org.mozilla.firefox", (Set<String>)Browsers.Firefox.SIGNATURE_SET, true, VersionRange.atLeast((DelimitedVersion)Browsers.Firefox.MINIMUM_VERSION_FOR_CUSTOM_TAB));
        FIREFOX_BROWSER = new VersionedBrowserMatcher("org.mozilla.firefox", (Set<String>)Browsers.Firefox.SIGNATURE_SET, false, VersionRange.ANY_VERSION);
        SAMSUNG_BROWSER = new VersionedBrowserMatcher("com.sec.android.app.sbrowser", (Set<String>)Browsers.SBrowser.SIGNATURE_SET, false, VersionRange.ANY_VERSION);
        SAMSUNG_CUSTOM_TAB = new VersionedBrowserMatcher("com.sec.android.app.sbrowser", (Set<String>)Browsers.SBrowser.SIGNATURE_SET, true, VersionRange.atLeast((DelimitedVersion)Browsers.SBrowser.MINIMUM_VERSION_FOR_CUSTOM_TAB));
    }

    @MethodParameters(accessFlags={0, 0, 0, 0}, names={"packageName", "signatureHash", "usingCustomTab", "versionRange"})
    public VersionedBrowserMatcher(String string2, String string3, boolean bl, VersionRange versionRange) {
        this(string2, (Set<String>)Collections.singleton((Object)string3), bl, versionRange);
    }

    @MethodParameters(accessFlags={0, 0, 0, 0}, names={"packageName", "signatureHashes", "usingCustomTab", "versionRange"})
    public VersionedBrowserMatcher(String string2, Set<String> set, boolean bl, VersionRange versionRange) {
        this.mPackageName = string2;
        this.mSignatureHashes = set;
        this.mUsingCustomTab = bl;
        this.mVersionRange = versionRange;
    }

    @MethodParameters(accessFlags={0}, names={"descriptor"})
    public boolean matches(BrowserDescriptor browserDescriptor) {
        return this.mPackageName.equals((Object)browserDescriptor.packageName) && this.mUsingCustomTab == browserDescriptor.useCustomTab && this.mVersionRange.matches(browserDescriptor.version) && this.mSignatureHashes.equals((Object)browserDescriptor.signatureHashes);
    }
}

