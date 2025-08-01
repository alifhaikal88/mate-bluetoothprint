/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  android.view.animation.AlphaAnimation
 *  android.view.animation.Animation
 *  android.view.animation.Animation$AnimationListener
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.applovin.impl.sdk.utils;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import com.applovin.impl.sdk.utils.h;

public class x {
    public static void a(View view) {
        if (view == null) {
            return;
        }
        ViewParent viewParent = view.getParent();
        if (viewParent instanceof ViewGroup) {
            ((ViewGroup)viewParent).removeView(view);
        }
    }

    public static void a(View view, long l2) {
        x.a(view, l2, null);
    }

    public static void a(View view, long l2, final Runnable runnable) {
        view.setVisibility(4);
        view.bringToFront();
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(l2);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener(){

            public void onAnimationEnd(Animation animation) {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }

            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                View.this.setVisibility(0);
            }
        });
        view.startAnimation((Animation)alphaAnimation);
    }

    public static boolean a(int n2) {
        return n2 == 0;
    }

    public static boolean a(int n2, int n3) {
        return x.a(n2) != x.a(n3);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static int[] a(int n2, int n3, int n4) {
        block15 : {
            block13 : {
                block16 : {
                    block14 : {
                        if (n2 == 0) {
                            return new int[]{n3, n4};
                        }
                        if ((n2 & 119) == 119) {
                            return new int[]{13};
                        }
                        if ((n2 & 112) == 112) break block13;
                        if ((n2 & 48) != 48) break block14;
                        n3 = 10;
                        break block15;
                    }
                    if ((n2 & 80) != 80) break block16;
                    n3 = 12;
                    break block15;
                }
                if ((n2 & 16) != 16) break block15;
            }
            n3 = 15;
        }
        if ((n2 & 7) != 7) {
            if (h.b() && (n2 & 8388611) == 8388611) {
                n4 = 20;
                return new int[]{n4, n3};
            }
            if ((n2 & 3) == 3) {
                n4 = 9;
                return new int[]{n4, n3};
            }
            if (h.b() && (n2 & 8388613) == 8388613) {
                n4 = 21;
                return new int[]{n4, n3};
            }
            if ((n2 & 5) == 5) {
                n4 = 11;
                return new int[]{n4, n3};
            }
            if ((n2 & 1) != 1) return new int[]{n4, n3};
        }
        n4 = 14;
        return new int[]{n4, n3};
    }

    public static String b(int n2) {
        if (n2 == 0) {
            return "VISIBLE";
        }
        if (n2 == 4) {
            return "INVISIBLE";
        }
        if (n2 == 8) {
            return "GONE";
        }
        return String.valueOf((int)n2);
    }

    public static void b(View view, long l2, final Runnable runnable) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(l2);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener(){

            public void onAnimationEnd(Animation animation) {
                View.this.setVisibility(4);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }

            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                View.this.setVisibility(0);
            }
        });
        view.startAnimation((Animation)alphaAnimation);
    }

}

