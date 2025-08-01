/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  com.wdullaer.materialdatetimepicker.time.Timepoint
 *  com.wdullaer.materialdatetimepicker.time.Timepoint$TYPE
 *  com.wdullaer.materialdatetimepicker.time.TimepointLimiter
 *  java.lang.ClassLoader
 *  java.lang.IllegalArgumentException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.SortedSet
 *  java.util.TreeSet
 */
package com.wdullaer.materialdatetimepicker.time;

import android.os.Parcel;
import android.os.Parcelable;
import com.wdullaer.materialdatetimepicker.time.Timepoint;
import com.wdullaer.materialdatetimepicker.time.TimepointLimiter;
import java.util.Arrays;
import java.util.Collection;
import java.util.SortedSet;
import java.util.TreeSet;

class DefaultTimepointLimiter
implements TimepointLimiter {
    public static final Parcelable.Creator<DefaultTimepointLimiter> CREATOR = new Parcelable.Creator<DefaultTimepointLimiter>(){

        public DefaultTimepointLimiter createFromParcel(Parcel parcel) {
            return new DefaultTimepointLimiter(parcel);
        }

        public DefaultTimepointLimiter[] newArray(int n) {
            return new DefaultTimepointLimiter[n];
        }
    };
    private TreeSet<Timepoint> exclusiveSelectableTimes = new TreeSet();
    private TreeSet<Timepoint> mDisabledTimes = new TreeSet();
    private Timepoint mMaxTime;
    private Timepoint mMinTime;
    private TreeSet<Timepoint> mSelectableTimes = new TreeSet();

    DefaultTimepointLimiter() {
    }

    public DefaultTimepointLimiter(Parcel parcel) {
        this.mMinTime = (Timepoint)parcel.readParcelable(Timepoint.class.getClassLoader());
        this.mMaxTime = (Timepoint)parcel.readParcelable(Timepoint.class.getClassLoader());
        this.mSelectableTimes.addAll((Collection)Arrays.asList((Object[])parcel.createTypedArray(Timepoint.CREATOR)));
        this.mDisabledTimes.addAll((Collection)Arrays.asList((Object[])parcel.createTypedArray(Timepoint.CREATOR)));
        this.exclusiveSelectableTimes = this.getExclusiveSelectableTimes(this.mSelectableTimes, this.mDisabledTimes);
    }

    private TreeSet<Timepoint> getExclusiveSelectableTimes(TreeSet<Timepoint> treeSet, TreeSet<Timepoint> treeSet2) {
        TreeSet treeSet3 = new TreeSet(treeSet);
        treeSet3.removeAll(treeSet2);
        return treeSet3;
    }

    private Timepoint searchValidTimePoint(Timepoint timepoint, Timepoint.TYPE tYPE, Timepoint.TYPE tYPE2) {
        Timepoint timepoint2 = new Timepoint(timepoint);
        Timepoint timepoint3 = new Timepoint(timepoint);
        int n = tYPE2 == Timepoint.TYPE.MINUTE ? 60 : 1;
        Timepoint.TYPE tYPE3 = Timepoint.TYPE.SECOND;
        int n2 = 0;
        if (tYPE2 == tYPE3) {
            n = 3600;
        }
        while (n2 < n * 24) {
            ++n2;
            timepoint2.add(tYPE2, 1);
            timepoint3.add(tYPE2, -1);
            if (tYPE == null || timepoint2.get(tYPE) == timepoint.get(tYPE)) {
                Timepoint timepoint4 = (Timepoint)this.mDisabledTimes.ceiling((Object)timepoint2);
                Timepoint timepoint5 = (Timepoint)this.mDisabledTimes.floor((Object)timepoint2);
                if (!timepoint2.equals(timepoint4, tYPE2) && !timepoint2.equals(timepoint5, tYPE2)) {
                    return timepoint2;
                }
            }
            if (tYPE == null || timepoint3.get(tYPE) == timepoint.get(tYPE)) {
                Timepoint timepoint6 = (Timepoint)this.mDisabledTimes.ceiling((Object)timepoint3);
                Timepoint timepoint7 = (Timepoint)this.mDisabledTimes.floor((Object)timepoint3);
                if (!timepoint3.equals(timepoint6, tYPE2) && !timepoint3.equals(timepoint7, tYPE2)) {
                    return timepoint3;
                }
            }
            if (tYPE == null || timepoint3.get(tYPE) == timepoint.get(tYPE) || timepoint2.get(tYPE) == timepoint.get(tYPE)) continue;
        }
        return timepoint;
    }

    public int describeContents() {
        return 0;
    }

    Timepoint[] getDisabledTimes() {
        TreeSet<Timepoint> treeSet = this.mDisabledTimes;
        return (Timepoint[])treeSet.toArray((Object[])new Timepoint[treeSet.size()]);
    }

    Timepoint getMaxTime() {
        return this.mMaxTime;
    }

    Timepoint getMinTime() {
        return this.mMinTime;
    }

    Timepoint[] getSelectableTimes() {
        TreeSet<Timepoint> treeSet = this.mSelectableTimes;
        return (Timepoint[])treeSet.toArray((Object[])new Timepoint[treeSet.size()]);
    }

    public boolean isAmDisabled() {
        Timepoint timepoint = new Timepoint(12);
        Timepoint timepoint2 = this.mMinTime;
        if (timepoint2 != null && timepoint2.compareTo(timepoint) >= 0) {
            return true;
        }
        if (!this.exclusiveSelectableTimes.isEmpty()) {
            return ((Timepoint)this.exclusiveSelectableTimes.first()).compareTo(timepoint) >= 0;
        }
        return false;
    }

    public boolean isOutOfRange(Timepoint timepoint) {
        Timepoint timepoint2 = this.mMinTime;
        if (timepoint2 != null && timepoint2.compareTo(timepoint) > 0) {
            return true;
        }
        Timepoint timepoint3 = this.mMaxTime;
        if (timepoint3 != null && timepoint3.compareTo(timepoint) < 0) {
            return true;
        }
        if (!this.exclusiveSelectableTimes.isEmpty()) {
            return true ^ this.exclusiveSelectableTimes.contains((Object)timepoint);
        }
        return this.mDisabledTimes.contains((Object)timepoint);
    }

    public boolean isOutOfRange(Timepoint timepoint, int n, Timepoint.TYPE tYPE) {
        block20 : {
            boolean bl;
            block21 : {
                block22 : {
                    block17 : {
                        boolean bl2;
                        block18 : {
                            block19 : {
                                if (timepoint == null) {
                                    return false;
                                }
                                if (n != 0) break block17;
                                Timepoint timepoint2 = this.mMinTime;
                                if (timepoint2 != null && timepoint2.getHour() > timepoint.getHour()) {
                                    return true;
                                }
                                Timepoint timepoint3 = this.mMaxTime;
                                if (timepoint3 != null && 1 + timepoint3.getHour() <= timepoint.getHour()) {
                                    return true;
                                }
                                if (!this.exclusiveSelectableTimes.isEmpty()) {
                                    Timepoint timepoint4 = (Timepoint)this.exclusiveSelectableTimes.ceiling((Object)timepoint);
                                    Timepoint timepoint5 = (Timepoint)this.exclusiveSelectableTimes.floor((Object)timepoint);
                                    boolean bl3 = timepoint.equals(timepoint4, Timepoint.TYPE.HOUR);
                                    boolean bl4 = false;
                                    if (!bl3) {
                                        boolean bl5 = timepoint.equals(timepoint5, Timepoint.TYPE.HOUR);
                                        bl4 = false;
                                        if (!bl5) {
                                            bl4 = true;
                                        }
                                    }
                                    return bl4;
                                }
                                boolean bl6 = this.mDisabledTimes.isEmpty();
                                bl2 = false;
                                if (bl6) break block18;
                                Timepoint.TYPE tYPE2 = Timepoint.TYPE.HOUR;
                                bl2 = false;
                                if (tYPE != tYPE2) break block18;
                                Timepoint timepoint6 = (Timepoint)this.mDisabledTimes.ceiling((Object)timepoint);
                                Timepoint timepoint7 = (Timepoint)this.mDisabledTimes.floor((Object)timepoint);
                                if (timepoint.equals(timepoint6, Timepoint.TYPE.HOUR)) break block19;
                                boolean bl7 = timepoint.equals(timepoint7, Timepoint.TYPE.HOUR);
                                bl2 = false;
                                if (!bl7) break block18;
                            }
                            bl2 = true;
                        }
                        return bl2;
                    }
                    if (n != 1) break block20;
                    if (this.mMinTime != null && new Timepoint(this.mMinTime.getHour(), this.mMinTime.getMinute()).compareTo(timepoint) > 0) {
                        return true;
                    }
                    if (this.mMaxTime != null && new Timepoint(this.mMaxTime.getHour(), this.mMaxTime.getMinute(), 59).compareTo(timepoint) < 0) {
                        return true;
                    }
                    if (!this.exclusiveSelectableTimes.isEmpty()) {
                        Timepoint timepoint8 = (Timepoint)this.exclusiveSelectableTimes.ceiling((Object)timepoint);
                        Timepoint timepoint9 = (Timepoint)this.exclusiveSelectableTimes.floor((Object)timepoint);
                        boolean bl8 = timepoint.equals(timepoint8, Timepoint.TYPE.MINUTE);
                        boolean bl9 = false;
                        if (!bl8) {
                            boolean bl10 = timepoint.equals(timepoint9, Timepoint.TYPE.MINUTE);
                            bl9 = false;
                            if (!bl10) {
                                bl9 = true;
                            }
                        }
                        return bl9;
                    }
                    boolean bl11 = this.mDisabledTimes.isEmpty();
                    bl = false;
                    if (bl11) break block21;
                    Timepoint.TYPE tYPE3 = Timepoint.TYPE.MINUTE;
                    bl = false;
                    if (tYPE != tYPE3) break block21;
                    Timepoint timepoint10 = (Timepoint)this.mDisabledTimes.ceiling((Object)timepoint);
                    Timepoint timepoint11 = (Timepoint)this.mDisabledTimes.floor((Object)timepoint);
                    boolean bl12 = timepoint.equals(timepoint10, Timepoint.TYPE.MINUTE);
                    boolean bl13 = timepoint.equals(timepoint11, Timepoint.TYPE.MINUTE);
                    if (bl12) break block22;
                    bl = false;
                    if (!bl13) break block21;
                }
                bl = true;
            }
            return bl;
        }
        return this.isOutOfRange(timepoint);
    }

    public boolean isPmDisabled() {
        Timepoint timepoint = new Timepoint(12);
        Timepoint timepoint2 = this.mMaxTime;
        if (timepoint2 != null && timepoint2.compareTo(timepoint) < 0) {
            return true;
        }
        if (!this.exclusiveSelectableTimes.isEmpty()) {
            return ((Timepoint)this.exclusiveSelectableTimes.last()).compareTo(timepoint) < 0;
        }
        return false;
    }

    public Timepoint roundToNearest(Timepoint timepoint, Timepoint.TYPE tYPE, Timepoint.TYPE tYPE2) {
        Timepoint timepoint2 = this.mMinTime;
        if (timepoint2 != null && timepoint2.compareTo(timepoint) > 0) {
            return this.mMinTime;
        }
        Timepoint timepoint3 = this.mMaxTime;
        if (timepoint3 != null && timepoint3.compareTo(timepoint) < 0) {
            return this.mMaxTime;
        }
        if (tYPE == Timepoint.TYPE.SECOND) {
            return timepoint;
        }
        if (!this.exclusiveSelectableTimes.isEmpty()) {
            Timepoint timepoint4 = (Timepoint)this.exclusiveSelectableTimes.floor((Object)timepoint);
            Timepoint timepoint5 = (Timepoint)this.exclusiveSelectableTimes.ceiling((Object)timepoint);
            if (timepoint4 != null && timepoint5 != null) {
                if (tYPE == Timepoint.TYPE.HOUR) {
                    if (timepoint4.getHour() != timepoint.getHour() && timepoint5.getHour() == timepoint.getHour()) {
                        return timepoint5;
                    }
                    if (timepoint4.getHour() == timepoint.getHour() && timepoint5.getHour() != timepoint.getHour()) {
                        return timepoint4;
                    }
                    if (timepoint4.getHour() != timepoint.getHour() && timepoint5.getHour() != timepoint.getHour()) {
                        return timepoint;
                    }
                }
                if (tYPE == Timepoint.TYPE.MINUTE) {
                    if (timepoint4.getHour() != timepoint.getHour() && timepoint5.getHour() != timepoint.getHour()) {
                        return timepoint;
                    }
                    if (timepoint4.getHour() != timepoint.getHour() && timepoint5.getHour() == timepoint.getHour()) {
                        if (timepoint5.getMinute() == timepoint.getMinute()) {
                            timepoint = timepoint5;
                        }
                        return timepoint;
                    }
                    if (timepoint4.getHour() == timepoint.getHour() && timepoint5.getHour() != timepoint.getHour()) {
                        if (timepoint4.getMinute() == timepoint.getMinute()) {
                            timepoint = timepoint4;
                        }
                        return timepoint;
                    }
                    if (timepoint4.getMinute() != timepoint.getMinute() && timepoint5.getMinute() == timepoint.getMinute()) {
                        return timepoint5;
                    }
                    if (timepoint4.getMinute() == timepoint.getMinute() && timepoint5.getMinute() != timepoint.getMinute()) {
                        return timepoint4;
                    }
                    if (timepoint4.getMinute() != timepoint.getMinute() && timepoint5.getMinute() != timepoint.getMinute()) {
                        return timepoint;
                    }
                }
                if (Math.abs((int)timepoint.compareTo(timepoint4)) < Math.abs((int)timepoint.compareTo(timepoint5))) {
                    return timepoint4;
                }
                return timepoint5;
            }
            if (timepoint4 == null) {
                timepoint4 = timepoint5;
            }
            if (tYPE == null) {
                return timepoint4;
            }
            if (timepoint4.getHour() != timepoint.getHour()) {
                return timepoint;
            }
            if (tYPE == Timepoint.TYPE.MINUTE && timepoint4.getMinute() != timepoint.getMinute()) {
                return timepoint;
            }
            return timepoint4;
        }
        if (!this.mDisabledTimes.isEmpty()) {
            if (tYPE != null && tYPE == tYPE2) {
                return timepoint;
            }
            if (tYPE2 == Timepoint.TYPE.SECOND) {
                if (!this.mDisabledTimes.contains((Object)timepoint)) {
                    return timepoint;
                }
                return this.searchValidTimePoint(timepoint, tYPE, tYPE2);
            }
            if (tYPE2 == Timepoint.TYPE.MINUTE) {
                Timepoint timepoint6 = (Timepoint)this.mDisabledTimes.ceiling((Object)timepoint);
                Timepoint timepoint7 = (Timepoint)this.mDisabledTimes.floor((Object)timepoint);
                boolean bl = timepoint.equals(timepoint6, Timepoint.TYPE.MINUTE);
                boolean bl2 = timepoint.equals(timepoint7, Timepoint.TYPE.MINUTE);
                if (!bl && !bl2) {
                    return timepoint;
                }
                return this.searchValidTimePoint(timepoint, tYPE, tYPE2);
            }
            if (tYPE2 == Timepoint.TYPE.HOUR) {
                Timepoint timepoint8 = (Timepoint)this.mDisabledTimes.ceiling((Object)timepoint);
                Timepoint timepoint9 = (Timepoint)this.mDisabledTimes.floor((Object)timepoint);
                boolean bl = timepoint.equals(timepoint8, Timepoint.TYPE.HOUR);
                boolean bl3 = timepoint.equals(timepoint9, Timepoint.TYPE.HOUR);
                if (!bl && !bl3) {
                    return timepoint;
                }
                timepoint = this.searchValidTimePoint(timepoint, tYPE, tYPE2);
            }
        }
        return timepoint;
    }

    void setDisabledTimes(Timepoint[] arrtimepoint) {
        this.mDisabledTimes.addAll((Collection)Arrays.asList((Object[])arrtimepoint));
        this.exclusiveSelectableTimes = this.getExclusiveSelectableTimes(this.mSelectableTimes, this.mDisabledTimes);
    }

    void setMaxTime(Timepoint timepoint) {
        Timepoint timepoint2 = this.mMinTime;
        if (timepoint2 != null && timepoint.compareTo(timepoint2) < 0) {
            throw new IllegalArgumentException("Maximum time must be greater than the minimum time");
        }
        this.mMaxTime = timepoint;
    }

    void setMinTime(Timepoint timepoint) {
        Timepoint timepoint2 = this.mMaxTime;
        if (timepoint2 != null && timepoint.compareTo(timepoint2) > 0) {
            throw new IllegalArgumentException("Minimum time must be smaller than the maximum time");
        }
        this.mMinTime = timepoint;
    }

    void setSelectableTimes(Timepoint[] arrtimepoint) {
        this.mSelectableTimes.addAll((Collection)Arrays.asList((Object[])arrtimepoint));
        this.exclusiveSelectableTimes = this.getExclusiveSelectableTimes(this.mSelectableTimes, this.mDisabledTimes);
    }

    public void writeToParcel(Parcel parcel, int n) {
        parcel.writeParcelable((Parcelable)this.mMinTime, n);
        parcel.writeParcelable((Parcelable)this.mMaxTime, n);
        TreeSet<Timepoint> treeSet = this.mSelectableTimes;
        parcel.writeTypedArray((Parcelable[])treeSet.toArray((Object[])new Timepoint[treeSet.size()]), n);
        TreeSet<Timepoint> treeSet2 = this.mDisabledTimes;
        parcel.writeTypedArray((Parcelable[])treeSet2.toArray((Object[])new Timepoint[treeSet2.size()]), n);
    }

}

