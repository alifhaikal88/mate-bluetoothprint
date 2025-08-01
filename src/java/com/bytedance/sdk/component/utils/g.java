/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Rect
 *  android.view.MotionEvent
 *  android.view.TouchDelegate
 *  android.view.View
 *  android.view.ViewConfiguration
 */
package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;

public class g
extends TouchDelegate {
    private View a;
    private Rect b;
    private Rect c;
    private boolean d;
    private int e;

    public g(Rect rect, View view) {
        Rect rect2;
        super(rect, view);
        this.b = rect;
        this.e = ViewConfiguration.get((Context)view.getContext()).getScaledTouchSlop();
        this.c = rect2 = new Rect(rect);
        int n2 = this.e;
        rect2.inset(-n2, -n2);
        this.a = view;
    }

    /*
     * Enabled aggressive block sorting
     */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int n2;
        boolean bl;
        block8 : {
            block6 : {
                int n3;
                int n4;
                block4 : {
                    boolean bl2;
                    block7 : {
                        block5 : {
                            n3 = (int)motionEvent.getX();
                            n4 = (int)motionEvent.getY();
                            int n5 = motionEvent.getAction();
                            n2 = 1;
                            if (n5 == 0) break block4;
                            if (n5 == n2 || n5 == 2) break block5;
                            if (n5 != 3) return false;
                            boolean bl3 = this.d;
                            this.d = false;
                            n2 = bl3 ? 1 : 0;
                            break block6;
                        }
                        bl2 = this.d;
                        if (!bl2) break block7;
                        bl = this.c.contains(n3, n4);
                        n2 = bl2 ? 1 : 0;
                        break block8;
                    }
                    n2 = bl2 ? 1 : 0;
                    break block6;
                }
                if (!this.b.contains(n3, n4)) {
                    this.d = false;
                    return false;
                }
                this.d = n2;
            }
            bl = true;
        }
        boolean bl4 = false;
        if (n2 == 0) return bl4;
        View view = this.a;
        if (bl) {
            motionEvent.setLocation((float)(view.getWidth() / 2), (float)(view.getHeight() / 2));
        } else {
            float f2 = -(2 * this.e);
            motionEvent.setLocation(f2, f2);
        }
        int n6 = view.getVisibility();
        bl4 = false;
        if (n6 != 0) return bl4;
        return view.dispatchTouchEvent(motionEvent);
    }
}

