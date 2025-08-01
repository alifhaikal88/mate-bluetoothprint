/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Typeface
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.ViewGroup
 *  android.widget.ArrayAdapter
 *  android.widget.TextView
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package mate.bluetoothprint.adapters;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class GridFontItemsAdapter
extends ArrayAdapter<String> {
    Context con;
    ArrayList<String> myItems = null;

    public GridFontItemsAdapter(Context context, int n, ArrayList<String> arrayList) {
        super(context, n, arrayList);
        this.con = context;
        this.myItems = arrayList;
    }

    public View getView(int n, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from((Context)this.getContext()).inflate(2131558509, null);
        }
        TextView textView = (TextView)view.findViewById(2131362517);
        textView.setText((CharSequence)"Abc");
        String string2 = (String)this.myItems.get(n);
        File file = new File(this.con.getExternalFilesDir("Fonts"), string2);
        if (!string2.equals((Object)"default") && file.exists()) {
            textView.setTypeface(Typeface.createFromFile((String)file.getAbsolutePath()));
        }
        return view;
    }
}

