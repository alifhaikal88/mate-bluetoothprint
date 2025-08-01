/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.b.a.a.a
 *  com.bykv.vk.openvk.preload.a.b.e
 *  com.bykv.vk.openvk.preload.a.b.j
 *  com.bykv.vk.openvk.preload.a.d.a
 *  com.bykv.vk.openvk.preload.a.d.b
 *  com.bykv.vk.openvk.preload.a.d.c
 *  com.bykv.vk.openvk.preload.a.r
 *  com.bykv.vk.openvk.preload.a.t
 *  java.io.IOException
 *  java.lang.AssertionError
 *  java.lang.Class
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.sql.Date
 *  java.sql.Timestamp
 *  java.text.DateFormat
 *  java.text.ParseException
 *  java.text.ParsePosition
 *  java.text.SimpleDateFormat
 *  java.util.ArrayList
 *  java.util.Date
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Locale
 */
package com.bykv.vk.openvk.preload.a;

import com.bykv.vk.openvk.preload.a.b.e;
import com.bykv.vk.openvk.preload.a.b.j;
import com.bykv.vk.openvk.preload.a.d.b;
import com.bykv.vk.openvk.preload.a.d.c;
import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.t;
import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public final class a
extends t<java.util.Date> {
    private final Class<? extends java.util.Date> a;
    private final List<DateFormat> b;

    public a(Class<? extends java.util.Date> class_, int n2, int n3) {
        ArrayList arrayList;
        this.b = arrayList = new ArrayList();
        this.a = a.a(class_);
        arrayList.add((Object)DateFormat.getDateTimeInstance((int)n2, (int)n3, (Locale)Locale.US));
        if (!Locale.getDefault().equals((Object)Locale.US)) {
            arrayList.add((Object)DateFormat.getDateTimeInstance((int)n2, (int)n3));
        }
        if (e.b()) {
            arrayList.add((Object)j.a((int)n2, (int)n3));
        }
    }

    public a(Class<? extends java.util.Date> class_, String string) {
        ArrayList arrayList;
        this.b = arrayList = new ArrayList();
        this.a = a.a(class_);
        arrayList.add((Object)new SimpleDateFormat(string, Locale.US));
        if (!Locale.getDefault().equals((Object)Locale.US)) {
            arrayList.add((Object)new SimpleDateFormat(string));
        }
    }

    private static Class<? extends java.util.Date> a(Class<? extends java.util.Date> class_) {
        if (class_ != java.util.Date.class && class_ != Date.class) {
            if (class_ == Timestamp.class) {
                return class_;
            }
            StringBuilder stringBuilder = new StringBuilder("Date type must be one of ");
            stringBuilder.append(java.util.Date.class);
            stringBuilder.append(", ");
            stringBuilder.append(Timestamp.class);
            stringBuilder.append(", or ");
            stringBuilder.append(Date.class);
            stringBuilder.append(" but was ");
            stringBuilder.append(class_);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        return class_;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private java.util.Date a(String string) {
        List<DateFormat> list;
        List<DateFormat> list2 = list = this.b;
        synchronized (list2) {
            Iterator iterator = this.b.iterator();
            if (iterator.hasNext()) {
                DateFormat dateFormat = (DateFormat)iterator.next();
                return dateFormat.parse(string);
            }
            try {
                return com.bykv.vk.openvk.preload.a.b.a.a.a.a((String)string, (ParsePosition)new ParsePosition(0));
            }
            catch (ParseException parseException) {
                throw new r(string, (Throwable)parseException);
            }
        }
    }

    public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a a2) throws IOException {
        if (a2.f() == b.i) {
            a2.k();
            return null;
        }
        java.util.Date date = this.a(a2.i());
        Class<? extends java.util.Date> class_ = this.a;
        if (class_ == java.util.Date.class) {
            return date;
        }
        if (class_ == Timestamp.class) {
            return new Timestamp(date.getTime());
        }
        if (class_ == Date.class) {
            return new Date(date.getTime());
        }
        throw new AssertionError();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final /* synthetic */ void a(c c2, Object object) throws IOException {
        List<DateFormat> list;
        java.util.Date date = (java.util.Date)object;
        if (date == null) {
            c2.e();
            return;
        }
        List<DateFormat> list2 = list = this.b;
        synchronized (list2) {
            c2.b(((DateFormat)this.b.get(0)).format(date));
            return;
        }
    }

    public final String toString() {
        DateFormat dateFormat = (DateFormat)this.b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            StringBuilder stringBuilder = new StringBuilder("DefaultDateTypeAdapter(");
            stringBuilder.append(((SimpleDateFormat)dateFormat).toPattern());
            stringBuilder.append(')');
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder("DefaultDateTypeAdapter(");
        stringBuilder.append(dateFormat.getClass().getSimpleName());
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}

