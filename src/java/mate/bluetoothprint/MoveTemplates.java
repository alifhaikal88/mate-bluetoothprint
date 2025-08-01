/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.SharedPreferences
 *  android.database.sqlite.SQLiteDatabase
 *  android.os.Bundle
 *  androidx.appcompat.app.AppCompatActivity
 *  androidx.recyclerview.widget.ItemTouchHelper
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 */
package mate.bluetoothprint;

import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.ItemTouchHelper;
import java.util.ArrayList;
import mate.bluetoothprint.adapters.TemplatesAdapter;
import mate.bluetoothprint.interfaces.RecycleViewEntries;
import mate.bluetoothprint.model.TemplateFields;

public class MoveTemplates
extends AppCompatActivity
implements RecycleViewEntries {
    private static SharedPreferences pref;
    private ItemTouchHelper mItemTouchHelper;
    SQLiteDatabase myDatabase = null;
    ArrayList<TemplateFields> myTemplates = new ArrayList();
    TemplatesAdapter templatesAdapter;

    static /* synthetic */ void access$000(MoveTemplates moveTemplates) {
        moveTemplates.saveNExit();
    }

    static /* synthetic */ ItemTouchHelper access$100(MoveTemplates moveTemplates) {
        return moveTemplates.mItemTouchHelper;
    }

    private void saveNExit() {
        int n = 1;
        for (int i = 0; i < this.myTemplates.size(); ++i) {
            long l = ((TemplateFields)this.myTemplates.get((int)i)).id;
            SQLiteDatabase sQLiteDatabase = this.myDatabase;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("UPDATE savedlist SET sort=");
            stringBuilder.append(n);
            stringBuilder.append(" WHERE _id=");
            stringBuilder.append(l);
            sQLiteDatabase.execSQL(stringBuilder.toString());
            ++n;
        }
        this.finish();
    }

    @Override
    public void OnItemEntryClickCalled(int n) {
    }

    @Override
    public void OnItemEntryLongClickCalled(int n) {
    }

    @Override
    public void illegalStateExceptionThrown() {
    }

    @Override
    public void invalidTabularContentFound(int n) {
    }

    @Override
    public void itemDropped() {
    }

    @Override
    public void itemMoved(int n, int n2) {
        TemplateFields templateFields = (TemplateFields)this.myTemplates.get(n);
        this.myTemplates.remove(n);
        this.myTemplates.add(n2, (Object)templateFields);
        TemplatesAdapter templatesAdapter = this.templatesAdapter;
        if (templatesAdapter != null) {
            templatesAdapter.setResults(this.myTemplates);
        }
    }

    public void onBackPressed() {
        this.saveNExit();
    }

    /*
     * Exception decompiling
     */
    protected void onCreate(Bundle var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl60 : ALOAD_0 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

    @Override
    public void recognitionLanguageChanged(String string2, String string3) {
    }
}

