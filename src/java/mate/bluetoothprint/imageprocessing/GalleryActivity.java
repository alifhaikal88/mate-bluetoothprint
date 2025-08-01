/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Dialog
 *  android.content.ContentResolver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.database.Cursor
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.os.Handler
 *  android.preference.PreferenceManager
 *  android.provider.MediaStore
 *  android.provider.MediaStore$Images
 *  android.provider.MediaStore$Images$Media
 *  android.text.Html
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.Window
 *  android.widget.Button
 *  android.widget.LinearLayout
 *  android.widget.ListAdapter
 *  android.widget.ListView
 *  android.widget.TextView
 *  android.widget.Toast
 *  androidx.appcompat.content.res.AppCompatResources
 *  androidx.appcompat.widget.AppCompatImageView
 *  androidx.core.app.ActivityCompat
 *  androidx.recyclerview.widget.DividerItemDecoration
 *  androidx.recyclerview.widget.GridLayoutManager
 *  androidx.recyclerview.widget.LinearLayoutManager
 *  androidx.recyclerview.widget.RecyclerView
 *  androidx.recyclerview.widget.RecyclerView$Adapter
 *  androidx.recyclerview.widget.RecyclerView$ItemDecoration
 *  androidx.recyclerview.widget.RecyclerView$LayoutManager
 *  com.safedk.android.utils.Logger
 *  java.io.BufferedInputStream
 *  java.io.BufferedOutputStream
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.FileOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.text.SimpleDateFormat
 *  java.util.ArrayList
 *  java.util.Date
 *  mate.bluetoothprint.adapters.ImagesAdapter
 *  mate.bluetoothprint.adapters.ImagesFolderAdapter
 *  mate.bluetoothprint.adapters.SortingAdapter
 *  mate.bluetoothprint.helpers.MyHelper
 *  mate.bluetoothprint.imageprocessing.ImageSelectActivity
 */
package mate.bluetoothprint.imageprocessing;

import android.app.Activity;
import android.app.Dialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.provider.MediaStore;
import android.text.Html;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.safedk.android.utils.Logger;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import mate.bluetoothprint.adapters.ImagesAdapter;
import mate.bluetoothprint.adapters.ImagesAddedAdapter;
import mate.bluetoothprint.adapters.ImagesFolderAdapter;
import mate.bluetoothprint.adapters.SortingAdapter;
import mate.bluetoothprint.helpers.MyHelper;
import mate.bluetoothprint.imageprocessing.Bucket;
import mate.bluetoothprint.imageprocessing.ImageSelect;
import mate.bluetoothprint.imageprocessing.ImageSelectActivity;

