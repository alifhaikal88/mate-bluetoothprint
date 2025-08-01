/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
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

public class MenuSelectAdapter
extends ArrayAdapter<String> {
    Context context;
    ArrayList<String> list;
    private LayoutInflater mInflater = null;
    MenuChange menuChangeListener;
    String selected = "";

    public MenuSelectAdapter(Context context, ArrayList<String> arrayList, String string) {
        super(context, 0, arrayList);
        this.mInflater = LayoutInflater.from((Context)context);
        this.context = context;
        this.list = arrayList;
        this.selected = string;
    }

    public int getCount() {
        return this.list.size();
    }

    public View getView(final int n, View view, ViewGroup viewGroup) {
        View view2;
        ViewHolder viewHolder;
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = this.mInflater.inflate(2131558625, null);
            viewHolder.item = (TextView)view2.findViewById(2131362413);
            viewHolder.imgDone = (AppCompatImageView)view2.findViewById(2131362356);
            viewHolder.rlOut = (RelativeLayout)view2.findViewById(2131362925);
            view2.setTag((Object)viewHolder);
        } else {
            ViewHolder viewHolder2 = (ViewHolder)view.getTag();
            view2 = view;
            viewHolder = viewHolder2;
        }
        viewHolder.item.setText((CharSequence)this.list.get(n));
        if (((String)this.list.get(n)).equals((Object)this.selected)) {
            viewHolder.imgDone.setVisibility(0);
        } else {
            viewHolder.imgDone.setVisibility(4);
        }
        viewHolder.rlOut.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                if (MenuSelectAdapter.this.menuChangeListener != null) {
                    MenuSelectAdapter.this.menuChangeListener.menuChanged(n);
                }
            }
        });
        return view2;
    }

    public void setMenuChangeListener(MenuChange menuChange) {
        this.menuChangeListener = menuChange;
    }

    public static interface MenuChange {
        public void menuChanged(int var1);
    }

    public static class ViewHolder {
        public AppCompatImageView imgDone;
        public TextView item;
        public RelativeLayout rlOut;
    }

}

