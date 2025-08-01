/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentResolver
 *  android.database.CharArrayBuffer
 *  android.database.ContentObserver
 *  android.database.Cursor
 *  android.database.DataSetObserver
 *  android.net.Uri
 *  android.os.Bundle
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Short
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 */
package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class c
implements Cursor {
    Map<String, List<String>> a;
    String[] b;
    int c = 0;

    public c(Map<String, List<String>> map) {
        if (map != null && map.keySet() != null) {
            this.a = map;
            try {
                this.b = (String[])map.keySet().toArray((Object[])new String[map.keySet().size()]);
            }
            catch (Exception exception) {}
            return;
        }
        this.a = new HashMap();
    }

    public void close() {
    }

    public void copyStringToBuffer(int n2, CharArrayBuffer charArrayBuffer) {
    }

    public void deactivate() {
    }

    public byte[] getBlob(int n2) {
        return new byte[0];
    }

    public int getColumnCount() {
        String[] arrstring = this.b;
        if (arrstring != null) {
            return arrstring.length;
        }
        return 0;
    }

    public int getColumnIndex(String string) {
        String[] arrstring = this.b;
        if (arrstring != null && arrstring.length != 0) {
            String[] arrstring2;
            for (int i2 = 0; i2 < (arrstring2 = this.b).length; ++i2) {
                if (!string.equals((Object)arrstring2[i2])) continue;
                return i2;
            }
            return 0;
        }
        return -1;
    }

    public int getColumnIndexOrThrow(String string) throws IllegalArgumentException {
        return 0;
    }

    public String getColumnName(int n2) {
        String[] arrstring;
        if (n2 >= 0 && n2 < (arrstring = this.b).length) {
            return arrstring[n2];
        }
        return "";
    }

    public String[] getColumnNames() {
        return this.b;
    }

    /*
     * Exception decompiling
     */
    public int getCount() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public double getDouble(int n2) {
        try {
            double d2 = Double.parseDouble((String)this.getString(n2));
            return d2;
        }
        catch (Exception exception) {
            return 0.0;
        }
    }

    public Bundle getExtras() {
        return null;
    }

    public float getFloat(int n2) {
        try {
            float f2 = Float.parseFloat((String)this.getString(n2));
            return f2;
        }
        catch (Exception exception) {
            return 0.0f;
        }
    }

    public int getInt(int n2) {
        try {
            int n3 = Integer.parseInt((String)this.getString(n2));
            return n3;
        }
        catch (Exception exception) {
            return 0;
        }
    }

    public long getLong(int n2) {
        try {
            long l2 = Long.parseLong((String)this.getString(n2));
            return l2;
        }
        catch (Exception exception) {
            return 0L;
        }
    }

    public Uri getNotificationUri() {
        return null;
    }

    public int getPosition() {
        return this.c;
    }

    public short getShort(int n2) {
        try {
            short s2 = Short.parseShort((String)this.getString(n2));
            return s2;
        }
        catch (Exception exception) {
            return 0;
        }
    }

    public String getString(int n2) {
        if (n2 >= 0 && n2 < this.getColumnCount()) {
            return (String)((List)this.a.get((Object)this.b[n2])).get(this.getPosition());
        }
        return "";
    }

    public int getType(int n2) {
        return 0;
    }

    public boolean getWantsAllOnMoveCalls() {
        return false;
    }

    public boolean isAfterLast() {
        return false;
    }

    public boolean isBeforeFirst() {
        return false;
    }

    public boolean isClosed() {
        return false;
    }

    public boolean isFirst() {
        return this.c == 0;
    }

    public boolean isLast() {
        return this.c == this.getCount() - 1;
    }

    public boolean isNull(int n2) {
        return this.getString(n2) == null;
    }

    public boolean move(int n2) {
        if (n2 + this.c >= this.getCount()) {
            return false;
        }
        this.c = n2 + this.c;
        return true;
    }

    public boolean moveToFirst() {
        if (this.getCount() <= 0) {
            return false;
        }
        this.c = 0;
        return true;
    }

    public boolean moveToLast() {
        if (this.getCount() <= 0) {
            return false;
        }
        this.c = ((List)this.a.get((Object)this.b[0])).size() - 1;
        return true;
    }

    public boolean moveToNext() {
        if (1 + this.c >= this.getCount()) {
            return false;
        }
        this.c = 1 + this.c;
        return true;
    }

    public boolean moveToPosition(int n2) {
        if (n2 >= this.getCount()) {
            return false;
        }
        this.c = n2;
        return true;
    }

    public boolean moveToPrevious() {
        int n2 = this.c;
        if (n2 - 1 < 0) {
            return false;
        }
        this.c = n2 - 1;
        return true;
    }

    public void registerContentObserver(ContentObserver contentObserver) {
    }

    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
    }

    public boolean requery() {
        return false;
    }

    public Bundle respond(Bundle bundle) {
        return null;
    }

    public void setExtras(Bundle bundle) {
    }

    public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
    }

    public void unregisterContentObserver(ContentObserver contentObserver) {
    }

    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
    }
}

