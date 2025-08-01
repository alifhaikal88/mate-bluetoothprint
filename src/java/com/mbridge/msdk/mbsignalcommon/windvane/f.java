/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.mbridge.msdk.mbsignalcommon.base.e
 *  com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 */
package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;
import com.mbridge.msdk.mbsignalcommon.base.e;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.h;
import java.util.HashMap;

public final class f {
    private static HashMap<String, Class> a = new HashMap();
    private Context b;
    private Object c;
    private WindVaneWebView d;

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public f(Context var1_1, WindVaneWebView var2_2) {
        super();
        this.b = var1_1;
        this.d = var2_2;
        try {
            var18_3 = Class.forName((String)"com.mbridge.msdk.interstitial.signalcommon.interstitial");
            this.a(e.a, var18_3);
            ** GOTO lbl-1000
        }
        catch (ClassNotFoundException v0) {
            try lbl-1000: // 2 sources:
            {
                var17_4 = Class.forName((String)"com.mbridge.msdk.video.signal.communication.RewardSignal");
                this.a(e.b, var17_4);
                ** GOTO lbl-1000
            }
            catch (ClassNotFoundException v1) {
                try lbl-1000: // 2 sources:
                {
                    var16_5 = Class.forName((String)"com.mbridge.msdk.video.signal.communication.VideoCommunication");
                    this.a(e.c, var16_5);
                    ** GOTO lbl-1000
                }
                catch (ClassNotFoundException v2) {
                    try lbl-1000: // 2 sources:
                    {
                        var15_6 = Class.forName((String)"com.mbridge.msdk.interactiveads.signalcommon.Interactive");
                        this.a(e.d, var15_6);
                        ** GOTO lbl-1000
                    }
                    catch (ClassNotFoundException v3) {
                        try lbl-1000: // 2 sources:
                        {
                            var14_7 = Class.forName((String)"com.mbridge.msdk.mbsignalcommon.mraid.MraidSignalCommunication");
                            this.a(e.e, var14_7);
                            ** GOTO lbl-1000
                        }
                        catch (ClassNotFoundException v4) {
                            try lbl-1000: // 2 sources:
                            {
                                var13_8 = Class.forName((String)"com.mbridge.msdk.mbsignalcommon.communication.BannerSignalPlugin");
                                this.a(e.f, var13_8);
                                ** GOTO lbl-1000
                            }
                            catch (ClassNotFoundException v5) {
                                try lbl-1000: // 2 sources:
                                {
                                    var12_9 = Class.forName((String)"com.mbridge.msdk.splash.signal.SplashSignal");
                                    this.a(e.g, var12_9);
                                    ** GOTO lbl-1000
                                }
                                catch (ClassNotFoundException v6) {
                                    try lbl-1000: // 2 sources:
                                    {
                                        var11_10 = Class.forName((String)"com.mbridge.msdk.mbsignalcommon.webEnvCheck.WebGLCheckSignal");
                                        this.a(e.h, var11_10);
                                        return;
                                    }
                                    catch (ClassNotFoundException v7) {}
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private Object a(String string, WindVaneWebView windVaneWebView, Context context) {
        Class class_ = (Class)a.get((Object)string);
        if (class_ != null) {
            try {
                if (h.class.isAssignableFrom(class_)) {
                    h h2 = (h)class_.newInstance();
                    h2.initialize(context, windVaneWebView);
                    h2.initialize(this.c, windVaneWebView);
                    return h2;
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return null;
    }

    public final Object a(String string) {
        if (a == null) {
            a = new HashMap();
        }
        return this.a(string, this.d, this.b);
    }

    public final void a(Context context) {
        this.b = context;
    }

    public final void a(Object object) {
        this.c = object;
    }

    public final void a(String string, Class class_) {
        if (a == null) {
            a = new HashMap();
        }
        a.put((Object)string, (Object)class_);
    }
}

