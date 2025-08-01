/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.database.Cursor
 *  android.database.SQLException
 *  android.database.sqlite.SQLiteDatabase
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.e0
 *  com.adcolony.sdk.e0$a
 *  com.adcolony.sdk.e1
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.n0
 *  com.adcolony.sdk.n0$a
 *  com.adcolony.sdk.o0
 *  java.lang.Character
 *  java.lang.Double
 *  java.lang.InterruptedException
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.CountDownLatch
 *  java.util.concurrent.Executor
 *  java.util.concurrent.RejectedExecutionException
 *  java.util.concurrent.TimeUnit
 */
package com.adcolony.sdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.e1;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.n0;
import com.adcolony.sdk.o0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

class o {
    static b a(n0 n02, final SQLiteDatabase sQLiteDatabase, Executor executor, long l2) {
        b b2;
        void var7_8;
        CountDownLatch countDownLatch;
        block5 : {
            b2 = new b(n02.b());
            countDownLatch = new CountDownLatch(1);
            executor.execute(new Runnable(){

                public void run() {
                    for (n0.a a2 : n0.this.a()) {
                        for (Map.Entry entry : a2.e().entrySet()) {
                            c c2 = o.a((String)entry.getValue(), sQLiteDatabase);
                            if (c2 == null) continue;
                            b2.a(a2.d(), (String)entry.getKey(), c2);
                        }
                    }
                    o0.c().a(b2);
                    countDownLatch.countDown();
                }
            });
            if (l2 <= 0L) break block5;
            countDownLatch.await(l2, TimeUnit.MILLISECONDS);
            return b2;
        }
        try {
            countDownLatch.await();
            return b2;
        }
        catch (InterruptedException interruptedException) {
        }
        catch (RejectedExecutionException rejectedExecutionException) {
            // empty catch block
        }
        e0.a a2 = new e0.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ADCDbReader.calculateFeatureVectors failed with: ");
        stringBuilder.append(var7_8.toString());
        a2.a(stringBuilder.toString()).a(e0.i);
        return b2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    static c a(String var0, SQLiteDatabase var1_1) {
        block21 : {
            block18 : {
                block20 : {
                    block19 : {
                        var2_2 = null;
                        var6_3 = var1_1.rawQuery(var0, null);
                        var2_2 = null;
                        if (var6_3 == null) break block18;
                        try {
                            var10_4 = var6_3.moveToFirst();
                            var2_2 = null;
                            if (!var10_4) break block18;
                            var4_5 = new c();
                            break block19;
                        }
                        catch (Throwable var7_10) {
                            var8_9 = var7_10;
                            var4_5 = null;
                            break block20;
                        }
                        catch (Throwable var5_13) {}
                    }
                    try {
                        for (var11_6 = 0; var11_6 < var6_3.getColumnCount(); ++var11_6) {
                            c.a(var4_5, var11_6, var6_3.getColumnName(var11_6), var6_3.getType(var11_6));
                        }
                        do {
                            c.a(var4_5, var6_3);
                        } while (var12_7 = var6_3.moveToNext());
                        var2_2 = var4_5;
                        break block18;
                    }
                    catch (Throwable var8_8) {}
                }
                try {
                    var6_3.close();
                    throw var8_9;
                }
                catch (Throwable var9_11) {
                    try {
                        var8_9.addSuppressed(var9_11);
                        throw var8_9;
                    }
                    catch (SQLException var3_15) {}
                    ** finally { 
                }
lbl38: // 1 sources:
                break block21;
            }
            if (var6_3 == null) return var2_2;
            ** try [egrp 6[TRYBLOCK] [12, 11 : 165->172)] { 
lbl42: // 1 sources:
            var6_3.close();
            return var2_2;
        }
        new e0.a().a("Error on execute query: ").a(var5_14.toString()).a(e0.i);
        return var4_5;
lbl47: // 2 sources:
        catch (SQLException var3_16) {}
lbl48: // 1 sources:
        finally {
            var4_5 = var2_2;
        }
    }

    static class b {
        private final int a;
        private final Map<String, ArrayList<a>> b = new ConcurrentHashMap();

        private b(int n2) {
            this.a = n2;
        }

        private void a(String string2, String string3, c c2) {
            ArrayList arrayList;
            a a2 = new a(string3, c2);
            if (this.b.containsKey((Object)string2) && (arrayList = (ArrayList)this.b.get((Object)string2)) != null) {
                arrayList.add((Object)a2);
                return;
            }
            this.b.put((Object)string2, (Object)new ArrayList((Collection)Collections.singletonList((Object)a2)));
        }

        int a() {
            return this.a;
        }

        f1 b() {
            f1 f12 = c0.b();
            c0.b((f1)f12, (String)"version", (int)this.a());
            for (Map.Entry entry : this.b.entrySet()) {
                f1 f13 = c0.b();
                for (a a2 : (ArrayList)entry.getValue()) {
                    e1 e12 = c0.a();
                    Iterator iterator = a2.b().a(Character.valueOf((char)',')).iterator();
                    while (iterator.hasNext()) {
                        e12.b((String)iterator.next());
                    }
                    c0.a((f1)f13, (String)a2.a(), (e1)e12);
                }
                c0.a((f1)f12, (String)((String)entry.getKey()), (f1)f13);
            }
            return f12;
        }

        static class a {
            private final String a;
            private final c b;

            private a(String string2, c c2) {
                this.a = string2;
                this.b = c2;
            }

            String a() {
                return this.a;
            }

            c b() {
                return this.b;
            }
        }

    }

    static class c {
        private final List<a> a = new ArrayList();
        private final List<ContentValues> b = new ArrayList();

        c() {
        }

        private void a(int n2, String string2, int n3) {
            this.a.add((Object)new a(n2, string2, n3));
        }

        private void a(Cursor cursor) {
            ContentValues contentValues = new ContentValues();
            for (a a2 : this.a) {
                int n2 = a2.c;
                if (n2 != 1) {
                    if (n2 != 2) {
                        if (n2 != 4) {
                            contentValues.put(a2.b(), cursor.getString(a2.a()));
                            continue;
                        }
                        contentValues.put(a2.b(), cursor.getBlob(a2.a()));
                        continue;
                    }
                    contentValues.put(a2.b(), Double.valueOf((double)cursor.getDouble(a2.a())));
                    continue;
                }
                contentValues.put(a2.b(), Long.valueOf((long)cursor.getLong(a2.a())));
            }
            this.b.add((Object)contentValues);
        }

        static /* synthetic */ void a(c c2, int n2, String string2, int n3) {
            c2.a(n2, string2, n3);
        }

        static /* synthetic */ void a(c c2, Cursor cursor) {
            c2.a(cursor);
        }

        String a(int n2) {
            if (n2 >= 0 && n2 < this.a.size()) {
                return ((a)this.a.get(n2)).b();
            }
            return null;
        }

        String a(int n2, Character c2) {
            if (n2 >= 0 && n2 < this.b.size()) {
                ContentValues contentValues = (ContentValues)this.b.get(n2);
                StringBuilder stringBuilder = new StringBuilder();
                for (int i2 = 0; i2 < this.a.size(); ++i2) {
                    if (this.b(i2) == 3) {
                        stringBuilder.append("\"");
                        stringBuilder.append(contentValues.get(this.a(i2)));
                        stringBuilder.append("\"");
                    } else {
                        stringBuilder.append(contentValues.getAsString(this.a(i2)));
                    }
                    String string2 = i2 == -1 + this.a.size() ? "" : c2;
                    stringBuilder.append((Object)string2);
                }
                return stringBuilder.toString();
            }
            return null;
        }

        List<String> a(Character c2) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < this.b.size(); ++i2) {
                arrayList.add((Object)this.a(i2, c2));
            }
            return arrayList;
        }

        int b(int n2) {
            if (n2 >= 0 && n2 < this.a.size()) {
                return ((a)this.a.get(n2)).c();
            }
            return -1;
        }

        public String toString() {
            String string2;
            StringBuilder stringBuilder = new StringBuilder();
            int n2 = 0;
            do {
                int n3 = this.a.size();
                string2 = "\n";
                if (n2 >= n3) break;
                stringBuilder.append(((a)this.a.get(n2)).b);
                if (n2 != -1 + this.a.size()) {
                    string2 = " | ";
                }
                stringBuilder.append(string2);
                ++n2;
            } while (true);
            for (ContentValues contentValues : this.b) {
                for (int i2 = 0; i2 < this.a.size(); ++i2) {
                    stringBuilder.append(contentValues.getAsString(this.a(i2)));
                    String string3 = i2 == -1 + this.a.size() ? string2 : " | ";
                    stringBuilder.append(string3);
                }
            }
            return stringBuilder.toString();
        }

        static class a {
            private final int a;
            private final String b;
            private final int c;

            private a(int n2, String string2, int n3) {
                this.a = n2;
                this.b = string2;
                this.c = n3;
            }

            int a() {
                return this.a;
            }

            String b() {
                return this.b;
            }

            int c() {
                return this.c;
            }
        }

    }

}

