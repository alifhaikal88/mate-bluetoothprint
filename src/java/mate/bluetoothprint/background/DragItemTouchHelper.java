/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Canvas
 *  android.view.View
 *  androidx.recyclerview.widget.GridLayoutManager
 *  androidx.recyclerview.widget.ItemTouchHelper
 *  androidx.recyclerview.widget.ItemTouchHelper$Callback
 *  androidx.recyclerview.widget.RecyclerView
 *  androidx.recyclerview.widget.RecyclerView$LayoutManager
 *  androidx.recyclerview.widget.RecyclerView$ViewHolder
 *  java.lang.Math
 *  java.lang.Object
 */
package mate.bluetoothprint.background;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import mate.bluetoothprint.interfaces.RecycleViewEntries;

public class DragItemTouchHelper
extends ItemTouchHelper.Callback {
    public static final float ALPHA_FULL = 1.0f;
    int dragFrom = -1;
    int dragTo = -1;
    private final MoveHelperAdapter mAdapter;
    RecycleViewEntries recycleViewEntries;

    public DragItemTouchHelper(MoveHelperAdapter moveHelperAdapter, RecycleViewEntries recycleViewEntries) {
        this.mAdapter = moveHelperAdapter;
        this.recycleViewEntries = recycleViewEntries;
    }

    /*
     * Exception decompiling
     */
    public void clearView(RecyclerView var1, RecyclerView.ViewHolder var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl51 : ALOAD_0 : trying to set 1 previously set to 0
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

    public int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        if (recyclerView.getLayoutManager() instanceof GridLayoutManager) {
            return DragItemTouchHelper.makeMovementFlags((int)15, (int)0);
        }
        return DragItemTouchHelper.makeMovementFlags((int)3, (int)48);
    }

    public boolean isItemViewSwipeEnabled() {
        return false;
    }

    public boolean isLongPressDragEnabled() {
        return true;
    }

    public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f2, float f3, int n, boolean bl) {
        if (n == 1) {
            float f4 = 1.0f - Math.abs((float)f2) / (float)viewHolder.itemView.getWidth();
            viewHolder.itemView.setAlpha(f4);
            viewHolder.itemView.setTranslationX(f2);
            return;
        }
        super.onChildDraw(canvas, recyclerView, viewHolder, f2, f3, n, bl);
    }

    public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        if (viewHolder.getItemViewType() != viewHolder2.getItemViewType()) {
            return false;
        }
        int n = viewHolder.getAdapterPosition();
        int n2 = viewHolder2.getAdapterPosition();
        if (this.dragFrom == -1) {
            this.dragFrom = n;
        }
        this.dragTo = n2;
        this.mAdapter.onItemMove(n, n2);
        return true;
    }

    public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int n) {
        if (n != 0 && viewHolder instanceof TouchViewHolder) {
            ((TouchViewHolder)viewHolder).onItemSelected();
        }
        super.onSelectedChanged(viewHolder, n);
    }

    public void onSwiped(RecyclerView.ViewHolder viewHolder, int n) {
    }

    public static interface MoveHelperAdapter {
        public boolean onItemMove(int var1, int var2);
    }

    public static interface TouchViewHolder {
        public void onItemClear();

        public void onItemSelected();
    }

}

