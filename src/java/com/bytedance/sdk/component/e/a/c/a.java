/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.e.a.b.a.a
 *  com.bytedance.sdk.component.e.a.b.d
 *  com.bytedance.sdk.component.e.a.d.a
 *  com.bytedance.sdk.component.e.a.f
 *  com.bytedance.sdk.component.e.a.i
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.LinkedList
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicLong
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.e.a.c;

import android.text.TextUtils;
import com.bytedance.sdk.component.e.a.b.d;
import com.bytedance.sdk.component.e.a.c.b;
import com.bytedance.sdk.component.e.a.c.c;
import com.bytedance.sdk.component.e.a.f;
import com.bytedance.sdk.component.e.a.i;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

public class a {
    private static final LinkedList<String> a = new LinkedList();
    private static final LinkedList<String> b = new LinkedList();
    private static final LinkedList<String> c = new LinkedList();
    private static final LinkedList<String> d = new LinkedList();
    private static final Map<String, Integer> e = new HashMap();
    private static HashMap<String, Integer> f = null;
    private static String g = "upload_init";
    private static int h = 0;
    private static int i = 0;

    public static String a(int n2) {
        switch (n2) {
            default: {
                return "default";
            }
            case 7: {
                return "net error";
            }
            case 6: {
                return "empty message";
            }
            case 5: {
                return "server busy";
            }
            case 4: {
                return "new event";
            }
            case 3: {
                return "flush memory";
            }
            case 2: {
                return "flush memory db";
            }
            case 1: 
        }
        return "flush once";
    }

    public static String a(com.bytedance.sdk.component.e.a.d.a a2) {
        if (a2 != null) {
            if (a2.g() == null) {
                return null;
            }
            if (a.b()) {
                return null;
            }
            if (a2.b() == 3) {
                return a2.g().optString("event");
            }
            return a2.g().optString("label");
        }
        return null;
    }