public class GalleryActivity
extends Activity
implements ImageSelect {
    private static SharedPreferences pref;
    String TAG = "GLACT";
    boolean activityRunning = false;
    private ArrayList<Bucket> addedImagesBucket;
    String allMedia = "All Media";
    String allMediaBucketId = "";
    String currentPhotoPath;
    private ArrayList<Bucket> folderBucket;
    private ImagesAdapter imagesAdapter;
    int imagesAdded = 0;
    private ImagesAddedAdapter imagesAddedAdapter;
    private ArrayList<Bucket> imagesBucket;
    RecyclerView listAddedImages;
    RecyclerView listFolders;
    long listId = -1L;
    RecyclerView listImages;
    LinearLayout lloutProceed;
    private ArrayList<Bucket> myLastFilteredList;
    Dialog progressBarDialog;
    private final String[] projection = new String[]{"_id", "_display_name", "_data", "bucket_display_name"};
    int requestCameraAccess = 1;
    int requestCaptureImageWithCamera = 2;
    int requestSelectImage = 0;
    int selectionType = 0;
    int sortingType = 0;
    private TextView spinnerSorting;
    private TextView txtCountDesc;

    /*
     * Exception decompiling
     */
    private void captureImageWithCamera() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl17.1 : ALOAD_2 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    private File createImageFile() throws IOException {
        String string2 = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("JPEG_");
        stringBuilder.append(string2);
        stringBuilder.append("_");
        String string3 = stringBuilder.toString();
        File file = this.getExternalFilesDir("Temp");
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(string3);
        stringBuilder2.append(".jpg");
        File file2 = new File(file, stringBuilder2.toString());
        this.currentPhotoPath = file2.getAbsolutePath();
        return file2;
    }

    private void createProgressDialog() {
        Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558534);
        dialog.setCancelable(false);
        this.progressBarDialog = dialog;
    }

    /*
     * Loose catch block
     * Enabled aggressive exception aggregation
     */
    public static String getDataColumn(Context context, Uri uri, String string2, String[] arrstring) {
        void var6_10;
        Cursor cursor;
        block8 : {
            Cursor cursor2;
            block6 : {
                String string3;
                block7 : {
                    String[] arrstring2 = new String[]{"_data"};
                    cursor = null;
                    cursor2 = context.getContentResolver().query(uri, arrstring2, string2, arrstring, null);
                    if (cursor2 == null) break block6;
                    try {
                        if (!cursor2.moveToFirst()) break block6;
                        string3 = cursor2.getString(cursor2.getColumnIndexOrThrow("_data"));
                        if (cursor2 == null) break block7;
                    }
                    catch (Throwable throwable) {
                        cursor = cursor2;
                        break block8;
                    }
                    cursor2.close();
                }
                return string3;
            }
            if (cursor2 != null) {
                cursor2.close();
            }
            return null;
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        if (cursor != null) {
            cursor.close();
        }
        throw var6_10;
    }

    /*
     * Loose catch block
     * Enabled aggressive exception aggregation
     */
    public static String getFilePath(Context context, Uri uri) {
        Cursor cursor;
        void var5_10;
        block11 : {
            block12 : {
                Cursor cursor2;
                block13 : {
                    block10 : {
                        block8 : {
                            String string2;
                            block9 : {
                                String[] arrstring = new String[]{"_display_name"};
                                cursor2 = context.getContentResolver().query(uri, arrstring, null, null, null);
                                if (cursor2 == null) break block8;
                                try {
                                    if (!cursor2.moveToFirst()) break block8;
                                    string2 = cursor2.getString(cursor2.getColumnIndexOrThrow("_display_name"));
                                    if (cursor2 == null) break block9;
                                }
                                catch (Exception exception) {
                                    break block10;
                                }
                                cursor2.close();
                            }
                            return string2;
                        }
                        if (cursor2 == null) break block12;
                        break block13;
                        catch (Throwable throwable) {
                            cursor = null;
                            break block11;
                        }
                        catch (Exception exception) {
                            cursor2 = null;
                        }
                    }
                    try {
                        void var3_7;
                        var3_7.printStackTrace();
                        if (cursor2 == null) break block12;
                    }
                    catch (Throwable throwable) {
                        cursor = cursor2;
                    }
                }
                cursor2.close();
            }
            return null;
        }
        if (cursor != null) {
            cursor.close();
        }
        throw var5_10;
    }

    public static boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals((Object)uri.getAuthority());
    }

    public static boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals((Object)uri.getAuthority());
    }

    public static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals((Object)uri.getAuthority());
    }

    /*
     * Exception decompiling
     */
    private static File makeSafeFile(String var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl15.1 : ACONST_NULL : trying to set 0 previously set to 1
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    private void requestRuntimePermission(Activity activity, String string2, int n2) {
        this.requestPermissions(new String[]{string2}, n2);
    }

    public static void safedk_GalleryActivity_startActivityForResult_08adacf685aaa64973931852de77cfae(GalleryActivity galleryActivity, Intent intent, int n2) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Lmate/bluetoothprint/imageprocessing/GalleryActivity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (intent == null) {
            return;
        }
        galleryActivity.startActivityForResult(intent, n2);
    }

    public static void safedk_GalleryActivity_startActivity_b2b964dc79c5bd686272af84531c9e6e(GalleryActivity galleryActivity, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Lmate/bluetoothprint/imageprocessing/GalleryActivity;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        galleryActivity.startActivity(intent);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static void savefile(Uri var0, String var1_1) {
        block19 : {
            block20 : {
                block18 : {
                    block17 : {
                        var2_2 = var0.getPath();
                        var3_3 = null;
                        var4_4 = new BufferedInputStream((InputStream)new FileInputStream(var2_2));
                        var5_5 = new BufferedOutputStream((OutputStream)new FileOutputStream(var1_1, false));
                        var10_6 = new byte[1024];
                        var4_4.read(var10_6);
                        do {
                            var5_5.write(var10_6);
                        } while ((var12_7 = var4_4.read(var10_6)) != -1);
                        try {
                            var4_4.close();
                            var5_5.close();
                            return;
                        }
                        catch (IOException var9_17) {}
                        catch (Throwable var7_8) {
                            break block17;
                        }
                        catch (IOException var6_13) {
                            break block18;
                        }
                        catch (Throwable var7_9) {
                            var5_5 = null;
                        }
                    }
                    var3_3 = var4_4;
                    break block19;
                    catch (IOException var6_14) {
                        var5_5 = null;
                    }
                }
                var3_3 = var4_4;
                break block20;
                catch (Throwable var7_11) {
                    var3_3 = null;
                    var5_5 = null;
                    break block19;
                }
                catch (IOException var6_16) {
                    var5_5 = null;
                }
            }
            var6_15.printStackTrace();
            if (var3_3 == null) ** GOTO lbl44
            var3_3.close();
lbl44: // 2 sources:
            if (var5_5 == null) return;
            var5_5.close();
            return;
            catch (Throwable var7_12) {
                // empty catch block
            }
        }
        if (var3_3 == null) ** GOTO lbl53
        try {
            var3_3.close();
lbl53: // 2 sources:
            if (var5_5 == null) throw var7_10;
            var5_5.close();
            throw var7_10;
        }
        catch (IOException var8_18) {}
        var9_17.printStackTrace();
        return;
        var8_18.printStackTrace();
        throw var7_10;
    }

    private void setImagesList(String string2, String string3) {
        if (this.imagesBucket.size() == 0) {
            this.listImages.setVisibility(8);
            return;
        }
        RecyclerView recyclerView = this.listImages;
        recyclerView.setVisibility(0);
        if (this.imagesAdapter == null) {
            this.imagesAdapter = new ImagesAdapter((Context)this, (Activity)this, this.imagesBucket, (ImageSelect)this);
            this.listImages.setLayoutManager((RecyclerView.LayoutManager)new GridLayoutManager((Context)this, 3));
            this.listImages.setHasFixedSize(true);
            this.listImages.setAdapter((RecyclerView.Adapter)this.imagesAdapter);
            this.myLastFilteredList = null;
            return;
        }
        if (string3.equals((Object)this.allMedia)) {
            this.imagesAdapter.setFilteredList(this.imagesBucket);
            this.listImages.setAdapter((RecyclerView.Adapter)this.imagesAdapter);
            this.myLastFilteredList = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.imagesBucket.size(); ++i2) {
            if (!((Bucket)this.imagesBucket.get(i2)).getBucketId().equals((Object)string2)) continue;
            Bucket bucket = new Bucket(((Bucket)this.imagesBucket.get(i2)).getId(), ((Bucket)this.imagesBucket.get(i2)).getName(), ((Bucket)this.imagesBucket.get(i2)).getBucketId(), ((Bucket)this.imagesBucket.get(i2)).getBucket(), ((Bucket)this.imagesBucket.get(i2)).getPath(), ((Bucket)this.imagesBucket.get(i2)).getSelected());
            arrayList.add((Object)bucket);
        }
        if (arrayList.size() == 0) {
            this.listImages.setVisibility(8);
            return;
        }
        this.imagesAdapter.setFilteredList(arrayList);
        this.listImages.setAdapter((RecyclerView.Adapter)this.imagesAdapter);
        this.myLastFilteredList = arrayList;
    }

    private void showProgressDialog() {
        Dialog dialog = this.progressBarDialog;
        if (dialog != null && this.activityRunning) {
            dialog.show();
            new Handler().postDelayed(new Runnable(){

                public void run() {
                    if (GalleryActivity.this.activityRunning && GalleryActivity.this.progressBarDialog.isShowing()) {
                        GalleryActivity.this.progressBarDialog.dismiss();
                    }
                }
            }, 5000L);
        }
    }

    private void sorting() {
        Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558626);
        ListView listView = (ListView)dialog.findViewById(2131362722);
        ((TextView)dialog.findViewById(2131363174)).setText((CharSequence)this.getString(2131821230));
        ArrayList arrayList = new ArrayList();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getString(2131820801));
        stringBuilder.append(" ");
        stringBuilder.append(this.getString(2131820699));
        arrayList.add((Object)stringBuilder.toString());
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(this.getString(2131820801));
        stringBuilder2.append(" ");
        stringBuilder2.append(this.getString(2131820809));
        arrayList.add((Object)stringBuilder2.toString());
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(this.getString(2131821065));
        stringBuilder3.append(" ");
        stringBuilder3.append(this.getString(2131820699));
        arrayList.add((Object)stringBuilder3.toString());
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(this.getString(2131821065));
        stringBuilder4.append(" ");
        stringBuilder4.append(this.getString(2131820809));
        arrayList.add((Object)stringBuilder4.toString());
        SortingAdapter sortingAdapter = new SortingAdapter((Context)this, (ImageSelect)this, arrayList, this.sortingType, dialog);
        listView.setAdapter((ListAdapter)sortingAdapter);
        dialog.show();
    }

    private void updateAddedItemsListing() {
        TextView textView = this.txtCountDesc;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.imagesAdded);
        stringBuilder.append("");
        textView.setText((CharSequence)stringBuilder.toString());
        if (this.addedImagesBucket.size() == 0) {
            this.listAddedImages.setVisibility(8);
            return;
        }
        this.listAddedImages.setVisibility(0);
        ImagesAddedAdapter imagesAddedAdapter = this.imagesAddedAdapter;
        if (imagesAddedAdapter == null) {
            ImagesAddedAdapter imagesAddedAdapter2;
            this.listAddedImages.setLayoutManager((RecyclerView.LayoutManager)new LinearLayoutManager((Context)this, 0, true));
            this.listAddedImages.setHasFixedSize(true);
            this.imagesAddedAdapter = imagesAddedAdapter2 = new ImagesAddedAdapter((Context)this, this, this.addedImagesBucket, this.selectionType, this);
        } else {
            imagesAddedAdapter.setUpdatedList(this.addedImagesBucket);
        }
        this.listAddedImages.setAdapter((RecyclerView.Adapter)this.imagesAddedAdapter);
    }

    /*
     * Enabled aggressive block sorting
     */
    private void updateListing() {
        this.imagesBucket.clear();
        this.folderBucket.clear();
        int n2 = this.sortingType;
        int n3 = 3;
        int n4 = 2;
        int n5 = 1;
        String string2 = n2 == n5 ? "date_added DESC" : (n2 == n4 ? "_display_name ASC" : (n2 == n3 ? "_display_name DESC" : "date_added ASC"));
        String string3 = string2;
        Cursor cursor = this.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, this.projection, null, null, string3);
        if (cursor == null) {
            return;
        }
        if (cursor.moveToLast()) {
            boolean bl = false;
            do {
                String string4;
                if (GalleryActivity.makeSafeFile(string4 = MyHelper.getValue((String)cursor.getString(cursor.getColumnIndexOrThrow(this.projection[n4])))) != null) {
                    long l2;
                    String string5;
                    String string6;
                    String string7;
                    boolean bl2;
                    block10 : {
                        l2 = cursor.getLong(cursor.getColumnIndexOrThrow(this.projection[0]));
                        string7 = MyHelper.getValue((String)cursor.getString(cursor.getColumnIndexOrThrow(this.projection[n5])));
                        string5 = MyHelper.getValue((String)cursor.getString(cursor.getColumnIndexOrThrow(this.projection[n3])));
                        for (int i2 = 0; i2 < this.folderBucket.size(); ++i2) {
                            if (!string5.equals((Object)MyHelper.getValue((String)((Bucket)this.folderBucket.get(i2)).getBucket()))) continue;
                            string6 = ((Bucket)this.folderBucket.get(i2)).getBucketId();
                            bl2 = true;
                            break block10;
                        }
                        string6 = "";
                        bl2 = false;
                    }
                    if (bl2) {
                        ArrayList<Bucket> arrayList = this.imagesBucket;
                        Bucket bucket = new Bucket(l2, string7, string6, string5, string4, false);
                        arrayList.add((Object)bucket);
                    } else if (bl) {
                        String string8 = MyHelper.getRandomString((int)12);
                        ArrayList<Bucket> arrayList = this.folderBucket;
                        Bucket bucket = new Bucket(l2, string7, string8, string5, string4, false);
                        arrayList.add((Object)bucket);
                        ArrayList<Bucket> arrayList2 = this.imagesBucket;
                        Bucket bucket2 = new Bucket(l2, string7, string8, string5, string4, false);
                        arrayList2.add((Object)bucket2);
                    } else {
                        String string9;
                        this.allMediaBucketId = string9 = MyHelper.getRandomString((int)12);
                        ArrayList<Bucket> arrayList = this.folderBucket;
                        Bucket bucket = new Bucket(0L, string7, string9, this.allMedia, string4, false);
                        arrayList.add((Object)bucket);
                        ArrayList<Bucket> arrayList3 = this.imagesBucket;
                        Bucket bucket3 = new Bucket(l2, string7, string9, string5, string4, false);
                        arrayList3.add((Object)bucket3);
                        bl = true;
                    }
                }
                if (!cursor.moveToPrevious()) break;
                n3 = 3;
                n4 = 2;
                n5 = 1;
            } while (true);
        }
        cursor.close();
        if (this.imagesBucket.size() == 0) {
            this.spinnerSorting.setVisibility(8);
            this.findViewById(2131362124).setVisibility(8);
            this.findViewById(2131363176).setVisibility(0);
            return;
        }
        this.listFolders.setLayoutManager((RecyclerView.LayoutManager)new GridLayoutManager((Context)this, 1));
        this.listFolders.setHasFixedSize(true);
        ImagesFolderAdapter imagesFolderAdapter = new ImagesFolderAdapter((Context)this, (Activity)this, this.folderBucket, (ImageSelect)this);
        this.listFolders.setAdapter((RecyclerView.Adapter)imagesFolderAdapter);
        this.setImagesList(this.allMediaBucketId, this.allMedia);
        this.listFolders.addItemDecoration((RecyclerView.ItemDecoration)new DividerItemDecoration((Context)this, 1));
    }

    @Override
    public void folderSelected(String string2, String string3) {
        this.setImagesList(string2, string3);
    }

    /*
     * Exception decompiling
     */
    public String getPath(Context var1, Uri var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl140.1 : IINC : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public boolean hasRuntimePermission(Context context, String string2) {
        return Build.VERSION.SDK_INT < 23 || context == null || string2 == null || ActivityCompat.checkSelfPermission((Context)context, (String)string2) == 0;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    @Override
    public void imageSelected(long var1_1, String var3_2, String var4_3) {
        block16 : {
            block14 : {
                this.imagesAdded = 0;
                this.addedImagesBucket.clear();
                if (this.selectionType != 0) break block14;
                for (var20_4 = 0; var20_4 < this.imagesBucket.size(); ++var20_4) {
                    block15 : {
                        var21_8 = ((Bucket)this.imagesBucket.get(var20_4)).getSelected();
                        var22_9 = ((Bucket)this.imagesBucket.get(var20_4)).getId();
                        if (var1_1 != var22_9) break block15;
                        var31_16 = this.imagesBucket;
                        var32_5 = new Bucket(var1_1, ((Bucket)this.imagesBucket.get(var20_4)).getName(), ((Bucket)this.imagesBucket.get(var20_4)).getBucketId(), ((Bucket)this.imagesBucket.get(var20_4)).getBucket(), ((Bucket)this.imagesBucket.get(var20_4)).getPath(), var21_8 ^ true);
                        var31_16.set(var20_4, (Object)var32_5);
                        if (var21_8) {
                            this.imagesAdded = 0;
                        } else {
                            this.imagesAdded = 1;
                            var34_6 = this.addedImagesBucket;
                            var35_7 = new Bucket(var22_9, ((Bucket)this.imagesBucket.get(var20_4)).getName(), ((Bucket)this.imagesBucket.get(var20_4)).getBucketId(), ((Bucket)this.imagesBucket.get(var20_4)).getBucket(), ((Bucket)this.imagesBucket.get(var20_4)).getPath(), true);
                            var34_6.add((Object)var35_7);
                        }
                        ** GOTO lbl22
                    }
                    if (var21_8) {
                        ((Bucket)this.imagesBucket.get(var20_4)).setSelected(false);
lbl22: // 3 sources:
                        var24_10 = true;
                    } else {
                        var24_10 = false;
                    }
                    if (!var24_10) continue;
                    if (this.myLastFilteredList == null) {
                        var30_15 = this.imagesAdapter;
                        if (var30_15 == null) continue;
                        var30_15.updateItem(this.imagesBucket, var20_4);
                        continue;
                    }
                    for (var25_11 = 0; var25_11 < this.myLastFilteredList.size(); ++var25_11) {
                        if (((Bucket)this.myLastFilteredList.get(var25_11)).getId() != var22_9) continue;
                        var26_12 = this.myLastFilteredList;
                        var27_13 = new Bucket(var22_9, ((Bucket)this.myLastFilteredList.get(var25_11)).getName(), ((Bucket)this.myLastFilteredList.get(var25_11)).getBucketId(), ((Bucket)this.myLastFilteredList.get(var25_11)).getBucket(), ((Bucket)this.myLastFilteredList.get(var25_11)).getPath(), var21_8 ^ true);
                        var26_12.set(var25_11, (Object)var27_13);
                        var29_14 = this.imagesAdapter;
                        if (var29_14 == null) continue;
                        var29_14.updateItem(this.myLastFilteredList, var25_11);
                    }
                }
                break block16;
            }
            for (var5_17 = 0; var5_17 < this.imagesBucket.size(); ++var5_17) {
                var6_18 = ((Bucket)this.imagesBucket.get(var5_17)).getSelected();
                if (var1_1 == ((Bucket)this.imagesBucket.get(var5_17)).getId()) {
                    var11_22 = this.imagesBucket;
                    var12_23 = new Bucket(var1_1, ((Bucket)this.imagesBucket.get(var5_17)).getName(), ((Bucket)this.imagesBucket.get(var5_17)).getBucketId(), ((Bucket)this.imagesBucket.get(var5_17)).getBucket(), ((Bucket)this.imagesBucket.get(var5_17)).getPath(), var6_18 ^ true);
                    var11_22.set(var5_17, (Object)var12_23);
                    if (this.myLastFilteredList == null) {
                        var19_28 = this.imagesAdapter;
                        if (var19_28 != null) {
                            var19_28.updateItem(this.imagesBucket, var5_17);
                        }
                    } else {
                        for (var14_24 = 0; var14_24 < this.myLastFilteredList.size(); ++var14_24) {
                            if (var1_1 != ((Bucket)this.myLastFilteredList.get(var14_24)).getId()) continue;
                            var15_25 = this.myLastFilteredList;
                            var16_26 = new Bucket(var1_1, ((Bucket)this.myLastFilteredList.get(var14_24)).getName(), ((Bucket)this.myLastFilteredList.get(var14_24)).getBucketId(), ((Bucket)this.myLastFilteredList.get(var14_24)).getBucket(), ((Bucket)this.myLastFilteredList.get(var14_24)).getPath(), var6_18 ^ true);
                            var15_25.set(var14_24, (Object)var16_26);
                            var18_27 = this.imagesAdapter;
                            if (var18_27 == null) continue;
                            var18_27.updateItem(this.myLastFilteredList, var14_24);
                        }
                    }
                    var7_19 = true;
                } else {
                    var7_19 = false;
                }
                if ((!var7_19 || var6_18) && (var7_19 || !var6_18)) continue;
                this.imagesAdded = 1 + this.imagesAdded;
                var8_20 = this.addedImagesBucket;
                var9_21 = new Bucket(((Bucket)this.imagesBucket.get(var5_17)).getId(), ((Bucket)this.imagesBucket.get(var5_17)).getName(), ((Bucket)this.imagesBucket.get(var5_17)).getBucketId(), ((Bucket)this.imagesBucket.get(var5_17)).getBucket(), ((Bucket)this.imagesBucket.get(var5_17)).getPath(), true);
                var8_20.add((Object)var9_21);
            }
        }
        this.updateAddedItemsListing();
    }

    protected void onActivityResult(int n2, int n3, Intent intent) {
        super.onActivityResult(n2, n3, intent);
        if (n3 == -1) {
            if (n2 == this.requestSelectImage) {
                Uri uri = intent.getData();
                if (uri != null) {
                    String string2 = this.getPath(this.getApplicationContext(), uri);
                    if (string2 == null) {
                        string2 = uri.getPath();
                    }
                    if (string2 == null) {
                        Toast.makeText((Context)this.getApplicationContext(), (CharSequence)this.getString(2131820731), (int)0).show();
                        return;
                    }
                    this.showProgressDialog();
                    if (new File(string2).exists()) {
                        this.activityRunning = false;
                        Intent intent2 = new Intent((Context)this, ImageSelectActivity.class);
                        intent2.putExtra("selected_file_path", string2);
                        intent2.putExtra("listid", this.listId);
                        intent2.addFlags(33554432);
                        intent2.putExtra("img_select_category", 0);
                        GalleryActivity.safedk_GalleryActivity_startActivity_b2b964dc79c5bd686272af84531c9e6e(this, intent2);
                        this.finish();
                        return;
                    }
                    Toast.makeText((Context)this.getApplicationContext(), (CharSequence)this.getString(2131820731), (int)0).show();
                    return;
                }
            } else {
                if (n2 == this.requestCameraAccess) {
                    this.captureImageWithCamera();
                    return;
                }
                if (n2 == this.requestCaptureImageWithCamera && this.currentPhotoPath != null) {
                    this.activityRunning = false;
                    Intent intent3 = new Intent((Context)this, ImageSelectActivity.class);
                    intent3.putExtra("listid", this.listId);
                    intent3.putExtra("selected_file_path", this.currentPhotoPath);
                    intent3.addFlags(33554432);
                    intent3.putExtra("img_select_category", 0);
                    GalleryActivity.safedk_GalleryActivity_startActivity_b2b964dc79c5bd686272af84531c9e6e(this, intent3);
                    this.finish();
                }
            }
        }
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.setContentView(2131558434);
        pref = PreferenceManager.getDefaultSharedPreferences((Context)this);
        Intent intent = this.getIntent();
        if (intent.hasExtra("listid")) {
            this.listId = intent.getLongExtra("listid", -1L);
        }
        if (intent.hasExtra("img_select_type")) {
            this.selectionType = intent.getIntExtra("img_select_type", 0);
        }
        this.sortingType = pref.getInt("sortingtype", 0);
        this.listFolders = (RecyclerView)this.findViewById(2131362432);
        this.listImages = (RecyclerView)this.findViewById(2131362433);
        this.spinnerSorting = (TextView)this.findViewById(2131363018);
        this.listAddedImages = (RecyclerView)this.findViewById(2131362431);
        this.imagesBucket = new ArrayList();
        this.folderBucket = new ArrayList();
        this.addedImagesBucket = new ArrayList();
        this.txtCountDesc = (TextView)this.findViewById(2131363141);
        this.lloutProceed = (LinearLayout)this.findViewById(2131362467);
        this.txtCountDesc.setText((CharSequence)"0");
        TextView textView = this.spinnerSorting;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" <small>");
        stringBuilder.append(this.getString(2131821230));
        stringBuilder.append("</small> ");
        textView.setText((CharSequence)Html.fromHtml((String)stringBuilder.toString()));
        if (Build.VERSION.SDK_INT >= 21) {
            this.spinnerSorting.setCompoundDrawablesWithIntrinsicBounds(null, null, AppCompatResources.getDrawable((Context)this, (int)2131231058), null);
        }
        this.spinnerSorting.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                GalleryActivity.this.sorting();
            }
        });
        this.lloutProceed.setOnClickListener(new View.OnClickListener(){

            public static void safedk_GalleryActivity_startActivity_b2b964dc79c5bd686272af84531c9e6e(GalleryActivity galleryActivity, Intent intent) {
                Logger.d((String)"SafeDK-Special|SafeDK: Call> Lmate/bluetoothprint/imageprocessing/GalleryActivity;->startActivity(Landroid/content/Intent;)V");
                if (intent == null) {
                    return;
                }
                galleryActivity.startActivity(intent);
            }

            public void onClick(View view) {
                if (GalleryActivity.this.addedImagesBucket.size() > 0) {
                    String string2 = ((Bucket)GalleryActivity.this.addedImagesBucket.get(0)).getPath();
                    Intent intent = new Intent((Context)GalleryActivity.this, ImageSelectActivity.class);
                    intent.putExtra("listid", GalleryActivity.this.listId);
                    intent.addFlags(33554432);
                    intent.putExtra("selected_file_path", string2);
                    intent.putExtra("img_select_category", 0);
                    2.safedk_GalleryActivity_startActivity_b2b964dc79c5bd686272af84531c9e6e(GalleryActivity.this, intent);
                    GalleryActivity.this.finish();
                    return;
                }
                GalleryActivity galleryActivity = GalleryActivity.this;
                Toast.makeText((Context)galleryActivity, (CharSequence)galleryActivity.getString(2131821197), (int)0).show();
            }
        });
        Button button = (Button)this.findViewById(2131362021);
        button.setText(2131820875);
        if (Build.VERSION.SDK_INT >= 21) {
            button.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 2131231062, 0);
        }
        button.setOnClickListener(new View.OnClickListener(){

            public static void safedk_GalleryActivity_startActivityForResult_08adacf685aaa64973931852de77cfae(GalleryActivity galleryActivity, Intent intent, int n2) {
                Logger.d((String)"SafeDK-Special|SafeDK: Call> Lmate/bluetoothprint/imageprocessing/GalleryActivity;->startActivityForResult(Landroid/content/Intent;I)V");
                if (intent == null) {
                    return;
                }
                galleryActivity.startActivityForResult(intent, n2);
            }

            public void onClick(View view) {
                Intent intent = new Intent();
                intent.setType("image/*");
                intent.setAction("android.intent.action.OPEN_DOCUMENT");
                GalleryActivity galleryActivity = GalleryActivity.this;
                3.safedk_GalleryActivity_startActivityForResult_08adacf685aaa64973931852de77cfae(galleryActivity, Intent.createChooser((Intent)intent, (CharSequence)galleryActivity.getString(2131821204)), GalleryActivity.this.requestSelectImage);
            }
        });
        ((AppCompatImageView)this.findViewById(2131362341)).setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                GalleryActivity galleryActivity = GalleryActivity.this;
                if (!galleryActivity.hasRuntimePermission(galleryActivity.getApplicationContext(), "android.permission.CAMERA")) {
                    GalleryActivity galleryActivity2 = GalleryActivity.this;
                    galleryActivity2.requestRuntimePermission(galleryActivity2, "android.permission.CAMERA", galleryActivity2.requestCameraAccess);
                    return;
                }
                GalleryActivity.this.captureImageWithCamera();
            }
        });
        if (this.selectionType == 0) {
            this.findViewById(2131363244).setVisibility(8);
            this.findViewById(2131362372).setVisibility(8);
            this.findViewById(2131363141).setVisibility(8);
        } else {
            button.setVisibility(8);
            this.findViewById(2131362384).setVisibility(8);
        }
        this.updateListing();
        this.createProgressDialog();
    }

    public void onPause() {
        super.onPause();
        this.activityRunning = false;
    }

    public void onResume() {
        super.onResume();
        this.activityRunning = true;
    }

    @Override
    public void sortingSelected(int n2) {
        if (this.sortingType != n2 && n2 >= 0 && n2 < 4) {
            this.sortingType = n2;
            this.updateListing();
            pref.edit().putInt("sortingtype", this.sortingType).apply();
        }
    }

}

