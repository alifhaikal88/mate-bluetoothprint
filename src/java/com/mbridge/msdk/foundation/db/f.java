/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.database.Cursor
 *  android.database.SQLException
 *  android.database.sqlite.SQLiteDatabase
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.CampaignEx$a
 *  com.mbridge.msdk.foundation.entity.CampaignEx$c
 *  com.mbridge.msdk.foundation.entity.b
 *  com.mbridge.msdk.out.Campaign
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.ConcurrentHashMap
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.mbridge.msdk.c.c;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.foundation.db.a;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.AabEntity;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.b;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.out.Campaign;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

public class f
extends a<Campaign> {
    private static final String a = "com.mbridge.msdk.foundation.db.f";
    private static f b;
    private final String c = "rid";
    private final String d = "cid";
    private final String e = "plct";
    private final String f = "plctb";
    private final String g = "timestamp";
    private final String h = "ridCount";
    private final String i = " WHERE ";
    private final String j = " AND ";
    private final String k = "SELECT ";
    private final String l = "*";
    private final String m = " FROM ";
    private final String n = " AND readyState = '0'";
    private final String o = " AND is_bid_campaign = 1";
    private final String p = " order by ts ASC";
    private final String q = " group by request_id";
    private final String r = " group by bid_token";

    private f(g g2) {
        super(g2);
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private long a(CampaignEx campaignEx, String string2, String string3, int n2) {
        block13 : {
            f f2 = this;
            // MONITORENTER : f2
            if (campaignEx == null) {
                // MONITOREXIT : f2
                return 0L;
            }
            SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
            if (sQLiteDatabase != null) break block13;
            // MONITOREXIT : f2
            return -1L;
        }
        ContentValues contentValues = new ContentValues();
        if (campaignEx.getPv_urls() != null && campaignEx.getPv_urls().size() > 0) {
            JSONArray jSONArray = new JSONArray();
            Iterator iterator = campaignEx.getPv_urls().iterator();
            while (iterator.hasNext()) {
                jSONArray.put((Object)((String)iterator.next()));
            }
            contentValues.put("pv_urls", jSONArray.toString());
        }
        contentValues.put("id", campaignEx.getId());
        if (TextUtils.isEmpty((CharSequence)string2)) {
            string2 = "";
        }
        contentValues.put("placement_id", string2);
        contentValues.put("unitid", string3);
        contentValues.put("tab", Integer.valueOf((int)campaignEx.getTab()));
        contentValues.put("package_name", campaignEx.getPackageName());
        contentValues.put("app_name", campaignEx.getAppName());
        contentValues.put("app_desc", campaignEx.getAppDesc());
        contentValues.put("app_size", campaignEx.getSize());
        contentValues.put("image_size", campaignEx.getImageSize());
        contentValues.put("icon_url", campaignEx.getIconUrl());
        contentValues.put("image_url", campaignEx.getImageUrl());
        contentValues.put("impression_url", campaignEx.getImpressionURL());
        contentValues.put("notice_url", campaignEx.getNoticeUrl());
        contentValues.put("download_url", campaignEx.getClickURL());
        contentValues.put("wtick", Integer.valueOf((int)campaignEx.getWtick()));
        contentValues.put("deeplink_url", campaignEx.getDeepLinkURL());
        contentValues.put("user_activation", Boolean.toString((boolean)campaignEx.getUserActivation()));
        contentValues.put("only_impression", campaignEx.getOnlyImpressionURL());
        contentValues.put("ts", Long.valueOf((long)campaignEx.getTimestamp()));
        contentValues.put("template", Integer.valueOf((int)campaignEx.getTemplate()));
        contentValues.put("click_mode", campaignEx.getClick_mode());
        contentValues.put("landing_type", campaignEx.getLandingType());
        contentValues.put("link_type", Integer.valueOf((int)campaignEx.getLinkType()));
        contentValues.put("star", Double.valueOf((double)campaignEx.getRating()));
        contentValues.put("cti", Integer.valueOf((int)campaignEx.getClickInterval()));
        contentValues.put("level", Integer.valueOf((int)campaignEx.getCacheLevel()));
        contentValues.put("adSource", Integer.valueOf((int)campaignEx.getType()));
        contentValues.put("ad_call", campaignEx.getAdCall());
        contentValues.put("fc_a", Integer.valueOf((int)campaignEx.getFca()));
        contentValues.put("fc_b", Integer.valueOf((int)campaignEx.getFcb()));
        contentValues.put("ad_url_list", campaignEx.getAd_url_list());
        contentValues.put("video_url", campaignEx.getVideoUrlEncode());
        contentValues.put("video_size", Integer.valueOf((int)campaignEx.getVideoSize()));
        contentValues.put("video_length", Integer.valueOf((int)campaignEx.getVideoLength()));
        contentValues.put("video_resolution", campaignEx.getVideoResolution());
        contentValues.put("endcard_click_result", Integer.valueOf((int)campaignEx.getEndcard_click_result()));
        contentValues.put("watch_mile", Integer.valueOf((int)campaignEx.getWatchMile()));
        contentValues.put("advImp", campaignEx.getAdvImp());
        contentValues.put("bty", Integer.valueOf((int)campaignEx.getBty()));
        contentValues.put("t_imp", Integer.valueOf((int)campaignEx.getTImp()));
        contentValues.put("guidelines", campaignEx.getGuidelines());
        contentValues.put("offer_type", Integer.valueOf((int)campaignEx.getOfferType()));
        contentValues.put("html_url", campaignEx.getHtmlUrl());
        contentValues.put("end_screen_url", campaignEx.getEndScreenUrl());
        contentValues.put("reward_amount", Integer.valueOf((int)campaignEx.getRewardAmount()));
        contentValues.put("reward_name", campaignEx.getRewardName());
        contentValues.put("reward_play_status", Integer.valueOf((int)campaignEx.getRewardPlayStatus()));
        contentValues.put("retarget", Integer.valueOf((int)campaignEx.getRetarget_offer()));
        contentValues.put("native_ad_tracking", campaignEx.getNativeVideoTrackingString());
        contentValues.put("playable_ads_without_video", Integer.valueOf((int)campaignEx.getPlayable_ads_without_video()));
        contentValues.put("endcard_url", campaignEx.getendcard_url());
        contentValues.put("video_end_type", Integer.valueOf((int)campaignEx.getVideo_end_type()));
        contentValues.put("md5_file", campaignEx.getVideoMD5Value());
        contentValues.put("nv_t2", Integer.valueOf((int)campaignEx.getNvT2()));
        contentValues.put("gif_url", campaignEx.getGifUrl());
        if (campaignEx.getRewardTemplateMode() != null) {
            contentValues.put("reward_teamplate", campaignEx.getRewardTemplateMode().a());
        }
        contentValues.put("c_coi", Integer.valueOf((int)campaignEx.getClickTimeOutInterval()));
        contentValues.put("c_ua", Integer.valueOf((int)campaignEx.getcUA()));
        contentValues.put("imp_ua", Integer.valueOf((int)campaignEx.getImpUA()));
        contentValues.put("jm_pd", Integer.valueOf((int)campaignEx.getJmPd()));
        contentValues.put("is_deleted", Integer.valueOf((int)campaignEx.getIsDeleted()));
        contentValues.put("is_click", Integer.valueOf((int)campaignEx.getIsClick()));
        contentValues.put("is_add_sucesful", Integer.valueOf((int)campaignEx.getIsAddSuccesful()));
        contentValues.put("short_ctime", String.valueOf((long)System.currentTimeMillis()));
        contentValues.put("ia_icon", campaignEx.getKeyIaIcon());
        contentValues.put("ia_url", campaignEx.getKeyIaUrl());
        contentValues.put("ia_rst", Integer.valueOf((int)campaignEx.getKeyIaRst()));
        contentValues.put("ia_ori", Integer.valueOf((int)campaignEx.getKeyIaOri()));
        contentValues.put("ad_type", Integer.valueOf((int)campaignEx.getAdType()));
        contentValues.put("ia_ext1", campaignEx.getIa_ext1());
        contentValues.put("ia_ext2", campaignEx.getIa_ext2());
        contentValues.put("is_download_zip", Integer.valueOf((int)campaignEx.getIsDownLoadZip()));
        contentValues.put("ia_cache", campaignEx.getInteractiveCache());
        contentValues.put("oc_time", Integer.valueOf((int)campaignEx.getOc_time()));
        contentValues.put("oc_type", Integer.valueOf((int)campaignEx.getOc_type()));
        contentValues.put("t_list", campaignEx.getT_list());
        CampaignEx.a a2 = campaignEx.getAdchoice();
        if (a2 != null) {
            contentValues.put("adchoice", a2.c());
            contentValues.put("adchoice_size_height", Integer.valueOf((int)a2.b()));
            contentValues.put("adchoice_size_width", Integer.valueOf((int)a2.a()));
        }
        contentValues.put("plct", Long.valueOf((long)campaignEx.getPlct()));
        contentValues.put("plctb", Long.valueOf((long)campaignEx.getPlctb()));
        contentValues.put("ad_html", campaignEx.getAdHtml());
        contentValues.put("ad_zip", campaignEx.getAdZip());
        contentValues.put("banner_url", campaignEx.getBannerUrl());
        contentValues.put("banner_html", campaignEx.getBannerHtml());
        contentValues.put("creative_id", Long.valueOf((long)campaignEx.getCreativeId()));
        contentValues.put("vid_crtv_id", Long.valueOf((long)campaignEx.getVidCrtvId()));
        contentValues.put("ec_crtv_id", Long.valueOf((long)campaignEx.getEcCrtvId()));
        contentValues.put("ec_temp_id", Long.valueOf((long)campaignEx.getEcTemplateId()));
        contentValues.put("is_bid_campaign", Boolean.valueOf((boolean)campaignEx.isBidCampaign()));
        contentValues.put("bid_token", campaignEx.getBidToken());
        contentValues.put("mraid", campaignEx.getMraid());
        contentValues.put("is_mraid_campaign", Boolean.valueOf((boolean)campaignEx.isMraid()));
        contentValues.put("omid", campaignEx.getOmid());
        contentValues.put("mof_tplid", Integer.valueOf((int)campaignEx.getMof_tplid()));
        contentValues.put("ready_rate", Integer.valueOf((int)campaignEx.getReady_rate()));
        contentValues.put("ext_data", campaignEx.getExt_data());
        contentValues.put("nscpt", Integer.valueOf((int)campaignEx.getNscpt()));
        contentValues.put("mof_template_url", campaignEx.getMof_template_url());
        contentValues.put("req_ext_data", campaignEx.getReq_ext_data());
        contentValues.put("readyState", Integer.valueOf((int)campaignEx.getReadyState()));
        contentValues.put("request_id", campaignEx.getRequestId());
        contentValues.put("n_request_id", campaignEx.getNRid());
        contentValues.put("local_request_id", campaignEx.getLocalRequestId());
        contentValues.put("n_local_request_id", campaignEx.getNLRid());
        contentValues.put("err_type_default_ad", Integer.valueOf((int)campaignEx.getErrTypeByDefaultAd()));
        contentValues.put("err_reason_default_ad", campaignEx.getErrReasonByDefaultAd());
        contentValues.put("load_timeout", Integer.valueOf((int)campaignEx.getLoadTimeoutState()));
        contentValues.put("maitve", Integer.valueOf((int)campaignEx.getMaitve()));
        contentValues.put("maitve_src", campaignEx.getMaitve_src());
        contentValues.put("flb", Integer.valueOf((int)campaignEx.getFlb()));
        contentValues.put("flb_skiptime", Integer.valueOf((int)campaignEx.getFlbSkipTime()));
        contentValues.put("adspace_t", Integer.valueOf((int)campaignEx.getAdSpaceT()));
        contentValues.put("cbd", Integer.valueOf((int)campaignEx.getCbd()));
        contentValues.put("vst", Integer.valueOf((int)campaignEx.getVst()));
        contentValues.put("vcn", Integer.valueOf((int)campaignEx.getVcn()));
        contentValues.put("token_r", Integer.valueOf((int)campaignEx.getTokenRule()));
        contentValues.put("encrypt_p", campaignEx.getEncryptPrice());
        contentValues.put("vck_t", Integer.valueOf((int)campaignEx.getVideoCheckType()));
        contentValues.put("vctn_t", Integer.valueOf((int)campaignEx.getVideoCtnType()));
        contentValues.put("rs_ignc_r", campaignEx.getRsIgnoreCheckRuleString());
        contentValues.put("view_com_time", Integer.valueOf((int)campaignEx.getVideoCompleteTime()));
        contentValues.put("tp_offer", Integer.valueOf((int)campaignEx.getTpOffer()));
        contentValues.put("fac", Integer.valueOf((int)campaignEx.getFac()));
        if (campaignEx.getAabEntity() != null) {
            contentValues.put("aab", campaignEx.getAabEntity().toJson().toString());
        }
        contentValues.put("privacy_url", campaignEx.getPrivacyUrl());
        contentValues.put("privacy_button_video", Integer.valueOf((int)campaignEx.getPrivacyButtonTemplateVisibility()));
        contentValues.put("imp_report_type", Integer.valueOf((int)campaignEx.getImpReportType()));
        long l2 = this.getWritableDatabase().insert("campaign", null, contentValues);
        // MONITOREXIT : f2
        return l2;
        catch (Exception exception) {
            aa.d("CampaignDao", exception.getLocalizedMessage());
            // MONITOREXIT : f2
            return -1L;
        }
    }

    public static f a(g g2) {
        Class<f> class_ = f.class;
        synchronized (f.class) {
            if (b == null) {
                b = new f(g2);
            }
            f f2 = b;
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return f2;
        }
    }

    /*
     * Exception decompiling
     */
    private CampaignEx a(Cursor var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl46.1 : ALOAD_2 : trying to set 1 previously set to 0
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

    /*
     * Exception decompiling
     */
    private List<CampaignEx> g(String var1_1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 3[TRYBLOCK]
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int a(String string2, long l2) {
        f f2 = this;
        synchronized (f2) {
            block5 : {
                try {
                    c c2 = d.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
                    if (c2 == null) {
                        c2 = d.a().b();
                    }
                    long l3 = 1000L * c2.Q();
                    this.a(l3, string2);
                    List<CampaignEx> list = this.a(string2, 0, 0, 1, false);
                    if (list == null || list.isEmpty()) break block5;
                    Iterator iterator = list.iterator();
                    while (iterator.hasNext()) {
                        boolean bl = ((CampaignEx)iterator.next()).isSpareOffer(l2, l3);
                        if (bl) continue;
                    }
                }
                catch (Exception exception) {
                    return 0;
                }
                return 0;
                return 1;
            }
            return -1;
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final long a(CampaignEx campaignEx, String string2, int n2) {
        ContentValues contentValues;
        block16 : {
            String string3;
            block15 : {
                f f2 = this;
                // MONITORENTER : f2
                if (campaignEx == null) {
                    // MONITOREXIT : f2
                    return 0L;
                }
                SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
                if (sQLiteDatabase != null) break block15;
                // MONITOREXIT : f2
                return -1L;
            }
            contentValues = new ContentValues();
            contentValues.put("id", campaignEx.getId());
            if (campaignEx.getPv_urls() != null && campaignEx.getPv_urls().size() > 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator iterator = campaignEx.getPv_urls().iterator();
                while (iterator.hasNext()) {
                    jSONArray.put((Object)((String)iterator.next()));
                }
                contentValues.put("pv_urls", jSONArray.toString());
            }
            contentValues.put("unitid", string2);
            contentValues.put("request_id", campaignEx.getRequestId());
            contentValues.put("n_request_id", campaignEx.getNRid());
            contentValues.put("local_request_id", campaignEx.getLocalRequestId());
            contentValues.put("n_local_request_id", campaignEx.getNLRid());
            contentValues.put("err_type_default_ad", Integer.valueOf((int)campaignEx.getErrTypeByDefaultAd()));
            contentValues.put("err_reason_default_ad", campaignEx.getErrReasonByDefaultAd());
            contentValues.put("tab", Integer.valueOf((int)campaignEx.getTab()));
            contentValues.put("package_name", campaignEx.getPackageName());
            contentValues.put("app_name", campaignEx.getAppName());
            contentValues.put("app_desc", campaignEx.getAppDesc());
            contentValues.put("app_size", campaignEx.getSize());
            contentValues.put("image_size", campaignEx.getImageSize());
            contentValues.put("icon_url", campaignEx.getIconUrl());
            contentValues.put("image_url", campaignEx.getImageUrl());
            contentValues.put("impression_url", campaignEx.getImpressionURL());
            contentValues.put("notice_url", campaignEx.getNoticeUrl());
            contentValues.put("download_url", campaignEx.getClickURL());
            contentValues.put("wtick", Integer.valueOf((int)campaignEx.getWtick()));
            contentValues.put("deeplink_url", campaignEx.getDeepLinkURL());
            contentValues.put("user_activation", Boolean.toString((boolean)campaignEx.getUserActivation()));
            contentValues.put("only_impression", campaignEx.getOnlyImpressionURL());
            contentValues.put("ts", Long.valueOf((long)campaignEx.getTimestamp()));
            contentValues.put("template", Integer.valueOf((int)campaignEx.getTemplate()));
            contentValues.put("click_mode", campaignEx.getClick_mode());
            contentValues.put("landing_type", campaignEx.getLandingType());
            contentValues.put("link_type", Integer.valueOf((int)campaignEx.getLinkType()));
            contentValues.put("star", Double.valueOf((double)campaignEx.getRating()));
            contentValues.put("cti", Integer.valueOf((int)campaignEx.getClickInterval()));
            contentValues.put("level", Integer.valueOf((int)campaignEx.getCacheLevel()));
            contentValues.put("adSource", Integer.valueOf((int)campaignEx.getType()));
            contentValues.put("ad_call", campaignEx.getAdCall());
            contentValues.put("fc_a", Integer.valueOf((int)campaignEx.getFca()));
            contentValues.put("fc_b", Integer.valueOf((int)campaignEx.getFcb()));
            contentValues.put("ad_url_list", campaignEx.getAd_url_list());
            contentValues.put("video_url", campaignEx.getVideoUrlEncode());
            contentValues.put("video_size", Integer.valueOf((int)campaignEx.getVideoSize()));
            contentValues.put("video_length", Integer.valueOf((int)campaignEx.getVideoLength()));
            contentValues.put("video_resolution", campaignEx.getVideoResolution());
            contentValues.put("endcard_click_result", Integer.valueOf((int)campaignEx.getEndcard_click_result()));
            contentValues.put("watch_mile", Integer.valueOf((int)campaignEx.getWatchMile()));
            contentValues.put("advImp", campaignEx.getAdvImp());
            contentValues.put("bty", Integer.valueOf((int)campaignEx.getBty()));
            contentValues.put("t_imp", Integer.valueOf((int)campaignEx.getTImp()));
            contentValues.put("guidelines", campaignEx.getGuidelines());
            contentValues.put("offer_type", Integer.valueOf((int)campaignEx.getOfferType()));
            contentValues.put("html_url", campaignEx.getHtmlUrl());
            contentValues.put("end_screen_url", campaignEx.getEndScreenUrl());
            contentValues.put("reward_amount", Integer.valueOf((int)campaignEx.getRewardAmount()));
            contentValues.put("reward_name", campaignEx.getRewardName());
            contentValues.put("reward_play_status", Integer.valueOf((int)campaignEx.getRewardPlayStatus()));
            contentValues.put("retarget", Integer.valueOf((int)campaignEx.getRetarget_offer()));
            contentValues.put("native_ad_tracking", campaignEx.getNativeVideoTrackingString());
            contentValues.put("playable_ads_without_video", Integer.valueOf((int)campaignEx.getPlayable_ads_without_video()));
            contentValues.put("endcard_url", campaignEx.getendcard_url());
            contentValues.put("video_end_type", Integer.valueOf((int)campaignEx.getVideo_end_type()));
            contentValues.put("md5_file", campaignEx.getVideoMD5Value());
            contentValues.put("nv_t2", Integer.valueOf((int)campaignEx.getNvT2()));
            contentValues.put("gif_url", campaignEx.getGifUrl());
            if (campaignEx.getRewardTemplateMode() != null) {
                contentValues.put("reward_teamplate", campaignEx.getRewardTemplateMode().a());
            }
            contentValues.put("c_coi", Integer.valueOf((int)campaignEx.getClickTimeOutInterval()));
            contentValues.put("c_ua", Integer.valueOf((int)campaignEx.getcUA()));
            contentValues.put("imp_ua", Integer.valueOf((int)campaignEx.getImpUA()));
            contentValues.put("jm_pd", Integer.valueOf((int)campaignEx.getJmPd()));
            contentValues.put("is_deleted", Integer.valueOf((int)campaignEx.getIsDeleted()));
            contentValues.put("is_click", Integer.valueOf((int)campaignEx.getIsClick()));
            contentValues.put("is_add_sucesful", Integer.valueOf((int)campaignEx.getIsAddSuccesful()));
            contentValues.put("short_ctime", String.valueOf((long)System.currentTimeMillis()));
            contentValues.put("ia_icon", campaignEx.getKeyIaIcon());
            contentValues.put("ia_url", campaignEx.getKeyIaUrl());
            contentValues.put("ia_rst", Integer.valueOf((int)campaignEx.getKeyIaRst()));
            contentValues.put("ia_ori", Integer.valueOf((int)campaignEx.getKeyIaOri()));
            contentValues.put("ad_type", Integer.valueOf((int)campaignEx.getAdType()));
            contentValues.put("ia_ext1", campaignEx.getIa_ext1());
            contentValues.put("ia_ext2", campaignEx.getIa_ext2());
            contentValues.put("is_download_zip", Integer.valueOf((int)campaignEx.getIsDownLoadZip()));
            contentValues.put("ia_cache", campaignEx.getInteractiveCache());
            contentValues.put("oc_time", Integer.valueOf((int)campaignEx.getOc_time()));
            contentValues.put("oc_type", Integer.valueOf((int)campaignEx.getOc_type()));
            contentValues.put("t_list", campaignEx.getT_list());
            CampaignEx.a a2 = campaignEx.getAdchoice();
            if (a2 != null) {
                contentValues.put("adchoice", a2.c());
                contentValues.put("adchoice_size_height", Integer.valueOf((int)a2.b()));
                contentValues.put("adchoice_size_width", Integer.valueOf((int)a2.a()));
            }
            contentValues.put("plct", Long.valueOf((long)campaignEx.getPlct()));
            contentValues.put("plctb", Long.valueOf((long)campaignEx.getPlctb()));
            contentValues.put("ad_html", campaignEx.getAdHtml());
            contentValues.put("ad_zip", campaignEx.getAdZip());
            contentValues.put("banner_url", campaignEx.getBannerUrl());
            contentValues.put("banner_html", campaignEx.getBannerHtml());
            contentValues.put("creative_id", Long.valueOf((long)campaignEx.getCreativeId()));
            contentValues.put("vid_crtv_id", Long.valueOf((long)campaignEx.getVidCrtvId()));
            contentValues.put("ec_crtv_id", Long.valueOf((long)campaignEx.getEcCrtvId()));
            contentValues.put("ec_temp_id", Long.valueOf((long)campaignEx.getEcTemplateId()));
            contentValues.put("is_bid_campaign", Boolean.valueOf((boolean)campaignEx.isBidCampaign()));
            contentValues.put("bid_token", campaignEx.getBidToken());
            contentValues.put("mraid", campaignEx.getMraid());
            contentValues.put("is_mraid_campaign", Boolean.valueOf((boolean)campaignEx.isMraid()));
            contentValues.put("omid", campaignEx.getOmid());
            contentValues.put("mof_tplid", Integer.valueOf((int)campaignEx.getMof_tplid()));
            contentValues.put("ready_rate", Integer.valueOf((int)campaignEx.getReady_rate()));
            contentValues.put("ext_data", campaignEx.getExt_data());
            contentValues.put("nscpt", Integer.valueOf((int)campaignEx.getNscpt()));
            contentValues.put("mof_template_url", campaignEx.getMof_template_url());
            contentValues.put("req_ext_data", campaignEx.getReq_ext_data());
            contentValues.put("readyState", Integer.valueOf((int)campaignEx.getReadyState()));
            contentValues.put("load_timeout", Integer.valueOf((int)campaignEx.getLoadTimeoutState()));
            contentValues.put("placement_id", campaignEx.getPlacementId());
            contentValues.put("maitve", Integer.valueOf((int)campaignEx.getMaitve()));
            contentValues.put("maitve_src", campaignEx.getMaitve_src());
            contentValues.put("flb", Integer.valueOf((int)campaignEx.getFlb()));
            contentValues.put("flb_skiptime", Integer.valueOf((int)campaignEx.getFlbSkipTime()));
            contentValues.put("adspace_t", Integer.valueOf((int)campaignEx.getAdSpaceT()));
            contentValues.put("cbd", Integer.valueOf((int)campaignEx.getCbd()));
            contentValues.put("vst", Integer.valueOf((int)campaignEx.getVst()));
            contentValues.put("vcn", Integer.valueOf((int)campaignEx.getVcn()));
            contentValues.put("token_r", Integer.valueOf((int)campaignEx.getTokenRule()));
            contentValues.put("encrypt_p", campaignEx.getEncryptPrice());
            contentValues.put("vck_t", Integer.valueOf((int)campaignEx.getVideoCheckType()));
            contentValues.put("vctn_t", Integer.valueOf((int)campaignEx.getVideoCtnType()));
            contentValues.put("rs_ignc_r", campaignEx.getRsIgnoreCheckRuleString());
            contentValues.put("view_com_time", Integer.valueOf((int)campaignEx.getVideoCompleteTime()));
            contentValues.put("tp_offer", Integer.valueOf((int)campaignEx.getTpOffer()));
            contentValues.put("fac", Integer.valueOf((int)campaignEx.getFac()));
            contentValues.put("privacy_url", campaignEx.getPrivacyUrl());
            contentValues.put("privacy_button_video", Integer.valueOf((int)campaignEx.getPrivacyButtonTemplateVisibility()));
            contentValues.put("imp_report_type", Integer.valueOf((int)campaignEx.getImpReportType()));
            if (campaignEx.getAabEntity() != null) {
                contentValues.put("aab", campaignEx.getAabEntity().toJson().toString());
            }
            if (!this.a(campaignEx.getId(), campaignEx.getTab(), string2, n2, campaignEx.getType(), campaignEx.isBidCampaign())) break block16;
            if (campaignEx.isBidCampaign()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("unitid = ");
                stringBuilder.append(string2);
                stringBuilder.append(" AND ");
                stringBuilder.append("is_bid_campaign");
                stringBuilder.append(" = 1");
                string3 = stringBuilder.toString();
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("id = ");
                stringBuilder.append(campaignEx.getId());
                stringBuilder.append(" AND ");
                stringBuilder.append("unitid");
                stringBuilder.append(" = ");
                stringBuilder.append(string2);
                stringBuilder.append(" AND ");
                stringBuilder.append("is_bid_campaign");
                stringBuilder.append(" = 0");
                string3 = stringBuilder.toString();
            }
            int n3 = this.getWritableDatabase().update("campaign", contentValues, string3, null);
            long l2 = n3;
            // MONITOREXIT : f2
            return l2;
        }
        long l3 = this.getWritableDatabase().insert("campaign", null, contentValues);
        // MONITOREXIT : f2
        return l3;
        catch (Exception exception) {
            aa.d("CampaignDao", exception.getLocalizedMessage());
            // MONITOREXIT : f2
            return -1L;
        }
    }

    public final List<CampaignEx> a(String string2, int n2, int n3, int n4) {
        String string3;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" WHERE unitid = '");
        stringBuilder.append(string2);
        stringBuilder.append("' AND ");
        stringBuilder.append("level");
        stringBuilder.append(" = ");
        stringBuilder.append(n3);
        stringBuilder.append(" AND ");
        stringBuilder.append("adSource");
        stringBuilder.append(" = ");
        stringBuilder.append(n4);
        String string4 = stringBuilder.toString();
        if (n2 > 0) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(" LIMIT ");
            stringBuilder2.append(n2);
            string3 = stringBuilder2.toString();
        } else {
            string3 = "";
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("SELECT * FROM campaign");
        stringBuilder3.append(string4);
        stringBuilder3.append(string3);
        return this.g(stringBuilder3.toString());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final List<CampaignEx> a(String string2, int n2, int n3, int n4, String string3) {
        f f2 = this;
        synchronized (f2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(" WHERE unitid = '");
            stringBuilder.append(string2);
            stringBuilder.append("'");
            stringBuilder.append(" AND ");
            stringBuilder.append("level");
            stringBuilder.append(" = ");
            stringBuilder.append(n3);
            stringBuilder.append(" AND ");
            stringBuilder.append("adSource");
            stringBuilder.append(" = ");
            stringBuilder.append(n4);
            String string4 = stringBuilder.toString();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(string4);
            stringBuilder2.append(" AND is_bid_campaign = 1");
            String string5 = stringBuilder2.toString();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(string5);
            stringBuilder3.append(" AND readyState = '0'");
            String string6 = stringBuilder3.toString();
            if (!TextUtils.isEmpty((CharSequence)string3)) {
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append(string6);
                stringBuilder4.append(" AND request_id = '");
                stringBuilder4.append(string3);
                stringBuilder4.append("'");
                string6 = stringBuilder4.toString();
            }
            String string7 = "";
            if (n2 > 0) {
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append(" LIMIT ");
                stringBuilder5.append(n2);
                string7 = stringBuilder5.toString();
            }
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append(string6);
            stringBuilder6.append(" order by ts ASC");
            String string8 = stringBuilder6.toString();
            StringBuilder stringBuilder7 = new StringBuilder();
            stringBuilder7.append("SELECT * FROM campaign");
            stringBuilder7.append(string8);
            stringBuilder7.append(string7);
            return this.g(stringBuilder7.toString());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final List<CampaignEx> a(String string2, int n2, int n3, int n4, boolean bl) {
        f f2 = this;
        synchronized (f2) {
            String string3;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(" WHERE unitid = '");
            stringBuilder.append(string2);
            stringBuilder.append("' AND ");
            stringBuilder.append("level");
            stringBuilder.append(" = ");
            stringBuilder.append(n3);
            stringBuilder.append(" AND ");
            stringBuilder.append("adSource");
            stringBuilder.append(" = ");
            stringBuilder.append(n4);
            String string4 = stringBuilder.toString();
            if (bl) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(string4);
                stringBuilder2.append(" AND is_bid_campaign = 1");
                string3 = stringBuilder2.toString();
            } else {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(string4);
                stringBuilder3.append(" AND is_bid_campaign = 0");
                string3 = stringBuilder3.toString();
            }
            String string5 = "";
            if (n2 > 0) {
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append(" LIMIT ");
                stringBuilder4.append(n2);
                string5 = stringBuilder4.toString();
            }
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("SELECT * FROM campaign");
            stringBuilder5.append(string3);
            stringBuilder5.append(string5);
            return this.g(stringBuilder5.toString());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a() {
        f f2 = this;
        synchronized (f2) {
            try {
                try {
                    long l2 = System.currentTimeMillis() - 3600000L;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("ts<");
                    stringBuilder.append(l2);
                    stringBuilder.append(" AND ");
                    stringBuilder.append("ts");
                    stringBuilder.append(">");
                    stringBuilder.append(0);
                    String string2 = stringBuilder.toString();
                    if (this.getWritableDatabase() != null) {
                        this.getWritableDatabase().delete("campaign", string2, null);
                    }
                }
                catch (Exception exception) {
                    aa.d("CampaignDao", exception.getLocalizedMessage());
                }
                return;
            }
            catch (Throwable throwable2) {}
            throw throwable2;
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void a(long l2, String string2) {
        f f2 = this;
        // MONITORENTER : f2
        long l3 = System.currentTimeMillis();
        long l4 = l3 - l2;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(plctb>0 and (plctb* 1000+ts)<");
        stringBuilder.append(l3);
        stringBuilder.append(") or (");
        stringBuilder.append("plctb");
        stringBuilder.append("<=");
        stringBuilder.append(0);
        stringBuilder.append(" and ");
        stringBuilder.append("ts");
        stringBuilder.append("<");
        stringBuilder.append(l4);
        stringBuilder.append(") and ");
        stringBuilder.append("unitid");
        stringBuilder.append("=?");
        String string3 = stringBuilder.toString();
        String[] arrstring = new String[]{string2};
        if (this.getWritableDatabase() == null) return;
        {
            this.getWritableDatabase().delete("campaign", string3, arrstring);
            return;
        }
        catch (Exception exception) {
            aa.d(a, exception.getMessage());
        }
        // MONITOREXIT : f2
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a(String string2) {
        f f2 = this;
        synchronized (f2) {
            block8 : {
                boolean bl = TextUtils.isEmpty((CharSequence)string2);
                if (!bl) break block8;
                return;
            }
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("unitid");
                stringBuilder.append(" = '");
                stringBuilder.append(string2);
                stringBuilder.append("' AND ");
                stringBuilder.append("readyState");
                stringBuilder.append(" = ");
                stringBuilder.append(2);
                SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
                if (sQLiteDatabase == null) return;
                sQLiteDatabase.delete("campaign", stringBuilder.toString(), null);
                return;
            }
            catch (Exception exception) {
                aa.d("CampaignDao", exception.getLocalizedMessage());
                return;
            }
            finally {
            }
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void a(String string2, int n2, int n3) {
        String string3;
        block6 : {
            f f2 = this;
            // MONITORENTER : f2
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unitid = ");
            stringBuilder.append(string2);
            stringBuilder.append(" AND ");
            stringBuilder.append("level");
            stringBuilder.append(" = ");
            stringBuilder.append(n2);
            stringBuilder.append(" AND ");
            stringBuilder.append("adSource");
            stringBuilder.append(" = ");
            stringBuilder.append(n3);
            string3 = stringBuilder.toString();
            SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
            if (sQLiteDatabase != null) break block6;
            // MONITOREXIT : f2
            return;
        }
        this.getWritableDatabase().delete("campaign", string3, null);
        return;
        catch (Exception exception) {
            aa.d("CampaignDao", exception.getLocalizedMessage());
        }
        // MONITOREXIT : f2
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void a(String string2, int n2, int n3, boolean bl) {
        String string3;
        block6 : {
            f f2 = this;
            // MONITORENTER : f2
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unitid = ");
            stringBuilder.append(string2);
            stringBuilder.append(" AND ");
            stringBuilder.append("level");
            stringBuilder.append(" = ");
            stringBuilder.append(n2);
            stringBuilder.append(" AND ");
            stringBuilder.append("adSource");
            stringBuilder.append(" = ");
            stringBuilder.append(n3);
            String string4 = stringBuilder.toString();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(string4);
            stringBuilder2.append(" AND is_bid_campaign = ");
            int n4 = bl ? 1 : 0;
            stringBuilder2.append(n4);
            string3 = stringBuilder2.toString();
            SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
            if (sQLiteDatabase != null) break block6;
            // MONITOREXIT : f2
            return;
        }
        this.getWritableDatabase().delete("campaign", string3, null);
        return;
        catch (Exception exception) {
            aa.d("CampaignDao", exception.getLocalizedMessage());
        }
        // MONITOREXIT : f2
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void a(String var1_1, int var2_2, boolean var3_3) {
        block5 : {
            block6 : {
                var19_4 = this;
                // MONITORENTER : var19_4
                if (!var3_3) ** GOTO lbl14
                var12_5 = new StringBuilder();
                var12_5.append("placement_id = ");
                var12_5.append(var1_1);
                var12_5.append(" AND ");
                var12_5.append("ad_type");
                var12_5.append(" = ");
                var12_5.append(var2_2);
                var9_6 = var12_5.toString();
                break block6;
lbl14: // 1 sources:
                var4_7 = new StringBuilder();
                var4_7.append("ad_type = ");
                var4_7.append(var2_2);
                var9_6 = var4_7.toString();
            }
            var10_8 = this.getWritableDatabase();
            if (var10_8 != null) break block5;
            // MONITOREXIT : var19_4
            return;
        }
        try {
            this.getWritableDatabase().delete("campaign", var9_6, null);
            return;
        }
        catch (Exception var6_9) {
            aa.d("CampaignDao", var6_9.getLocalizedMessage());
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void a(String string2, String string3) {
        String string4;
        block6 : {
            f f2 = this;
            // MONITORENTER : f2
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("id = '");
            stringBuilder.append(string2);
            stringBuilder.append("' AND ");
            stringBuilder.append("unitid");
            stringBuilder.append(" = ");
            stringBuilder.append(string3);
            string4 = stringBuilder.toString();
            SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
            if (sQLiteDatabase != null) break block6;
            // MONITOREXIT : f2
            return;
        }
        this.getWritableDatabase().delete("campaign", string4, null);
        return;
        catch (Exception exception) {
            aa.d("CampaignDao", exception.getLocalizedMessage());
        }
        // MONITOREXIT : f2
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void a(String string2, String string3, int n2, int n3, boolean bl) {
        String string4;
        block8 : {
            f f2 = this;
            // MONITORENTER : f2
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("id = '");
            stringBuilder.append(string2);
            stringBuilder.append("' AND ");
            stringBuilder.append("unitid");
            stringBuilder.append(" = ");
            stringBuilder.append(string3);
            stringBuilder.append(" AND ");
            stringBuilder.append("level");
            stringBuilder.append(" = ");
            stringBuilder.append(n2);
            stringBuilder.append(" AND ");
            stringBuilder.append("adSource");
            stringBuilder.append(" = ");
            stringBuilder.append(n3);
            String string5 = stringBuilder.toString();
            if (bl) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(string5);
                stringBuilder2.append(" AND is_bid_campaign = 1");
                string4 = stringBuilder2.toString();
            } else {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(string5);
                stringBuilder3.append(" AND is_bid_campaign = 0");
                string4 = stringBuilder3.toString();
            }
            SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
            if (sQLiteDatabase != null) break block8;
            // MONITOREXIT : f2
            return;
        }
        this.getWritableDatabase().delete("campaign", string4, null);
        return;
        catch (Exception exception) {
            aa.d("CampaignDao", exception.getLocalizedMessage());
        }
        // MONITOREXIT : f2
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void a(String string2, String string3, boolean bl, String string4) {
        String string5;
        block6 : {
            f f2 = this;
            // MONITORENTER : f2
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("id = '");
            stringBuilder.append(string2);
            stringBuilder.append("' AND ");
            stringBuilder.append("unitid");
            stringBuilder.append(" = ");
            stringBuilder.append(string3);
            stringBuilder.append(" AND ");
            stringBuilder.append("is_bid_campaign");
            stringBuilder.append(" = ");
            String string6 = bl ? "1" : "0";
            stringBuilder.append(string6);
            stringBuilder.append(" AND ");
            stringBuilder.append("request_id");
            stringBuilder.append(" = '");
            stringBuilder.append(string4);
            stringBuilder.append("'");
            string5 = stringBuilder.toString();
            SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
            if (sQLiteDatabase != null) break block6;
            // MONITOREXIT : f2
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("readyState", Integer.valueOf((int)2));
        this.getWritableDatabase().update("campaign", contentValues, string5, null);
        return;
        catch (Exception exception) {
            aa.d("CampaignDao", exception.getLocalizedMessage());
        }
        // MONITOREXIT : f2
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String string2, List<CampaignEx> list) {
        f f2 = this;
        synchronized (f2) {
            if (list != null && list.size() > 0) {
                for (CampaignEx campaignEx : list) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("readyState", Integer.valueOf((int)2));
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("id = '");
                    stringBuilder.append(campaignEx.getId());
                    stringBuilder.append("' AND ");
                    stringBuilder.append("unitid");
                    stringBuilder.append(" = ");
                    stringBuilder.append(string2);
                    stringBuilder.append(" AND ");
                    stringBuilder.append("request_id");
                    stringBuilder.append(" = '");
                    stringBuilder.append(campaignEx.getRequestId());
                    stringBuilder.append("'");
                    String string3 = stringBuilder.toString();
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(string3);
                    stringBuilder2.append(" AND is_bid_campaign = ");
                    int n2 = campaignEx.isBidCampaign() ? 1 : 0;
                    stringBuilder2.append(n2);
                    String string4 = stringBuilder2.toString();
                    try {
                        SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
                        if (sQLiteDatabase == null) continue;
                        sQLiteDatabase.update("campaign", contentValues, string4, null);
                    }
                    catch (SQLException sQLException) {
                        aa.d("CampaignDao", sQLException.getLocalizedMessage());
                    }
                }
            }
            return;
        }
    }

    public final void a(String string2, List<CampaignEx> list, String string3) {
        f f2 = this;
        synchronized (f2) {
            if (list != null) {
                if (list.size() > 0) {
                    for (CampaignEx campaignEx : list) {
                        ContentValues contentValues;
                        SQLiteDatabase sQLiteDatabase;
                        try {
                            contentValues = new ContentValues();
                            contentValues.put("local_request_id", string3);
                            sQLiteDatabase = this.getWritableDatabase();
                            if (sQLiteDatabase == null) continue;
                        }
                        catch (Exception exception) {
                            aa.d("CampaignDao", exception.getLocalizedMessage());
                            continue;
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("unitid = '");
                        stringBuilder.append(string2);
                        stringBuilder.append("' AND ");
                        stringBuilder.append("id");
                        stringBuilder.append(" = '");
                        stringBuilder.append(campaignEx.getId());
                        stringBuilder.append("' AND ");
                        stringBuilder.append("request_id");
                        stringBuilder.append(" = '");
                        stringBuilder.append(campaignEx.getRequestId());
                        stringBuilder.append("'");
                        sQLiteDatabase.update("campaign", contentValues, stringBuilder.toString(), null);
                    }
                }
            }
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public final void a(String var1, List<CampaignEx> var2, String var3, int var4) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl109.1 : ALOAD : trying to set 1 previously set to 0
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

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String var1_1, List<CampaignEx> var2_2, List<CampaignEx> var3_3, boolean var4_4) {
        var58_5 = this;
        synchronized (var58_5) {
            block19 : {
                var6_6 = this.getWritableDatabase();
                if (var6_6 != null) break block19;
                return;
            }
            if (var2_2 == null) ** GOTO lbl50
            if (var2_2.size() <= 0) ** GOTO lbl50
            ** for (var30_14 : var2_2)
lbl13: // 1 sources:
            ** GOTO lbl50
lbl-1000: // 1 sources:
            {
                try {
                    var31_15 = new ContentValues();
                    var31_15.put("readyState", Integer.valueOf((int)0));
                    var33_9 = new StringBuilder();
                    var33_9.append("unitid = '");
                    var33_9.append(var1_1);
                    var33_9.append("' AND ");
                    var33_9.append("id");
                    var33_9.append(" = '");
                    var33_9.append(var30_14.getId());
                    var33_9.append("' AND ");
                    var33_9.append("request_id");
                    var33_9.append(" = '");
                    var33_9.append(var30_14.getRequestId());
                    var33_9.append("'");
                    var45_10 = var33_9.toString();
                    if (var4_4) {
                        var46_11 = new StringBuilder();
                        var46_11.append(var45_10);
                        var46_11.append(" AND ");
                        var46_11.append("is_bid_campaign");
                        var46_11.append(" = 1");
                        var51_12 = var46_11.toString();
                    } else {
                        var53_13 = new StringBuilder();
                        var53_13.append(var45_10);
                        var53_13.append(" AND ");
                        var53_13.append("is_bid_campaign");
                        var53_13.append(" = 0");
                        var51_12 = var53_13.toString();
                    }
                    this.getWritableDatabase().update("campaign", var31_15, var51_12, null);
                }
                catch (Exception var32_8) {
                    try {
                        aa.d("CampaignDao", var32_8.getLocalizedMessage());
                        continue;
lbl50: // 3 sources:
                        if (var3_3 == null) return;
                        if (var3_3.size() <= 0) return;
                        var7_16 = var3_3.iterator();
                        while (var7_16.hasNext() != false) {
                            var8_17 = (CampaignEx)var7_16.next();
                            try {
                                if (var8_17.getLoadTimeoutState() != 0) continue;
                                var12_19 = new StringBuilder();
                                var12_19.append("unitid");
                                var12_19.append(" = '");
                                var12_19.append(var1_1);
                                var12_19.append("' AND ");
                                var12_19.append("id");
                                var12_19.append(" = '");
                                var12_19.append(var8_17.getId());
                                var12_19.append("' AND ");
                                var12_19.append("request_id");
                                var12_19.append(" = '");
                                var12_19.append(var8_17.getRequestId());
                                var12_19.append("'");
                                if (var4_4) {
                                    var12_19.append(" AND is_bid_campaign = 1");
                                } else {
                                    var12_19.append(" AND is_bid_campaign = 0");
                                }
                                var26_20 = new ContentValues();
                                var26_20.put("readyState", Integer.valueOf((int)2));
                                this.getWritableDatabase().update("campaign", var26_20, var12_19.toString(), null);
                            }
                            catch (SQLException var9_18) {
                                aa.d("CampaignDao", var9_18.getLocalizedMessage());
                            }
                        }
                        return;
                    }
                    catch (Exception var10_21) {}
                    break;
lbl84: // 1 sources:
                    ** break;
                }
            }
            aa.d("CampaignDao", var10_21.getLocalizedMessage());
            {
                catch (Throwable var11_22) {}
                return;
                ** try [egrp 6[TRYBLOCK] [34 : 609->616)] { 
lbl89: // 1 sources:
                throw var11_22;
            }
lbl90: // 2 sources:
            catch (Throwable var5_23) {
                throw var5_23;
            }
        }
    }

    public final void a(String string2, List<CampaignEx> list, boolean bl) {
        f f2 = this;
        synchronized (f2) {
            block10 : {
                if (list == null) break block10;
                if (list.size() <= 0) break block10;
                for (CampaignEx campaignEx : list) {
                    StringBuilder stringBuilder;
                    block12 : {
                        block11 : {
                            try {
                                if (campaignEx.getLoadTimeoutState() != 0) continue;
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("unitid");
                                stringBuilder.append(" = '");
                                stringBuilder.append(string2);
                                stringBuilder.append("' AND ");
                                stringBuilder.append("id");
                                stringBuilder.append(" = '");
                                stringBuilder.append(campaignEx.getId());
                                stringBuilder.append("' AND ");
                                stringBuilder.append("request_id");
                                stringBuilder.append(" = '");
                                stringBuilder.append(campaignEx.getRequestId());
                                stringBuilder.append("'");
                                if (!bl) break block11;
                            }
                            catch (SQLException sQLException) {
                                aa.d("CampaignDao", sQLException.getLocalizedMessage());
                                continue;
                            }
                            stringBuilder.append(" AND is_bid_campaign = 1");
                            break block12;
                        }
                        stringBuilder.append(" AND is_bid_campaign = 0");
                    }
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("readyState", Integer.valueOf((int)2));
                    SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
                    if (sQLiteDatabase == null) continue;
                    sQLiteDatabase.update("campaign", contentValues, stringBuilder.toString(), null);
                }
            }
            return;
        }
    }

    public final void a(List<CampaignEx> list, String string2) {
        f f2 = this;
        synchronized (f2) {
            if (list != null) {
                if (list.size() > 0) {
                    for (CampaignEx campaignEx : list) {
                        StringBuilder stringBuilder;
                        SQLiteDatabase sQLiteDatabase;
                        ContentValues contentValues;
                        try {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("unitid");
                            stringBuilder.append(" = '");
                            stringBuilder.append(string2);
                            stringBuilder.append("' AND ");
                            stringBuilder.append("id");
                            stringBuilder.append(" = '");
                            stringBuilder.append(campaignEx.getId());
                            stringBuilder.append("' AND ");
                            stringBuilder.append("request_id");
                            stringBuilder.append(" = '");
                            stringBuilder.append(campaignEx.getRequestId());
                            stringBuilder.append("'");
                            contentValues = new ContentValues();
                            contentValues.put("readyState", Integer.valueOf((int)2));
                            sQLiteDatabase = this.getWritableDatabase();
                            if (sQLiteDatabase == null) continue;
                        }
                        catch (SQLException sQLException) {
                            aa.d("CampaignDao", sQLException.getLocalizedMessage());
                            continue;
                        }
                        sQLiteDatabase.update("campaign", contentValues, stringBuilder.toString(), null);
                    }
                }
            }
            return;
        }
    }

    public final void a(List<CampaignEx> list, String string2, String string3, int n2) {
        f f2 = this;
        synchronized (f2) {
            block6 : {
                if (list != null) {
                    block7 : {
                        if (list.size() == 0) break block6;
                        SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
                        if (sQLiteDatabase != null) break block7;
                        return;
                    }
                    Iterator iterator = list.iterator();
                    while (iterator.hasNext()) {
                        this.a((CampaignEx)iterator.next(), string2, string3, n2);
                    }
                    return;
                }
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean a(String string2, int n2, String string3, int n3, int n4, boolean bl) {
        f f2 = this;
        synchronized (f2) {
            String string4;
            if (bl) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("SELECT id FROM campaign WHERE ");
                stringBuilder.append("unitid = ");
                stringBuilder.append(string3);
                stringBuilder.append(" AND ");
                stringBuilder.append("is_bid_campaign");
                stringBuilder.append(" = 1");
                string4 = stringBuilder.toString();
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("SELECT id FROM campaign WHERE ");
                stringBuilder.append("id='");
                stringBuilder.append(string2);
                stringBuilder.append("' AND ");
                stringBuilder.append("tab");
                stringBuilder.append("=");
                stringBuilder.append(n2);
                stringBuilder.append(" AND ");
                stringBuilder.append("unitid");
                stringBuilder.append(" = '");
                stringBuilder.append(string3);
                stringBuilder.append("' AND ");
                stringBuilder.append("level");
                stringBuilder.append(" = ");
                stringBuilder.append(n3);
                stringBuilder.append(" AND ");
                stringBuilder.append("adSource");
                stringBuilder.append(" = ");
                stringBuilder.append(n4);
                stringBuilder.append(" AND ");
                stringBuilder.append("is_bid_campaign");
                stringBuilder.append(" = 0");
                string4 = stringBuilder.toString();
            }
            Cursor cursor = this.getReadableDatabase().rawQuery(string4, null);
            if (cursor != null && cursor.getCount() > 0) {
                cursor.close();
                return true;
            }
            if (cursor != null) {
                cursor.close();
            }
            return false;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final List<CampaignEx> b(String string2) {
        f f2 = this;
        synchronized (f2) {
            try {
                StringBuilder stringBuilder = new StringBuilder("SELECT * FROM ");
                stringBuilder.append("campaign");
                stringBuilder.append(" WHERE ");
                stringBuilder.append("unitid");
                stringBuilder.append(" = '");
                stringBuilder.append(string2);
                stringBuilder.append("' AND ");
                stringBuilder.append("readyState");
                stringBuilder.append(" = ");
                stringBuilder.append(2);
                Cursor cursor = this.getReadableDatabase().rawQuery(stringBuilder.toString(), null);
                if (cursor != null && cursor.getCount() > 0) {
                    ArrayList arrayList = new ArrayList();
                    while (cursor.moveToNext()) {
                        arrayList.add((Object)this.a(cursor));
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    return arrayList;
                }
                if (cursor != null) {
                    cursor.close();
                }
                return null;
            }
            catch (Exception exception) {}
            finally {
                return null;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final List<CampaignEx> b(String string2, int n2, int n3, int n4) {
        f f2 = this;
        synchronized (f2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(" WHERE unitid = '");
            stringBuilder.append(string2);
            stringBuilder.append("' AND ");
            stringBuilder.append("level");
            stringBuilder.append(" = ");
            stringBuilder.append(n3);
            stringBuilder.append(" AND ");
            stringBuilder.append("adSource");
            stringBuilder.append(" = ");
            stringBuilder.append(n4);
            String string3 = stringBuilder.toString();
            String string4 = "";
            if (n2 > 0) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(" LIMIT ");
                stringBuilder2.append(n2);
                string4 = stringBuilder2.toString();
            }
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("SELECT * FROM campaign");
            stringBuilder3.append(string3);
            stringBuilder3.append(string4);
            return this.g(stringBuilder3.toString());
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final List<CampaignEx> b(String var1_1, int var2_2, boolean var3_3) {
        block13 : {
            block12 : {
                block11 : {
                    block14 : {
                        var4_4 = null;
                        if (!var3_3) ** GOTO lbl13
                        var23_5 = new StringBuilder();
                        var23_5.append("placement_id = ");
                        var23_5.append(var1_1);
                        var23_5.append(" AND ");
                        var23_5.append("ad_type");
                        var23_5.append(" = ");
                        var23_5.append(var2_2);
                        var12_6 = var23_5.toString();
                        break block14;
lbl13: // 1 sources:
                        var5_7 = new StringBuilder();
                        var5_7.append("ad_type = ");
                        var5_7.append(var2_2);
                        var12_6 = var5_7.toString();
                    }
                    var13_8 = new StringBuilder();
                    var13_8.append("SELECT * FROM campaign WHERE ");
                    var13_8.append(var12_6);
                    var16_9 = var13_8.toString();
                    var17_10 = this.getReadableDatabase().rawQuery(var16_9, null);
                    var9_11 = null;
                    if (var17_10 == null) break block11;
                    try {
                        var20_12 = var17_10.getCount();
                        var9_11 = null;
                        if (var20_12 <= 0) break block11;
                        var8_13 = new ArrayList();
                        try {
                            while (var17_10.moveToNext()) {
                                var8_13.add((Object)this.a(var17_10));
                            }
                            var9_11 = var8_13;
                            break block11;
                        }
                        catch (Exception var21_14) {
                            var4_4 = var17_10;
                            var7_15 = var21_14;
                            break block12;
                        }
                    }
                    catch (Throwable var19_17) {
                        var4_4 = var17_10;
                        var6_18 = var19_17;
                        break block13;
                    }
                    catch (Exception var18_20) {
                        var4_4 = var17_10;
                        var7_15 = var18_20;
                        var8_13 = null;
                        break block12;
                    }
                }
                if (var17_10 == null) return var9_11;
                var17_10.close();
                return var9_11;
                catch (Exception var7_16) {
                    var8_13 = null;
                }
            }
            try {
                aa.d("CampaignDao", var7_15.getLocalizedMessage());
                if (var4_4 == null) return var8_13;
            }
            catch (Throwable var6_19) {
                // empty catch block
            }
            var4_4.close();
            return var8_13;
        }
        if (var4_4 == null) throw var6_18;
        var4_4.close();
        throw var6_18;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b(long l2, String string2) {
        f f2 = this;
        synchronized (f2) {
            try {
                try {
                    long l3 = System.currentTimeMillis() - l2;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("ts<");
                    stringBuilder.append(l3);
                    stringBuilder.append(" and ");
                    stringBuilder.append("unitid");
                    stringBuilder.append("=?");
                    String string3 = stringBuilder.toString();
                    String[] arrstring = new String[]{string2};
                    if (this.getWritableDatabase() != null) {
                        this.getWritableDatabase().delete("campaign", string3, arrstring);
                    }
                }
                catch (Exception exception) {
                    aa.d("CampaignDao", exception.getLocalizedMessage());
                }
                return;
            }
            catch (Throwable throwable2) {}
            throw throwable2;
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void b(String string2, String string3) {
        block6 : {
            f f2 = this;
            // MONITORENTER : f2
            SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
            if (sQLiteDatabase != null) break block6;
            // MONITOREXIT : f2
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("id = '");
        stringBuilder.append(string2);
        stringBuilder.append("' AND ");
        stringBuilder.append("request_id");
        stringBuilder.append(" = '");
        stringBuilder.append(string3);
        stringBuilder.append("'");
        String string4 = stringBuilder.toString();
        ContentValues contentValues = new ContentValues();
        contentValues.put("readyState", Integer.valueOf((int)2));
        this.getWritableDatabase().update("campaign", contentValues, string4, null);
        return;
        catch (Exception exception) {
            aa.d("CampaignDao", exception.getLocalizedMessage());
        }
        // MONITOREXIT : f2
    }

    public final void b(String string2, List<CampaignEx> list) {
        f f2 = this;
        synchronized (f2) {
            if (list != null) {
                if (list.size() > 0) {
                    for (CampaignEx campaignEx : list) {
                        SQLiteDatabase sQLiteDatabase;
                        ContentValues contentValues;
                        try {
                            contentValues = new ContentValues();
                            contentValues.put("readyState", Integer.valueOf((int)0));
                            sQLiteDatabase = this.getWritableDatabase();
                            if (sQLiteDatabase == null) continue;
                        }
                        catch (Exception exception) {
                            aa.d("CampaignDao", exception.getLocalizedMessage());
                            continue;
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("unitid = '");
                        stringBuilder.append(string2);
                        stringBuilder.append("' AND ");
                        stringBuilder.append("id");
                        stringBuilder.append(" = '");
                        stringBuilder.append(campaignEx.getId());
                        stringBuilder.append("' AND ");
                        stringBuilder.append("request_id");
                        stringBuilder.append(" = '");
                        stringBuilder.append(campaignEx.getRequestId());
                        stringBuilder.append("'");
                        sQLiteDatabase.update("campaign", contentValues, stringBuilder.toString(), null);
                    }
                }
            }
            return;
        }
    }

    public final void b(final List<CampaignEx> list, final String string2) {
        f f2 = this;
        synchronized (f2) {
            block6 : {
                if (list != null) {
                    if (list.size() == 0) {
                        break block6;
                    }
                    new Thread(new Runnable(){

                        public final void run() {
                            for (CampaignEx campaignEx : list) {
                                f.this.a(campaignEx, string2, 0);
                            }
                        }
                    }).start();
                    return;
                }
            }
            return;
        }
    }

    public final int c(String string2, String string3) {
        String string4;
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unitid = '");
            stringBuilder.append(string3);
            stringBuilder.append("'");
            stringBuilder.append(" AND ");
            stringBuilder.append("request_id");
            stringBuilder.append(" = '");
            stringBuilder.append(string2);
            stringBuilder.append("'");
            stringBuilder.append(" AND is_bid_campaign = 1");
            string4 = stringBuilder.toString();
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unitid = '");
            stringBuilder.append(string3);
            stringBuilder.append("'");
            stringBuilder.append(" AND is_bid_campaign = 1");
            string4 = stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string4);
        stringBuilder.append(" AND readyState = '0'");
        String string5 = stringBuilder.toString();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("readyState", Integer.valueOf((int)2));
            int n2 = this.getWritableDatabase().update("campaign", contentValues, string5, null);
            return n2;
        }
        catch (Exception exception) {
            aa.d("CampaignDao", exception.getLocalizedMessage());
            return 0;
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void c(String string2) {
        String string3;
        block6 : {
            f f2 = this;
            // MONITORENTER : f2
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unitid = ");
            stringBuilder.append(string2);
            string3 = stringBuilder.toString();
            SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
            if (sQLiteDatabase != null) break block6;
            // MONITOREXIT : f2
            return;
        }
        this.getWritableDatabase().delete("campaign", string3, null);
        return;
        catch (Exception exception) {
            aa.d("CampaignDao", exception.getLocalizedMessage());
        }
        // MONITOREXIT : f2
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final List<b> d(String string2) {
        Cursor cursor;
        ArrayList arrayList;
        block16 : {
            block13 : {
                block14 : {
                    Throwable throwable2;
                    block15 : {
                        arrayList = new ArrayList();
                        if (TextUtils.isEmpty((CharSequence)string2)) {
                            return arrayList;
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(" WHERE unitid = '");
                        stringBuilder.append(string2);
                        stringBuilder.append("'");
                        stringBuilder.append(" AND ");
                        stringBuilder.append("level");
                        stringBuilder.append(" = ");
                        stringBuilder.append(0);
                        stringBuilder.append(" AND ");
                        stringBuilder.append("adSource");
                        stringBuilder.append(" = ");
                        stringBuilder.append(1);
                        String string3 = stringBuilder.toString();
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(string3);
                        stringBuilder2.append(" AND is_bid_campaign = 1");
                        String string4 = stringBuilder2.toString();
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append(string4);
                        stringBuilder3.append(" AND readyState = '0'");
                        String string5 = stringBuilder3.toString();
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append(string5);
                        stringBuilder4.append(" group by request_id");
                        String string6 = stringBuilder4.toString();
                        StringBuilder stringBuilder5 = new StringBuilder();
                        stringBuilder5.append(string6);
                        stringBuilder5.append(" order by ts ASC");
                        String string7 = stringBuilder5.toString();
                        StringBuilder stringBuilder6 = new StringBuilder();
                        stringBuilder6.append("SELECT request_id as rid ,count(*) as ridCount ,vcn,token_r,bid_token,local_request_id,ts as timestamp FROM campaign");
                        stringBuilder6.append(string7);
                        String string8 = stringBuilder6.toString();
                        cursor = null;
                        try {
                            Object object;
                            Object object2 = object = new Object();
                            // MONITORENTER : object2
                        }
                        catch (Throwable throwable2) {
                            break block15;
                        }
                        catch (Exception exception) {
                            aa.d("CampaignDao", exception.getLocalizedMessage());
                            if (cursor == null) return arrayList;
                            break block16;
                        }
                        cursor = this.getReadableDatabase().rawQuery(string8, null);
                        // MONITOREXIT : object2
                        if (cursor != null) {
                            if (cursor.getCount() <= 0) break block13;
                            break block14;
                        }
                        break block13;
                    }
                    if (cursor == null) throw throwable2;
                    cursor.close();
                    throw throwable2;
                }
                while (cursor.moveToNext()) {
                    b b2 = new b();
                    String string9 = cursor.getString(cursor.getColumnIndex("rid"));
                    if (TextUtils.isEmpty((CharSequence)string9)) continue;
                    String string10 = cursor.getString(cursor.getColumnIndex("local_request_id"));
                    String string11 = cursor.getString(cursor.getColumnIndex("bid_token"));
                    int n2 = cursor.getInt(cursor.getColumnIndex("ridCount"));
                    int n3 = cursor.getInt(cursor.getColumnIndex("token_r"));
                    long l2 = cursor.getLong(cursor.getColumnIndex("timestamp"));
                    int n4 = cursor.getInt(cursor.getColumnIndex("vcn"));
                    b2.b(string9);
                    b2.c(n2);
                    b2.c(l2);
                    b2.a(n3);
                    b2.b(n4);
                    b2.c(string10);
                    if (!TextUtils.isEmpty((CharSequence)string11)) {
                        b2.a(string11);
                    }
                    arrayList.add((Object)b2);
                }
            }
            if (cursor == null) return arrayList;
        }
        cursor.close();
        return arrayList;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void d(String string2, String string3) {
        block7 : {
            f f2 = this;
            // MONITORENTER : f2
            boolean bl = TextUtils.isEmpty((CharSequence)string2);
            if (!bl) break block7;
            // MONITOREXIT : f2
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("unitid = '");
        stringBuilder.append(string2);
        stringBuilder.append("'");
        String string4 = stringBuilder.toString();
        if (!TextUtils.isEmpty((CharSequence)string3)) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(string4);
            stringBuilder2.append(" AND bid_token != '");
            stringBuilder2.append(string3);
            stringBuilder2.append("'");
            string4 = stringBuilder2.toString();
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(string4);
        stringBuilder3.append(" AND is_bid_campaign = 1");
        String string5 = stringBuilder3.toString();
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(string5);
        stringBuilder4.append(" AND bid_token IS NOT NULL");
        String string6 = stringBuilder4.toString();
        ContentValues contentValues = new ContentValues();
        contentValues.put("readyState", Integer.valueOf((int)2));
        this.getWritableDatabase().update("campaign", contentValues, string6, null);
        return;
        catch (Exception exception) {
            aa.d("CampaignDao", exception.getLocalizedMessage());
        }
        // MONITOREXIT : f2
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final List<String> e(String string2) {
        Cursor cursor;
        ArrayList arrayList;
        block15 : {
            block12 : {
                block13 : {
                    Throwable throwable2;
                    block14 : {
                        arrayList = new ArrayList();
                        if (TextUtils.isEmpty((CharSequence)string2)) {
                            return arrayList;
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(" WHERE unitid = '");
                        stringBuilder.append(string2);
                        stringBuilder.append("'");
                        String string3 = stringBuilder.toString();
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(string3);
                        stringBuilder2.append(" AND is_bid_campaign = 1");
                        String string4 = stringBuilder2.toString();
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append(string4);
                        stringBuilder3.append(" group by request_id");
                        String string5 = stringBuilder3.toString();
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append("SELECT request_id as rid FROM campaign");
                        stringBuilder4.append(string5);
                        String string6 = stringBuilder4.toString();
                        cursor = null;
                        try {
                            Object object;
                            Object object2 = object = new Object();
                            // MONITORENTER : object2
                        }
                        catch (Throwable throwable2) {
                            break block14;
                        }
                        catch (Exception exception) {
                            aa.d("CampaignDao", exception.getLocalizedMessage());
                            if (cursor == null) return arrayList;
                            break block15;
                        }
                        cursor = this.getReadableDatabase().rawQuery(string6, null);
                        // MONITOREXIT : object2
                        if (cursor != null) {
                            if (cursor.getCount() <= 0) break block12;
                            break block13;
                        }
                        break block12;
                    }
                    if (cursor == null) throw throwable2;
                    cursor.close();
                    throw throwable2;
                }
                while (cursor.moveToNext()) {
                    String string7 = cursor.getString(cursor.getColumnIndex("rid"));
                    if (TextUtils.isEmpty((CharSequence)string7)) continue;
                    arrayList.add((Object)string7);
                }
            }
            if (cursor == null) return arrayList;
        }
        cursor.close();
        return arrayList;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void e(String string2, String string3) {
        block7 : {
            f f2 = this;
            // MONITORENTER : f2
            boolean bl = TextUtils.isEmpty((CharSequence)string3);
            if (!bl) break block7;
            // MONITOREXIT : f2
            return;
        }
        String string4 = "";
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unitid = '");
            stringBuilder.append(string2);
            stringBuilder.append("' AND ");
            string4 = stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string4);
        stringBuilder.append("n_local_request_id");
        stringBuilder.append(" = '");
        stringBuilder.append(string3);
        stringBuilder.append("' AND ");
        stringBuilder.append("bid_token");
        stringBuilder.append(" IS NOT NULL AND ");
        stringBuilder.append("n_local_request_id");
        stringBuilder.append(" IS NOT NULL");
        String string5 = stringBuilder.toString();
        ContentValues contentValues = new ContentValues();
        contentValues.put("readyState", Integer.valueOf((int)2));
        this.getWritableDatabase().update("campaign", contentValues, string5, null);
        return;
        catch (Exception exception) {
            aa.d("CampaignDao", exception.getLocalizedMessage());
        }
        // MONITOREXIT : f2
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final ConcurrentHashMap<String, b> f(String string2) {
        ConcurrentHashMap concurrentHashMap;
        Cursor cursor;
        block15 : {
            block12 : {
                block13 : {
                    Throwable throwable2;
                    block14 : {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(" WHERE unitid = '");
                        stringBuilder.append(string2);
                        stringBuilder.append("'");
                        stringBuilder.append(" AND ");
                        stringBuilder.append("level");
                        stringBuilder.append(" = ");
                        stringBuilder.append(0);
                        stringBuilder.append(" AND ");
                        stringBuilder.append("adSource");
                        stringBuilder.append(" = ");
                        stringBuilder.append(1);
                        String string3 = stringBuilder.toString();
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(string3);
                        stringBuilder2.append(" AND is_bid_campaign = 1");
                        String string4 = stringBuilder2.toString();
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append(string4);
                        stringBuilder3.append(" AND readyState = '0'");
                        String string5 = stringBuilder3.toString();
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append("SELECT request_id as rid, id as cid, plct as plct, plctb as plctb, ts as timestamp FROM campaign");
                        stringBuilder4.append(string5);
                        String string6 = stringBuilder4.toString();
                        concurrentHashMap = new ConcurrentHashMap();
                        cursor = null;
                        try {
                            Object object;
                            Object object2 = object = new Object();
                            // MONITORENTER : object2
                        }
                        catch (Throwable throwable2) {
                            break block14;
                        }
                        catch (Exception exception) {
                            aa.d("CampaignDao", exception.getLocalizedMessage());
                            if (cursor == null) return concurrentHashMap;
                            break block15;
                        }
                        cursor = this.getReadableDatabase().rawQuery(string6, null);
                        // MONITOREXIT : object2
                        if (cursor != null) {
                            if (cursor.getCount() <= 0) break block12;
                            break block13;
                        }
                        break block12;
                    }
                    if (cursor == null) throw throwable2;
                    cursor.close();
                    throw throwable2;
                }
                while (cursor.moveToNext()) {
                    String string7 = cursor.getString(cursor.getColumnIndex("rid"));
                    String string8 = cursor.getString(cursor.getColumnIndex("cid"));
                    long l2 = cursor.getLong(cursor.getColumnIndex("plct"));
                    long l3 = cursor.getLong(cursor.getColumnIndex("plctb"));
                    long l4 = cursor.getLong(cursor.getColumnIndex("timestamp"));
                    if (concurrentHashMap.containsKey((Object)string7)) {
                        b b2 = (b)concurrentHashMap.get((Object)string7);
                        if (b2 == null) continue;
                        b2.b(string7);
                        b2.a(l2);
                        b2.b(l3);
                        b2.c(l4);
                        if (b2.c() == null) continue;
                        b2.c().add((Object)string8);
                        continue;
                    }
                    b b3 = new b();
                    b3.b(string7);
                    b3.a(l2);
                    b3.b(l3);
                    b3.c(l4);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add((Object)string8);
                    b3.a((List)arrayList);
                    concurrentHashMap.put((Object)string7, (Object)b3);
                }
            }
            if (cursor == null) return concurrentHashMap;
        }
        cursor.close();
        return concurrentHashMap;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void f(String string2, String string3) {
        f f2 = this;
        synchronized (f2) {
            try {
                try {
                    if (TextUtils.isEmpty((CharSequence)string3) || TextUtils.isEmpty((CharSequence)string2)) {
                        return;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("unitid = '");
                    stringBuilder.append(string2);
                    stringBuilder.append("' AND ");
                    stringBuilder.append("bid_token");
                    stringBuilder.append(" = '");
                    stringBuilder.append(string3);
                    stringBuilder.append("' AND ");
                    stringBuilder.append("bid_token");
                    stringBuilder.append(" IS NOT NULL");
                    String string4 = stringBuilder.toString();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("readyState", Integer.valueOf((int)2));
                    this.getWritableDatabase().update("campaign", contentValues, string4, null);
                }
                catch (Exception exception) {
                    aa.d("CampaignDao", exception.getLocalizedMessage());
                }
                return;
            }
            catch (Throwable throwable2) {}
            throw throwable2;
        }
    }

}