    public static void a() {
        if (f != null) {
            return;
        }
        String[] arrstring = new String[446];
        arrstring[0] = "first_view";
        arrstring[1] = "open_splash";
        arrstring[2] = "ad_landing_webview_init";
        arrstring[3] = "show_failed_topview";
        arrstring[4] = "adstyle_template_show";
        arrstring[5] = "splash_init_monitor_first";
        arrstring[6] = "download_video_succeed";
        arrstring[7] = "shake_skip";
        arrstring[8] = "receive";
        arrstring[9] = "video_over_auto";
        arrstring[10] = "render_time";
        arrstring[11] = "splash_ad";
        arrstring[12] = "preload_start";
        arrstring[13] = "mute";
        arrstring[14] = "covered";
        arrstring[15] = "download_image_failed";
        arrstring[16] = "splash_init_monitor_all";
        arrstring[17] = "preload_success_time";
        arrstring[18] = "download_video_start_sdk";
        arrstring[19] = "download_video_count";
        arrstring[20] = "not_showing_reason";
        arrstring[21] = "download_image_succeed";
        arrstring[22] = "load_video_success";
        arrstring[23] = "launch_covered";
        arrstring[24] = "download_video_prepare";
        arrstring[25] = "download_video_start";
        arrstring[26] = "boarding";
        arrstring[27] = "ad_wap_stat";
        arrstring[28] = "splash_pick";
        arrstring[29] = "preload_fail";
        arrstring[30] = "should_show";
        arrstring[31] = "adstyle_template_fill";
        arrstring[32] = "unmute";
        arrstring[33] = "preload_success";
        arrstring[34] = "show_failed";
        arrstring[35] = "stop_showing_monitor";
        arrstring[36] = "download_video_no_download";
        arrstring[37] = "track_url";
        arrstring[38] = "download_creative_duration";
        arrstring[39] = "adstyle_template_render";
        arrstring[40] = "download_video_count_splash_sdk";
        arrstring[41] = "landing_preload_finish";
        arrstring[42] = "adstyle_template_load";
        arrstring[43] = "load_ad_duration";
        arrstring[44] = "client_false_show";
        arrstring[45] = "client_false";
        arrstring[46] = "download_video_failed";
        arrstring[47] = "data_invalid";
        arrstring[48] = "topview_boarding";
        arrstring[49] = "topview_start_download";
        arrstring[50] = "topview_show_confirmed";
        arrstring[51] = "splash_start_download";
        arrstring[52] = "topview_show_rejected";
        arrstring[53] = "splash_no_download";
        arrstring[54] = "redownload_video_count";
        arrstring[55] = "topview_other_show";
        arrstring[56] = "topview_no_download";
        arrstring[57] = "ad_selected";
        arrstring[58] = "invalid_model";
        arrstring[59] = "topview_deliver";
        arrstring[60] = "ad_no_selected";
        arrstring[61] = "topview_ad_download_retry_label";
        arrstring[62] = "request";
        arrstring[63] = "response";
        arrstring[64] = "parse_finished";
        arrstring[65] = "front_performance";
        arrstring[66] = "ad_resp";
        arrstring[67] = "ad_resp_nodata";
        arrstring[68] = "preload_finish";
        arrstring[69] = "transit_show";
        arrstring[70] = "splash_switch";
        arrstring[71] = "block_splash_F2";
        arrstring[72] = "render_picture_time";
        arrstring[73] = "network_type";
        arrstring[74] = "play_start_error";
        arrstring[75] = "load_video_error";
        arrstring[76] = "render_picture_timeout";
        arrstring[77] = "py_loading_success";
        arrstring[78] = "download_status";
        arrstring[79] = "first_screen_load_finish";
        arrstring[80] = "landing_preload_failed";
        arrstring[81] = "data_received";
        arrstring[82] = "preload_result";
        arrstring[83] = "show_result";
        arrstring[84] = "reponse";
        arrstring[85] = "valid_time";
        arrstring[86] = "brand_satefy_context";
        arrstring[87] = "topview_ad_link_fail_label";
        arrstring[88] = "end_feed_request";
        arrstring[89] = "start_feed_request";
        arrstring[90] = "set_feed_data";
        arrstring[91] = "delayinstall_conflict_with_back_dialog";
        arrstring[92] = "clean_fetch_apk_head_failed";
        arrstring[93] = "cleanspace_download_after_quite_clean";
        arrstring[94] = "fps_too_low";
        arrstring[95] = "open_policy";
        arrstring[96] = "landing_perf_stats";
        arrstring[97] = "preload_topview";
        arrstring[98] = "show_effect_start";
        arrstring[99] = "dislike_monitor";
        arrstring[100] = "hour_show";
        arrstring[101] = "hour_skip";
        arrstring[102] = "triggered";
        arrstring[103] = "click_sound_switch";
        arrstring[104] = "enter_loft";
        arrstring[105] = "download_resume";
        arrstring[106] = "install_view_result";
        arrstring[107] = "contiguous_ad_event";
        arrstring[108] = "contiguous_ad_remove_event";
        arrstring[109] = "report_monitor";
        arrstring[110] = "open_landing_blank";
        arrstring[111] = "dynamic_ad";
        arrstring[112] = "report_load_failed";
        arrstring[113] = "ad_download_failed";
        arrstring[114] = "download_video_start_first_sdk";
        arrstring[115] = "splash_receive";
        arrstring[116] = "video_play";
        arrstring[117] = "clean_fetch_apk_head_switch_close";
        arrstring[118] = "label_external_permission";
        arrstring[119] = "pause_reserve_wifi_switch_status";
        arrstring[120] = "landing_download_dialog_show";
        arrstring[121] = "download_connect";
        arrstring[122] = "download_uncompleted";
        arrstring[123] = "pause_reserve_wifi_dialog_show";
        arrstring[124] = "download_io";
        arrstring[125] = "pause_reserve_wifi_confirm";
        arrstring[126] = "skvc_load_time";
        arrstring[127] = "segment_io";
        arrstring[128] = "click_no";
        arrstring[129] = "pause_reserve_wifi_cancel_on_wifi";
        arrstring[130] = "udp_stop";
        arrstring[131] = "mma_url";
        arrstring[132] = "error_save_sp";
        arrstring[133] = "download_notification_try_show";
        arrstring[134] = "ttd_pref_monitor";
        arrstring[135] = "item_above_the_fold_stay_time";
        arrstring[136] = "ttdownloader_unity";
        arrstring[137] = "bdad_query_log";
        arrstring[138] = "bdad_load_finish";
        arrstring[139] = "bdad_load";
        arrstring[140] = "bdad_load_fail";
        arrstring[141] = "undefined";
        arrstring[142] = "valid_stock";
        arrstring[143] = "show_filter";
        arrstring[144] = "splash_pk_result";
        arrstring[145] = "endcard_page_info";
        arrstring[146] = "page_on_create";
        arrstring[147] = "statistics_feed_docker";
        arrstring[148] = "show_search_card_word";
        arrstring[149] = "ad_new_video_render_start_label";
        arrstring[150] = "ad_new_video_play_start_label";
        arrstring[151] = "ad_new_video_ad_patch_data_set_null_label";
        arrstring[152] = "ad_new_video_ad_patch_play_label";
        arrstring[153] = "ad_new_video_ad_patch_render_label";
        arrstring[154] = "debug_touch_start";
        arrstring[155] = "try_second_request";
        arrstring[156] = "egg_unzip_success";
        arrstring[157] = "tap_2";
        arrstring[158] = "anti_0_result";
        arrstring[159] = "anti_2_result";
        arrstring[160] = "egg_unzip_no_start";
        arrstring[161] = "preload_no_start";
        arrstring[162] = "bind_impression_212202";
        arrstring[163] = "guide_auth_dialog_cancel";
        arrstring[164] = "show_im_entry";
        arrstring[165] = "sub_reco_impression_v2";
        arrstring[166] = "sync_request_log_mask";
        arrstring[167] = "no_send_sync_request";
        arrstring[168] = "load_timeout";
        arrstring[169] = "send_sync_request";
        arrstring[170] = "sync_request_not_show";
        arrstring[171] = "show_subv_tt_video_food";
        arrstring[172] = "track";
        arrstring[173] = "custom_event";
        arrstring[174] = "rd_landing_page_stat";
        arrstring[175] = "update_local_data";
        arrstring[176] = "showlimit";
        arrstring[177] = "upload_result";
        arrstring[178] = "debug_othershow";
        arrstring[179] = "debug_otherclick";
        arrstring[180] = "ad_show_time";
        arrstring[181] = "push_launch";
        arrstring[182] = "union_send_duplicate";
        arrstring[183] = "mnpl_js_finish_load";
        arrstring[184] = "mnpl_resource_finish_load";
        arrstring[185] = "mnpl_material_render_timeout";
        arrstring[186] = "mnpl_render_timing";
        arrstring[187] = "mnpl_vedio_interactive_timegap";
        arrstring[188] = "click_non_rectify_area";
        arrstring[189] = "start_impression";
        arrstring[190] = "end_impression";
        arrstring[191] = "picture_render_time";
        arrstring[192] = "splash_stop_show";
        arrstring[193] = "skip_post";
        arrstring[194] = "skan_show_start";
        arrstring[195] = "skan_show_end";
        arrstring[196] = "load_video_start";
        arrstring[197] = "rifle_ad_monitor";
        arrstring[198] = "download_video_redownload";
        arrstring[199] = "splash_video_quality";
        arrstring[200] = "splash_video_end";
        arrstring[201] = "splash_video_pause";
        arrstring[202] = "splash_video_failed";
        arrstring[203] = "adtrace_start_clear";
        arrstring[204] = "adtrace_clear_past_data";
        arrstring[205] = "adtrace_end_clear";
        arrstring[206] = "adtrace_write_success";
        arrstring[207] = "adtrace_write_failed";
        arrstring[208] = "adtrace_read_result";
        arrstring[209] = "adtrace_read_success";
        arrstring[210] = "adtrace_read_failed";
        arrstring[211] = "pick_model";
        arrstring[212] = "cache_model";
        arrstring[213] = "adtrace_reparse_file";
        arrstring[214] = "deeplink_failed_all";
        arrstring[215] = "ad_live_degenerate";
        arrstring[216] = "ad_live_miss";
        arrstring[217] = "live_play_fail";
        arrstring[218] = "sko_show_success";
        arrstring[219] = "sko_show_fail";
        arrstring[220] = "commerce_apps_open";
        arrstring[221] = "commerce_apps_jump";
        arrstring[222] = "pic_card_show";
        arrstring[223] = "live_ad_card_render_finish";
        arrstring[224] = "adtrace_select";
        arrstring[225] = "received_card_status";
        arrstring[226] = "live_ad_page_load_success";
        arrstring[227] = "mp_download_result";
        arrstring[228] = "download_video_cancel";
        arrstring[229] = "jump_count";
        arrstring[230] = "adtrace_try_show";
        arrstring[231] = "show_cart_entrance";
        arrstring[232] = "live_ad_page_load_fail";
        arrstring[233] = "click_interacted";
        arrstring[234] = "pop_up";
        arrstring[235] = "pop_up_cancel";
        arrstring[236] = "stream_loadtime";
        arrstring[237] = "mnpl_guide_comp_render";
        arrstring[238] = "thirdquartile";
        arrstring[239] = "customer_feed_pause";
        arrstring[240] = "customer_play_start";
        arrstring[241] = "customer_feed_break";
        arrstring[242] = "click_area_log";
        arrstring[243] = "customer_feed_continue";
        arrstring[244] = "customer_feed_play";
        arrstring[245] = "mnpl_resource_start_preload";
        arrstring[246] = "mnpl_resource_finish_preload";
        arrstring[247] = "customer_feed_over";
        arrstring[248] = "get_preload_ad";
        arrstring[249] = "web_inspect_status";
        arrstring[250] = "web_report_status";
        arrstring[251] = "preload_begin";
        arrstring[252] = "preload_end";
        arrstring[253] = "open_begin";
        arrstring[254] = "open_end";
        arrstring[255] = "pangle_live_sdk_monitor";
        arrstring[256] = "success";
        arrstring[257] = "rifle_load_state";
        arrstring[258] = "rifle_uri_load_state";
        arrstring[259] = "component_init";
        arrstring[260] = "component_release";
        arrstring[261] = "ad_lynx_download_sendAdLog";
        arrstring[262] = "dynamic2_render";
        arrstring[263] = "lynx_card_show";
        arrstring[264] = "pop_up_download";
        arrstring[265] = "live_shelf_commodity_show";
        arrstring[266] = "unity_fe_click";
        arrstring[267] = "enter_ads_explain";
        arrstring[268] = "adx_ads_switch";
        arrstring[269] = "personal_ads_switch";
        arrstring[270] = "qc_product_picture_cancel";
        arrstring[271] = "qc_product_picture_save";
        arrstring[272] = "qc_product_picture_press";
        arrstring[273] = "qc_product_detail_show";
        arrstring[274] = "qc_price_instruction_click";
        arrstring[275] = "qc_edit_sku_num_click";
        arrstring[276] = "service_description_page_duration";
        arrstring[277] = "enter_business_qualification_page ";
        arrstring[278] = "service_description_page_show";
        arrstring[279] = "order_words_fe";
        arrstring[280] = "qc_payment_mode_show";
        arrstring[281] = "qc_click_ali_pay";
        arrstring[282] = "qc_district_addr_click";
        arrstring[283] = "qc_auto_information_add";
        arrstring[284] = "qc_dial_consult_cancel_btn_click";
        arrstring[285] = "qc_dial_consult_show";
        arrstring[286] = "qc_maomadeng_click";
        arrstring[287] = "qc_maomadeng_show";
        arrstring[288] = "slide_product_big_picture";
        arrstring[289] = "qc_service_description_close";
        arrstring[290] = "appstore_manager_request";
        arrstring[291] = "preload_video_result";
        arrstring[292] = "preload_video_start";
        arrstring[293] = "adtrace_bind";
        arrstring[294] = "topview_ad_link_match_event";
        arrstring[295] = "skip_leisure_interact_render";
        arrstring[296] = "click_start_download";
        arrstring[297] = "ad_lynx_landing_page_exception";
        arrstring[298] = "lynx_page_res_download_monitor_event";
        arrstring[299] = "live_fail";
        arrstring[300] = "live_over";
        arrstring[301] = "render_live_picture_success";
        arrstring[302] = "render_live_picture_fail";
        arrstring[303] = "live_play_success";
        arrstring[304] = "live_play_close";
        arrstring[305] = "item_play_pver";
        arrstring[306] = "ad_gap_info";
        arrstring[307] = "item_play_over";
        arrstring[308] = "has_period_first_chance";
        arrstring[309] = "enter_live_auto";
        arrstring[310] = "mnpl_material_video_scene_show";
        arrstring[311] = "ad_rerank";
        arrstring[312] = "in_web_click";
        arrstring[313] = "post_request_failed";
        arrstring[314] = "destroy";
        arrstring[315] = "bidding_load";
        arrstring[316] = "bidding_receive";
        arrstring[317] = "in_web_scroll";
        arrstring[318] = "tobsdk_livesdk_live_show";
        arrstring[319] = "xigua_ad_rerank";
        arrstring[320] = "applink_unity";
        arrstring[321] = "top_ad_show";
        arrstring[322] = "top_button_show";
        arrstring[323] = "skip_button_show";
        arrstring[324] = "skip_click";
        arrstring[325] = "shake_show";
        arrstring[326] = "skip_result";
        arrstring[327] = "show_personal_compliance_button_click";
        arrstring[328] = "personal_compliance_click";
        arrstring[329] = "ad_click_result";
        arrstring[330] = "ad_preload_video";
        arrstring[331] = "popup_show";
        arrstring[332] = "topview_feed_down";
        arrstring[333] = "qr_scan";
        arrstring[334] = "qr_show";
        arrstring[335] = "topview_popup_show";
        arrstring[336] = "topview_feed_over";
        arrstring[337] = "topview_feed_show";
        arrstring[338] = "feed_down";
        arrstring[339] = "engine_ad_send";
        arrstring[340] = "permission_click";
        arrstring[341] = "policy_click";
        arrstring[342] = "download_start_click";
        arrstring[343] = "mini_playable_style_report";
        arrstring[344] = "load_detect";
        arrstring[345] = "aweme_show_info";
        arrstring[346] = "click_convert_anchor_detail_page";
        arrstring[347] = "click_anchor_gift_button";
        arrstring[348] = "show_anchor_gift_page";
        arrstring[349] = "click_anchor_gift_card";
        arrstring[350] = "show_anchor_gift_card";
        arrstring[351] = "anchor_convert_button";
        arrstring[352] = "show_anchor_page";
        arrstring[353] = "search_result_click";
        arrstring[354] = "sdk_session_launch";
        arrstring[355] = "not_use_app_link_sdk";
        arrstring[356] = "click_ios_check";
        arrstring[357] = "auto_open";
        arrstring[358] = "bind_click_area";
        arrstring[359] = "page_load";
        arrstring[360] = "show_finish";
        arrstring[361] = "next_fresh";
        arrstring[362] = "play_ready";
        arrstring[363] = "splash_pk_time";
        arrstring[364] = "unshow";
        arrstring[365] = "feed_show_failed";
        arrstring[366] = "othershow_cancel";
        arrstring[367] = "lu_cache";
        arrstring[368] = "realtime_splash_result";
        arrstring[369] = "channel_override_result";
        arrstring[370] = "internal_jump_live_status";
        arrstring[371] = "mnpl_video_play_backward";
        arrstring[372] = "splash_enter_foreground";
        arrstring[373] = "splash_enter_background";
        arrstring[374] = "button_light";
        arrstring[375] = "long_press";
        arrstring[376] = "webview_material_missing_key_error";
        arrstring[377] = "live_life_project_click_card";
        arrstring[378] = "mnpl_click_event";
        arrstring[379] = "show_anchor_convert_button";
        arrstring[380] = "bdar_log_info";
        arrstring[381] = "bdar_ad_request";
        arrstring[382] = "bdar_lynx_template_load_time";
        arrstring[383] = "bdar_lynx_fallback";
        arrstring[384] = "bdar_fetch_template_data";
        arrstring[385] = "bdar_lynx_render_time";
        arrstring[386] = "bdar_video_play_effective";
        arrstring[387] = "bdar_video_first_frame";
        arrstring[388] = "bdar_lynx_jsb_error";
        arrstring[389] = "invalidate_back_url_monitor_event";
        arrstring[390] = "lynx_page_plugin_exception_event";
        arrstring[391] = "live_custom_interaction";
        arrstring[392] = "pinch";
        arrstring[393] = "if_splash_card";
        arrstring[394] = "splash_card_show";
        arrstring[395] = "card_show_fail";
        arrstring[396] = "splash_card_click";
        arrstring[397] = "splash_card_close";
        arrstring[398] = "wind_icon_click";
        arrstring[399] = "excluded";
        arrstring[400] = "show_error";
        arrstring[401] = "toutiao_ad_receive";
        arrstring[402] = "show_ad";
        arrstring[403] = "toutiao_ad_excluded";
        arrstring[404] = "close_card";
        arrstring[405] = "lynx_status";
        arrstring[406] = "qpon_join";
        arrstring[407] = "apk_download_user";
        arrstring[408] = "comment_key_word_show";
        arrstring[409] = "v3_show_ad";
        arrstring[410] = "show_wish_button";
        arrstring[411] = "enterSection";
        arrstring[412] = "single_comment_show";
        arrstring[413] = "enter_product_detail";
        arrstring[414] = "xigua_ad_request";
        arrstring[415] = "qpon_apply";
        arrstring[416] = "splash_total_duration";
        arrstring[417] = "splash_render_duration";
        arrstring[418] = "download_template_duration";
        arrstring[419] = "homepage_hot";
        arrstring[420] = "homepage_follow";
        arrstring[421] = "homepage_fresh";
        arrstring[422] = "video_play_success";
        arrstring[423] = "general_search";
        arrstring[424] = "video_render_cost";
        arrstring[425] = "single_ad_render_cost";
        arrstring[426] = "unexpected_accurate_pause";
        arrstring[427] = "mnpl_interact_skip";
        arrstring[428] = "web_report_request_url";
        arrstring[429] = "web_report_init_status";
        arrstring[430] = "first_request";
        arrstring[431] = "video_ended";
        arrstring[432] = "mnpl_script_error";
        arrstring[433] = "open_wechat_failed_shake";
        arrstring[434] = "open_wechat_shacke";
        arrstring[435] = "open_wechat_success_shake";
        arrstring[436] = "options_popup";
        arrstring[437] = "close_pers_ads_type";
        arrstring[438] = "check_closed_type";
        arrstring[439] = "ad_guide_panel";
        arrstring[440] = "learn_ads";
        arrstring[441] = "learn_adx_ads";
        arrstring[442] = "learn_pers_ads";
        arrstring[443] = "resume_closed_type";
        arrstring[444] = "twist";
        arrstring[445] = "open_wechat_shake";
        f = new HashMap(446);
        for (int i2 = 0; i2 < 446; ++i2) {
            String string = arrstring[i2];
            f.put((Object)string, (Object)1);
        }
    }

