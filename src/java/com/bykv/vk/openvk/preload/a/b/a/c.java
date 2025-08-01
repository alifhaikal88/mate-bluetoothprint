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
 *  com.bykv.vk.openvk.preload.a.u
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.text.DateFormat
 *  java.text.ParseException
 *  java.text.ParsePosition
 *  java.util.ArrayList
 *  java.util.Date
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Locale
 */
package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.b.a.a.a;
import com.bykv.vk.openvk.preload.a.b.e;
import com.bykv.vk.openvk.preload.a.b.j;
import com.bykv.vk.openvk.preload.a.d.b;
import com.bykv.vk.openvk.preload.a.f;
import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public final class c
extends t<Date> {
    public static final u a = new u(){

        public final <T> t<T> a(f f2, com.bykv.vk.openvk.preload.a.c.a<T> a2) {
            if (a2.b == Date.class) {
                return new c();
            }
            return null;
        }
    };
    private final List<DateFormat> b;

    public c() {
        ArrayList arrayList;
        this.b = arrayList = new ArrayList();
        arrayList.add((Object)DateFormat.getDateTimeInstance((int)2, (int)2, (Locale)Locale.US));
        if (!Locale.getDefault().equals((Object)Locale.US)) {
            arrayList.add((Object)DateFormat.getDateTimeInstance((int)2, (int)2));
        }
        if (e.b()) {
            arrayList.add((Object)j.a((int)2, (int)2));
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Date a(String string) {
        c c2 = this;
        synchronized (c2) {
            Iterator iterator = this.b.iterator();
            if (iterator.hasNext()) {
                DateFormat dateFormat = (DateFormat)iterator.next();
                return dateFormat.parse(string);
            }
            try {
                return a.a((String)string, (ParsePosition)new ParsePosition(0));
            }
            catch (ParseException parseException) {
                throw new r(string, (Throwable)parseException);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(com.bykv.vk.openvk.preload.a.d.c c2, Date date) throws IOException {
        c c3 = this;
        synchronized (c3) {
            if (date == null) {
                c2.e();
                return;
            }
            c2.b(((DateFormat)this.b.get(0)).format(date));
            return;
        }
    }

    public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a a2) throws IOException {
        if (a2.f() == b.i) {
            a2.k();
            return null;
        }
        return this.a(a2.i());
    }

}

