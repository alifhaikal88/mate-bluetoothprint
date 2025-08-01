/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Dialog
 *  android.content.Context
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.widget.ArrayAdapter
 *  android.widget.RelativeLayout
 *  android.widget.TextView
 *  androidx.appcompat.widget.AppCompatImageView
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package mate.bluetoothprint.adapters;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import java.util.ArrayList;
import java.util.List;
import mate.bluetoothprint.imageprocessing.ImageSelect;

public class SortingAdapter
extends ArrayAdapter<String> {
    Context context;
    Dialog dialog;
    ArrayList<String> list;
    ImageSelect listener;
    private LayoutInflater mInflater = null;
    int selected = 0;

    public SortingAdapter(Context context, ImageSelect imageSelect, ArrayList<String> arrayList, int n, Dialog dialog) {
        super(context, 0, arrayList);
        this.mInflater = LayoutInflater.from((Context)context);
        this.context = context;
        this.listener = imageSelect;
        this.list = arrayList;
        this.dialog = dialog;
        this.selected = n;
    }

    public int getCount() {
        return this.list.size();
    }

    public View getView(final int n, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        View view2;
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = this.mInflater.inflate(2131558571, null);
            viewHolder.item = (TextView)view2.findViewById(2131362330);
            viewHolder.imgDone = (AppCompatImageView)view2.findViewById(2131362278);
            viewHolder.rlOut = (RelativeLayout)view2.findViewById(2131362649);
            view2.setTag((Object)viewHolder);
        } else {
            ViewHolder viewHolder2 = (ViewHolder)view.getTag();
            view2 = view;
            viewHolder = viewHolder2;
        }
        viewHolder.item.setText((CharSequence)this.list.get(n));
        if (n == this.selected) {
            viewHolder.imgDone.setVisibility(0);
        } else {
            viewHolder.imgDone.setVisibility(4);
        }
        viewHolder.rlOut.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                SortingAdapter.this.dialog.dismiss();
                if (SortingAdapter.this.listener != null) {
                    SortingAdapter.this.listener.sortingSelected(n);
                }
            }
        });
        return view2;
    }

    public static class ViewHolder {
        public AppCompatImageView imgDone;
        public TextView item;
        public RelativeLayout rlOut;
    }

}

