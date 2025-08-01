/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.mbridge.msdk.dycreator.viewmodel.MBSplashViewVModel
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.same.report.q
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.mbridge.msdk.dycreator.wrapper;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mbridge.msdk.dycreator.b.a;
import com.mbridge.msdk.dycreator.e.f;
import com.mbridge.msdk.dycreator.viewmodel.BaseViewModel;
import com.mbridge.msdk.dycreator.viewmodel.MBCommonViewVModel;
import com.mbridge.msdk.dycreator.viewmodel.MBRewardViewVModel;
import com.mbridge.msdk.dycreator.viewmodel.MBSplashViewVModel;
import com.mbridge.msdk.dycreator.wrapper.DyAdType;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import java.io.File;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class DynamicViewCreator {
    private static volatile DynamicViewCreator a;
    private static int b = -201;

    private DynamicViewCreator() {
        com.mbridge.msdk.dycreator.a.b.a().a(b.d().g());
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private View a(Context var1_1, DyOption var2_2) {
        if (var2_2 == null) {
            return null;
        }
        var3_3 = var2_2.getFileDirs();
        if (var3_3 == null) {
            return null;
        }
        var4_4 = null;
        var5_5 = 0;
        block8 : do {
            block17 : {
                if (var5_5 >= var3_3.size()) return var4_4;
                if (TextUtils.isEmpty((CharSequence)((CharSequence)var3_3.get(var5_5)))) ** GOTO lbl66
                if (var5_5 != 0) break block17;
                var4_4 = (ViewGroup)f.a(var1_1).a((String)var3_3.get(var5_5));
                ** GOTO lbl66
            }
            var7_6 = (String)var3_3.get(var5_5);
            if (var1_1 == null || var4_4 == null || (var8_7 = TextUtils.isEmpty((CharSequence)var7_6))) ** GOTO lbl66
            var9_8 = new JSONObject(var7_6);
            var11_10 = var9_8.getString("folder_dir");
            if (TextUtils.isEmpty((CharSequence)var11_10) || (var12_11 = new JSONArray(var9_8.optString("ext_template"))).length() == 0) ** GOTO lbl66
            for (var13_12 = 0; var13_12 < var12_11.length(); ++var13_12) {
                var14_13 = var12_11.getJSONObject(var13_12);
                if (var14_13 == null) continue;
                var15_14 = new StringBuilder();
                var15_14.append(var11_10);
                var15_14.append(File.separator);
                var15_14.append(var14_13.optString("name"));
                var19_15 = var15_14.toString();
                var20_16 = f.a(var1_1).a(var19_15);
                if (var4_4 == null || var20_16 == null) continue;
                var21_17 = var14_13.getJSONObject("layout");
                if (var21_17 == null) ** GOTO lbl61
                if (var1_1 == null || var4_4 == null || var20_16 == null || var21_17 == null) continue;
            }
            ** GOTO lbl66
            {
                try {
                    var23_19 = var21_17.optString("parent_id");
                    var24_20 = TextUtils.isEmpty((CharSequence)var23_19) == false ? (ViewGroup)f.a(var1_1).a(var4_4, var23_19) : var4_4;
                    var25_21 = (RelativeLayout.LayoutParams)var24_20.getLayoutParams();
                    if (var25_21 == null) continue;
                    var26_22 = var21_17.optString("below", "");
                    if (!TextUtils.isEmpty((CharSequence)var26_22)) {
                        var25_21.addRule(3, var26_22.hashCode());
                    }
                    if (!TextUtils.isEmpty((CharSequence)(var27_23 = var21_17.optString("left_of", "")))) {
                        var25_21.addRule(0, var27_23.hashCode());
                    }
                    if (!TextUtils.isEmpty((CharSequence)(var28_24 = var21_17.optString("right_of", "")))) {
                        var25_21.addRule(1, var28_24.hashCode());
                    }
                    var29_25 = var21_17.optInt("index", -2);
                    var30_26 = var21_17.optInt("visibility", -1);
                    if (var30_26 != -1) {
                        var20_16.setVisibility(var30_26);
                    }
                    if (var29_25 != -2) {
                        var24_20.addView(var20_16, var29_25, (ViewGroup.LayoutParams)var25_21);
                        continue;
                    }
                    var24_20.addView(var20_16, (ViewGroup.LayoutParams)var25_21);
                    continue;
                }
                catch (Exception var22_18) {
                    try {
                        aa.d("DynamicViewCreator", var22_18.getMessage());
                        continue;
lbl61: // 1 sources:
                        var4_4.addView(var20_16, 3);
                    }
                    catch (Exception var10_9) {
                        try {
                            aa.d("DynamicViewCreator", var10_9.getMessage());
                        }
                        catch (Exception var6_27) {
                            aa.d("DynamicViewCreator", var6_27.getMessage());
                            return var4_4;
                            break;
                        }
lbl66: // 6 sources:
                        ++var5_5;
                        continue block8;
                    }
                    continue;
                }
            }
            break;
        } while (true);
    }

    private void a(DyOption dyOption, String string2, String string3) {
        if (dyOption != null) {
            try {
                if (!TextUtils.isEmpty((CharSequence)string2)) {
                    if (TextUtils.isEmpty((CharSequence)string3)) {
                        return;
                    }
                    Context context = b.d().g();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append((Object)dyOption.getDyAdType());
                    stringBuilder.append("");
                    q.a((Context)context, (String)stringBuilder.toString(), (int)dyOption.getTemplateType(), (String)string2, (String)string3, (CampaignEx)dyOption.getCampaignEx());
                    return;
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static DynamicViewCreator getInstance() {
        if (a != null) return a;
        Class<DynamicViewCreator> class_ = DynamicViewCreator.class;
        synchronized (DynamicViewCreator.class) {
            if (a != null) return a;
            a = new DynamicViewCreator();
            // ** MonitorExit[var1] (shouldn't be in output)
            return a;
        }
    }

    public View createDynamicView(DyOption dyOption) {
        if (dyOption == null) {
            return null;
        }
        Context context = b.d().g();
        if (context == null) {
            return null;
        }
        return this.a(context, dyOption);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void createDynamicView(DyOption dyOption, DynamicViewBackListener dynamicViewBackListener) {
        boolean bl;
        if (dyOption == null) {
            dynamicViewBackListener.viewCreateFail(new a(com.mbridge.msdk.dycreator.b.b.h));
            return;
        }
        if (dynamicViewBackListener == null) {
            return;
        }
        Context context = b.d().g();
        if (context == null) {
            dynamicViewBackListener.viewCreateFail(new a(com.mbridge.msdk.dycreator.b.b.b));
            return;
        }
        if (dyOption != null) {
            boolean bl2;
            if (dyOption.getCampaignEx() == null) {
                dynamicViewBackListener.viewCreateFail(new a(com.mbridge.msdk.dycreator.b.b.e));
                bl2 = false;
            } else {
                bl2 = true;
            }
            if (dyOption.getFile() == null && dyOption.getFileDirs() != null) {
                dynamicViewBackListener.viewCreateFail(new a(com.mbridge.msdk.dycreator.b.b.g));
                return;
            }
            bl = bl2;
        } else {
            bl = true;
        }
        if (!bl) return;
        try {
            this.a(dyOption, "create dynamic view", "start");
            View view = this.a(context, dyOption);
            if (view == null) {
                dynamicViewBackListener.viewCreateFail(new a(com.mbridge.msdk.dycreator.b.b.c));
                this.a(dyOption, "create dynamic view", "fail");
                return;
            }
            this.a(dyOption, "create dynamic view", "success");
            int n2 = 1.a[dyOption.getDyAdType().ordinal()];
            BaseViewModel baseViewModel = n2 != 1 ? (n2 != 2 ? new MBCommonViewVModel() : new MBRewardViewVModel(dyOption)) : new MBSplashViewVModel(dyOption);
            baseViewModel.setDynamicViewBackListener(dynamicViewBackListener);
            com.mbridge.msdk.dycreator.binding.b.a().a(baseViewModel);
            baseViewModel.setModelDataAndBind();
            this.a(dyOption, "create dynamic view", "bind_data_done");
            dynamicViewBackListener.viewCreatedSuccess(view);
            return;
        }
        catch (Exception exception) {
            aa.d("DynamicViewCreator", exception.getMessage());
            dynamicViewBackListener.viewCreateFail(new a(b, exception.getMessage()));
        }
    }

}

