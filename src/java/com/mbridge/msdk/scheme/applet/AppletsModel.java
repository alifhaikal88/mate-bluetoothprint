/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.MBridgeConstans
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.CampaignEx$c
 *  com.mbridge.msdk.foundation.same.net.b
 *  com.mbridge.msdk.foundation.same.net.e
 *  com.mbridge.msdk.foundation.same.net.f.d
 *  com.mbridge.msdk.foundation.same.net.k
 *  com.mbridge.msdk.foundation.same.net.l
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.al
 *  com.mbridge.msdk.scheme.applet.IAppletSchemeCallBack
 *  com.mbridge.msdk.scheme.report.AppletsReport
 *  com.mbridge.msdk.scheme.request.AppletSchemeRequest
 *  com.mbridge.msdk.scheme.response.AppletSchemeResponse
 *  java.io.Serializable
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.mbridge.msdk.scheme.applet;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.a.a;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.f.d;
import com.mbridge.msdk.foundation.same.net.k;
import com.mbridge.msdk.foundation.same.net.l;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.al;
import com.mbridge.msdk.scheme.applet.IAppletSchemeCallBack;
import com.mbridge.msdk.scheme.report.AppletsReport;
import com.mbridge.msdk.scheme.request.AppletSchemeRequest;
import com.mbridge.msdk.scheme.response.AppletSchemeResponse;
import java.io.Serializable;
import java.util.Map;
import org.json.JSONObject;

