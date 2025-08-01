/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.widget.ArrayAdapter
 *  android.widget.Filter
 *  android.widget.Filter$FilterResults
 *  android.widget.Filterable
 *  android.widget.RelativeLayout
 *  android.widget.TextView
 *  androidx.appcompat.widget.AppCompatImageView
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 *  mate.bluetoothprint.model.LanguageFields
 */
package mate.bluetoothprint.adapters;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import java.util.ArrayList;
import java.util.List;
import mate.bluetoothprint.model.LanguageFields;
import mate.bluetoothprint.model.Templates;

public class SharedTemplatesAdapter
extends ArrayAdapter<Templates>
implements Filterable {
    private static SharedPreferences pref;
    Context context;
    ArrayList<Templates> filteredList;
    ArrayList<Templates> list;
    MyListener listener;
    private ItemFilter mFilter = new ItemFilter();
    private LayoutInflater mInflater = null;
    int selectedTemplate = -1;

    public SharedTemplatesAdapter(Context context, ArrayList<Templates> arrayList, int n2) {
        super(context, 0, arrayList);
        this.mInflater = LayoutInflater.from((Context)context);
        this.context = context;
        this.list = arrayList;
        this.filteredList = arrayList;
        this.selectedTemplate = n2;
    }

    public int getCount() {
        return this.filteredList.size();
    }

    public Filter getFilter() {
        return this.mFilter;
    }

    public View getView(int n2, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        View view2;
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = this.mInflater.inflate(2131558688, null);
            viewHolder.item = (TextView)view2.findViewById(2131362413);
            viewHolder.imgEdit = (AppCompatImageView)view2.findViewById(2131362357);
            viewHolder.imgDone = (AppCompatImageView)view2.findViewById(2131362356);
            viewHolder.rlOut = (RelativeLayout)view2.findViewById(2131362925);
            view2.setTag((Object)viewHolder);
        } else {
            ViewHolder viewHolder2 = (ViewHolder)view.getTag();
            view2 = view;
            viewHolder = viewHolder2;
        }
        final String string2 = ((Templates)this.filteredList.get((int)n2)).name;
        viewHolder.item.setText((CharSequence)string2);
        final int n3 = ((Templates)this.filteredList.get((int)n2)).id;
        if (n3 == -1) {
            viewHolder.imgEdit.setVisibility(4);
        } else {
            viewHolder.imgEdit.setVisibility(0);
        }
        if (n3 == this.selectedTemplate) {
            viewHolder.imgDone.setVisibility(0);
        } else {
            viewHolder.imgDone.setVisibility(4);
        }
        viewHolder.imgEdit.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                if (SharedTemplatesAdapter.this.listener != null) {
                    SharedTemplatesAdapter.this.listener.onEditTemplate(n3, string2);
                }
            }
        });
        viewHolder.rlOut.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                if (SharedTemplatesAdapter.this.listener != null) {
                    SharedTemplatesAdapter.this.listener.onSelectTemplate(n3, string2);
                }
            }
        });
        return view2;
    }

    public void setListener(MyListener myListener) {
        this.listener = myListener;
    }

    private class ItemFilter
    extends Filter {
        private ItemFilter() {
        }

        protected Filter.FilterResults performFiltering(CharSequence charSequence) {
            String string2 = charSequence.toString().toLowerCase();
            Filter.FilterResults filterResults = new Filter.FilterResults();
            ArrayList arrayList = (ArrayList)SharedTemplatesAdapter.this.list.clone();
            int n2 = arrayList.size();
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!((LanguageFields)arrayList.get((int)i2)).name.toLowerCase().contains((CharSequence)string2)) continue;
                arrayList2.add((Object)new LanguageFields(((LanguageFields)arrayList.get((int)i2)).code, ((LanguageFields)arrayList.get((int)i2)).name));
            }
            filterResults.values = arrayList2;
            filterResults.count = arrayList2.size();
            return filterResults;
        }

        protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            SharedTemplatesAdapter.this.filteredList = (ArrayList)filterResults.values;
            SharedTemplatesAdapter.this.notifyDataSetChanged();
        }
    }

    public static interface MyListener {
        public void onEditTemplate(int var1, String var2);

        public void onSelectTemplate(int var1, String var2);
    }

    public static class ViewHolder {
        public AppCompatImageView imgDone;
        public AppCompatImageView imgEdit;
        public TextView item;
        public RelativeLayout rlOut;
    }

}

