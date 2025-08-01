/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.mbbid.out.BidResponsed
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Iterator
 *  org.json.JSONObject
 */
package com.mbridge.msdk.mbbid.common;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.Iterator;
import org.json.JSONObject;

public class BidResponsedEx
extends BidResponsed {
    public static final String KEY_CID = "cid";
    public static final String KEY_MACORS = "macors";
    public static final String TAG = "BidResponsedEx";
    private String cid;

    public static String decodePrice(String string) {
        return string;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static BidResponsedEx parseBidResponsedEx(JSONObject jSONObject, String string) {
        void var4_12;
        BidResponsedEx bidResponsedEx;
        block6 : {
            bidResponsedEx = null;
            if (jSONObject == null) return bidResponsedEx;
            BidResponsedEx bidResponsedEx2 = new BidResponsedEx();
            try {
                bidResponsedEx2.setBidId(jSONObject.optString("bid"));
                bidResponsedEx2.setCur(jSONObject.optString("cur"));
                bidResponsedEx2.setPrice(jSONObject.optString("price"));
                bidResponsedEx2.setCid(jSONObject.optString(KEY_CID));
                bidResponsedEx2.setBidToken(jSONObject.optString("token"));
                JSONObject jSONObject2 = jSONObject.optJSONObject(KEY_MACORS);
                String string2 = jSONObject.optString("ln");
                String string3 = jSONObject.optString("wn");
                if (jSONObject2 != null && jSONObject2.length() > 0) {
                    Iterator iterator = jSONObject2.keys();
                    while (iterator.hasNext()) {
                        String string4 = (String)iterator.next();
                        String string5 = jSONObject2.getString(string4);
                        string2 = BidResponsedEx.replaceUrl(string2, string4, string5);
                        string3 = BidResponsedEx.replaceUrl(string3, string4, string5);
                    }
                }
                bidResponsedEx2.setLn(string2);
                bidResponsedEx2.setWn(string3);
                return bidResponsedEx2;
            }
            catch (Throwable throwable) {
                bidResponsedEx = bidResponsedEx2;
            }
            break block6;
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        aa.d(TAG, var4_12.getMessage());
        return bidResponsedEx;
    }

    private static String replaceUrl(String string, String string2, String string3) {
        try {
            if (!(TextUtils.isEmpty((CharSequence)string) || TextUtils.isEmpty((CharSequence)string2) || TextUtils.isEmpty((CharSequence)string3))) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("\\{");
                stringBuilder.append(string2);
                stringBuilder.append("\\}");
                String string4 = string.replaceAll(stringBuilder.toString(), string3);
                return string4;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return string;
    }

    public String getCid() {
        return this.cid;
    }

    public void setCid(String string) {
        this.cid = string;
    }

    public void setLn(String string) {
        this.ln = string;
    }

    public void setWn(String string) {
        this.wn = string;
    }
}

