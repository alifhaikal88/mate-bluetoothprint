/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.graphics.Rect
 *  android.graphics.drawable.Drawable
 *  android.hardware.SensorEventListener
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.TextView
 *  com.mbridge.msdk.dycreator.baseview.MBSplashClickView
 *  com.mbridge.msdk.dycreator.binding.a
 *  com.mbridge.msdk.dycreator.binding.response.SplashResData
 *  com.mbridge.msdk.dycreator.bus.EventBus
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.dycreator.binding;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.hardware.SensorEventListener;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import com.mbridge.msdk.dycreator.baseview.MBApkInfoView;
import com.mbridge.msdk.dycreator.baseview.MBFeedBack;
import com.mbridge.msdk.dycreator.baseview.MBLogoTextView;
import com.mbridge.msdk.dycreator.baseview.MBSplashClickView;
import com.mbridge.msdk.dycreator.baseview.MBSplashImageBgView;
import com.mbridge.msdk.dycreator.baseview.MBSplashPortView;
import com.mbridge.msdk.dycreator.baseview.MBSplashShakeView;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.binding.a;
import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.bridge.MBSplashData;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.d.a;
import com.mbridge.msdk.dycreator.e.d;
import com.mbridge.msdk.dycreator.g.e;
import com.mbridge.msdk.dycreator.g.f;
import com.mbridge.msdk.dycreator.g.g;
import com.mbridge.msdk.dycreator.g.h;
import com.mbridge.msdk.dycreator.g.i;
import com.mbridge.msdk.dycreator.listener.DyCountDownListenerWrapper;
import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.dycreator.viewmodel.BaseViewModel;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.c.c;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.foundation.tools.z;

public final class b {
    private static volatile b a;
    private com.mbridge.msdk.dycreator.g.d b = (com.mbridge.msdk.dycreator.g.d)com.mbridge.msdk.dycreator.d.a.a().a(a.a.a);
    private com.mbridge.msdk.dycreator.g.c c = (com.mbridge.msdk.dycreator.g.c)com.mbridge.msdk.dycreator.d.a.a().a(a.a.b);
    private f d = (f)com.mbridge.msdk.dycreator.d.a.a().a(a.a.c);
    private h e = (h)com.mbridge.msdk.dycreator.d.a.a().a(a.a.d);
    private BaseViewModel f;
    private com.mbridge.msdk.shake.b g;

