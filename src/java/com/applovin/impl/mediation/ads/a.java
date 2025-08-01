/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.MaxAdListener
 *  com.applovin.mediation.MaxAdRevenueListener
 *  java.lang.Boolean
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 */
package com.applovin.impl.mediation.ads;

import android.app.Activity;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.p;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public abstract class a {
    protected final MaxAdFormat adFormat;
    protected MaxAdListener adListener;
    protected MaxAdReviewListener adReviewListener;
    protected final String adUnitId;
    protected final Map<String, Object> extraParameters = Collections.synchronizedMap((Map)new HashMap());
    protected final Map<String, Object> localExtraParameters = Collections.synchronizedMap((Map)new HashMap());
    protected final y logger;
    protected MaxAdRequestListener requestListener;
    protected MaxAdRevenueListener revenueListener;
    protected final o sdk;
    protected final String tag;

    protected a(String string2, MaxAdFormat maxAdFormat, String string3, o o2) {
        this.adUnitId = string2;
        this.adFormat = maxAdFormat;
        this.sdk = o2;
        this.tag = string3;
        this.logger = o2.F();
    }

    public static void logApiCall(String string2, String string3) {
        if (o.a != null) {
            o.a.F();
            if (y.a()) {
                o.a.F().b(string2, string3);
            }
        }
    }

    void a(com.applovin.impl.mediation.a.a a2) {
        p p2 = new p();
        p2.a().a("MAX Ad").a(a2).a();
        if (y.a()) {
            this.logger.b(this.tag, p2.toString());
        }
    }

    protected void destroy() {
        this.localExtraParameters.clear();
        this.adListener = null;
        this.revenueListener = null;
        this.requestListener = null;
        this.adReviewListener = null;
    }

    public String getAdUnitId() {
        return this.adUnitId;
    }

    public void logApiCall(String string2) {
        if (y.a()) {
            this.logger.b(this.tag, string2);
        }
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        if (y.a()) {
            y y2 = this.logger;
            String string2 = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Setting Ad Review creative id listener: ");
            stringBuilder.append((Object)maxAdReviewListener);
            y2.b(string2, stringBuilder.toString());
        }
        this.adReviewListener = maxAdReviewListener;
    }

    public void setExtraParameter(String string2, String string3) {
        if (string2 != null) {
            int n2;
            if (w.a(o.au(), this.sdk) && ("amazon_ad_response".equals((Object)string2) || "amazon_ad_error".equals((Object)string2))) {
                throw new IllegalArgumentException("`setExtraParameter()` is an incorrect method for passing `amazon_ad_response` or `amazon_ad_error`. Please use the following method: `setLocalExtraParameter()`. Also note that this exception occurs in development builds only.");
            }
            if (this.adFormat.isAdViewAd() && "ad_refresh_seconds".equals((Object)string2) && StringUtils.isValidString(string3) && (long)(n2 = Integer.parseInt((String)string3)) > TimeUnit.MINUTES.toSeconds(2L)) {
                String string4 = this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Attempting to set extra parameter \"ad_refresh_seconds\" to over 2 minutes (");
                stringBuilder.append(n2);
                stringBuilder.append("s) - this will be ignored");
                y.j(string4, stringBuilder.toString());
            }
            this.extraParameters.put((Object)string2, (Object)string3);
            return;
        }
        throw new IllegalArgumentException("No key specified");
    }

    public void setListener(MaxAdListener maxAdListener) {
        if (y.a()) {
            y y2 = this.logger;
            String string2 = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Setting listener: ");
            stringBuilder.append((Object)maxAdListener);
            y2.b(string2, stringBuilder.toString());
        }
        this.adListener = maxAdListener;
    }

    public void setLocalExtraParameter(String string2, Object object) {
        if (string2 != null) {
            if (object instanceof Activity) {
                if (y.a()) {
                    this.logger.e(this.tag, "Ignoring setting local extra parameter to Activity instance - please pass a WeakReference of it instead!");
                }
                return;
            }
            if ("amazon_ad_response".equals((Object)string2) || "amazon_ad_error".equals((Object)string2)) {
                this.setExtraParameter("is_amazon_integration", Boolean.toString((boolean)true));
            }
            this.localExtraParameters.put((Object)string2, object);
            return;
        }
        throw new IllegalArgumentException("No key specified");
    }

    public void setRequestListener(MaxAdRequestListener maxAdRequestListener) {
        if (y.a()) {
            y y2 = this.logger;
            String string2 = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Setting request listener: ");
            stringBuilder.append((Object)maxAdRequestListener);
            y2.b(string2, stringBuilder.toString());
        }
        this.requestListener = maxAdRequestListener;
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        if (y.a()) {
            y y2 = this.logger;
            String string2 = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Setting revenue listener: ");
            stringBuilder.append((Object)maxAdRevenueListener);
            y2.b(string2, stringBuilder.toString());
        }
        this.revenueListener = maxAdRevenueListener;
    }

    public static interface a
    extends MaxAdListener,
    MaxAdRequestListener,
    MaxAdRevenueListener {
    }

}

