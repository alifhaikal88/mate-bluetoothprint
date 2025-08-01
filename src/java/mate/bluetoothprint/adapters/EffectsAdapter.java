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
 *  mate.bluetoothprint.model.Effects
 *  mate.bluetoothprint.model.LanguageFields
 */
package mate.bluetoothprint.adapters;

import android.content.Context;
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
import mate.bluetoothprint.model.Effects;
import mate.bluetoothprint.model.LanguageFields;

public class EffectsAdapter
extends ArrayAdapter<LanguageFields>
implements Filterable {
    Context context;
    ArrayList<Effects> filteredList;
    ArrayList<Effects> list;
    private ItemFilter mFilter = new ItemFilter();
    private LayoutInflater mInflater = null;
    private OnEffectsListener onEffectsListener;
    int selectedEffect = 0;

    public EffectsAdapter(Context context, ArrayList<Effects> arrayList, int n2) {
        super(context, 0);
        this.mInflater = LayoutInflater.from((Context)context);
        this.context = context;
        this.list = arrayList;
        this.filteredList = arrayList;
        this.selectedEffect = n2;
    }

    public int getCount() {
        return this.filteredList.size();
    }

    public Filter getFilter() {
        return this.mFilter;
    }

    public View getView(final int n2, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        View view2;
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
        viewHolder.item.setText((CharSequence)((Effects)this.filteredList.get((int)n2)).name);
        if (((Effects)this.filteredList.get((int)n2)).type == this.selectedEffect) {
            viewHolder.imgDone.setVisibility(0);
        } else {
            viewHolder.imgDone.setVisibility(4);
        }
        viewHolder.rlOut.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                if (EffectsAdapter.this.onEffectsListener != null) {
                    EffectsAdapter.this.onEffectsListener.onEffectSelected(((Effects)EffectsAdapter.this.filteredList.get((int)n2)).type);
                }
            }
        });
        return view2;
    }

    public void setOnEffectsListener(OnEffectsListener onEffectsListener) {
        this.onEffectsListener = onEffectsListener;
    }

    private class ItemFilter
    extends Filter {
        private ItemFilter() {
        }

        protected Filter.FilterResults performFiltering(CharSequence charSequence) {
            String string2 = charSequence.toString().toLowerCase();
            Filter.FilterResults filterResults = new Filter.FilterResults();
            ArrayList arrayList = (ArrayList)EffectsAdapter.this.list.clone();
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
            EffectsAdapter.this.filteredList = (ArrayList)filterResults.values;
            EffectsAdapter.this.notifyDataSetChanged();
        }
    }

    public static interface OnEffectsListener {
        public void onEffectSelected(int var1);
    }

    public static class ViewHolder {
        public AppCompatImageView imgDone;
        public TextView item;
        public RelativeLayout rlOut;
    }

}

