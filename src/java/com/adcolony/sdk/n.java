/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.database.Cursor
 *  android.database.SQLException
 *  android.database.sqlite.SQLiteDatabase
 *  android.text.TextUtils
 *  com.adcolony.sdk.e0
 *  com.adcolony.sdk.e0$a
 *  com.adcolony.sdk.n0
 *  com.adcolony.sdk.n0$a
 *  com.adcolony.sdk.n0$b
 *  com.adcolony.sdk.n0$c
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Objects
 */
package com.adcolony.sdk;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.n0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

class n {
    private final SQLiteDatabase a;
    private final n0 b;

    n(SQLiteDatabase sQLiteDatabase, n0 n02) {
        this.a = sQLiteDatabase;
        this.b = n02;
    }

    private String a(n0.a a2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CREATE TABLE ");
        stringBuilder.append(a2.f());
        stringBuilder.append(" (");
        for (int i2 = 0; i2 < a2.a().size(); ++i2) {
            n0.b b2 = (n0.b)a2.a().get(i2);
            stringBuilder.append(b2.b());
            stringBuilder.append(" ");
            stringBuilder.append(b2.c());
            if (b2.a() != null) {
                String string2;
                if (b2.a() instanceof Boolean) {
                    string2 = ((Boolean)b2.a()).booleanValue() ? "1" : "0";
                } else if (b2.a() instanceof String) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("'");
                    stringBuilder2.append(b2.a());
                    stringBuilder2.append("'");
                    string2 = stringBuilder2.toString();
                } else {
                    string2 = b2.a().toString();
                }
                stringBuilder.append(" DEFAULT ");
                stringBuilder.append(string2);
            }
            if (i2 >= -1 + a2.a().size()) continue;
            stringBuilder.append(", ");
        }
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    private String a(n0.c c2, String string2) {
        String string3 = TextUtils.join((CharSequence)", ", (Object[])c2.a());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CREATE INDEX ");
        stringBuilder.append(c2.b());
        stringBuilder.append(" ON ");
        stringBuilder.append(string2);
        stringBuilder.append("(");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    private void a(n0.a a2, List<String> list) {
        this.a(a2.f(), "manager_tmp_table");
        this.c(a2);
        this.a("manager_tmp_table", a2.f(), list);
        this.b("manager_tmp_table");
    }

    private void a(String string2) {
        SQLiteDatabase sQLiteDatabase = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DROP INDEX ");
        stringBuilder.append(string2);
        sQLiteDatabase.execSQL(stringBuilder.toString());
    }

    private void a(String string2, String string3) {
        SQLiteDatabase sQLiteDatabase = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ALTER TABLE ");
        stringBuilder.append(string2);
        stringBuilder.append(" RENAME TO ");
        stringBuilder.append(string3);
        sQLiteDatabase.execSQL(stringBuilder.toString());
    }

    private void a(String string2, String string3, List<String> list) {
        String string4 = TextUtils.join((CharSequence)", ", list);
        SQLiteDatabase sQLiteDatabase = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("INSERT INTO ");
        stringBuilder.append(string3);
        stringBuilder.append(" (");
        stringBuilder.append(string4);
        stringBuilder.append(") SELECT ");
        stringBuilder.append(string4);
        stringBuilder.append(" FROM ");
        stringBuilder.append(string2);
        sQLiteDatabase.execSQL(stringBuilder.toString());
    }

    private void b(n0.a a2) {
        Iterator iterator = a2.b().iterator();
        while (iterator.hasNext()) {
            this.b((n0.c)iterator.next(), a2.f());
        }
    }

    private void b(n0.c c2, String string2) {
        String string3 = this.a(c2, string2);
        this.a.execSQL(string3);
    }

    private void b(String string2) {
        SQLiteDatabase sQLiteDatabase = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DROP TABLE ");
        stringBuilder.append(string2);
        sQLiteDatabase.execSQL(stringBuilder.toString());
    }

    private void c(n0.a a2) {
        String string2 = this.a(a2);
        this.a.execSQL(string2);
    }

    private void c(n0.c c2, String string2) {
        ArrayList<String[]> arrayList = this.c(c2.b());
        int n2 = c2.a().length;
        int n3 = arrayList.size();
        boolean bl = true;
        if (n2 == n3) {
            boolean bl2 = false;
            for (int i2 = 0; i2 < c2.a().length; ++i2) {
                if (Objects.equals((Object)c2.a()[i2], (Object)((String[])arrayList.get(i2))[2])) continue;
                bl2 = true;
            }
            bl = bl2;
        }
        if (bl) {
            this.a(c2.b());
            this.b(c2, string2);
        }
    }

    private void d(n0.a a2) {
        List list = a2.b();
        ArrayList<String> arrayList = this.d(a2.f());
        for (n0.c c2 : list) {
            if (arrayList.contains((Object)c2.b())) {
                this.c(c2, a2.f());
            } else {
                this.b(c2, a2.f());
            }
            arrayList.remove((Object)c2.b());
        }
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            this.a((String)iterator.next());
        }
    }

