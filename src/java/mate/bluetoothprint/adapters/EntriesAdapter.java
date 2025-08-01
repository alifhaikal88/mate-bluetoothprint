/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.database.Cursor
 *  android.graphics.Bitmap
 *  android.graphics.Matrix
 *  android.preference.PreferenceManager
 *  android.view.LayoutInflater
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnLongClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.widget.AdapterView
 *  android.widget.AdapterView$OnItemClickListener
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.TextView
 *  androidx.recyclerview.widget.RecyclerView
 *  androidx.recyclerview.widget.RecyclerView$Adapter
 *  androidx.recyclerview.widget.RecyclerView$ViewHolder
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  mate.bluetoothprint.adapters.EntriesAdapter$OnStartDragListener
 *  mate.bluetoothprint.background.DragItemTouchHelper
 *  mate.bluetoothprint.background.DragItemTouchHelper$MoveHelperAdapter
 *  mate.bluetoothprint.background.DragItemTouchHelper$TouchViewHolder
 *  mate.bluetoothprint.helpers.MyHelper
 *  mate.bluetoothprint.interfaces.RecycleViewEntries
 */
package mate.bluetoothprint.adapters;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import mate.bluetoothprint.adapters.EntriesAdapter;
import mate.bluetoothprint.background.DragItemTouchHelper;
import mate.bluetoothprint.helpers.MyHelper;
import mate.bluetoothprint.interfaces.RecycleViewEntries;

