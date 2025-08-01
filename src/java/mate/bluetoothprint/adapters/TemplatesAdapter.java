/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.LayoutInflater
 *  android.view.Menu
 *  android.view.MenuItem
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.widget.ImageButton
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.TextView
 *  androidx.appcompat.widget.AppCompatImageView
 *  androidx.appcompat.widget.PopupMenu
 *  androidx.appcompat.widget.PopupMenu$OnMenuItemClickListener
 *  androidx.recyclerview.widget.RecyclerView
 *  androidx.recyclerview.widget.RecyclerView$Adapter
 *  androidx.recyclerview.widget.RecyclerView$ViewHolder
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 */
package mate.bluetoothprint.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.PopupMenu;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import mate.bluetoothprint.background.DragItemTouchHelper;
import mate.bluetoothprint.interfaces.TemplateEntries;
import mate.bluetoothprint.model.TemplateFields;

public class TemplatesAdapter
extends RecyclerView.Adapter<RecyclerView.ViewHolder>
implements DragItemTouchHelper.MoveHelperAdapter {
    Context context;
    ArrayList<TemplateFields> items = new ArrayList();
    private OnStartDragListener mDragStartListener = null;
    TemplateEntries templateEntries;
    int type = 0;

    public TemplatesAdapter(Context context, ArrayList<TemplateFields> arrayList, TemplateEntries templateEntries, int n) {
        this.items = arrayList;
        this.context = context;
        this.templateEntries = templateEntries;
        this.type = n;
    }

    public int getItemCount() {
        return this.items.size();
    }

    /*
     * Exception decompiling
     */
    public void onBindViewHolder(RecyclerView.ViewHolder var1, int var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl91 : ILOAD : trying to set 1 previously set to 0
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

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int n) {
        return new ViewHolder(LayoutInflater.from((Context)viewGroup.getContext()).inflate(2131558641, viewGroup, false));
    }

    @Override
    public boolean onItemMove(int n, int n2) {
        this.mDragStartListener.moveItem(n, n2);
        this.notifyItemMoved(n, n2);
        return false;
    }

    public void setDragListener(OnStartDragListener onStartDragListener) {
        this.mDragStartListener = onStartDragListener;
    }

    public void setResults(ArrayList<TemplateFields> arrayList) {
        this.items = arrayList;
        this.notifyDataSetChanged();
    }

    public static interface OnStartDragListener {
        public void moveItem(int var1, int var2);

        public void onStartDrag(RecyclerView.ViewHolder var1);
    }

    public class ViewHolder
    extends RecyclerView.ViewHolder {
        public TextView brief;
        public AppCompatImageView image;
        public ImageView image1;
        public LinearLayout lyt_parent;
        public ImageButton more;
        public ImageButton move;
        public TextView title;

        public ViewHolder(View view) {
            super(view);
            this.title = (TextView)view.findViewById(2131362788);
            this.brief = (TextView)view.findViewById(2131361909);
            this.image = (AppCompatImageView)view.findViewById(2131362255);
            this.image1 = (ImageView)view.findViewById(2131362256);
            this.more = (ImageButton)view.findViewById(2131362480);
            this.move = (ImageButton)view.findViewById(2131362482);
            this.lyt_parent = (LinearLayout)view.findViewById(2131362411);
        }
    }

}

