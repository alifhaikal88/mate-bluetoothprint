/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.RelativeLayout
 *  androidx.recyclerview.widget.RecyclerView
 *  androidx.recyclerview.widget.RecyclerView$Adapter
 *  androidx.recyclerview.widget.RecyclerView$ViewHolder
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  mate.bluetoothprint.imageprocessing.Bucket
 *  mate.bluetoothprint.imageprocessing.ImageSelect
 *  mate.bluetoothprint.imageprocessing.imageloader.ImageLoader
 */
package mate.bluetoothprint.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import mate.bluetoothprint.imageprocessing.Bucket;
import mate.bluetoothprint.imageprocessing.ImageSelect;
import mate.bluetoothprint.imageprocessing.imageloader.ImageLoader;

public class ImagesAddedAdapter
extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    Activity activity;
    Context context;
    private final ImageLoader imageLoader;
    private final ImageSelect imageSelect;
    ArrayList<Bucket> list;
    private int selectionType;

    public ImagesAddedAdapter(Context context, Activity activity, ArrayList<Bucket> arrayList, int n2, ImageSelect imageSelect) {
        this.imageLoader = new ImageLoader((Context)activity);
        this.context = context;
        this.activity = activity;
        this.imageSelect = imageSelect;
        this.selectionType = n2;
        this.list = arrayList;
    }

    public int getItemCount() {
        return this.list.size();
    }

    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int n2) {
        if (viewHolder instanceof ItemViewHolder) {
            final Bucket bucket = (Bucket)this.list.get(n2);
            String string2 = bucket.getPath();
            ItemViewHolder itemViewHolder = (ItemViewHolder)viewHolder;
            this.imageLoader.DisplayImage(string2, itemViewHolder.imgView);
            if (this.selectionType != 0) {
                itemViewHolder.lloutRemove.setVisibility(0);
            }
            itemViewHolder.rloutParent.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    if (ImagesAddedAdapter.this.imageSelect != null) {
                        long l2 = bucket.getId();
                        String string2 = bucket.getName();
                        String string3 = bucket.getPath();
                        ImagesAddedAdapter.this.imageSelect.imageSelected(l2, string2, string3);
                    }
                }
            });
        }
    }

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int n2) {
        return new ItemViewHolder(LayoutInflater.from((Context)viewGroup.getContext()).inflate(2131558455, viewGroup, false));
    }

    public void setUpdatedList(ArrayList<Bucket> arrayList) {
        this.list = arrayList;
        this.notifyDataSetChanged();
    }

    private class ItemViewHolder
    extends RecyclerView.ViewHolder {
        private ImageView imgView;
        private LinearLayout lloutRemove;
        private RelativeLayout rloutParent;

        private ItemViewHolder(View view) {
            super(view);
            this.imgView = (ImageView)view.findViewById(2131362402);
            this.rloutParent = (RelativeLayout)view.findViewById(2131362945);
            this.lloutRemove = (LinearLayout)view.findViewById(2131362468);
        }
    }

}

