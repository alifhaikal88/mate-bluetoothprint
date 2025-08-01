/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.view.LayoutInflater
 *  android.view.Menu
 *  android.view.MenuItem
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.widget.ImageButton
 *  android.widget.ImageView
 *  android.widget.PopupMenu
 *  android.widget.PopupMenu$OnMenuItemClickListener
 *  android.widget.RelativeLayout
 *  android.widget.TextView
 *  androidx.appcompat.widget.AppCompatImageView
 *  androidx.recyclerview.widget.RecyclerView
 *  androidx.recyclerview.widget.RecyclerView$Adapter
 *  androidx.recyclerview.widget.RecyclerView$ViewHolder
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  mate.bluetoothprint.helpers.AdMediation
 *  mate.bluetoothprint.helpers.AdMediation$NSB
 *  mate.bluetoothprint.model.TemplateFields
 */
package mate.bluetoothprint.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import mate.bluetoothprint.helpers.AdMediation;
import mate.bluetoothprint.model.TemplateFields;

public class TemplatesGridAdapter
extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    String TAG = "TGAD";
    int VIEW_AD = 2;
    int VIEW_ONE_COLUMN_LIST = 0;
    int VIEW_TWO_COLUMNS_LIST = 1;
    Activity activity;
    long adtype = 0L;
    int columns = 2;
    ArrayList<TemplateFields> items;
    private OnMoreButtonClickListener onMoreButtonClickListener;
    private OnTemplateItemClickListener onTemplateItemClickListener;
    boolean refreshed = false;

    public TemplatesGridAdapter(Activity activity, ArrayList<TemplateFields> arrayList, int n2, long l2) {
        this.activity = activity;
        this.items = arrayList;
        this.columns = n2;
        this.adtype = l2;
        this.refreshed = true;
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int n2) {
        if (((TemplateFields)this.items.get((int)n2)).isNativeAd) {
            return this.VIEW_AD;
        }
        if (this.columns == 2) {
            return this.VIEW_TWO_COLUMNS_LIST;
        }
        return this.VIEW_ONE_COLUMN_LIST;
    }

    /*
     * Exception decompiling
     */
    public void onBindViewHolder(RecyclerView.ViewHolder var1, int var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl149 : ILOAD : trying to set 1 previously set to 0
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

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int n2) {
        if (n2 == this.VIEW_AD) {
            int n3 = this.adtype == 4L ? 2131558475 : 2131558657;
            return new AdViewHolder(LayoutInflater.from((Context)viewGroup.getContext()).inflate(n3, viewGroup, false));
        }
        int n4 = n2 == this.VIEW_ONE_COLUMN_LIST ? 2131558701 : 2131558702;
        return new ItemViewHolder(LayoutInflater.from((Context)viewGroup.getContext()).inflate(n4, viewGroup, false));
    }

    public void setOnMoreButtonClickListener(OnMoreButtonClickListener onMoreButtonClickListener) {
        this.onMoreButtonClickListener = onMoreButtonClickListener;
    }

    public void setOnTemplateItemClickListener(OnTemplateItemClickListener onTemplateItemClickListener) {
        this.onTemplateItemClickListener = onTemplateItemClickListener;
    }

    public void setUpdatedList(ArrayList<TemplateFields> arrayList, int n2) {
        this.items = arrayList;
        if (n2 != -1) {
            this.columns = n2;
        }
        this.refreshed = true;
        try {
            this.notifyDataSetChanged();
        }
        catch (Exception exception) {}
    }

    private class AdViewHolder
    extends RecyclerView.ViewHolder {
        public RelativeLayout relativeLayout;

        public AdViewHolder(View view) {
            super(view);
            this.relativeLayout = (RelativeLayout)view.findViewById(2131362957);
        }
    }

    private class ItemViewHolder
    extends RecyclerView.ViewHolder {
        public TextView brief;
        public AppCompatImageView image;
        public ImageView image1;
        public View lyt_parent;
        public ImageButton more;
        public TextView title;

        public ItemViewHolder(View view) {
            super(view);
            this.title = (TextView)view.findViewById(2131363083);
            this.brief = (TextView)view.findViewById(2131361978);
            this.more = (ImageButton)view.findViewById(2131362742);
            this.lyt_parent = view.findViewById(2131362502);
            this.image = (AppCompatImageView)view.findViewById(2131362330);
            this.image1 = (ImageView)view.findViewById(2131362331);
        }
    }

    public static interface OnMoreButtonClickListener {
        public void cloneTemplate(long var1);

        public void moveTemplate();

        public void setCategory(long var1, int var3);
    }

    public static interface OnTemplateItemClickListener {
        public void onItemClick(long var1, String var3);
    }

}