    private void e(n0.a a2) {
        ArrayList<a> arrayList = this.g(a2.f());
        ArrayList arrayList2 = new ArrayList();
        Iterator iterator = a2.a().iterator();
        int n2 = 1;
        int n3 = 0;
        while (iterator.hasNext()) {
            boolean bl;
            boolean bl2;
            block4 : {
                n0.b b2 = (n0.b)iterator.next();
                for (int i2 = arrayList.size() - n2; i2 >= 0; --i2) {
                    a a3 = (a)arrayList.get(i2);
                    if (!Objects.equals((Object)a3.a(), (Object)b2.b())) continue;
                    arrayList2.add((Object)b2.b());
                    bl = a3.a(b2);
                    arrayList.remove(i2);
                    bl2 = true;
                    break block4;
                }
                bl = false;
                bl2 = false;
            }
            if (bl2 && bl) continue;
            n3 = 1;
        }
        if (arrayList.size() <= 0) {
            n2 = n3;
        }
        if (n2 != 0) {
            this.a(a2, (List<String>)arrayList2);
            this.b(a2);
            return;
        }
        this.d(a2);
    }

    ArrayList<String> a() {
        ArrayList<String> arrayList = this.f("table");
        for (int i2 = -1 + arrayList.size(); i2 >= 0; --i2) {
            String string2 = (String)arrayList.get(i2);
            if (!string2.startsWith("android_") && !string2.startsWith("sqlite_")) continue;
            arrayList.remove(i2);
        }
        return arrayList;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    boolean b() {
        int n2 = this.a.getVersion();
        this.a.beginTransaction();
        boolean bl = false;
        try {
            try {
                List list = this.b.a();
                ArrayList<String> arrayList = this.a();
                Iterator iterator = list.iterator();
                do {
                    boolean bl2 = iterator.hasNext();
                    bl = false;
                    if (!bl2) break;
                    n0.a a2 = (n0.a)iterator.next();
                    boolean bl3 = arrayList.contains((Object)a2.f());
                    bl = false;
                    if (bl3) {
                        this.e(a2);
                    } else {
                        this.c(a2);
                        this.b(a2);
                    }
                    arrayList.remove((Object)a2.f());
                } while (true);
                Iterator iterator2 = arrayList.iterator();
                do {
                    boolean bl4 = iterator2.hasNext();
                    bl = false;
                    if (!bl4) break;
                    this.b((String)iterator2.next());
                } while (true);
                this.a.setVersion(this.b.b());
                this.a.setTransactionSuccessful();
                bl = true;
                new e0.a().a("Success upgrading database from ").a(n2).a(" to ").a(this.b.b()).a(e0.e);
            }
            catch (SQLException sQLException) {
                new e0.a().a("Upgrading database from ").a(n2).a(" to ").a(this.b.b()).a("caused: ").a(sQLException.toString()).a(e0.g);
            }
        }
        catch (Throwable throwable2) {}
        this.a.endTransaction();
        return bl;
        this.a.endTransaction();
        throw throwable2;
    }

    ArrayList<String[]> c(String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PRAGMA index_info(");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return this.e(stringBuilder.toString());
    }

    ArrayList<String> d(String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PRAGMA index_list(");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        ArrayList<String[]> arrayList = this.e(stringBuilder.toString());
        ArrayList arrayList2 = new ArrayList();
        for (String[] arrstring : arrayList) {
            if (arrstring.length < 3) continue;
            arrayList2.add((Object)arrstring[1]);
        }
        return arrayList2;
    }

    ArrayList<String[]> e(String string2) {
        Cursor cursor = this.a.rawQuery(string2, null);
        ArrayList arrayList = new ArrayList();
        if (cursor != null && cursor.moveToFirst()) {
            do {
                int n2 = cursor.getColumnCount();
                String[] arrstring = new String[n2];
                for (int i2 = 0; i2 < n2; ++i2) {
                    arrstring[i2] = cursor.getString(i2);
                }
                arrayList.add((Object)arrstring);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return arrayList;
    }

    ArrayList<String> f(String string2) {
        SQLiteDatabase sQLiteDatabase = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT name FROM sqlite_master  WHERE type='");
        stringBuilder.append(string2);
        stringBuilder.append("' ORDER BY name");
        Cursor cursor = sQLiteDatabase.rawQuery(stringBuilder.toString(), null);
        ArrayList arrayList = new ArrayList();
        if (cursor != null && cursor.moveToFirst()) {
            do {
                arrayList.add((Object)cursor.getString(0));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return arrayList;
    }

    ArrayList<a> g(String string2) {
        ArrayList arrayList = new ArrayList();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PRAGMA table_info(");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        Iterator iterator = this.e(stringBuilder.toString()).iterator();
        while (iterator.hasNext()) {
            a a2 = a.a((String[])iterator.next());
            if (a2 == null) continue;
            arrayList.add((Object)a2);
        }
        return arrayList;
    }

    static class a {
        private final String a;
        private final String b;
        private final String c;

        private a(String[] arrstring) {
            this.a = arrstring[1];
            this.b = arrstring[2];
            this.c = arrstring[4];
        }

        static a a(String[] arrstring) {
            if (arrstring.length >= 5) {
                return new a(arrstring);
            }
            return null;
        }

        String a() {
            return this.a;
        }

        boolean a(n0.b b2) {
            return Objects.equals((Object)this.a, (Object)b2.b()) && Objects.equals((Object)this.b, (Object)b2.c()) && Objects.equals((Object)this.c, (Object)b2.a());
        }
    }

}

