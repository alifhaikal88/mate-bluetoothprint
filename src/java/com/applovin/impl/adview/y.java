/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.webkit.WebSettings
 *  android.webkit.WebSettings$PluginState
 *  java.lang.Boolean
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.applovin.impl.adview;

import android.webkit.WebSettings;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

public final class y {
    private JSONObject a;

    public y(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    Integer a() {
        String string2 = JsonUtils.getString(this.a, "mixed_content_mode", null);
        if (StringUtils.isValidString(string2)) {
            if ("always_allow".equalsIgnoreCase(string2)) {
                return 0;
            }
            if ("never_allow".equalsIgnoreCase(string2)) {
                return 1;
            }
            if ("compatibility_mode".equalsIgnoreCase(string2)) {
                return 2;
            }
        }
        return null;
    }

    WebSettings.PluginState b() {
        String string2 = JsonUtils.getString(this.a, "plugin_state", null);
        if (StringUtils.isValidString(string2)) {
            if ("on".equalsIgnoreCase(string2)) {
                return WebSettings.PluginState.ON;
            }
            if ("on_demand".equalsIgnoreCase(string2)) {
                return WebSettings.PluginState.ON_DEMAND;
            }
            if ("off".equalsIgnoreCase(string2)) {
                return WebSettings.PluginState.OFF;
            }
        }
        return null;
    }

    Boolean c() {
        return JsonUtils.getBoolean(this.a, "allow_file_access", null);
    }

    Boolean d() {
        return JsonUtils.getBoolean(this.a, "load_with_overview_mode", null);
    }

    Boolean e() {
        return JsonUtils.getBoolean(this.a, "use_wide_view_port", null);
    }

    Boolean f() {
        return JsonUtils.getBoolean(this.a, "allow_content_access", null);
    }

    Boolean g() {
        return JsonUtils.getBoolean(this.a, "use_built_in_zoom_controls", null);
    }

    Boolean h() {
        return JsonUtils.getBoolean(this.a, "display_zoom_controls", null);
    }

    Boolean i() {
        return JsonUtils.getBoolean(this.a, "save_form_data", null);
    }

    Boolean j() {
        return JsonUtils.getBoolean(this.a, "geolocation_enabled", null);
    }

    Boolean k() {
        return JsonUtils.getBoolean(this.a, "need_initial_focus", null);
    }

    Boolean l() {
        return JsonUtils.getBoolean(this.a, "allow_file_access_from_file_urls", null);
    }

    Boolean m() {
        return JsonUtils.getBoolean(this.a, "allow_universal_access_from_file_urls", null);
    }

    Boolean n() {
        return JsonUtils.getBoolean(this.a, "offscreen_pre_raster", null);
    }
}

