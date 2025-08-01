/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.ViewGroup
 *  android.widget.ArrayAdapter
 *  android.widget.TextView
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
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

public class MenuItemsAdapter
extends ArrayAdapter<String> {
    Context context;
    ArrayList<String> users = new ArrayList();

    public MenuItemsAdapter(Context context, ArrayList<String> arrayList) {
        super(context, 0, arrayList);
        this.context = context;
        this.users = arrayList;
    }

    public View getView(int n, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from((Context)this.getContext()).inflate(2131558569, viewGroup, false);
        }
        ((TextView)view.findViewById(2131362330)).setText((CharSequence)this.getItem(n));
        return view;
    }
}

