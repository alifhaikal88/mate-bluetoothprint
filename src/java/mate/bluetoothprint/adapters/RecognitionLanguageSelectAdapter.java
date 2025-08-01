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
 *  android.widget.ImageView
 *  android.widget.RelativeLayout
 *  android.widget.TextView
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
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
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import mate.bluetoothprint.interfaces.RecycleViewEntries;
import mate.bluetoothprint.model.LanguageFields;

public class RecognitionLanguageSelectAdapter
extends ArrayAdapter<LanguageFields>
implements Filterable {
    private static SharedPreferences pref;
    Context context;
    ArrayList<LanguageFields> filteredList;
    RecycleViewEntries languageChangeListener;
    ArrayList<LanguageFields> list;
    private ItemFilter mFilter = new ItemFilter();
    private LayoutInflater mInflater = null;
    Dialog myDialog;
    String reclanguageCode = "en_001";

    public RecognitionLanguageSelectAdapter(Context context, RecycleViewEntries recycleViewEntries, ArrayList<LanguageFields> arrayList, Dialog dialog) {
        super(context, 0, arrayList);
        this.mInflater = LayoutInflater.from((Context)context);
        this.context = context;
        this.languageChangeListener = recycleViewEntries;
        this.list = arrayList;
        this.filteredList = arrayList;
        this.myDialog = dialog;
        pref = PreferenceManager.getDefaultSharedPreferences((Context)context);
        this.reclanguageCode = pref.getString("reclanguagecode", "en_001");
    }

    public int getCount() {
        return this.filteredList.size();
    }

    public Filter getFilter() {
        return this.mFilter;
    }

    public View getView(final int n, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        View view2;
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = this.mInflater.inflate(2131558571, null);
            viewHolder.item = (TextView)view2.findViewById(2131362330);
            viewHolder.imgDone = (ImageView)view2.findViewById(2131362278);
            viewHolder.rlOut = (RelativeLayout)view2.findViewById(2131362649);
            view2.setTag((Object)viewHolder);
        } else {
            ViewHolder viewHolder2 = (ViewHolder)view.getTag();
            view2 = view;
            viewHolder = viewHolder2;
        }
        viewHolder.item.setText((CharSequence)((LanguageFields)this.filteredList.get((int)n)).name);
        if (((LanguageFields)this.filteredList.get((int)n)).code.equals((Object)this.reclanguageCode)) {
            viewHolder.imgDone.setVisibility(0);
        } else {
            viewHolder.imgDone.setVisibility(4);
        }
        viewHolder.rlOut.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                pref.edit().putString("reclanguagecode", ((LanguageFields)RecognitionLanguageSelectAdapter.this.filteredList.get((int)n)).code).apply();
                RecognitionLanguageSelectAdapter.this.languageChangeListener.recognitionLanguageChanged(((LanguageFields)RecognitionLanguageSelectAdapter.this.filteredList.get((int)n)).code, ((LanguageFields)RecognitionLanguageSelectAdapter.this.filteredList.get((int)n)).name);
                if (RecognitionLanguageSelectAdapter.this.myDialog != null) {
                    RecognitionLanguageSelectAdapter.this.myDialog.dismiss();
                }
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
            ArrayList arrayList = (ArrayList)RecognitionLanguageSelectAdapter.this.list.clone();
            int n = arrayList.size();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < n; ++i) {
                if (!((LanguageFields)arrayList.get((int)i)).name.toLowerCase().contains((CharSequence)string2)) continue;
                arrayList2.add((Object)new LanguageFields(((LanguageFields)arrayList.get((int)i)).code, ((LanguageFields)arrayList.get((int)i)).name));
            }
            filterResults.values = arrayList2;
            filterResults.count = arrayList2.size();
            return filterResults;
        }

        protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            RecognitionLanguageSelectAdapter.this.filteredList = (ArrayList)filterResults.values;
            RecognitionLanguageSelectAdapter.this.notifyDataSetChanged();
        }
    }

    public static class ViewHolder {
        public ImageView imgDone;
        public TextView item;
        public RelativeLayout rlOut;
    }

}

