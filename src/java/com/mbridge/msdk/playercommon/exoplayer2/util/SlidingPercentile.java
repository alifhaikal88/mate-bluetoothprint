/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.Comparator
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class SlidingPercentile {
    private static final Comparator<Sample> INDEX_COMPARATOR = new Comparator<Sample>(){

        public final int compare(Sample sample, Sample sample2) {
            return sample.index - sample2.index;
        }
    };
    private static final int MAX_RECYCLED_SAMPLES = 5;
    private static final int SORT_ORDER_BY_INDEX = 1;
    private static final int SORT_ORDER_BY_VALUE = 0;
    private static final int SORT_ORDER_NONE = -1;
    private static final Comparator<Sample> VALUE_COMPARATOR = new Comparator<Sample>(){

        public final int compare(Sample sample, Sample sample2) {
            if (sample.value < sample2.value) {
                return -1;
            }
            return sample2.value < sample.value;
        }
    };
    private int currentSortOrder;
    private final int maxWeight;
    private int nextSampleIndex;
    private int recycledSampleCount;
    private final Sample[] recycledSamples;
    private final ArrayList<Sample> samples;
    private int totalWeight;

    public SlidingPercentile(int n2) {
        this.maxWeight = n2;
        this.recycledSamples = new Sample[5];
        this.samples = new ArrayList();
        this.currentSortOrder = -1;
    }

    private void ensureSortedByIndex() {
        if (this.currentSortOrder != 1) {
            Collections.sort(this.samples, INDEX_COMPARATOR);
            this.currentSortOrder = 1;
        }
    }

    private void ensureSortedByValue() {
        if (this.currentSortOrder != 0) {
            Collections.sort(this.samples, VALUE_COMPARATOR);
            this.currentSortOrder = 0;
        }
    }

    public void addSample(int n2, float f2) {
        int n3;
        int n4;
        Sample sample;
        this.ensureSortedByIndex();
        int n5 = this.recycledSampleCount;
        if (n5 > 0) {
            int n6;
            Sample[] arrsample = this.recycledSamples;
            this.recycledSampleCount = n6 = n5 - 1;
            sample = arrsample[n6];
        } else {
            sample = new Sample();
        }
        int n7 = this.nextSampleIndex;
        this.nextSampleIndex = n7 + 1;
        sample.index = n7;
        sample.weight = n2;
        sample.value = f2;
        this.samples.add((Object)sample);
        this.totalWeight = n2 + this.totalWeight;
        while ((n3 = this.totalWeight) > (n4 = this.maxWeight)) {
            int n8 = n3 - n4;
            Sample sample2 = (Sample)this.samples.get(0);
            if (sample2.weight <= n8) {
                this.totalWeight -= sample2.weight;
                this.samples.remove(0);
                int n9 = this.recycledSampleCount;
                if (n9 >= 5) continue;
                Sample[] arrsample = this.recycledSamples;
                this.recycledSampleCount = n9 + 1;
                arrsample[n9] = sample2;
                continue;
            }
            sample2.weight -= n8;
            this.totalWeight -= n8;
        }
    }

    public float getPercentile(float f2) {
        this.ensureSortedByValue();
        float f3 = f2 * (float)this.totalWeight;
        int n2 = 0;
        for (int i2 = 0; i2 < this.samples.size(); ++i2) {
            Sample sample = (Sample)this.samples.get(i2);
            if (!((float)(n2 += sample.weight) >= f3)) continue;
            return sample.value;
        }
        if (this.samples.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<Sample> arrayList = this.samples;
        return ((Sample)arrayList.get((int)(-1 + arrayList.size()))).value;
    }

    private static class Sample {
        public int index;
        public float value;
        public int weight;

        private Sample() {
        }
    }

}

