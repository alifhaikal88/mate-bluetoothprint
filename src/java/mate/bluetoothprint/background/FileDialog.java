/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Dialog
 *  android.content.Context
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.os.Environment
 *  android.text.Html
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.Window
 *  android.widget.RelativeLayout
 *  android.widget.TextView
 *  androidx.appcompat.widget.AppCompatImageView
 *  androidx.recyclerview.widget.LinearLayoutManager
 *  androidx.recyclerview.widget.RecyclerView
 *  androidx.recyclerview.widget.RecyclerView$Adapter
 *  androidx.recyclerview.widget.RecyclerView$LayoutManager
 *  androidx.recyclerview.widget.RecyclerView$ViewHolder
 *  java.io.File
 *  java.io.FilenameFilter
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  mate.bluetoothprint.background.FileDialog$FileSelectedListener
 *  mate.bluetoothprint.background.ListenerList
 *  mate.bluetoothprint.background.ListenerList$FireHandler
 *  mate.bluetoothprint.model.FilesListing
 */
package mate.bluetoothprint.background;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import mate.bluetoothprint.background.FileDialog;
import mate.bluetoothprint.background.ListenerList;
import mate.bluetoothprint.model.FilesListing;

public class FileDialog {
    private static final String PARENT_DIR = "..";
    private final String TAG = this.getClass().getName();
    private final Activity activity;
    private File currentPath;
    private ListenerList<DirectorySelectedListener> dirListenerList = new ListenerList();
    private String fileEndsWith;
    private ArrayList<FilesListing> fileList;
    private ListenerList<FileSelectedListener> fileListenerList = new ListenerList();
    private int fileType = 0;
    private Dialog myDialog;
    private boolean selectDirectoryOption;

    public FileDialog(Activity activity, File file, int n2) {
        this.activity = activity;
        this.fileType = n2;
        if (!file.exists()) {
            file = Environment.getExternalStorageDirectory();
        }
        this.loadFileList(file);
    }

    private void fireDirectorySelectedEvent(final File file) {
        this.dirListenerList.fireEvent((ListenerList.FireHandler)new ListenerList.FireHandler<DirectorySelectedListener>(){

            public void fireEvent(DirectorySelectedListener directorySelectedListener) {
                directorySelectedListener.directorySelected(file);
            }
        });
    }

    private void fireFileSelectedEvent(final File file) {
        this.fileListenerList.fireEvent((ListenerList.FireHandler)new ListenerList.FireHandler<FileSelectedListener>(){

            public void fireEvent(FileSelectedListener fileSelectedListener) {
                fileSelectedListener.fileSelected(file);
            }
        });
    }

    private File getChosenFile(String string2) {
        if (string2.equals((Object)PARENT_DIR)) {
            return this.currentPath.getParentFile();
        }
        return new File(this.currentPath, string2);
    }

    private void loadFileList(File file) {
        this.currentPath = file;
        final ArrayList arrayList = new ArrayList();
        if (file.exists()) {
            if (file.getParentFile() != null) {
                arrayList.add((Object)new FilesListing(true, PARENT_DIR));
            }
            file.list(new FilenameFilter(){

                public boolean accept(File file, String string2) {
                    boolean bl;
                    block15 : {
                        block14 : {
                            boolean bl2;
                            File file2 = new File(file, string2);
                            if (!file2.canRead()) {
                                return false;
                            }
                            if (FileDialog.this.selectDirectoryOption) {
                                boolean bl3 = file2.isDirectory();
                                if (bl3) {
                                    arrayList.add((Object)new FilesListing(true, string2));
                                }
                                return bl3;
                            }
                            String string3 = string2.contains((CharSequence)".") ? string2.substring(string2.lastIndexOf(".")) : "";
                            if (string3.trim().length() == 0) {
                                bl2 = true;
                            } else {
                                if (FileDialog.this.fileType == 3 && !string3.equals((Object)".pdf") && !string3.equals((Object)".PDF")) {
                                    return false;
                                }
                                if (FileDialog.this.fileType == 2 && !string3.equals((Object)".txt") && !string3.equals((Object)".TXT")) {
                                    return false;
                                }
                                if (FileDialog.this.fileType == 4 && !string3.equals((Object)".csv") && !string3.equals((Object)".CSV")) {
                                    return false;
                                }
                                if (FileDialog.this.fileType == 6 && !string3.equals((Object)".db") && !string3.equals((Object)".DB")) {
                                    return false;
                                }
                                if (!(FileDialog.this.fileType != 5 || string3.equals((Object)".ttf") || string3.equals((Object)".TTF") || string3.equals((Object)".otf") || string3.equals((Object)".OTF"))) {
                                    return false;
                                }
                                if (!(FileDialog.this.fileType != 1 || string3.equals((Object)".png") || string3.equals((Object)".PNG") || string3.equals((Object)".jpg") || string3.equals((Object)".JPG") || string3.equals((Object)".jpeg") || string3.equals((Object)".JPEG") || string3.equals((Object)".bmp") || string3.equals((Object)".BMP"))) {
                                    return false;
                                }
                                bl2 = false;
                            }
                            boolean bl4 = FileDialog.this.fileEndsWith != null ? string2.toLowerCase().endsWith(FileDialog.this.fileEndsWith) : true;
                            arrayList.add((Object)new FilesListing(bl2, string2));
                            if (bl4) break block14;
                            boolean bl5 = file2.isDirectory();
                            bl = false;
                            if (!bl5) break block15;
                        }
                        bl = true;
                    }
                    return bl;
                }
            });
        }
        this.fileList = arrayList;
    }