    public static void a(int n2, List<com.bytedance.sdk.component.e.a.d.a> list, long l2) {
        if (i.e().m().h()) {
            long l3 = System.currentTimeMillis() - l2;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("uploadCost:");
            stringBuilder.append(l3);
            c.a(stringBuilder.toString());
            if (n2 == 200) {
                d.d.ag().getAndAdd(l3);
                d.d.ae().incrementAndGet();
                d.d.ab().getAndAdd((long)list.size());
                d.d.M().getAndAdd((long)list.size());
                return;
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("-------AdThread code is ");
            stringBuilder2.append(n2);
            stringBuilder2.append(" error  ------------");
            c.d(stringBuilder2.toString());
            if (n2 == -1) {
                d.d.ac().getAndAdd((long)list.size());
            } else {
                d.d.Q().getAndAdd((long)list.size());
            }
            d.d.ah().getAndAdd(l3);
            d.d.af().incrementAndGet();
        }
    }

    private static void a(com.bytedance.sdk.component.e.a.d.a a2, String string, f f2) {
        String string2 = a.a(a2);
        if (!a.a(string2)) {
            String string3 = a.e(a2);
            if (a2.d() == 0 && f2.a()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append("_");
                stringBuilder.append(a.i(a2));
                stringBuilder.append("_");
                stringBuilder.append(string3);
                stringBuilder.append("_");
                stringBuilder.append(string);
                a.d(stringBuilder.toString());
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(List<com.bytedance.sdk.component.e.a.d.a> list, int n2) {
        Iterator iterator;
        block6 : {
            block5 : {
                try {
                    if (!i.e().m().h()) break block5;
                    iterator = list.iterator();
                    break block6;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
            return;
        }
        do {
            if (!iterator.hasNext()) {
                d.d.T().getAndAdd((long)list.size());
                return;
            }
            com.bytedance.sdk.component.e.a.d.a a2 = (com.bytedance.sdk.component.e.a.d.a)iterator.next();
            if (a2 != null && a2.i() != 0L) {
                long l2 = System.currentTimeMillis() - a2.i();
                d.d.R().incrementAndGet();
                d.d.W().getAndAdd(l2);
                a2.c(System.currentTimeMillis());
            }
            if (a2 == null) continue;
            a.f(a2);
        } while (true);
    }

    public static void a(List<com.bytedance.sdk.component.e.a.d.a> list, int n2, String string) {
        f f2 = i.e().m();
        if (f2 != null && f2.b() && list != null) {
            if (a.b()) {
                return;
            }
            boolean bl = false;
            StringBuilder stringBuilder = new StringBuilder();
            for (com.bytedance.sdk.component.e.a.d.a a2 : list) {
                if (a2.d() == 0) {
                    JSONObject jSONObject = a2.g();
                    String string2 = a.a(a2);
                    if (a2.b() == 3) {
                        if (jSONObject != null) {
                            string2 = jSONObject.optString("event");
                        }
                        stringBuilder.append(" [v3:");
                        stringBuilder.append(string2);
                        stringBuilder.append("] ");
                    } else {
                        long l2 = a.h(a2);
                        long l3 = a.i(a2);
                        int n3 = a.d(a2);
                        stringBuilder.append(" [");
                        stringBuilder.append(l2);
                        stringBuilder.append("_");
                        stringBuilder.append(string2);
                        if (l3 != 0L) {
                            stringBuilder.append("_");
                            stringBuilder.append(l3);
                        }
                        if (n3 == 0) {
                            stringBuilder.append("] ");
                        } else {
                            stringBuilder.append("_");
                            stringBuilder.append(n3);
                            stringBuilder.append("] ");
                        }
                    }
                    bl = true;
                    continue;
                }
                if (a2.d() != 1) continue;
                String string3 = a.b(a2);
                int n4 = a.c(a2);
                stringBuilder.append(" [");
                stringBuilder.append(n4);
                stringBuilder.append("_");
                stringBuilder.append(string3);
                stringBuilder.append("] ");
            }
            if (bl) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("ads:");
                stringBuilder2.append((Object)stringBuilder);
                stringBuilder2.append(a.a(n2));
                stringBuilder2.append(",");
                stringBuilder2.append(string);
                stringBuilder2.append(",total:");
                stringBuilder2.append(list.size());
                c.c("_upload", stringBuilder2.toString());
                return;
            }
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("stats:");
            stringBuilder3.append((Object)stringBuilder);
            stringBuilder3.append(a.a(n2));
            stringBuilder3.append(",");
            stringBuilder3.append(string);
            stringBuilder3.append(",total:");
            stringBuilder3.append(list.size());
            c.c("_upload", stringBuilder3.toString());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(List<com.bytedance.sdk.component.e.a.d.a> list, String string) {
        try {
            f f2 = i.e().m();
            if (f2 == null) {
                return;
            }
            if (!f2.h() || list == null) return;
            {
                for (com.bytedance.sdk.component.e.a.d.a a2 : list) {
                    if (a2 == null) continue;
                    a.a(a2, string, f2);
                }
                return;
            }
        }
        catch (Exception exception) {
            c.d(exception.getMessage());
        }
    }

    public static void a(JSONObject jSONObject, com.bytedance.sdk.component.e.a.d.a.a a2) {
        f f2 = i.e().m();
        if (f2 != null && f2.b() && a.c()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("log_show_query :");
            stringBuilder.append(jSONObject.optString("label"));
            stringBuilder.append(" ");
            stringBuilder.append((int)a2.e());
            c.a(stringBuilder.toString());
        }
    }

    public static void a(boolean bl, int n2, com.bytedance.sdk.component.e.a.d.a a2) {
        f f2 = i.e().m();
        if (a.b()) {
            return;
        }
        if (f2 != null && f2.b()) {
            String string;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("needUpload:");
            stringBuilder.append(bl);
            stringBuilder.append(",message:");
            stringBuilder.append(a.a(n2));
            String string2 = a.b(a2);
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                stringBuilder.append(",type:");
                stringBuilder.append(string2);
            }
            if (!TextUtils.isEmpty((CharSequence)(string = a.a(a2)))) {
                stringBuilder.append(",label:");
                stringBuilder.append(string);
            }
            c.c("_save", stringBuilder.toString());
        }
    }

    public static boolean a(String string) {
        HashMap<String, Integer> hashMap = f;
        if (hashMap != null && string != null) {
            return hashMap.containsKey((Object)string);
        }
        return false;
    }

    public static String b(com.bytedance.sdk.component.e.a.d.a a2) {
        if (a2 != null) {
            if (a2.g() == null) {
                return null;
            }
            if (a.b()) {
                return null;
            }
            return a2.g().optString("type");
        }
        return null;
    }

    private static String b(String string) {
        Class<a> class_ = a.class;
        synchronized (a.class) {
            try {
                LinkedList<String> linkedList = b;
                if ((long)linkedList.size() >= 10L) {
                    linkedList.removeFirst();
                    linkedList.add((Object)string);
                } else {
                    linkedList.add((Object)string);
                }
                StringBuilder stringBuilder = new StringBuilder();
                Iterator iterator = linkedList.iterator();
                while (iterator.hasNext()) {
                    stringBuilder.append((String)iterator.next());
                    stringBuilder.append(",");
                }
                String string2 = stringBuilder.toString();
                // ** MonitorExit[var11_1] (shouldn't be in output)
                return string2;
            }
            catch (Throwable throwable) {
                // ** MonitorExit[var11_1] (shouldn't be in output)
                throw throwable;
            }
        }
    }

    public static boolean b() {
        f f2 = i.e().m();
        return f2 != null && f2.g() == 2;
    }

    public static int c(com.bytedance.sdk.component.e.a.d.a a2) {
        if (a2 != null) {
            if (a2.g() == null) {
                return -1;
            }
            if (!a.e()) {
                return -1;
            }
            String string = a2.g().optString("event_extra");
            try {
                int n2 = new JSONObject(string).optInt("stats_index");
                return n2;
            }
            catch (JSONException jSONException) {
                jSONException.printStackTrace();
            }
        }
        return -1;
    }

    private static String c(String string) {
        Class<a> class_ = a.class;
        synchronized (a.class) {
            try {
                LinkedList<String> linkedList = c;
                if ((long)linkedList.size() >= 10L) {
                    linkedList.removeFirst();
                    linkedList.add((Object)string);
                } else {
                    linkedList.add((Object)string);
                }
                StringBuilder stringBuilder = new StringBuilder();
                Iterator iterator = linkedList.iterator();
                while (iterator.hasNext()) {
                    stringBuilder.append((String)iterator.next());
                    stringBuilder.append(",");
                }
                String string2 = stringBuilder.toString();
                // ** MonitorExit[var11_1] (shouldn't be in output)
                return string2;
            }
            catch (Throwable throwable) {
                // ** MonitorExit[var11_1] (shouldn't be in output)
                throw throwable;
            }
        }
    }

    public static boolean c() {
        return a.e() || a.f();
        {
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int d(com.bytedance.sdk.component.e.a.d.a a2) {
        Class<a> class_ = a.class;
        synchronized (a.class) {
            if (a2 == null) return 0;
            if (a2.g() != null) {
                boolean bl = a.e();
                if (!bl) {
                    // ** MonitorExit[class_] (shouldn't be in output)
                    return 0;
                }
                try {
                    return new JSONObject(a2.g().optString("ad_extra_data")).optInt("sdk_event_self_count");
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    // ** MonitorExit[class_] (shouldn't be in output)
                    return 0;
                }
            }
            // ** MonitorExit[class_] (shouldn't be in output)
            return 0;
        }
    }

    private static String d() {
        Class<a> class_ = a.class;
        synchronized (a.class) {
            try {
                StringBuilder stringBuilder = new StringBuilder();
                Iterator iterator = d.iterator();
                while (iterator.hasNext()) {
                    stringBuilder.append((String)iterator.next());
                    stringBuilder.append(",");
                }
                String string = stringBuilder.toString();
                // ** MonitorExit[var6] (shouldn't be in output)
                return string;
            }
            catch (Throwable throwable) {
                // ** MonitorExit[var6] (shouldn't be in output)
                throw throwable;
            }
        }
    }

    private static void d(String string) {
        Class<a> class_ = a.class;
        synchronized (a.class) {
            LinkedList<String> linkedList = d;
            if ((long)linkedList.size() >= 10L) {
                linkedList.removeFirst();
                linkedList.add((Object)string);
            } else {
                linkedList.add((Object)string);
            }
            // ** MonitorExit[var6_1] (shouldn't be in output)
            return;
        }
    }

    public static String e(com.bytedance.sdk.component.e.a.d.a a2) {
        if (a2 != null) {
            if (a2.g() == null) {
                return null;
            }
            if (a.b()) {
                return null;
            }
            String string = a2.g().optString("log_extra");
            if (!TextUtils.isEmpty((CharSequence)string)) {
                try {
                    String string2 = new JSONObject(string).optString("req_id");
                    return string2;
                }
                catch (JSONException jSONException) {
                    jSONException.printStackTrace();
                }
            }
        }
        return null;
    }

    private static boolean e() {
        f f2 = i.e().m();
        return f2 != null && f2.g() == 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void f(com.bytedance.sdk.component.e.a.d.a a2) {
        try {
            if (a2.d() != 0) return;
            if (i.e().m() == null) return;
            if (!i.e().m().a()) return;
            JSONObject jSONObject = a2.g();
            String string = a.a(a2);
            if (a.a(string)) return;
            a.e(a2);
            String string2 = jSONObject.optString("ad_extra_data");
            boolean bl = TextUtils.isEmpty((CharSequence)string2);
            if (bl) {
                JSONObject jSONObject2 = new JSONObject();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append("_");
                stringBuilder.append(a.i(a2));
                jSONObject2.put("will_send_labels", (Object)a.c(stringBuilder.toString()));
                jSONObject2.put("send_success_valid_labels", (Object)a.d());
                jSONObject.put("ad_extra_data", (Object)jSONObject2.toString());
                return;
            }
            JSONObject jSONObject3 = new JSONObject(string2);
            if (TextUtils.isEmpty((CharSequence)jSONObject3.optString("will_send_labels"))) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append("_");
                stringBuilder.append(a.i(a2));
                jSONObject3.put("will_send_labels", (Object)a.c(stringBuilder.toString()));
                jSONObject3.put("send_success_valid_labels", (Object)a.d());
            }
            jSONObject.put("ad_extra_data", (Object)jSONObject3.toString());
            return;
        }
        catch (Exception exception) {
            c.d(exception.getMessage());
        }
    }

    private static boolean f() {
        f f2 = i.e().m();
        return f2 != null && f2.g() == 1;
    }

    /*
     * Exception decompiling
     */
    public static void g(com.bytedance.sdk.component.e.a.d.a var0) {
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

    public static long h(com.bytedance.sdk.component.e.a.d.a a2) {
        if (a2 != null) {
            if (a2.g() == null) {
                return 0L;
            }
            if (!a.e()) {
                return 0L;
            }
            try {
                long l2 = new JSONObject(a2.g().optString("ad_extra_data")).optLong("sdk_event_index");
                return l2;
            }
            catch (Exception exception) {
                c.d(exception.getMessage());
            }
        }
        return 0L;
    }

    public static long i(com.bytedance.sdk.component.e.a.d.a a2) {
        if (a2 != null) {
            if (a2.g() == null) {
                return 0L;
            }
            if (!a.e()) {
                return 0L;
            }
            try {
                long l2 = new JSONObject(a2.g().optString("ad_extra_data")).optLong("sdk_event_valid_index");
                return l2;
            }
            catch (Exception exception) {
                c.d(exception.getMessage());
            }
        }
        return 0L;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void j(com.bytedance.sdk.component.e.a.d.a a2) {
        try {
            if (!a.e()) {
                return;
            }
            f f2 = i.e().m();
            if (!TextUtils.isEmpty((CharSequence)a2.c())) {
                b.a(d.d.Y(), 1);
            }
            if (f2 == null) return;
            if (!f2.b()) return;
            byte by = a2.d();
            if (by == 1) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("stats,[");
                stringBuilder.append("type:");
                stringBuilder.append(a.b(a2));
                stringBuilder.append(",index:");
                stringBuilder.append(a.c(a2));
                stringBuilder.append(",localId:");
                stringBuilder.append(a2.c());
                stringBuilder.append(",sessionId:");
                stringBuilder.append(a.k(a2));
                stringBuilder.append("]");
                c.c("_delete", stringBuilder.toString());
                return;
            }
            if (a2.d() != 0) return;
            byte by2 = a2.b();
            if (by2 == 3) {
                long l2;
                if (a2.g() == null) {
                    c.c("_delete", "v3_error");
                    return;
                }
                String string = a2.g().optString("event");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("v3,[");
                stringBuilder.append("label:");
                stringBuilder.append(string);
                long l3 = a.h(a2);
                if (l3 != 0L) {
                    stringBuilder.append(", index:");
                    stringBuilder.append(l3);
                }
                if ((l2 = a.i(a2)) != 0L) {
                    stringBuilder.append(", validIndex:");
                    stringBuilder.append(l2);
                }
                stringBuilder.append(", localId:");
                stringBuilder.append(a2.c());
                stringBuilder.append(", sessionId:");
                stringBuilder.append(a.k(a2));
                stringBuilder.append("]");
                c.c("_delete", stringBuilder.toString());
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            long l4 = a.i(a2);
            if (l4 != 0L) {
                stringBuilder.append("v1_core [");
                stringBuilder.append("label:");
                stringBuilder.append(a.a(a2));
            } else {
                stringBuilder.append("v1_debug [");
                stringBuilder.append("label:");
                stringBuilder.append(a.a(a2));
            }
            long l5 = a.h(a2);
            if (l5 != 0L) {
                stringBuilder.append(", index:");
                stringBuilder.append(l5);
            }
            if (l4 != 0L) {
                stringBuilder.append(", validIndex:");
                stringBuilder.append(l4);
            }
            stringBuilder.append(", localId:");
            stringBuilder.append(a2.c());
            stringBuilder.append(", sessionId:");
            stringBuilder.append(a.k(a2));
            stringBuilder.append("]");
            c.c("_delete", stringBuilder.toString());
            return;
        }
        catch (Exception exception) {
            c.d(exception.getMessage());
        }
    }

    private static String k(com.bytedance.sdk.component.e.a.d.a a2) {
        if (a2 != null) {
            if (a2.g() == null) {
                return null;
            }
            if (!a.e()) {
                return null;
            }
            JSONObject jSONObject = a2.g();
            String string = a2.d() == 1 ? jSONObject.optString("event_extra") : jSONObject.optString("ad_extra_data");
            try {
                String string2 = new JSONObject(string).optString("sdk_session_id");
                return string2;
            }
            catch (JSONException jSONException) {
                c.d(jSONException.getMessage());
            }
        }
        return null;
    }
}

