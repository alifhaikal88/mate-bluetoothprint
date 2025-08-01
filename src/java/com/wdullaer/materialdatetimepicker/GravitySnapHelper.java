/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.View
 *  androidx.recyclerview.widget.LinearLayoutManager
 *  androidx.recyclerview.widget.LinearSnapHelper
 *  androidx.recyclerview.widget.OrientationHelper
 *  androidx.recyclerview.widget.RecyclerView
 *  androidx.recyclerview.widget.RecyclerView$LayoutManager
 *  androidx.recyclerview.widget.RecyclerView$OnScrollListener
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 */
package com.wdullaer.materialdatetimepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;

public class GravitySnapHelper
extends LinearSnapHelper {
    private int gravity;
    private OrientationHelper horizontalHelper;
    private boolean isRtlHorizontal;
    private SnapListener listener;
    private RecyclerView.OnScrollListener mScrollListener = new RecyclerView.OnScrollListener(){

        public void onScrollStateChanged(RecyclerView recyclerView, int n) {
            super.onScrollStateChanged(recyclerView, n);
            if (n == 2) {
                GravitySnapHelper.this.snapping = false;
            }
            if (n == 0 && GravitySnapHelper.this.listener != null) {
                int n2 = GravitySnapHelper.this.getSnappedPosition(recyclerView);
                if (n2 != -1) {
                    GravitySnapHelper.this.listener.onSnap(n2);
                }
                GravitySnapHelper.this.snapping = false;
            }
        }
    };
    private boolean snapping;
    private OrientationHelper verticalHelper;

    public GravitySnapHelper(int n) {
        this(n, null);
    }

    public GravitySnapHelper(int n, SnapListener snapListener) {
        if (n != 8388611 && n != 8388613 && n != 80 && n != 48) {
            throw new IllegalArgumentException("Invalid gravity value. Use START | END | BOTTOM | TOP constants");
        }
        this.gravity = n;
        this.listener = snapListener;
    }

    private int distanceToEnd(View view, OrientationHelper orientationHelper, boolean bl) {
        if (this.isRtlHorizontal && !bl) {
            return this.distanceToStart(view, orientationHelper, true);
        }
        return orientationHelper.getDecoratedEnd(view) - orientationHelper.getEndAfterPadding();
    }

    private int distanceToStart(View view, OrientationHelper orientationHelper, boolean bl) {
        if (this.isRtlHorizontal && !bl) {
            return this.distanceToEnd(view, orientationHelper, true);
        }
        return orientationHelper.getDecoratedStart(view) - orientationHelper.getStartAfterPadding();
    }

    private View findEndView(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
        if (layoutManager instanceof LinearLayoutManager) {
            int n;
            float f;
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager)layoutManager;
            int n2 = linearLayoutManager.findLastVisibleItemPosition();
            if (n2 == -1) {
                return null;
            }
            View view = layoutManager.findViewByPosition(n2);
            if (this.isRtlHorizontal) {
                f = orientationHelper.getDecoratedEnd(view);
                n = orientationHelper.getDecoratedMeasurement(view);
            } else {
                f = orientationHelper.getTotalSpace() - orientationHelper.getDecoratedStart(view);
                n = orientationHelper.getDecoratedMeasurement(view);
            }
            float f2 = f / (float)n;
            boolean bl = linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0;
            if (f2 > 0.5f && !bl) {
                return view;
            }
            if (bl) {
                return null;
            }
            return layoutManager.findViewByPosition(n2 - 1);
        }
        return null;
    }

    private View findStartView(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
        if (layoutManager instanceof LinearLayoutManager) {
            int n;
            float f;
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager)layoutManager;
            int n2 = linearLayoutManager.findFirstVisibleItemPosition();
            if (n2 == -1) {
                return null;
            }
            View view = layoutManager.findViewByPosition(n2);
            if (this.isRtlHorizontal) {
                f = orientationHelper.getTotalSpace() - orientationHelper.getDecoratedStart(view);
                n = orientationHelper.getDecoratedMeasurement(view);
            } else {
                f = orientationHelper.getDecoratedEnd(view);
                n = orientationHelper.getDecoratedMeasurement(view);
            }
            float f2 = f / (float)n;
            boolean bl = linearLayoutManager.findLastCompletelyVisibleItemPosition() == layoutManager.getItemCount() - 1;
            if (f2 > 0.5f && !bl) {
                return view;
            }
            if (bl) {
                return null;
            }
            return layoutManager.findViewByPosition(n2 + 1);
        }
        return null;
    }

    private OrientationHelper getHorizontalHelper(RecyclerView.LayoutManager layoutManager) {
        if (this.horizontalHelper == null) {
            this.horizontalHelper = OrientationHelper.createHorizontalHelper((RecyclerView.LayoutManager)layoutManager);
        }
        return this.horizontalHelper;
    }

    private int getSnappedPosition(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            int n = this.gravity;
            if (n != 8388611 && n != 48) {
                if (n == 8388613 || n == 80) {
                    return ((LinearLayoutManager)layoutManager).findLastCompletelyVisibleItemPosition();
                }
            } else {
                return ((LinearLayoutManager)layoutManager).findFirstCompletelyVisibleItemPosition();
            }
        }
        return -1;
    }

    private OrientationHelper getVerticalHelper(RecyclerView.LayoutManager layoutManager) {
        if (this.verticalHelper == null) {
            this.verticalHelper = OrientationHelper.createVerticalHelper((RecyclerView.LayoutManager)layoutManager);
        }
        return this.verticalHelper;
    }

    public void attachToRecyclerView(RecyclerView recyclerView) throws IllegalStateException {
        if (recyclerView != null) {
            int n = this.gravity;
            if ((n == 8388611 || n == 8388613) && Build.VERSION.SDK_INT >= 17) {
                int n2;
                int n3 = recyclerView.getContext().getResources().getConfiguration().getLayoutDirection();
                if (n3 != (n2 = 1)) {
                    n2 = 0;
                }
                this.isRtlHorizontal = n2;
            }
            if (this.listener != null) {
                recyclerView.addOnScrollListener(this.mScrollListener);
            }
        }
        super.attachToRecyclerView(recyclerView);
    }

    public int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View view) {
        int[] arrn = new int[2];
        arrn[0] = layoutManager.canScrollHorizontally() ? (this.gravity == 8388611 ? this.distanceToStart(view, this.getHorizontalHelper(layoutManager), false) : this.distanceToEnd(view, this.getHorizontalHelper(layoutManager), false)) : 0;
        if (layoutManager.canScrollVertically()) {
            if (this.gravity == 48) {
                arrn[1] = this.distanceToStart(view, this.getVerticalHelper(layoutManager), false);
                return arrn;
            }
            arrn[1] = this.distanceToEnd(view, this.getVerticalHelper(layoutManager), false);
            return arrn;
        }
        arrn[1] = 0;
        return arrn;
    }

    public View findSnapView(RecyclerView.LayoutManager layoutManager) {
        View view;
        block4 : {
            block0 : {
                block1 : {
                    block2 : {
                        block3 : {
                            if (!(layoutManager instanceof LinearLayoutManager)) break block0;
                            int n = this.gravity;
                            if (n == 48) break block1;
                            if (n == 80) break block2;
                            if (n == 8388611) break block3;
                            if (n != 8388613) break block0;
                            view = this.findEndView(layoutManager, this.getHorizontalHelper(layoutManager));
                            break block4;
                        }
                        view = this.findStartView(layoutManager, this.getHorizontalHelper(layoutManager));
                        break block4;
                    }
                    view = this.findEndView(layoutManager, this.getVerticalHelper(layoutManager));
                    break block4;
                }
                view = this.findStartView(layoutManager, this.getVerticalHelper(layoutManager));
                break block4;
            }
            view = null;
        }
        boolean bl = view != null;
        this.snapping = bl;
        return view;
    }

    public static interface SnapListener {
        public void onSnap(int var1);
    }

}