    public void addDirectoryListener(DirectorySelectedListener directorySelectedListener) {
        this.dirListenerList.add((Object)directorySelectedListener);
    }

    public void addFileListener(FileSelectedListener fileSelectedListener) {
        this.fileListenerList.add((Object)fileSelectedListener);
    }

    public Dialog createFileDialog() {
        Dialog dialog = new Dialog((Context)this.activity);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558520);
        dialog.setCancelable(true);
        dialog.show();
        this.myDialog = dialog;
        TextView textView = (TextView)dialog.findViewById(2131363213);
        RecyclerView recyclerView = (RecyclerView)dialog.findViewById(2131362779);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("<b>");
        stringBuilder.append(this.currentPath.getPath());
        stringBuilder.append("</b>");
        textView.setText((CharSequence)Html.fromHtml((String)stringBuilder.toString()));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager((Context)this.activity);
        recyclerView.setAdapter((RecyclerView.Adapter)new FilesListingAdapter(this.activity, this.fileList));
        recyclerView.setLayoutManager((RecyclerView.LayoutManager)linearLayoutManager);
        return this.myDialog;
    }

    public void removeDirectoryListener(DirectorySelectedListener directorySelectedListener) {
        this.dirListenerList.remove((Object)directorySelectedListener);
    }

    public void removeFileListener(FileSelectedListener fileSelectedListener) {
        this.fileListenerList.remove((Object)fileSelectedListener);
    }

    public void setFileEndsWith(String string2) {
        if (string2 != null) {
            string2 = string2.toLowerCase();
        }
        this.fileEndsWith = string2;
    }

    public void setSelectDirectoryOption(boolean bl) {
        this.selectDirectoryOption = bl;
    }

    public void showDialog() {
        this.createFileDialog().show();
    }

    public static interface DirectorySelectedListener {
        public void directorySelected(File var1);
    }

    private class FilesListingAdapter
    extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        Activity activity;
        ArrayList<FilesListing> items = new ArrayList();

        public FilesListingAdapter(Activity activity, ArrayList<FilesListing> arrayList) {
            this.items = arrayList;
            this.activity = activity;
        }

        public int getItemCount() {
            return this.items.size();
        }

        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int n2) {
            ViewHolder viewHolder2 = (ViewHolder)viewHolder;
            final String string2 = ((FilesListing)this.items.get((int)n2)).name;
            viewHolder2.item.setText((CharSequence)string2);
            final boolean bl = ((FilesListing)this.items.get((int)n2)).isDirectory;
            if (bl) {
                viewHolder2.imgFolder.setVisibility(0);
            } else {
                viewHolder2.imgFolder.setVisibility(8);
            }
            viewHolder2.rl_parent.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    FileDialog.this.myDialog.cancel();
                    FileDialog.this.myDialog.dismiss();
                    File file = FileDialog.this.getChosenFile(string2);
                    if (bl) {
                        FileDialog.this.loadFileList(file);
                        FileDialog.this.showDialog();
                        return;
                    }
                    FileDialog.this.fireFileSelectedEvent(file);
                }
            });
        }

        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int n2) {
            return new ViewHolder(LayoutInflater.from((Context)viewGroup.getContext()).inflate(2131558623, viewGroup, false));
        }

        public class ViewHolder
        extends RecyclerView.ViewHolder {
            public AppCompatImageView imgFolder;
            public TextView item;
            public RelativeLayout rl_parent;

            public ViewHolder(View view) {
                super(view);
                this.item = (TextView)view.findViewById(2131362413);
                this.imgFolder = (AppCompatImageView)view.findViewById(2131362363);
                this.rl_parent = (RelativeLayout)view.findViewById(2131362930);
            }
        }

    }

}