public class AppletsModel
implements Serializable {
    private static final String DYNAMIC_VIEW_WX_IS_REDIRECT_0 = "0";
    private static final String DYNAMIC_VIEW_WX_IS_REDIRECT_1 = "1";
    private static final String DYNAMIC_VIEW_WX_QUERY_PARAM_EVENT_CALLBACK = "event_callback";
    private static final String DYNAMIC_VIEW_WX_QUERY_PARAM_INSTALL_CALLBACK = "install_callback";
    public static final int REQUEST_TYPE_CLICK = 1;
    public static final int REQUEST_TYPE_SHOW = 0;
    private static String TAG = "AppletsModel";
    private static final String URL_ENCODE_UTF_8 = "UTF-8";
    private static final String WX_MINIPROGRAM = "wx_miniprogram";
    private static final int WX_SCHEME_REQUEST_ERROR_CODE_44993 = 44993;
    private volatile IAppletSchemeCallBack appletSchemeCallBack;
    private final CampaignEx campaignEx;
    private String deepLink = "";
    private volatile boolean isRequestSuccess = false;
    private boolean isRequestTimesMaxPerDay = false;
    private volatile boolean isRequesting = false;
    private boolean isSupportWxScheme = false;
    private boolean isUserClick = false;
    private int lastRequestType = -1;
    private Map<String, String> params;
    private String reBuildClickUrl;
    private final String requestId;
    private final String unitID;

    public AppletsModel(CampaignEx campaignEx, String string, String string2) {
        this.campaignEx = campaignEx;
        this.unitID = string;
        this.requestId = string2;
    }

    private void changeRequestingState(boolean bl) {
        this.isRequesting = bl;
    }

    /*
     * Exception decompiling
     */
    private Map<String, String> getAppletsParamsAndBuildRequest(CampaignEx var1_1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 22[UNCONDITIONALDOLOOP]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    private void handlerRequestNetworkError() {
        block4 : {
            if (this.appletSchemeCallBack == null) {
                return;
            }
            if (MBridgeConstans.DEBUG) {
                aa.a((String)TAG, (String)"handlerRequestNetworkError response or result is null");
            }
            try {
                this.appletSchemeCallBack.onNetworkError(1, "response or result is null", this.reBuildClickUrl);
            }
            catch (Exception exception) {
                if (!MBridgeConstans.DEBUG) break block4;
                aa.b((String)TAG, (String)"handler request network error exception ", (Throwable)exception);
            }
        }
        AppletsReport.reportAppletsLoadState((Context)b.d().g(), (String)"response or result is null", (String)this.unitID, (String)this.requestId);
    }

    private void handlerSchemeRequestFailed(int n2, String string) {
        block4 : {
            if (this.appletSchemeCallBack == null) {
                return;
            }
            if (MBridgeConstans.DEBUG) {
                String string2 = TAG;
                Object[] arrobject = new Object[]{String.valueOf((int)n2), string};
                aa.a((String)string2, (String)String.format((String)"handlerSchemeRequestFailed network error by code %s and %s", (Object[])arrobject));
            }
            try {
                this.appletSchemeCallBack.onAppletSchemeRequestFailed(n2, string, this.reBuildClickUrl);
            }
            catch (Exception exception) {
                if (!MBridgeConstans.DEBUG) break block4;
                aa.b((String)TAG, (String)"handler wx scheme failed exception  ", (Throwable)exception);
            }
        }
        Context context = b.d().g();
        Object[] arrobject = new Object[]{String.valueOf((int)n2), string};
        AppletsReport.reportAppletsLoadState((Context)context, (String)String.format((String)"network error by code %s and %s", (Object[])arrobject), (String)this.unitID, (String)this.requestId);
    }

    private void handlerSchemeRequestNetworkError(a a2) {
        String string;
        int n2;
        block7 : {
            if (this.appletSchemeCallBack == null) {
                return;
            }
            n2 = -1;
            if (a2 != null) {
                n2 = a2.a;
                string = a2.getMessage();
                if (n2 == 10) {
                    string = "request timeout";
                }
            } else {
                string = "unKnown";
            }
            if (MBridgeConstans.DEBUG) {
                String string2 = TAG;
                Object[] arrobject = new Object[]{String.valueOf((int)n2), string};
                aa.a((String)string2, (String)String.format((String)"handlerSchemeRequestNetworkError network error by code %s and %s", (Object[])arrobject));
            }
            try {
                IAppletSchemeCallBack iAppletSchemeCallBack = this.appletSchemeCallBack;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("network error: ");
                stringBuilder.append(string);
                iAppletSchemeCallBack.onNetworkError(n2, stringBuilder.toString(), this.reBuildClickUrl);
            }
            catch (Exception exception) {
                if (!MBridgeConstans.DEBUG) break block7;
                aa.b((String)TAG, (String)"handler wx scheme network error exception ", (Throwable)exception);
            }
        }
        Context context = b.d().g();
        Object[] arrobject = new Object[]{String.valueOf((int)n2), string};
        AppletsReport.reportAppletsLoadState((Context)context, (String)String.format((String)"network error by code %s and %s", (Object[])arrobject), (String)this.unitID, (String)this.requestId);
    }

    private void handlerSchemeRequestResult(k<JSONObject> k2) throws SchemeRequestException {
        JSONObject jSONObject = (JSONObject)k2.a;
        if (MBridgeConstans.DEBUG) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("result: ");
            stringBuilder.append(jSONObject.toString());
            aa.a((String)"AppletsModel", (String)stringBuilder.toString());
        }
        if (jSONObject.has("wx_scheme")) {
            String string = jSONObject.optString("wx_scheme", "");
            if (!TextUtils.isEmpty((CharSequence)string)) {
                this.isRequestSuccess = true;
                this.handlerSchemeRequestSuccess(string);
                return;
            }
            throw new SchemeRequestException("wx_scheme value is null");
        }
        int n2 = jSONObject.optInt("error_code", -1);
        String string = jSONObject.optString("error_msg", "");
        if (n2 == 44993) {
            this.isRequestTimesMaxPerDay = true;
        }
        this.handlerSchemeRequestFailed(n2, string);
    }

    private void handlerSchemeRequestStart() {
        block3 : {
            if (this.appletSchemeCallBack == null) {
                return;
            }
            try {
                this.appletSchemeCallBack.onAppletSchemeRequestStart();
            }
            catch (Exception exception) {
                if (!MBridgeConstans.DEBUG) break block3;
                aa.b((String)TAG, (String)"handler wx scheme start exception ", (Throwable)exception);
            }
        }
        AppletsReport.reportAppletsLoadState((Context)b.d().g(), (String)"start load wx scheme", (String)this.unitID, (String)this.requestId);
    }

    private void handlerSchemeRequestSuccess(String string) {
        block4 : {
            if (this.appletSchemeCallBack == null) {
                return;
            }
            if (MBridgeConstans.DEBUG) {
                String string2 = TAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("handlerSchemeRequestSuccess: ");
                stringBuilder.append(string);
                aa.a((String)string2, (String)stringBuilder.toString());
            }
            try {
                this.deepLink = string;
                this.appletSchemeCallBack.onAppletSchemeRequestSuccess(string);
            }
            catch (Exception exception) {
                if (!MBridgeConstans.DEBUG) break block4;
                aa.b((String)TAG, (String)"handler wx scheme success exception ", (Throwable)exception);
            }
        }
        AppletsReport.reportAppletsLoadState((Context)b.d().g(), (String)"request wx scheme success", (String)this.unitID, (String)this.requestId);
    }

    private boolean isCanRequestByClickUrl(String string) {
        String string2;
        block6 : {
            CampaignEx campaignEx;
            block5 : {
                try {
                    campaignEx = this.campaignEx;
                    if (campaignEx != null) break block5;
                    return false;
                }
                catch (Exception exception) {
                    if (MBridgeConstans.DEBUG) {
                        aa.b((String)TAG, (String)"query wx_miniprogram from click url exception ", (Throwable)exception);
                    }
                    return false;
                }
            }
            string2 = campaignEx.getClickURL();
            if (!TextUtils.isEmpty((CharSequence)string2)) break block6;
            return false;
        }
        boolean bl = TextUtils.equals((CharSequence)al.a((String)string2, (String)WX_MINIPROGRAM), (CharSequence)string);
        return bl;
    }

    private boolean isCanRequestByLinkType() {
        boolean bl;
        block5 : {
            block4 : {
                CampaignEx campaignEx = this.campaignEx;
                if (campaignEx == null) {
                    return false;
                }
                int n2 = campaignEx.getLinkType();
                if (n2 == 8) break block4;
                bl = false;
                if (n2 != 9) break block5;
            }
            bl = true;
        }
        return bl;
    }

    private boolean isCanRequestByTemplateUrl(String string) {
        block6 : {
            CampaignEx.c c2;
            block7 : {
                CampaignEx campaignEx;
                block5 : {
                    campaignEx = this.campaignEx;
                    if (campaignEx != null) break block5;
                    return false;
                }
                c2 = campaignEx.getRewardTemplateMode();
                if (c2 == null) break block6;
                if (!TextUtils.isEmpty((CharSequence)c2.e())) break block7;
                return false;
            }
            try {
                boolean bl = TextUtils.equals((CharSequence)al.a((String)c2.e(), (String)"reqwxurl"), (CharSequence)string);
                return bl;
            }
            catch (Exception exception) {
                if (!MBridgeConstans.DEBUG) break block6;
                aa.b((String)TAG, (String)"query reqwxurl from template url exception ", (Throwable)exception);
            }
        }
        return false;
    }

    private String reCreateClickUrl(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(d.a().g);
        stringBuilder.append("?");
        stringBuilder.append(string);
        return stringBuilder.toString();
    }

    public boolean can(int n2) {
        boolean bl;
        block8 : {
            block7 : {
                if (this.isRequesting()) {
                    return false;
                }
                if (!this.canRequestWxScheme(n2)) {
                    return false;
                }
                if (this.lastRequestType == -1) {
                    return true;
                }
                if (this.isRequestSuccess()) {
                    return false;
                }
                int n3 = this.lastRequestType;
                if (n3 == 0 && n2 == 1) break block7;
                bl = false;
                if (n3 != 1) break block8;
                bl = false;
                if (n2 != 1) break block8;
                boolean bl2 = this.isUserClick;
                bl = false;
                if (!bl2) break block8;
            }
            bl = true;
        }
        return bl;
    }

    public boolean canRequestWxScheme(int n2) {
        if (!this.isSupportWxScheme()) {
            return false;
        }
        if (n2 != 0) {
            return n2 == 1;
        }
        return this.isCanRequestByTemplateUrl("2");
    }

    public void clearRequestState() {
        this.isRequestSuccess = false;
        this.isRequesting = false;
        this.appletSchemeCallBack = null;
    }

    public String getDeepLink() {
        return this.deepLink;
    }

    public String getReBuildClickUrl() {
        return this.reBuildClickUrl;
    }

    public boolean isRequestSuccess() {
        return this.isRequestSuccess;
    }

    public boolean isRequestTimesMaxPerDay() {
        return this.isRequestTimesMaxPerDay;
    }

    public boolean isRequesting() {
        return this.isRequesting;
    }

    public boolean isSupportWxScheme() {
        if (!this.isSupportWxScheme) {
            boolean bl = this.isCanRequestByClickUrl(DYNAMIC_VIEW_WX_IS_REDIRECT_1) && this.isCanRequestByLinkType();
            this.isSupportWxScheme = bl;
        }
        return this.isSupportWxScheme;
    }

    public void requestWxAppletsScheme(int n2, IAppletSchemeCallBack iAppletSchemeCallBack) {
        if (this.campaignEx != null) {
            if (TextUtils.isEmpty((CharSequence)this.unitID)) {
                return;
            }
            if (MBridgeConstans.DEBUG) {
                aa.d((String)TAG, (String)"start request wx scheme");
            }
            this.isRequesting = true;
            if (iAppletSchemeCallBack != null) {
                this.appletSchemeCallBack = iAppletSchemeCallBack;
            }
            this.handlerSchemeRequestStart();
            AppletSchemeRequest appletSchemeRequest = new AppletSchemeRequest(b.d().g());
            if (this.params == null) {
                this.params = this.getAppletsParamsAndBuildRequest(this.campaignEx);
            }
            if (this.params == null) {
                return;
            }
            if (this.isRequestTimesMaxPerDay()) {
                this.handlerSchemeRequestFailed(44993, "get wxscheme failed : request times is max");
                return;
            }
            this.lastRequestType = n2;
            com.mbridge.msdk.foundation.same.net.b b2 = new com.mbridge.msdk.foundation.same.net.b(5000, 5000, 5000, 6000, 0);
            appletSchemeRequest.get(1, d.a().g, this.params, (l)b2, (e)new DefaultAppletSchemeResponse(this));
        }
    }

    public void setAppletSchemeCallBack(IAppletSchemeCallBack iAppletSchemeCallBack) {
        this.appletSchemeCallBack = iAppletSchemeCallBack;
    }

    public void setRequestingFinish() {
        this.isRequesting = false;
    }

    public void setUserClick(boolean bl) {
        this.isUserClick = bl;
    }

    private static final class DefaultAppletSchemeResponse
    extends AppletSchemeResponse {
        private AppletsModel appletsModel;

        public DefaultAppletSchemeResponse(AppletsModel appletsModel) {
            this.appletsModel = appletsModel;
        }

        public final void onError(a a2) {
            super.onError(a2);
            AppletsModel appletsModel = this.appletsModel;
            if (appletsModel == null) {
                return;
            }
            appletsModel.changeRequestingState(false);
            this.appletsModel.handlerSchemeRequestNetworkError(a2);
        }

        public final void onSuccess(k<JSONObject> k2) {
            super.onSuccess(k2);
            AppletsModel appletsModel = this.appletsModel;
            if (appletsModel == null) {
                return;
            }
            appletsModel.changeRequestingState(false);
            if (k2 != null && k2.a != null) {
                try {
                    this.appletsModel.handlerSchemeRequestResult((k<JSONObject>)k2);
                    return;
                }
                catch (SchemeRequestException schemeRequestException) {
                    this.appletsModel.handlerSchemeRequestFailed(-2, schemeRequestException.getMessage());
                    return;
                }
            }
            this.appletsModel.handlerRequestNetworkError();
        }
    }

    private static final class SchemeRequestException
    extends Exception {
        public SchemeRequestException(String string) {
            super(string);
        }
    }

}

