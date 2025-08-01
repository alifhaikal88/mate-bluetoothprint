/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Rect
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.View
 *  android.view.View$OnAttachStateChangeListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$OnHierarchyChangeListener
 *  android.view.ViewTreeObserver
 *  android.view.ViewTreeObserver$OnGlobalLayoutListener
 *  android.view.ViewTreeObserver$OnScrollChangedListener
 *  android.view.ViewTreeObserver$OnWindowFocusChangeListener
 *  java.lang.Boolean
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.y;
import java.util.List;

public class ae {
    public static void a(final ViewGroup viewGroup, boolean bl, int n2, b b2, List<ViewGroup> list) {
        viewGroup.setTag(520093765, (Object)b2);
        viewGroup.setTag(520093766, (Object)n2);
        Object object = viewGroup.getTag(520093764);
        Boolean bl2 = true;
        if (object == bl2) {
            return;
        }
        final a a2 = viewGroup.new a();
        if (list != null && list.size() > 0) {
            for (int i2 = 0; i2 < list.size(); ++i2) {
                ((ViewGroup)list.get(i2)).setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener(){

                    public void onChildViewAdded(View view, View view2) {
                        a2.a = view2;
                    }

                    public void onChildViewRemoved(View view, View view2) {
                        a2.a = null;
                    }
                });
            }
        }
        viewGroup.getViewTreeObserver().addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener)a2);
        if (bl) {
            ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener(){

                public void onScrollChanged() {
                    try {
                        b b2 = (b)viewGroup.getTag(520093765);
                        ViewGroup viewGroup2 = viewGroup;
                        ae.b((View)viewGroup2, b2, (Integer)viewGroup2.getTag(520093766));
                        return;
                    }
                    catch (Exception exception) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("onScrollChanged exception ");
                        stringBuilder.append(viewGroup.getTag(520093765));
                        ApmHelper.reportCustomError(stringBuilder.toString(), "ViewUtils", exception);
                        return;
                    }
                }
            };
            viewGroup.getViewTreeObserver().addOnScrollChangedListener(onScrollChangedListener);
        }
        if (Build.VERSION.SDK_INT >= 18) {
            ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener = new ViewTreeObserver.OnWindowFocusChangeListener(){

                /*
                 * Enabled force condition propagation
                 * Lifted jumps to return sites
                 */
                public void onWindowFocusChanged(boolean bl) {
                    b b2 = (b)viewGroup.getTag(520093765);
                    if (b2 == null) return;
                    try {
                        b2.a(bl);
                        ViewGroup viewGroup2 = viewGroup;
                        ae.b((View)viewGroup2, b2, (Integer)viewGroup2.getTag(520093766));
                        return;
                    }
                    catch (Exception exception) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("onWindowFocusChanged exception ");
                        stringBuilder.append(viewGroup.getTag(520093765));
                        ApmHelper.reportCustomError(stringBuilder.toString(), "ViewUtils", exception);
                    }
                }
            };
            viewGroup.getViewTreeObserver().addOnWindowFocusChangeListener(onWindowFocusChangeListener);
        }
        viewGroup.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener(){

            public void onViewAttachedToWindow(View view) {
                b b2 = (b)viewGroup.getTag(520093765);
                if (b2 != null) {
                    b2.a();
                }
            }

            public void onViewDetachedFromWindow(View view) {
                b b2 = (b)viewGroup.getTag(520093765);
                if (b2 != null) {
                    b2.b();
                }
            }
        });
        viewGroup.setTag(520093764, (Object)bl2);
    }

    private static boolean a(View view, int n2) {
        return y.a(view, 20, n2);
    }

    private static void b(View view, b b2, Integer n2) {
        if (b2 == null) {
            return;
        }
        if (n2 == null) {
            n2 = 0;
        }
        Boolean bl = (Boolean)view.getTag(520093763);
        boolean bl2 = ae.a(view, n2);
        if (bl == null) {
            if (bl2) {
                b2.a(view, true);
                view.setTag(520093763, (Object)true);
                return;
            }
        } else if (bl != bl2) {
            b2.a(view, bl2);
            view.setTag(520093763, (Object)bl2);
        }
    }

    class a
    implements ViewTreeObserver.OnGlobalLayoutListener {
        View a = null;

        a() {
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public void onGlobalLayout() {
            try {
                b b2 = (b)ViewGroup.this.getTag(520093765);
                if (this.a == null) {
                    ViewGroup viewGroup = ViewGroup.this;
                    ae.b((View)viewGroup, b2, (Integer)viewGroup.getTag(520093766));
                    return;
                }
                Rect rect = new Rect();
                this.a.getGlobalVisibleRect(rect);
                Rect rect2 = new Rect();
                ViewGroup.this.getGlobalVisibleRect(rect2);
                if (rect.contains(rect2)) {
                    if (b2 != null) {
                        b2.a((View)ViewGroup.this, false);
                    }
                    ViewGroup.this.setTag(520093763, (Object)false);
                    return;
                }
                if (b2 != null) {
                    b2.a((View)ViewGroup.this, true);
                }
                ViewGroup.this.setTag(520093763, (Object)true);
                return;
            }
            catch (Exception exception) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onGlobalLayout exception ");
                stringBuilder.append(ViewGroup.this.getTag(520093765));
                ApmHelper.reportCustomError(stringBuilder.toString(), "ViewUtils", exception);
                return;
            }
        }
    }

    public static interface b {
        public void a();

        public void a(View var1, boolean var2);

        public void a(boolean var1);

        public void b();
    }

}