    private b() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static b a() {
        if (a != null) return a;
        Class<b> class_ = b.class;
        synchronized (b.class) {
            if (a != null) return a;
            a = new b();
            // ** MonitorExit[var1] (shouldn't be in output)
            return a;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private com.mbridge.msdk.shake.b a(final View view, final MBSplashData mBSplashData) {
        if (mBSplashData == null) return this.g;
        DyOption dyOption = mBSplashData.getDyOption();
        if (dyOption == null) return this.g;
        try {
            com.mbridge.msdk.shake.b b2;
            if (!dyOption.isShakeVisible() || this.g != null) return this.g;
            this.g = b2 = new com.mbridge.msdk.shake.b(dyOption.getShakeStrenght(), 1000 * dyOption.getShakeTime()){

                @Override
                public final void a() {
                    View view2 = view;
                    if (view2 != null) {
                        try {
                            if (view2.getGlobalVisibleRect(new Rect())) {
                                SplashResData splashResData = new SplashResData();
                                mBSplashData.setClickType(4);
                                splashResData.setBaseViewData((com.mbridge.msdk.dycreator.f.a.a)mBSplashData);
                                splashResData.seteAction(EAction.DOWNLOAD);
                                EventBus.getDefault().post((Object)splashResData);
                                com.mbridge.msdk.shake.a.a().b(b.this.g);
                                return;
                            }
                        }
                        catch (Exception exception) {
                            aa.d("MBDataBinding", exception.getMessage());
                        }
                    }
                }
            };
            return this.g;
        }
        catch (Exception exception) {
            aa.d("MBDataBinding", exception.getMessage());
        }
        return this.g;
    }

    static /* synthetic */ void a(b b2, View view, Object object) {
        if (view != null && object != null && object instanceof com.mbridge.msdk.dycreator.f.a.a) {
            view.setOnClickListener((View.OnClickListener)new a((com.mbridge.msdk.dycreator.f.a.a)object));
        }
    }

    static /* synthetic */ void a(b b2, InterBase interBase, Object object) {
        if (interBase != null) {
            if (object == null) {
                return;
            }
            String string2 = interBase.getReportDes();
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                try {
                    if (object instanceof com.mbridge.msdk.dycreator.f.a.a && ((com.mbridge.msdk.dycreator.f.a.a)object).getBindData() != null) {
                        interBase.setDynamicReport(string2, ((com.mbridge.msdk.dycreator.f.a.a)object).getBindData());
                        return;
                    }
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static /* synthetic */ void b(b b2, InterBase interBase, Object object) {
        if (interBase == null) return;
        {
            if (object == null) {
                return;
            }
            String string2 = interBase.getEffectDes();
            if (TextUtils.isEmpty((CharSequence)string2)) return;
            {
                try {
                    boolean bl = interBase instanceof ViewGroup;
                    if (bl) {
                        ViewGroup viewGroup = (ViewGroup)interBase;
                        com.mbridge.msdk.dycreator.f.a.a a2 = (com.mbridge.msdk.dycreator.f.a.a)object;
                        if (string2 == null || !(string2 instanceof String)) return;
                        {
                            if (string2.equals((Object)"wobble") && viewGroup instanceof MBSplashShakeView) {
                                if (a2.getEffectData().isShakeVisible()) {
                                    if (b2.g != null) {
                                        com.mbridge.msdk.shake.a.a().b(b2.g);
                                    }
                                    com.mbridge.msdk.shake.a.a().a(b2.a((View)viewGroup, (MBSplashData)a2));
                                } else if (b2.g != null) {
                                    com.mbridge.msdk.shake.a.a().b(b2.g);
                                }
                            }
                            if (string2.equals((Object)"visible") && viewGroup instanceof MBApkInfoView) {
                                if (a2.getEffectData().isApkInfoVisible()) {
                                    if (a2 instanceof MBSplashData && !TextUtils.isEmpty((CharSequence)((MBSplashData)a2).getAppInfo())) {
                                        viewGroup.setVisibility(0);
                                    } else {
                                        viewGroup.setVisibility(4);
                                    }
                                } else {
                                    viewGroup.setVisibility(8);
                                }
                            }
                            string2.equals((Object)"anim");
                            return;
                        }
                    } else {
                        if (!(interBase instanceof View)) return;
                        {
                            final View view = (View)interBase;
                            if (string2 == null || !(string2 instanceof String)) return;
                            {
                                com.mbridge.msdk.dycreator.f.a.a a3 = (com.mbridge.msdk.dycreator.f.a.a)object;
                                if (string2.equals((Object)"countdown") && view != null && view instanceof TextView && a3 != null) {
                                    boolean bl2;
                                    final String string3 = (String)((TextView)view).getText();
                                    final String string4 = w.g(view.getContext());
                                    DyOption dyOption = a3.getEffectData();
                                    int n2 = 5;
                                    if (dyOption != null) {
                                        boolean bl3 = dyOption.isCanSkip();
                                        int n3 = dyOption.getCountDownTime();
                                        bl2 = bl3;
                                        n2 = n3;
                                    } else {
                                        bl2 = false;
                                    }
                                    ((TextView)view).setText((CharSequence)d.a(bl2, n2, string3, string4));
                                    DyOption dyOption2 = ((com.mbridge.msdk.dycreator.f.a.a)object).getEffectData();
                                    DyCountDownListenerWrapper dyCountDownListenerWrapper = new DyCountDownListenerWrapper(){

                                        @Override
                                        public final void getCountDownValue(int n2) {
                                            if (n2 == 0) {
                                                SplashResData splashResData = new SplashResData();
                                                splashResData.seteAction(EAction.CLOSE);
                                                EventBus.getDefault().post((Object)splashResData);
                                                return;
                                            }
                                            String string2 = d.a(bl2, n2, string3, string4);
                                            ((TextView)view).setText((CharSequence)string2);
                                        }
                                    };
                                    dyOption2.setDyCountDownListenerWrapper(dyCountDownListenerWrapper);
                                }
                                string2.equals((Object)"anim");
                                if (!string2.equals((Object)"visible")) return;
                                {
                                    if (view instanceof MBFeedBack) {
                                        if (com.mbridge.msdk.foundation.c.b.a().b()) {
                                            view.setVisibility(0);
                                        } else {
                                            view.setVisibility(8);
                                        }
                                    }
                                    if (!(view instanceof MBLogoTextView) || a3 == null || a3.getEffectData() == null || a3.getEffectData().isLogoVisible()) return;
                                    {
                                        ((MBLogoTextView)view).setCompoundDrawables(null, null, null, null);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    static /* synthetic */ void c(b var0, InterBase var1_1, Object var2_2) {
        if (var1_1 == null) return;
        if (var2_2 == null) {
            return;
        }
        var3_3 = var1_1.getBindDataDes();
        if (TextUtils.isEmpty((CharSequence)var3_3) != false) return;
        var5_4 = d.a(var2_2, var3_3);
        if (var5_4 == null) {
            return;
        }
        if (var1_1 instanceof ViewGroup) {
            var11_5 = (ViewGroup)var1_1;
            var12_6 = (com.mbridge.msdk.dycreator.f.a.a)var2_2;
            if (var11_5 == null) return;
            if (var11_5 instanceof MBSplashClickView) {
                if (var12_6 != null && var12_6.getEffectData() != null && var12_6.getEffectData().isClickButtonVisible() && !var12_6.getEffectData().isShakeVisible()) {
                    if (var5_4 != null && !TextUtils.isEmpty((CharSequence)var5_4.toString())) {
                        var11_5.setVisibility(0);
                        ((MBSplashClickView)var11_5).initView(var5_4.toString());
                    }
                } else {
                    var11_5.setVisibility(8);
                }
            }
            if (var11_5 instanceof MBSplashShakeView == false) return;
            if (var12_6 != null && var12_6.getEffectData() != null && var12_6.getEffectData().isShakeVisible()) {
                if (var5_4 == null) return;
                if (TextUtils.isEmpty((CharSequence)var5_4.toString()) != false) return;
                var11_5.setVisibility(0);
                ((MBSplashShakeView)var11_5).initView(var5_4.toString());
                return;
            }
            var11_5.setVisibility(8);
            return;
        }
        if (var1_1 instanceof View == false) return;
        var6_7 = (View)var1_1;
        var7_8 = (com.mbridge.msdk.dycreator.f.a.a)var2_2;
        if (var6_7 == null) return;
        if (var5_4 == null) return;
        var9_9 = var6_7 instanceof TextView;
        if (!var9_9) ** GOTO lbl45
        try {
            ((TextView)var6_7).setText((CharSequence)String.valueOf((Object)var5_4).replace((CharSequence)"\\n", (CharSequence)"\n"));
            return;
        }
        catch (Exception var10_10) {
            try {
                var10_10.printStackTrace();
                return;
lbl45: // 1 sources:
                if (var6_7 instanceof ImageView == false) return;
                if (var5_4 == null) return;
                if (var5_4 instanceof Integer) {
                    ((ImageView)var6_7).setImageResource(((Integer)var5_4).intValue());
                }
                if (var5_4 instanceof String == false) return;
                com.mbridge.msdk.foundation.same.c.b.a(com.mbridge.msdk.foundation.controller.b.d().g()).a(var5_4.toString(), new c(){

                    @Override
                    public final void onFailedLoad(String string2, String string3) {
                        View view = var6_7;
                        if (view != null) {
                            ((ImageView)view).setBackgroundColor(-7829368);
                        }
                    }

                    /*
                     * Unable to fully structure code
                     * Enabled aggressive block sorting
                     * Enabled unnecessary exception pruning
                     * Enabled aggressive exception aggregation
                     * Lifted jumps to return sites
                     */
                    @Override
                    public final void onSuccessLoad(Bitmap var1_1, String var2_2) {
                        if (var1_1 == null) ** GOTO lbl71
                        try {
                            if (!var1_1.isRecycled()) {
                                var4_3 = var1_1.getWidth() > var1_1.getHeight();
                                var5_4 = var7_8.getEffectData().getOrientation() == 1 ? var6_7.getResources().getConfiguration().orientation : var7_8.getEffectData().getOrientation();
                                if (var5_4 == 1) {
                                    if (var4_3) {
                                        var14_5 = var6_7;
                                        if (var14_5 instanceof MBSplashPortView) {
                                            if (var14_5.getParent() == null) return;
                                            ((ViewGroup)var6_7.getParent()).setVisibility(8);
                                            return;
                                        }
                                        if (var14_5 instanceof MBSplashImageBgView) {
                                            var14_5.setVisibility(0);
                                            var15_6 = z.a(var1_1);
                                            ((MBSplashImageBgView)var6_7).setScaleType(ImageView.ScaleType.CENTER_CROP);
                                            ((MBSplashImageBgView)var6_7).setImageBitmap(var15_6);
                                            return;
                                        }
                                    } else {
                                        var16_7 = var6_7;
                                        if (var16_7 instanceof MBSplashPortView) {
                                            var16_7.setVisibility(0);
                                            ((MBSplashPortView)var6_7).setScaleType(ImageView.ScaleType.FIT_CENTER);
                                            ((MBSplashPortView)var6_7).setImageBitmap(var1_1);
                                            return;
                                        }
                                        if (var16_7 instanceof MBSplashImageBgView) {
                                            var16_7.setVisibility(8);
                                            return;
                                        }
                                        if (var16_7 instanceof InterBase) {
                                            var17_8 = ((InterBase)var16_7).getEffectDes();
                                            var18_9 = (ViewGroup)var6_7.getParent();
                                            if (var18_9 != null) {
                                                d.a(var17_8, (View)var18_9, true);
                                            }
                                        }
                                    }
                                } else if (var4_3) {
                                    var6_10 = var6_7;
                                    if (var6_10 instanceof MBSplashPortView) {
                                        var6_10.setVisibility(0);
                                        ((MBSplashPortView)var6_7).setScaleType(ImageView.ScaleType.FIT_XY);
                                        ((ImageView)var6_7).setImageBitmap(var1_1);
                                        return;
                                    }
                                    if (var6_10 instanceof MBSplashImageBgView) {
                                        var6_10.setVisibility(8);
                                        var9_11 = z.a(var1_1);
                                        ((MBSplashImageBgView)var6_7).setImageBitmap(var9_11);
                                        return;
                                    }
                                    if (var6_10 instanceof InterBase) {
                                        var7_12 = ((InterBase)var6_10).getEffectDes();
                                        var8_13 = (ViewGroup)var6_7.getParent();
                                        if (var8_13 != null) {
                                            d.a(var7_12, (View)var8_13, true);
                                        }
                                    }
                                } else {
                                    var10_14 = var6_7;
                                    if (var10_14 instanceof MBSplashPortView) {
                                        var10_14.setVisibility(0);
                                        ((MBSplashPortView)var6_7).setImageBitmap(var1_1);
                                        return;
                                    }
                                    if (var10_14 instanceof MBSplashImageBgView) {
                                        var10_14.setVisibility(0);
                                        var13_15 = z.a(var1_1);
                                        ((MBSplashImageBgView)var6_7).setScaleType(ImageView.ScaleType.CENTER_CROP);
                                        ((MBSplashImageBgView)var6_7).setImageBitmap(var13_15);
                                        return;
                                    }
                                    if (var10_14 instanceof InterBase) {
                                        var11_16 = ((InterBase)var10_14).getEffectDes();
                                        var12_17 = (ViewGroup)var6_7.getParent();
                                        if (var12_17 != null) {
                                            d.a(var11_16, (View)var12_17, true);
                                        }
                                    }
                                }
                                ((ImageView)var6_7).setImageBitmap(var1_1);
                                return;
                            }
lbl71: // 3 sources:
                            ((ImageView)var6_7).setBackgroundColor(-7829368);
                            return;
                        }
                        catch (Exception var3_18) {
                            aa.d("MBDataBinding", var3_18.getMessage());
                            return;
                        }
                    }
                });
                return;
            }
            catch (Exception var8_11) {
                try {
                    var8_11.printStackTrace();
                    return;
                }
                catch (Exception var4_12) {
                    var4_12.printStackTrace();
                }
            }
        }
    }

    public final void a(final View view) {
        g g2 = new g(){

            @Override
            public final void a(Object object) {
                try {
                    View view2 = view;
                    if (view2 instanceof InterBase) {
                        b.a(b.this, (InterBase)view2, object);
                        return;
                    }
                }
                catch (Exception exception) {
                    aa.d("MBDataBinding", exception.getMessage());
                }
            }
        };
        int n2 = view.getId();
        h h2 = this.e;
        if (h2 != null) {
            h2.a(g2, n2);
        }
    }

    public final void a(BaseViewModel baseViewModel) {
        this.f = baseViewModel;
        if (baseViewModel != null) {
            baseViewModel.setClickSubject(this.c);
            this.f.setConcreteSubject(this.b);
            this.f.setEffectSubject(this.d);
            this.f.setReportSubject(this.e);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b() {
        b b2 = this;
        synchronized (b2) {
            com.mbridge.msdk.dycreator.g.d d2;
            f f2;
            com.mbridge.msdk.dycreator.g.c c2 = this.c;
            if (c2 != null) {
                c2.a();
            }
            if ((d2 = this.b) != null) {
                d2.a();
            }
            if ((f2 = this.d) != null) {
                f2.a();
            }
            if (this.f != null) {
                this.f = null;
            }
            if (this.g != null) {
                this.g = null;
            }
            if (a != null) {
                a = null;
            }
            return;
        }
    }

    public final void b(final View view) {
        e e2 = new e(){

            @Override
            public final void a(Object object) {
                try {
                    View view2 = view;
                    if (view2 instanceof InterBase) {
                        b.b(b.this, (InterBase)view2, object);
                        return;
                    }
                }
                catch (Exception exception) {
                    aa.d("MBDataBinding", exception.getMessage());
                }
            }
        };
        int n2 = view.getId();
        f f2 = this.d;
        if (f2 != null) {
            f2.a(e2, n2);
        }
    }

    public final void c(final View view) {
        i i2 = new i(){

            @Override
            public final void a(Object object) {
                try {
                    View view = view;
                    if (view instanceof InterBase) {
                        b.c(b.this, (InterBase)view, object);
                        return;
                    }
                }
                catch (Exception exception) {
                    aa.d("MBDataBinding", exception.getMessage());
                }
            }
        };
        int n2 = view.getId();
        com.mbridge.msdk.dycreator.g.d d2 = this.b;
        if (d2 != null) {
            d2.a(i2, n2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void d(final View view) {
        if (view == null) return;
        try {
            if (!(view instanceof InterBase)) return;
            String string2 = ((InterBase)view).getActionDes();
            if (TextUtils.isEmpty((CharSequence)string2)) return;
            if (string2.startsWith("click")) {
                com.mbridge.msdk.dycreator.g.b b2 = new com.mbridge.msdk.dycreator.g.b(){

                    @Override
                    public final void a(Object object) {
                        if (object == null) {
                            return;
                        }
                        try {
                            if (d.a(view, (com.mbridge.msdk.dycreator.f.a.a)object)) {
                                b.a(b.this, view, object);
                                return;
                            }
                        }
                        catch (Exception exception) {
                            aa.d("MBDataBinding", exception.getMessage());
                        }
                    }
                };
                int n2 = view.getId();
                com.mbridge.msdk.dycreator.g.c c2 = this.c;
                if (c2 == null) return;
                c2.a(b2, n2);
                return;
            }
            if (string2.equals((Object)"move")) {
                return;
            }
            if (string2.equals((Object)"long_click")) {
                return;
            }
            string2.equals((Object)"wobble");
            return;
        }
        catch (Exception exception) {
            aa.d("MBDataBinding", exception.getMessage());
        }
    }

}