public class EntriesAdapter
extends RecyclerView.Adapter<RecyclerView.ViewHolder>
implements DragItemTouchHelper.MoveHelperAdapter {
    private static SharedPreferences pref;
    String TAG = "EntryAdaptr";
    Context con;
    Cursor cursor;
    int editorType = 1;
    boolean enableDragNDrop = true;
    private OnStartDragListener mDragStartListener = null;
    private final LayoutInflater mInflater;
    private AdapterView.OnItemClickListener mOnItemClickListener;
    int printWidth = 48;
    RecycleViewEntries recycleViewEntries;
    String separator = "ht3BDh";
    boolean showRank = false;
    int tableType = 0;
    LayoutInflater viewInflator;

    public EntriesAdapter(Context context, Cursor cursor, boolean bl, RecycleViewEntries recycleViewEntries, int n2, boolean bl2, int n3) {
        SharedPreferences sharedPreferences;
        int n4;
        this.con = context;
        this.mInflater = LayoutInflater.from((Context)context);
        pref = sharedPreferences = PreferenceManager.getDefaultSharedPreferences((Context)this.con);
        this.tableType = n2;
        this.cursor = cursor;
        this.showRank = bl;
        this.recycleViewEntries = recycleViewEntries;
        this.enableDragNDrop = bl2;
        this.printWidth = n4 = sharedPreferences.getInt("pwidth", 48);
        this.editorType = n3;
        if (n4 > 80) {
            this.editorType = 1;
        }
    }

    private String getEditor1MFContent(String string2) {
        String[] arrstring = string2.split("h4sFw8Uj");
        String string3 = "";
        for (int i2 = 0; i2 < arrstring.length; ++i2) {
            String[] arrstring2;
            String string4 = arrstring[i2];
            if (!string4.contains((CharSequence)"h4tKD8Uj") || (arrstring2 = string4.split("h4tKD8Uj")).length != 2) continue;
            String string5 = arrstring2[0];
            String string6 = arrstring2[1];
            if (!MyHelper.isValueInteger((String)string5) || string5.length() != 3 && string5.length() != 4) continue;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string5.charAt(0));
            stringBuilder.append("");
            int n2 = Integer.parseInt((String)stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(string5.charAt(1));
            stringBuilder2.append("");
            int n3 = Integer.parseInt((String)stringBuilder2.toString());
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(string5.substring(2));
            stringBuilder3.append("");
            int n4 = Integer.parseInt((String)stringBuilder3.toString());
            String string7 = "</big>";
            String string8 = "<big>";
            if (n4 != 1) {
                if (n4 == 2) {
                    string8 = "<big><big>";
                    string7 = "</big></big>";
                } else if (n4 != 4) {
                    if (n4 == 11) {
                        string8 = "<small>";
                        string7 = "</small>";
                    } else {
                        string8 = string7 = "";
                    }
                }
            }
            if (n2 == 1) {
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append(string8);
                stringBuilder4.append("<b>");
                string8 = stringBuilder4.toString();
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append("</b>");
                stringBuilder5.append(string7);
                string7 = stringBuilder5.toString();
            }
            if (n3 == 1) {
                StringBuilder stringBuilder6 = new StringBuilder();
                stringBuilder6.append(string8);
                stringBuilder6.append("<u>");
                string8 = stringBuilder6.toString();
                StringBuilder stringBuilder7 = new StringBuilder();
                stringBuilder7.append("</u>");
                stringBuilder7.append(string7);
                string7 = stringBuilder7.toString();
            }
            StringBuilder stringBuilder8 = new StringBuilder();
            stringBuilder8.append(string3);
            stringBuilder8.append(string8);
            stringBuilder8.append(string6);
            stringBuilder8.append(string7);
            string3 = stringBuilder8.toString();
        }
        return string3;
    }

    private Bitmap getFilteredBitmap(Bitmap bitmap, int n2, int n3) {
        if (bitmap != null) {
            if (n2 == 3) {
                Bitmap bitmap2 = MyHelper.createInvertedBitmap((Bitmap)MyHelper.toGrayscale((Bitmap)bitmap));
                return MyHelper.ColorDodgeBlend((Bitmap)bitmap2, (Bitmap)bitmap2);
            }
            if (n2 == 2) {
                if (n3 < 10) {
                    n3 = 10;
                }
                if (n3 > 450) {
                    n3 = 450;
                }
                return MyHelper.createContrast((Bitmap)bitmap, (double)n3);
            }
            bitmap = MyHelper.toGrayscale((Bitmap)bitmap);
        }
        return bitmap;
    }

    /*
     * Exception decompiling
     */
    private Bitmap getMyBitmap(String var1, String var2, int var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl33 : ALOAD : trying to set 1 previously set to 0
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

    private Bitmap getResizedBitmapForPreview(Bitmap bitmap) {
        int n2 = bitmap.getWidth();
        int n3 = bitmap.getHeight();
        double d2 = this.printWidth;
        Double.isNaN((double)d2);
        int n4 = (int)(1.0 * (d2 / 2.25));
        return this.getResizedBitmap(bitmap, n4, n3 * n4 / n2);
    }

    public int getItemCount() {
        return this.cursor.getCount();
    }

    public Bitmap getResizedBitmap(Bitmap bitmap, int n2, int n3) {
        int n4 = bitmap.getWidth();
        int n5 = bitmap.getHeight();
        if (n4 != 0) {
            if (n5 == 0) {
                return bitmap;
            }
            float f2 = (float)n2 / (float)n4;
            float f3 = (float)n3 / (float)n5;
            Matrix matrix = new Matrix();
            matrix.postScale(f2, f3);
            Bitmap bitmap2 = Bitmap.createBitmap((Bitmap)bitmap, (int)0, (int)0, (int)n4, (int)n5, (Matrix)matrix, (boolean)false);
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
            return bitmap2;
        }
        return bitmap;
    }

    public String getTwoDigitsStr(int n2) {
        if (n2 < 10) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("0");
            stringBuilder.append(n2);
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n2);
        stringBuilder.append("");
        return stringBuilder.toString();
    }

    /*
     * Exception decompiling
     */
    public void onBindViewHolder(RecyclerView.ViewHolder var1, int var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // java.lang.UnsupportedOperationException
        // org.benf.cfr.reader.b.a.a.f.c(Op01WithProcessedDataAndByteJumps.java:77)
        // org.benf.cfr.reader.entities.e.f.a(ExceptionGroup.java:90)
        // org.benf.cfr.reader.entities.e.f.a(ExceptionGroup.java:67)
        // org.benf.cfr.reader.entities.e.b.a(ExceptionAggregator.java:360)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:273)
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

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int n2) {
        return new TextViewHolder(LayoutInflater.from((Context)viewGroup.getContext()).inflate(2131558532, viewGroup, false));
    }

    public boolean onItemMove(int n2, int n3) {
        this.notifyItemMoved(n2, n3);
        return false;
    }

    public void setDragListener(OnStartDragListener onStartDragListener) {
        this.mDragStartListener = onStartDragListener;
    }

    private class TextViewHolder
    extends RecyclerView.ViewHolder
    implements DragItemTouchHelper.TouchViewHolder {
        private View bottomMargin;
        private TextView imgdesc;
        private LinearLayout llout;
        private LinearLayout lloutimg;
        private ImageView myimg;
        private TextView myitem;
        private TextView myno;
        private ImageView sorting;

        public TextViewHolder(View view) {
            super(view);
            this.myno = (TextView)view.findViewById(2131362780);
            this.myitem = (TextView)view.findViewById(2131362778);
            this.myimg = (ImageView)view.findViewById(2131362777);
            this.llout = (LinearLayout)view.findViewById(2131362441);
            this.lloutimg = (LinearLayout)view.findViewById(2131362492);
            this.imgdesc = (TextView)view.findViewById(2131362405);
            this.sorting = (ImageView)view.findViewById(2131363012);
            this.bottomMargin = view.findViewById(2131361975);
        }

        static /* synthetic */ TextView access$000(TextViewHolder textViewHolder) {
            return textViewHolder.myno;
        }

        static /* synthetic */ TextView access$100(TextViewHolder textViewHolder) {
            return textViewHolder.myitem;
        }

        static /* synthetic */ LinearLayout access$200(TextViewHolder textViewHolder) {
            return textViewHolder.lloutimg;
        }

        static /* synthetic */ TextView access$400(TextViewHolder textViewHolder) {
            return textViewHolder.imgdesc;
        }

        static /* synthetic */ View access$500(TextViewHolder textViewHolder) {
            return textViewHolder.bottomMargin;
        }

        static /* synthetic */ LinearLayout access$700(TextViewHolder textViewHolder) {
            return textViewHolder.llout;
        }

        static /* synthetic */ ImageView access$900(TextViewHolder textViewHolder) {
            return textViewHolder.sorting;
        }

        public void onItemClear() {
        }

        public void onItemSelected() {
        }
    }

}

