/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Dialog
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnLongClickListener
 *  android.view.ViewGroup
 *  android.widget.ArrayAdapter
 *  android.widget.RelativeLayout
 *  android.widget.TextView
 *  androidx.appcompat.widget.AppCompatImageView
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.List
 *  mate.bluetoothprint.interfaces.AlertMagnatic
 */
package mate.bluetoothprint.adapters;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import java.util.ArrayList;
import java.util.List;
import mate.bluetoothprint.helpers.MyHelper;
import mate.bluetoothprint.interfaces.AlertMagnatic;
import mate.bluetoothprint.interfaces.TemplateEntries;
import mate.bluetoothprint.model.CategoryFields;

public class CategorySetAdapter
extends ArrayAdapter<CategoryFields> {
    Activity activity;
    int categoryId;
    Dialog dialog;
    ArrayList<CategoryFields> list;
    private LayoutInflater mInflater = null;
    TemplateEntries templateEntries;
    long templateId;

    public CategorySetAdapter(Activity activity, TemplateEntries templateEntries, ArrayList<CategoryFields> arrayList, Dialog dialog, long l, int n) {
        super((Context)activity, 0, arrayList);
        this.mInflater = LayoutInflater.from((Context)activity);
        this.activity = activity;
        this.templateEntries = templateEntries;
        this.list = arrayList;
        this.dialog = dialog;
        this.categoryId = n;
        this.templateId = l;
    }

    public int getCount() {
        return this.list.size();
    }

    public View getView(final int n, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        View view2;
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = this.mInflater.inflate(2131558624, null);
            viewHolder.item = (TextView)view2.findViewById(2131362413);
            viewHolder.imgRadio = (AppCompatImageView)view2.findViewById(2131362386);
            viewHolder.rlOut = (RelativeLayout)view2.findViewById(2131362925);
            view2.setTag((Object)viewHolder);
        } else {
            ViewHolder viewHolder2 = (ViewHolder)view.getTag();
            view2 = view;
            viewHolder = viewHolder2;
        }
        final boolean bl = ((CategoryFields)this.list.get((int)n)).id == (long)this.categoryId;
        if (bl) {
            viewHolder.imgRadio.setVisibility(0);
        } else {
            viewHolder.imgRadio.setVisibility(4);
        }
        viewHolder.item.setText((CharSequence)((CategoryFields)this.list.get((int)n)).name);
        viewHolder.rlOut.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                if (CategorySetAdapter.this.dialog != null && CategorySetAdapter.this.dialog.isShowing()) {
                    CategorySetAdapter.this.dialog.dismiss();
                }
                if (bl) {
                    String string = CategorySetAdapter.this.activity.getString(2131821423);
                    MyHelper.getConfirmDialog((Context)CategorySetAdapter.this.activity, CategorySetAdapter.this.activity.getString(2131821427), string, CategorySetAdapter.this.activity.getString(2131821435), CategorySetAdapter.this.activity.getString(2131821076), true, new AlertMagnatic(){

                        public void NegativeMethod(DialogInterface dialogInterface, int n) {
                        }

                        public void PositiveMethod(DialogInterface dialogInterface, int n) {
                            if (CategorySetAdapter.this.templateEntries != null) {
                                CategorySetAdapter.this.templateEntries.unsetTemplateCategory(CategorySetAdapter.this.templateId);
                            }
                        }
                    });
                    return;
                }
                if (CategorySetAdapter.this.templateEntries != null) {
                    CategorySetAdapter.this.templateEntries.setTemplateCat(CategorySetAdapter.this.templateId, ((CategoryFields)CategorySetAdapter.this.list.get((int)n)).id);
                }
            }

        });
        viewHolder.rlOut.setOnLongClickListener(new View.OnLongClickListener(){

            public boolean onLongClick(View view) {
                if (CategorySetAdapter.this.dialog != null && CategorySetAdapter.this.dialog.isShowing()) {
                    CategorySetAdapter.this.dialog.dismiss();
                }
                String string = CategorySetAdapter.this.activity.getString(2131821156);
                Activity activity = CategorySetAdapter.this.activity;
                String string2 = CategorySetAdapter.this.activity.getString(2131821427);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append("<br />");
                stringBuilder.append(((CategoryFields)CategorySetAdapter.this.list.get((int)n)).name);
                MyHelper.getConfirmDialog((Context)activity, string2, stringBuilder.toString(), CategorySetAdapter.this.activity.getString(2131821435), CategorySetAdapter.this.activity.getString(2131821076), true, new AlertMagnatic(){

                    public void NegativeMethod(DialogInterface dialogInterface, int n) {
                    }

                    public void PositiveMethod(DialogInterface dialogInterface, int n) {
                        if (CategorySetAdapter.this.templateEntries != null) {
                            CategorySetAdapter.this.templateEntries.removedCategory(((CategoryFields)CategorySetAdapter.this.list.get((int)n)).id);
                        }
                    }
                });
                return false;
            }

        });
        return view2;
    }

    public static class ViewHolder {
        public AppCompatImageView imgRadio;
        public TextView item;
        public RelativeLayout rlOut;
    }

}

