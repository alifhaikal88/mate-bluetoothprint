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
 *  android.widget.RelativeLayout
 *  androidx.appcompat.widget.AppCompatImageView
 *  androidx.cardview.widget.CardView
 *  androidx.recyclerview.widget.RecyclerView
 *  androidx.recyclerview.widget.RecyclerView$Adapter
 *  androidx.recyclerview.widget.RecyclerView$ViewHolder
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 */
package mate.bluetoothprint.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import mate.bluetoothprint.imageprocessing.Bucket;
import mate.bluetoothprint.imageprocessing.ImageSelect;
import mate.bluetoothprint.imageprocessing.imageloader.ImageLoader;

public class ImagesAdapter
extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    Activity activity;
    Context context;
    private final ImageLoader imageLoader;
    private final ImageSelect imageSelect;
    ArrayList<Bucket> list;

    public ImagesAdapter(Context context, Activity activity, ArrayList<Bucket> arrayList, ImageSelect imageSelect) {
        this.context = context;
        this.activity = activity;
        this.list = arrayList;
        this.imageLoader = new ImageLoader((Context)activity);
        this.imageSelect = imageSelect;
    }

    public int getItemCount() {
        return this.list.size();
    }

    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int n) {
        if (viewHolder instanceof ItemViewHolder) {
            final Bucket bucket = (Bucket)this.list.get(n);
            String string2 = bucket.getPath();
            boolean bl = bucket.getSelected();
            ItemViewHolder itemViewHolder = (ItemViewHolder)viewHolder;
            this.imageLoader.DisplayImage(string2, itemViewHolder.imgView);
            if (bl) {
                itemViewHolder.imgMark.setVisibility(0);
            } else {
                itemViewHolder.imgMark.setVisibility(8);
            }
            itemViewHolder.rloutParent.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    if (ImagesAdapter.this.imageSelect != null) {
                        long l = bucket.getId();
                        String string2 = bucket.getName();
                        String string3 = bucket.getPath();
                        ImagesAdapter.this.imageSelect.imageSelected(l, string2, string3);
                    }
                }
            });
        }
    }

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int n) {
        return new ItemViewHolder(LayoutInflater.from((Context)viewGroup.getContext()).inflate(2131558514, viewGroup, false));
    }

    public void setFilteredList(ArrayList<Bucket> arrayList) {
        this.list = arrayList;
        this.notifyDataSetChanged();
    }

    public void updateItem(ArrayList<Bucket> arrayList, int n) {
        this.list = arrayList;
        this.notifyItemChanged(n);
    }

    private static class ItemViewHolder
    extends RecyclerView.ViewHolder {
        private CardView cdvPictures;
        private AppCompatImageView imgMark;
        private ImageView imgView;
        private RelativeLayout rloutParent;

        private ItemViewHolder(View view) {
            super(view);
            this.cdvPictures = (CardView)view.findViewById(2131362046);
            this.imgView = (ImageView)view.findViewById(2131362320);
            this.imgMark = (AppCompatImageView)view.findViewById(2131362294);
            this.rloutParent = (RelativeLayout)view.findViewById(2131362662);
        }
    }

}

