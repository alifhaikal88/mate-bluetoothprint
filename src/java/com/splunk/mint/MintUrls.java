/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuffer
 *  java.lang.StringBuilder
 */
package com.splunk.mint;

import com.splunk.mint.Mint;
import com.splunk.mint.Properties;

class MintUrls {
    private static volatile StringBuffer URL;

    public MintUrls(String string2, String string3, String string4) {
        URL = new StringBuffer();
        this.createUrl(string2, string4);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void createUrl(String string2, String string3) {
        MintUrls mintUrls = this;
        synchronized (mintUrls) {
            if (string2 == null && string3 != null) {
                URL.append("https://");
                URL.append(string3);
                URL.append(".api.splkmobile.com/");
                URL.append("1.0");
                URL.append("/");
                URL.append(string3);
                URL.append("/");
                URL.append(Properties.UID);
                URL.append("/");
                return;
            } else {
                if (string2 == null) return;
                URL.append(string2);
                Mint.addURLToBlackList(string2);
                return;
            }
            finally {
            }
        }
    }

    public static String getURL() {
        Class<MintUrls> class_ = MintUrls.class;
        synchronized (MintUrls.class) {
            if (URL != null) {
                String string2 = URL.toString();
                // ** MonitorExit[var2] (shouldn't be in output)
                return string2;
            }
            return "";
        }
    }

    public static String getURL(int n, int n2) {
        Class<MintUrls> class_ = MintUrls.class;
        synchronized (MintUrls.class) {
            if (URL != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(URL.toString());
                stringBuilder.append(String.valueOf((int)n));
                stringBuilder.append("/");
                stringBuilder.append(String.valueOf((int)n2));
                String string2 = stringBuilder.toString();
                // ** MonitorExit[var9_2] (shouldn't be in output)
                return string2;
            }
            return "";
        }
    }
}

