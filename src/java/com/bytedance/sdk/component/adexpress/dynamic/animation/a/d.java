/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.Animator
 *  android.animation.Animator$AnimatorListener
 *  android.animation.ObjectAnimator
 *  android.animation.TimeInterpolator
 *  android.animation.ValueAnimator
 *  android.animation.ValueAnimator$AnimatorUpdateListener
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Handler
 *  android.view.View
 *  android.view.ViewParent
 *  android.view.animation.AccelerateDecelerateInterpolator
 *  android.view.animation.AccelerateInterpolator
 *  android.view.animation.DecelerateInterpolator
 *  android.view.animation.LinearInterpolator
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
 *  com.bytedance.sdk.component.g.f
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Set
 *  java.util.concurrent.ScheduledFuture
 *  java.util.concurrent.TimeUnit
 */
package com.bytedance.sdk.component.adexpress.dynamic.animation.a;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.sdk.component.adexpress.a.a.c;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.e;
import com.bytedance.sdk.component.g.f;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public abstract class d
implements e {
    public List<ObjectAnimator> a;
    com.bytedance.sdk.component.adexpress.dynamic.b.a b;
    public View c;
    private Set<ScheduledFuture<?>> d;

    public d(View view, com.bytedance.sdk.component.adexpress.dynamic.b.a a2) {
        this.c = view;
        this.b = a2;
        this.d = new HashSet();
        this.a = this.a();
    }

    ObjectAnimator a(final ObjectAnimator objectAnimator) {
        objectAnimator.setStartDelay((long)(1000.0 * this.b.n()));
        if (this.b.o() > 0) {
            objectAnimator.setRepeatCount(this.b.o() - 1);
        } else {
            objectAnimator.setRepeatCount(-1);
        }
        if (!"normal".equals((Object)this.b.p())) {
            if (!"alternate".equals((Object)this.b.p()) && !"alternate-reverse".equals((Object)this.b.p())) {
                objectAnimator.setRepeatMode(1);
            } else {
                objectAnimator.setRepeatMode(2);
            }
        }
        if ("ease-in-out".equals((Object)this.b.m())) {
            objectAnimator.setInterpolator((TimeInterpolator)new AccelerateDecelerateInterpolator());
        } else if ("ease-in".equals((Object)this.b.p())) {
            objectAnimator.setInterpolator((TimeInterpolator)new AccelerateInterpolator());
        } else if ("ease-out".equals((Object)this.b.p())) {
            objectAnimator.setInterpolator((TimeInterpolator)new DecelerateInterpolator());
        } else {
            objectAnimator.setInterpolator((TimeInterpolator)new LinearInterpolator());
        }
        objectAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(){

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (valueAnimator.getCurrentPlayTime() > 0L) {
                    d.this.c.setVisibility(0);
                    if (d.this.c.getParent() instanceof DynamicBaseWidgetImp) {
                        ((View)d.this.c.getParent()).setVisibility(0);
                    }
                    objectAnimator.removeAllUpdateListeners();
                }
            }
        });
        return objectAnimator;
    }

    abstract List<ObjectAnimator> a();

    @Override
    public void b() {
        List<ObjectAnimator> list = this.a;
        if (list == null) {
            return;
        }
        for (ObjectAnimator objectAnimator : list) {
            objectAnimator.cancel();
            objectAnimator.removeAllUpdateListeners();
        }
        Iterator iterator = this.d.iterator();
        while (iterator.hasNext()) {
            ((ScheduledFuture)iterator.next()).cancel(true);
        }
    }

    public void c() {
        List<ObjectAnimator> list = this.a;
        if (list == null) {
            return;
        }
        for (final ObjectAnimator objectAnimator : list) {
            objectAnimator.start();
            if (!(this.b.q() > 0.0) || Build.VERSION.SDK_INT < 19) continue;
            objectAnimator.addListener(new Animator.AnimatorListener(){

                public void onAnimationCancel(Animator animator) {
                }

                public void onAnimationEnd(Animator animator) {
                }

                public void onAnimationEnd(Animator animator, boolean bl) {
                    this.onAnimationEnd(animator);
                }

                public void onAnimationRepeat(Animator animator) {
                    objectAnimator.pause();
                    a a2 = new a(objectAnimator);
                    ScheduledFuture scheduledFuture = f.f().schedule((Runnable)a2, (long)(1000.0 * d.this.b.q()), TimeUnit.MILLISECONDS);
                    a2.a(scheduledFuture);
                    d.this.d.add((Object)scheduledFuture);
                }

                public void onAnimationStart(Animator animator) {
                }

                public void onAnimationStart(Animator animator, boolean bl) {
                    this.onAnimationStart(animator);
                }
            });
        }
    }

    public class a
    implements Runnable {
        ObjectAnimator a;
        ScheduledFuture<?> b;

        a(ObjectAnimator objectAnimator) {
            this.a = objectAnimator;
        }

        public void a(ScheduledFuture<?> scheduledFuture) {
            this.b = scheduledFuture;
        }

        public void run() {
            if (Build.VERSION.SDK_INT >= 19 && com.bytedance.sdk.component.adexpress.a.a.a.a().c() != null) {
                com.bytedance.sdk.component.adexpress.a.a.a.a().c().c().post(new Runnable(){

                    public void run() {
                        a.this.a.resume();
                    }
                });
                if (this.b != null) {
                    d.this.d.remove(this.b);
                }
            }
        }

    }

}

