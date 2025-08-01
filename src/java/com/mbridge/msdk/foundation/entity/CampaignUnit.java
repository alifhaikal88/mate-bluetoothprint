/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  com.mbridge.msdk.foundation.controller.authoritycontroller.a
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.out.Frame
 *  java.io.Serializable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuffer
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.entity;

import android.content.Context;
import android.os.Build;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.a;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.system.NoProGuard;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

public class CampaignUnit
implements NoProGuard,
Serializable {
    public static final String JSON_KEY_ADS = "ads";
    public static final String JSON_KEY_AD_HTML = "cam_html";
    public static final String JSON_KEY_AD_TYPE = "ad_type";
    public static final String JSON_KEY_AD_ZIP = "cam_tpl_url";
    public static final String JSON_KEY_BANNER_HTML = "cam_html";
    public static final String JSON_KEY_BANNER_URL = "cam_tpl_url";
    public static final String JSON_KEY_CSP = "csp";
    public static final String JSON_KEY_DO = "do";
    public static final String JSON_KEY_ENCRYPT_PRICE = "encrypt_p";
    public static final String JSON_KEY_END_SCREEN_URL = "end_screen_url";
    public static final String JSON_KEY_FRAME_ADS = "frames";
    public static final String JSON_KEY_HTML_URL = "html_url";
    public static final String JSON_KEY_IA_EXT1 = "ia_all_ext1";
    public static final String JSON_KEY_IA_EXT2 = "ia_all_ext2";
    public static final String JSON_KEY_IA_ICON = "ia_icon";
    public static final String JSON_KEY_IA_ORI = "ia_ori";
    public static final String JSON_KEY_IA_RST = "ia_rst";
    public static final String JSON_KEY_IA_URL = "ia_url";
    public static final String JSON_KEY_JM_DO = "jm_do";
    public static final String JSON_KEY_MOF_TEMPLATE_URL = "mof_template_url";
    public static final String JSON_KEY_MOF_TPLID = "mof_tplid";
    public static final String JSON_KEY_NSCPT = "nscpt";
    public static final String JSON_KEY_ONLY_IMPRESSION_URL = "only_impression_url";
    public static final String JSON_KEY_PARENT_SESSION_ID = "parent_session_id";
    public static final String JSON_KEY_PV_URLS = "pv_urls";
    public static final String JSON_KEY_REPLACE_TMP = "replace_tmp";
    public static final String JSON_KEY_REQ_EXT_DATA = "req_ext_data";
    public static final String JSON_KEY_RKS = "rks";
    public static final String JSON_KEY_SESSION_ID = "a";
    public static final String JSON_KEY_SH = "sh";
    public static final String JSON_KEY_TEMPLATE = "template";
    public static final String JSON_KEY_TOKEN_RULE = "token_r";
    public static final String JSON_KEY_UNIT_SIZE = "unit_size";
    public static final String JSON_KEY_VCN = "vcn";
    public static final String KEY_IRLFA = "irlfa";
    private static final String TAG = "CampaignUnit";
    private static final long serialVersionUID = 1L;
    private String adHtml;
    private int adType;
    private String adZip;
    public ArrayList<CampaignEx> ads;
    private String bannerHtml;
    private String bannerUrl;
    private StringBuffer cParams = new StringBuffer();
    private String csp;
    private String domain;
    private double ecppv;
    private String encryptPrice = "";
    private HashMap<String, String> epMap;
    private String htmlUrl;
    private String ia_all_ext1;
    private String ia_all_ext2;
    private String ia_icon;
    private int ia_ori;
    private int ia_rst;
    private String ia_url;
    private int jmDo;
    private List<Frame> listFrames;
    private String localRequestId;
    private String msg = "";
    private String onlyImpressionUrl;
    private String parentSessionId;
    private String requestId;
    private HashMap<String, String> rks;
    private String sessionId;
    private String sh;
    private int template;
    private int tokenRule;
    private String unitSize;
    private int vcn;

    /*
     * Exception decompiling
     */
    private static void getSysIDAndBKUPID(JSONObject var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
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

    private Object nullToEmpty(Object object) {
        if (object == null) {
            object = "";
        }
        return object;
    }

    public static CampaignUnit parseCampaignUnit(JSONObject jSONObject) {
        return CampaignUnit.parseCampaignUnit(jSONObject, "");
    }

    /*
     * Exception decompiling
     */
    public static CampaignUnit parseCampaignUnit(JSONObject var0, String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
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

    public static CampaignUnit parseV5CampaignUnit(JSONObject jSONObject) {
        return CampaignUnit.parseV5CampaignUnit(jSONObject, "");
    }

    public static CampaignUnit parseV5CampaignUnit(JSONObject jSONObject, String string2) {
        return CampaignUnit.parseCampaignUnit(jSONObject, string2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String assembCParams() {
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        block4 : {
            block3 : {
                StringBuffer stringBuffer = this.cParams;
                if (stringBuffer != null && stringBuffer.length() > 0) {
                    return this.cParams.toString();
                }
                try {
                    string5 = w.a();
                    Context context = b.d().g();
                    string6 = w.e(context);
                    string3 = w.d(context);
                    boolean bl = com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data");
                    if (!bl) break block3;
                    string2 = String.valueOf((int)w.r(context));
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(w.l(context));
                    stringBuilder.append("x");
                    stringBuilder.append(w.m(context));
                    string4 = stringBuilder.toString();
                    break block4;
                }
                catch (Throwable throwable) {
                    aa.b(TAG, throwable.getMessage(), throwable);
                }
                return this.cParams.toString();
            }
            string2 = string4 = "";
        }
        StringBuffer stringBuffer = this.cParams;
        stringBuffer.append(this.getAdType());
        stringBuffer.append("|");
        stringBuffer.append(this.nullToEmpty("1"));
        stringBuffer.append("|");
        stringBuffer.append(this.nullToEmpty(Build.VERSION.RELEASE));
        stringBuffer.append("|");
        stringBuffer.append(this.nullToEmpty("MAL_16.5.41"));
        stringBuffer.append("|");
        stringBuffer.append(this.nullToEmpty(w.i()));
        stringBuffer.append("|");
        stringBuffer.append(this.nullToEmpty(string4));
        stringBuffer.append("|");
        stringBuffer.append(this.nullToEmpty(w.h(b.d().g())));
        stringBuffer.append("|");
        stringBuffer.append(this.nullToEmpty(w.g(b.d().g())));
        stringBuffer.append("|");
        stringBuffer.append(this.nullToEmpty(string2));
        stringBuffer.append("|");
        stringBuffer.append(this.nullToEmpty(string3));
        stringBuffer.append(this.nullToEmpty(string6));
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append(this.nullToEmpty(string5));
        stringBuffer.append("|");
        stringBuffer.append(this.nullToEmpty(""));
        stringBuffer.append("|");
        stringBuffer.append(this.nullToEmpty(w.k()));
        stringBuffer.append("|");
        stringBuffer.append(this.nullToEmpty(""));
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append(this.nullToEmpty(""));
        stringBuffer.append("|");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(a.l);
        stringBuilder.append(",");
        stringBuilder.append(a.m);
        stringBuffer.append(this.nullToEmpty(stringBuilder.toString()));
        stringBuffer.append("|");
        stringBuffer.append(w.u());
        stringBuffer.append("|");
        this.cParams = stringBuffer;
        return this.cParams.toString();
    }

    public String getAdHtml() {
        return this.adHtml;
    }

    public int getAdType() {
        return this.adType;
    }

    public String getAdZip() {
        return this.adZip;
    }

    public ArrayList<CampaignEx> getAds() {
        return this.ads;
    }

    public String getBannerHtml() {
        return this.bannerHtml;
    }

    public String getBannerUrl() {
        return this.bannerUrl;
    }

    public String getCsp() {
        return this.csp;
    }

    public String getDomain() {
        return this.domain;
    }

    public double getEcppv() {
        return this.ecppv;
    }

    public String getEncryptPrice() {
        return this.encryptPrice;
    }

    public HashMap<String, String> getEpMap() {
        return this.epMap;
    }

    public String getHtmlUrl() {
        return this.htmlUrl;
    }

    public String getIa_all_ext1() {
        return this.ia_all_ext1;
    }

    public String getIa_all_ext2() {
        return this.ia_all_ext2;
    }

    public String getIa_icon() {
        return this.ia_icon;
    }

    public int getIa_ori() {
        return this.ia_ori;
    }

    public int getIa_rst() {
        return this.ia_rst;
    }

    public String getIa_url() {
        return this.ia_url;
    }

    public int getJmDo() {
        return this.jmDo;
    }

    public List<Frame> getListFrames() {
        return this.listFrames;
    }

    public String getLocalRequestId() {
        return this.localRequestId;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getOnlyImpressionUrl() {
        return this.onlyImpressionUrl;
    }

    public String getParentSessionId() {
        return this.parentSessionId;
    }

    /*
     * Exception decompiling
     */
    public String getRequestId() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl28.1 : LDC : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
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

    public HashMap<String, String> getRks() {
        return this.rks;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public String getSh() {
        return this.sh;
    }

    public int getTemplate() {
        return this.template;
    }

    public int getTokenRule() {
        int n2 = this.tokenRule;
        if (n2 == 1) {
            return n2;
        }
        return 0;
    }

    public String getUnitSize() {
        return this.unitSize;
    }

    public int getVcn() {
        int n2 = this.vcn;
        if (n2 > 1) {
            return n2;
        }
        return 1;
    }

    public void setAdHtml(String string2) {
        this.adHtml = string2;
    }

    public void setAdType(int n2) {
        this.adType = n2;
    }

    public void setAdZip(String string2) {
        this.adZip = string2;
    }

    public void setAds(ArrayList<CampaignEx> arrayList) {
        this.ads = arrayList;
    }

    public void setBannerHtml(String string2) {
        this.bannerHtml = string2;
    }

    public void setBannerUrl(String string2) {
        this.bannerUrl = string2;
    }

    public void setCsp(String string2) {
        this.csp = string2;
    }

    public void setDomain(String string2) {
        this.domain = string2;
    }

    public void setEcppv(double d2) {
        this.ecppv = d2;
    }

    public void setEncryptPrice(String string2) {
        this.encryptPrice = string2;
    }

    public void setEpMap(HashMap<String, String> hashMap) {
        this.epMap = hashMap;
    }

    public void setHtmlUrl(String string2) {
        this.htmlUrl = string2;
    }

    public void setIa_all_ext1(String string2) {
        this.ia_all_ext1 = string2;
    }

    public void setIa_all_ext2(String string2) {
        this.ia_all_ext2 = string2;
    }

    public void setIa_icon(String string2) {
        this.ia_icon = string2;
    }

    public void setIa_ori(int n2) {
        this.ia_ori = n2;
    }

    public void setIa_rst(int n2) {
        this.ia_rst = n2;
    }

    public void setIa_url(String string2) {
        this.ia_url = string2;
    }

    public void setJmDo(int n2) {
        this.jmDo = n2;
    }

    public void setListFrames(List<Frame> list) {
        this.listFrames = list;
    }

    public void setLocalRequestId(String string2) {
        this.localRequestId = string2;
        Iterator iterator = this.getAds().iterator();
        while (iterator.hasNext()) {
            ((CampaignEx)iterator.next()).setLocalRequestId(string2);
        }
    }

    public void setMsg(String string2) {
        this.msg = string2;
    }

    public void setOnlyImpressionUrl(String string2) {
        this.onlyImpressionUrl = string2;
    }

    public void setParentSessionId(String string2) {
        this.parentSessionId = string2;
    }

    public void setRks(HashMap<String, String> hashMap) {
        this.rks = hashMap;
    }

    public void setSessionId(String string2) {
        this.sessionId = string2;
    }

    public void setSh(String string2) {
        this.sh = string2;
    }

    public void setTemplate(int n2) {
        this.template = n2;
    }

    public void setTokenRule(int n2) {
        this.tokenRule = n2;
    }

    public void setUnitSize(String string2) {
        this.unitSize = string2;
    }

    public void setVcn(int n2) {
        this.vcn = n2;
    }
}

