/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Dialog
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.preference.PreferenceManager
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
 *  mate.bluetoothprint.interfaces.LanguageChange
 *  mate.bluetoothprint.model.LanguageFields
 */
package mate.bluetoothprint.adapters;

import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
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
import mate.bluetoothprint.interfaces.LanguageChange;
import mate.bluetoothprint.model.LanguageFields;

public class LanguageSelectAdapter
extends ArrayAdapter<LanguageFields>
implements Filterable {
    private static SharedPreferences pref;
    Context context;
    Dialog dialog;
    ArrayList<LanguageFields> filteredList;
    boolean firstTimeShowing = false;
    LanguageChange languageChangeListener;
    String languageCode = "en";
    ArrayList<LanguageFields> list;
    private ItemFilter mFilter = new ItemFilter();
    private LayoutInflater mInflater = null;

    public LanguageSelectAdapter(Context context, LanguageChange languageChange, ArrayList<LanguageFields> arrayList, Dialog dialog, boolean bl) {
        SharedPreferences sharedPreferences;
        super(context, 0, arrayList);
        this.mInflater = LayoutInflater.from((Context)context);
        this.context = context;
        this.languageChangeListener = languageChange;
        this.list = arrayList;
        this.filteredList = arrayList;
        this.dialog = dialog;
        this.firstTimeShowing = bl;
        pref = sharedPreferences = PreferenceManager.getDefaultSharedPreferences((Context)context);
        this.languageCode = sharedPreferences.getString("languagecode", "en");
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
        viewHolder.item.setText((CharSequence)((LanguageFields)this.filteredList.get((int)n2)).name);
        if (((LanguageFields)this.filteredList.get((int)n2)).code.equals((Object)this.languageCode)) {
            viewHolder.imgDone.setVisibility(0);
        } else {
            viewHolder.imgDone.setVisibility(4);
        }
        viewHolder.rlOut.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                if (LanguageSelectAdapter.this.dialog != null && LanguageSelectAdapter.this.dialog.isShowing()) {
                    LanguageSelectAdapter.this.dialog.dismiss();
                }
                pref.edit().putString("languagecode", ((LanguageFields)LanguageSelectAdapter.this.filteredList.get((int)n2)).code).apply();
                LanguageSelectAdapter.this.languageChangeListener.languageChanged(LanguageSelectAdapter.this.firstTimeShowing);
            }
        });
        return view2;
    }

    private class ItemFilter
    extends Filter {
        private ItemFilter() {
        }

        protected Filter.FilterResults performFiltering(CharSequence charSequence) {
            String string2 = charSequence.toString().toLowerCase();
            Filter.FilterResults filterResults = new Filter.FilterResults();
            ArrayList arrayList = (ArrayList)LanguageSelectAdapter.this.list.clone();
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
            LanguageSelectAdapter.this.filteredList = (ArrayList)filterResults.values;
            LanguageSelectAdapter.this.notifyDataSetChanged();
        }
    }

    public static class ViewHolder {
        public AppCompatImageView imgDone;
        public TextView item;
        public RelativeLayout rlOut;
    }

}

