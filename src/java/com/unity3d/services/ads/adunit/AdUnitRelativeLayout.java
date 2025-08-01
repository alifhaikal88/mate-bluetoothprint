/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.SparseArray
 *  android.util.SparseIntArray
 *  android.view.InputEvent
 *  android.view.MotionEvent
 *  android.widget.RelativeLayout
 *  java.lang.Integer
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Iterator
 */
package com.unity3d.services.ads.adunit;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.unity3d.services.ads.adunit.AdUnitMotionEvent;
import java.util.ArrayList;
import java.util.Iterator;

public class AdUnitRelativeLayout
extends RelativeLayout {
    private InputEvent _lastInputEvent;
    private int _maxEvents = 10000;
    private final ArrayList<AdUnitMotionEvent> _motionEvents = new ArrayList();
    private boolean _shouldCapture = false;

    public AdUnitRelativeLayout(Context context) {
        super(context);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void clearCapture() {
        ArrayList<AdUnitMotionEvent> arrayList;
        ArrayList<AdUnitMotionEvent> arrayList2 = arrayList = this._motionEvents;
        synchronized (arrayList2) {
            this._motionEvents.clear();
            return;
        }
    }

    public void endCapture() {
        this._shouldCapture = false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int getCurrentEventCount() {
        ArrayList<AdUnitMotionEvent> arrayList;
        ArrayList<AdUnitMotionEvent> arrayList2 = arrayList = this._motionEvents;
        synchronized (arrayList2) {
            return this._motionEvents.size();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public SparseIntArray getEventCount(ArrayList<Integer> arrayList) {
        ArrayList<AdUnitMotionEvent> arrayList2;
        SparseIntArray sparseIntArray = new SparseIntArray();
        ArrayList<AdUnitMotionEvent> arrayList3 = arrayList2 = this._motionEvents;
        synchronized (arrayList3) {
            Iterator iterator = this._motionEvents.iterator();
            block3 : while (iterator.hasNext()) {
                Integer n2;
                AdUnitMotionEvent adUnitMotionEvent = (AdUnitMotionEvent)iterator.next();
                Iterator iterator2 = arrayList.iterator();
                do {
                    if (!iterator2.hasNext()) continue block3;
                    n2 = (Integer)iterator2.next();
                } while (adUnitMotionEvent.getAction() != n2.intValue());
                sparseIntArray.put(n2.intValue(), 1 + sparseIntArray.get(n2.intValue(), 0));
            }
            return sparseIntArray;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public SparseArray<SparseArray<AdUnitMotionEvent>> getEvents(SparseArray<ArrayList<Integer>> sparseArray) {
        ArrayList<AdUnitMotionEvent> arrayList;
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseArray sparseArray2 = new SparseArray();
        ArrayList<AdUnitMotionEvent> arrayList2 = arrayList = this._motionEvents;
        synchronized (arrayList2) {
            Iterator iterator = this._motionEvents.iterator();
            while (iterator.hasNext()) {
                AdUnitMotionEvent adUnitMotionEvent = (AdUnitMotionEvent)iterator.next();
                ArrayList arrayList3 = (ArrayList)sparseArray.get(adUnitMotionEvent.getAction());
                if (arrayList3 == null) continue;
                int n2 = (Integer)arrayList3.get(0);
                if (sparseIntArray.get(adUnitMotionEvent.getAction(), 0) == n2) {
                    if (sparseArray2.get(adUnitMotionEvent.getAction()) == null) {
                        sparseArray2.put(adUnitMotionEvent.getAction(), (Object)new SparseArray());
                    }
                    ((SparseArray)sparseArray2.get(adUnitMotionEvent.getAction())).put(n2, (Object)adUnitMotionEvent);
                    arrayList3.remove(0);
                }
                sparseIntArray.put(adUnitMotionEvent.getAction(), 1 + sparseIntArray.get(adUnitMotionEvent.getAction()));
            }
            return sparseArray2;
        }
    }

    public InputEvent getLastInputEvent() {
        return this._lastInputEvent;
    }

    public int getMaxEventCount() {
        return this._maxEvents;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ArrayList<AdUnitMotionEvent> arrayList;
        super.onInterceptTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 6 || motionEvent.getActionMasked() == 5) {
            this._lastInputEvent = motionEvent;
        }
        if (!this._shouldCapture) return false;
        if (this._motionEvents.size() >= this._maxEvents) return false;
        boolean bl = (1 & motionEvent.getFlags()) != 0;
        ArrayList<AdUnitMotionEvent> arrayList2 = arrayList = this._motionEvents;
        synchronized (arrayList2) {
            ArrayList<AdUnitMotionEvent> arrayList3 = this._motionEvents;
            AdUnitMotionEvent adUnitMotionEvent = new AdUnitMotionEvent(motionEvent.getActionMasked(), bl, motionEvent.getToolType(0), motionEvent.getSource(), motionEvent.getDeviceId(), motionEvent.getX(0), motionEvent.getY(0), motionEvent.getEventTime(), motionEvent.getPressure(0), motionEvent.getSize(0));
            arrayList3.add((Object)adUnitMotionEvent);
            return false;
        }
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void startCapture(int n2) {
        this._maxEvents = n2;
        this._shouldCapture = true;
    }
}

