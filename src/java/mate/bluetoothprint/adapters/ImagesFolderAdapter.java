/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.BitmapFactory
 *  android.graphics.BitmapFactory$Options
 *  android.text.Html
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.widget.ImageView
 *  android.widget.RelativeLayout
 *  android.widget.TextView
 *  androidx.recyclerview.widget.RecyclerView
 *  androidx.recyclerview.widget.RecyclerView$Adapter
 *  androidx.recyclerview.widget.RecyclerView$ViewHolder
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.FileNotFoundException
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 */
package mate.bluetoothprint.adapters;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import mate.bluetoothprint.imageprocessing.Bucket;
import mate.bluetoothprint.imageprocessing.ImageSelect;
import mate.bluetoothprint.imageprocessing.imageloader.ImageLoader;

public class ImagesFolderAdapter
extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    Activity activity;
    Context context;
    private final ImageLoader imageLoader;
    private final ImageSelect imageSelect;
    ArrayList<Bucket> list;

    public ImagesFolderAdapter(Context context, Activity activity, ArrayList<Bucket> arrayList, ImageSelect imageSelect) {
        this.imageLoader = new ImageLoader((Context)activity);
        this.context = context;
        this.activity = activity;
        this.imageSelect = imageSelect;
        this.list = arrayList;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Bitmap decodeFile(File file) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            int n = 1;
            options.inJustDecodeBounds = n;
            FileInputStream fileInputStream = new FileInputStream(file);
            BitmapFactory.decodeStream((InputStream)fileInputStream, null, (BitmapFactory.Options)options);
            fileInputStream.close();
            int n2 = options.outWidth;
            int n3 = options.outHeight;
            while (n2 / 2 >= 100 && n3 / 2 >= 100) {
                n2 /= 2;
                n3 /= 2;
                n *= 2;
            }
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = n;
            FileInputStream fileInputStream2 = new FileInputStream(file);
            Bitmap bitmap = BitmapFactory.decodeStream((InputStream)fileInputStream2, null, (BitmapFactory.Options)options2);
            fileInputStream2.close();
            return bitmap;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return null;
        }
        catch (FileNotFoundException fileNotFoundException) {}
        return null;
    }

    public int getItemCount() {
        return this.list.size();
    }

    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int n) {
        if (viewHolder instanceof ItemViewHolder) {
            final Bucket bucket = (Bucket)this.list.get(n);
            final String string2 = bucket.getBucket();
            final String string3 = bucket.getPath();
            final ItemViewHolder itemViewHolder = (ItemViewHolder)viewHolder;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("<small><b>");
            stringBuilder.append(string2);
            stringBuilder.append("</b></small></font>");
            String string4 = stringBuilder.toString();
            itemViewHolder.txtImageTitle.setText((CharSequence)Html.fromHtml((String)string4));
            itemViewHolder.imgView.post(new Runnable(){

                public void run() {
                    itemViewHolder.imgView.setImageBitmap(ImagesFolderAdapter.this.decodeFile(new File(string3)));
                }
            });
            itemViewHolder.rloutParent.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    if (ImagesFolderAdapter.this.imageSelect != null) {
                        String string22 = bucket.getBucketId();
                        ImagesFolderAdapter.this.imageSelect.folderSelected(string22, string2);
                    }
                }
            });
        }
    }

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int n) {
        return new ItemViewHolder(LayoutInflater.from((Context)viewGroup.getContext()).inflate(2131558507, viewGroup, false));
    }

    private class ItemViewHolder
    extends RecyclerView.ViewHolder {
        private ImageView imgView;
        private RelativeLayout rloutParent;
        private TextView txtImageTitle;

        private ItemViewHolder(View view) {
            super(view);
            this.imgView = (ImageView)view.findViewById(2131362320);
            this.txtImageTitle = (TextView)view.findViewById(2131362844);
            this.rloutParent = (RelativeLayout)view.findViewById(2131362662);
        }
    }

}

