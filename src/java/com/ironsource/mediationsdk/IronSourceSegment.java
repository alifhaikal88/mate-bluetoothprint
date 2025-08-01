/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  android.util.Pair
 *  com.ironsource.mediationsdk.logger.IronLog
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk;

import android.text.TextUtils;
import android.util.Pair;
import com.ironsource.environment.StringUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

public class IronSourceSegment {
    public static final String AGE = "age";
    public static final String GENDER = "gen";
    public static final String IAPT = "iapt";
    public static final String LEVEL = "lvl";
    public static final String PAYING = "pay";
    public static final String USER_CREATION_DATE = "ucd";
    private String a;
    private int b = 999999;
    private double c = 999999.99;
    private final String d = "custom";
    private final int e = 5;
    private int f = -1;
    private String g;
    private int h = -1;
    private AtomicBoolean i = null;
    private double j = -1.0;
    private long k = 0L;
    private ArrayList<Pair<String, String>> l = new ArrayList();

    private static boolean a(String string2) {
        if (string2 == null) {
            return false;
        }
        return string2.matches("^[a-zA-Z0-9]*$");
    }

    private static boolean a(String string2, int n2, int n3) {
        return string2 != null && string2.length() > 0 && string2.length() <= 32;
    }

    public int getAge() {
        return this.f;
    }

    public String getGender() {
        return this.g;
    }

    public double getIapt() {
        return this.j;
    }

    public AtomicBoolean getIsPaying() {
        return this.i;
    }

    public int getLevel() {
        return this.h;
    }

    public ArrayList<Pair<String, String>> getSegmentData() {
        ArrayList arrayList = new ArrayList();
        if (this.f != -1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.f);
            arrayList.add((Object)new Pair((Object)AGE, (Object)stringBuilder.toString()));
        }
        if (!TextUtils.isEmpty((CharSequence)this.g)) {
            arrayList.add((Object)new Pair((Object)GENDER, (Object)this.g));
        }
        if (this.h != -1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.h);
            arrayList.add((Object)new Pair((Object)LEVEL, (Object)stringBuilder.toString()));
        }
        if (this.i != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((Object)this.i);
            arrayList.add((Object)new Pair((Object)PAYING, (Object)stringBuilder.toString()));
        }
        if (this.j != -1.0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.j);
            arrayList.add((Object)new Pair((Object)IAPT, (Object)stringBuilder.toString()));
        }
        if (this.k != 0L) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.k);
            arrayList.add((Object)new Pair((Object)USER_CREATION_DATE, (Object)stringBuilder.toString()));
        }
        if (!TextUtils.isEmpty((CharSequence)this.a)) {
            arrayList.add((Object)new Pair((Object)"segName", (Object)this.a));
        }
        arrayList.addAll(this.l);
        return arrayList;
    }

    public String getSegmentName() {
        return this.a;
    }

    public long getUcd() {
        return this.k;
    }

    public void setAge(int n2) {
        if (n2 > 0 && n2 <= 199) {
            this.f = n2;
            return;
        }
        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("setAge( ");
        stringBuilder.append(n2);
        stringBuilder.append(" ) age must be between 1-199");
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 2);
    }

    public void setCustom(String string2, String string3) {
        try {
            if (IronSourceSegment.a(string2) && IronSourceSegment.a(string3) && IronSourceSegment.a(string2, 1, 32) && IronSourceSegment.a(string3, 1, 32)) {
                StringBuilder stringBuilder = new StringBuilder("custom_");
                stringBuilder.append(string2);
                String string4 = stringBuilder.toString();
                if (this.l.size() >= 5) {
                    this.l.remove(0);
                }
                this.l.add((Object)new Pair((Object)string4, (Object)string3));
                return;
            }
            IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("setCustom( ");
            stringBuilder.append(string2);
            stringBuilder.append(" , ");
            stringBuilder.append(string3);
            stringBuilder.append(" ) key and value must be alphanumeric and 1-32 in length");
            ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 2);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public void setGender(String string2) {
        if (!TextUtils.isEmpty((CharSequence)string2) && (StringUtils.toLowerCase(string2).equals((Object)"male") || StringUtils.toLowerCase(string2).equals((Object)"female"))) {
            this.g = string2;
            return;
        }
        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("setGender( ");
        stringBuilder.append(string2);
        stringBuilder.append(" ) is invalid");
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 2);
    }

    public void setIAPTotal(double d2) {
        if (d2 > 0.0 && d2 < this.c) {
            this.j = Math.floor((double)(d2 * 100.0)) / 100.0;
            return;
        }
        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("setIAPTotal( ");
        stringBuilder.append(d2);
        stringBuilder.append(" ) iapt must be between 0-");
        stringBuilder.append(this.c);
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 2);
    }

    public void setIsPaying(boolean bl) {
        if (this.i == null) {
            this.i = new AtomicBoolean();
        }
        this.i.set(bl);
    }

    public void setLevel(int n2) {
        if (n2 > 0 && n2 < this.b) {
            this.h = n2;
            return;
        }
        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("setLevel( ");
        stringBuilder.append(n2);
        stringBuilder.append(" ) level must be between 1-");
        stringBuilder.append(this.b);
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 2);
    }

    public void setSegmentName(String string2) {
        if (IronSourceSegment.a(string2) && IronSourceSegment.a(string2, 1, 32)) {
            this.a = string2;
            return;
        }
        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("setSegmentName( ");
        stringBuilder.append(string2);
        stringBuilder.append(" ) segment name must be alphanumeric and 1-32 in length");
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 2);
    }

    public void setUserCreationDate(long l2) {
        if (l2 > 0L) {
            this.k = l2;
            return;
        }
        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("setUserCreationDate( ");
        stringBuilder.append(l2);
        stringBuilder.append(" ) is an invalid timestamp");
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 2);
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        for (Pair pair : this.getSegmentData()) {
            try {
                jSONObject.put((String)pair.first, pair.second);
            }
            catch (JSONException jSONException) {
                IronLog ironLog = IronLog.INTERNAL;
                StringBuilder stringBuilder = new StringBuilder("exception ");
                stringBuilder.append(jSONException.getMessage());
                ironLog.error(stringBuilder.toString());
            }
        }
        return jSONObject;
    }
}

