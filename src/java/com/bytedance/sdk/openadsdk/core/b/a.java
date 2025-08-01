/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.SparseArray
 *  android.view.View
 *  android.view.ViewGroup
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.ref.WeakReference
 */
package com.bytedance.sdk.openadsdk.core.b;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.b.b;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.f;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.i;
import java.lang.ref.WeakReference;

public class a
extends b {
    private boolean G = false;
    private WeakReference<a> H;
    private int I;
    private boolean a = true;
    private boolean b = false;

    public a(Context context, q q2, String string, int n2) {
        super(context, q2, string, n2);
    }

    private String b(String string) {
        string.hashCode();
        int n2 = string.hashCode();
        int n3 = -1;
        switch (n2) {
            default: {
                break;
            }
            case 2091589896: {
                if (!string.equals((Object)"slide_banner_ad")) break;
                n3 = 4;
                break;
            }
            case 1844104722: {
                if (!string.equals((Object)"interaction")) break;
                n3 = 3;
                break;
            }
            case -712491894: {
                if (!string.equals((Object)"embeded_ad")) break;
                n3 = 2;
                break;
            }
            case -1263194568: {
                if (!string.equals((Object)"open_ad")) break;
                n3 = 1;
                break;
            }
            case -1695837674: {
                if (!string.equals((Object)"banner_ad")) break;
                n3 = 0;
            }
        }
        String string2 = "banner_call";
        switch (n3) {
            default: {
                string2 = "";
            }
            case 4: {
                return string2;
            }
            case 3: {
                return "interaction_call";
            }
            case 2: {
                return "feed_call";
            }
            case 1: {
                return "open_ad";
            }
            case 0: 
        }
        return string2;
    }

    /*
     * Enabled aggressive block sorting
     */
    private boolean d(View view) {
        block6 : {
            ViewGroup viewGroup;
            block7 : {
                String string;
                block3 : {
                    block4 : {
                        block5 : {
                            block2 : {
                                if (view == null) {
                                    return false;
                                }
                                if (!(view instanceof NativeVideoTsView)) break block2;
                                string = "NativeVideoTsView....";
                                break block3;
                            }
                            if (view.getId() == i.aE || view.getId() == i.K || view.getId() == i.L || view.getId() == i.M || view.getId() == i.N) break block4;
                            if (view.getId() == 520093726 || view.getId() == i.aJ) break block5;
                            if (!(view instanceof ViewGroup)) break block6;
                            break block7;
                        }
                        string = "tt_root_view....";
                        break block3;
                    }
                    string = "tt_video_ad_cover_center_layout....";
                }
                l.c("ClickCreativeListener", string);
                return true;
            }
            for (int i2 = 0; i2 < (viewGroup = (ViewGroup)view).getChildCount(); ++i2) {
                if (!this.d(viewGroup.getChildAt(i2))) continue;
                return true;
            }
        }
        return false;
    }

    private boolean h() {
        return q.c(this.e) && this.e.w() == 1;
    }

    private boolean i() {
        return this instanceof f;
    }

    private boolean j() {
        boolean bl;
        block9 : {
            block8 : {
                if (this.e == null) {
                    return false;
                }
                if (this.i()) {
                    return false;
                }
                if (this.e.ad() != 5 && this.e.ad() != 15) {
                    return false;
                }
                if (this.I == 0) {
                    this.I = this.e.aS();
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("!isViewVisibility()=");
                stringBuilder.append(true ^ this.b());
                stringBuilder.append(",isAutoPlay()=");
                stringBuilder.append(this.a());
                stringBuilder.append(",!isCoverPageVisibility()=");
                stringBuilder.append(true ^ this.c());
                l.b("ClickCreativeListener", stringBuilder.toString());
                if (this.I == 5 && this.h() && this.a() && !this.b() && !this.c()) {
                    return false;
                }
                int n2 = this.I;
                if (n2 == 1 || n2 == 2) break block8;
                bl = false;
                if (n2 != 5) break block9;
            }
            bl = true;
        }
        return bl;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void a(View var1, float var2, float var3, float var4, float var5, SparseArray<c.a> var6, boolean var7) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl677.1 : ALOAD_0 : trying to set 1 previously set to 0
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

    public void a(a a2) {
        this.H = new WeakReference((Object)a2);
    }

    public void a(boolean bl) {
        this.a = bl;
    }

    protected boolean a() {
        q q2 = this.e;
        boolean bl = true;
        if (q2 == null) {
            return bl;
        }
        int n2 = this.e.aZ();
        boolean bl2 = o.d().b(n2);
        int n3 = com.bytedance.sdk.component.utils.o.c(o.a());
        if (bl2 != bl) {
            if (!bl2) {
                if (!bl2) {
                    if (!bl2) {
                        return bl;
                    }
                    if (!ac.d(n3)) {
                        if (ac.f(n3)) {
                            return bl;
                        }
                        bl = false;
                    }
                    return bl;
                }
                return false;
            }
            if (!ac.e(n3) && !ac.d(n3)) {
                if (ac.f(n3)) {
                    return bl;
                }
                bl = false;
            }
            return bl;
        }
        return ac.d(n3);
    }

    public void b(boolean bl) {
        this.b = bl;
    }

    public boolean b() {
        return false;
    }

    public void c(boolean bl) {
        this.G = bl;
    }

    public boolean c() {
        return false;
    }

    public static interface a {
        public long getVideoProgress();
    }

}

