/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Dialog
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.SharedPreferences
 *  android.content.res.Resources
 *  android.content.res.Resources$Theme
 *  android.database.sqlite.SQLiteDatabase
 *  android.graphics.Color
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.os.Bundle
 *  android.text.Editable
 *  android.text.Html
 *  android.text.InputFilter
 *  android.text.InputFilter$LengthFilter
 *  android.util.TypedValue
 *  android.view.Menu
 *  android.view.MenuItem
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewGroup$MarginLayoutParams
 *  android.view.Window
 *  android.widget.Button
 *  android.widget.CheckBox
 *  android.widget.EditText
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.RadioButton
 *  android.widget.RelativeLayout
 *  android.widget.SeekBar
 *  android.widget.SeekBar$OnSeekBarChangeListener
 *  android.widget.TextView
 *  android.widget.Toast
 *  androidx.appcompat.app.AppCompatActivity
 *  androidx.appcompat.widget.AppCompatButton
 *  androidx.appcompat.widget.AppCompatImageButton
 *  androidx.appcompat.widget.AppCompatImageView
 *  androidx.appcompat.widget.PopupMenu
 *  androidx.appcompat.widget.PopupMenu$OnMenuItemClickListener
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  mate.bluetoothprint.background.PlainPrint
 *  mate.bluetoothprint.interfaces.AlertMagnatic
 *  mate.bluetoothprint.interfaces.TextBoxInputs
 */
package mate.bluetoothprint;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.InputFilter;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.PopupMenu;
import java.util.ArrayList;
import mate.bluetoothprint.background.PlainPrint;
import mate.bluetoothprint.helpers.MyHelper;
import mate.bluetoothprint.interfaces.AlertMagnatic;
import mate.bluetoothprint.interfaces.TextBoxInputs;
import mate.bluetoothprint.model.TabularItems;

public class TabularContent
extends AppCompatActivity {
    private static SharedPreferences pref;
    Button btnAddCol;
    Button btnAddRow;
    Button btnHrLine;
    CheckBox cbAddRCharsLastColumn;
    int charToWidthMultiplier = 30;
    ArrayList<TabularItems.ColProperties> colProperties = new ArrayList();
    int currentTextAlign = 0;
    int defNoOfChars = 5;
    long entryId = -1L;
    int entryType = 0;
    int firstColWidth = 80;
    long listId = -1L;
    LinearLayout lloutList;
    int maxColumns = 20;
    int maxNoOfChars = 30;
    int maxRows = 50;
    SQLiteDatabase myDatabase = null;
    Dialog progressBarDialog;
    ArrayList<TabularItems.RowProperties> rowProperties = new ArrayList();
    int tabMargin = 15;
    TabularItems tabularItems = new TabularItems();
    int totalEntries = 0;

    private void columnMove(final int n) {
        final Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558674);
        dialog.show();
        TextView textView = (TextView)dialog.findViewById(2131363151);
        TextView textView2 = (TextView)dialog.findViewById(2131363149);
        final EditText editText = (EditText)dialog.findViewById(2131362225);
        textView.setText((CharSequence)this.getString(2131821027));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getString(2131820861));
        stringBuilder.append(" ");
        stringBuilder.append(MyHelper.getTwoDigitsStr(n + 1));
        textView2.setText((CharSequence)Html.fromHtml((String)stringBuilder.toString()));
        editText.setInputType(2);
        InputFilter[] arrinputFilter = new InputFilter[]{new InputFilter.LengthFilter(5)};
        editText.setFilters(arrinputFilter);
        ((Button)dialog.findViewById(2131361984)).setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        ((Button)dialog.findViewById(2131362018)).setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                dialog.dismiss();
                String string = editText.getText().toString();
                if (string != null && string.trim().length() != 0) {
                    int n8;
                    dialog.dismiss();
                    int n2 = Integer.parseInt((String)string);
                    if (n2 > 0 && n2 <= TabularContent.this.colProperties.size() && (n8 = n2 - 1) != n) {
                        TabularItems.ColProperties colProperties = (TabularItems.ColProperties)TabularContent.this.colProperties.get(n);
                        TabularContent.this.colProperties.remove(n);
                        TabularContent.this.colProperties.add(n8, (Object)colProperties);
                        int n3 = n;
                        if (n3 < n8) {
                            for (int i = 0; i < TabularContent.this.rowProperties.size(); ++i) {
                                int n4;
                                ArrayList<TabularItems.RowContent> arrayList;
                                block15 : {
                                    arrayList = ((TabularItems.RowProperties)TabularContent.this.rowProperties.get((int)i)).rowContents;
                                    if (arrayList == null) continue;
                                    for (n4 = 0; n4 < arrayList.size(); ++n4) {
                                        if (((TabularItems.RowContent)arrayList.get((int)n4)).colPosition != n) {
                                            continue;
                                        }
                                        break block15;
                                    }
                                    n4 = -1;
                                }
                                for (int j = 0; j < arrayList.size(); ++j) {
                                    int n5 = ((TabularItems.RowContent)arrayList.get((int)j)).colPosition;
                                    if (n5 <= n || n5 > n8) continue;
                                    ((TabularItems.RowContent)arrayList.get(j)).setColPosition(n5 - 1);
                                }
                                if (n4 != -1) {
                                    ((TabularItems.RowContent)arrayList.get(n4)).setColPosition(n8);
                                }
                                ((TabularItems.RowProperties)TabularContent.this.rowProperties.get(i)).setRowContents(arrayList);
                            }
                        } else if (n3 > n8) {
                            for (int i = 0; i < TabularContent.this.rowProperties.size(); ++i) {
                                int n6;
                                ArrayList<TabularItems.RowContent> arrayList;
                                block16 : {
                                    arrayList = ((TabularItems.RowProperties)TabularContent.this.rowProperties.get((int)i)).rowContents;
                                    if (arrayList == null) continue;
                                    for (n6 = 0; n6 < arrayList.size(); ++n6) {
                                        if (((TabularItems.RowContent)arrayList.get((int)n6)).colPosition != n) {
                                            continue;
                                        }
                                        break block16;
                                    }
                                    n6 = -1;
                                }
                                for (int j = 0; j < arrayList.size(); ++j) {
                                    int n7 = ((TabularItems.RowContent)arrayList.get((int)j)).colPosition;
                                    if (n7 >= n || n7 < n8) continue;
                                    ((TabularItems.RowContent)arrayList.get(j)).setColPosition(n7 + 1);
                                }
                                if (n6 != -1) {
                                    ((TabularItems.RowContent)arrayList.get(n6)).setColPosition(n8);
                                }
                                ((TabularItems.RowProperties)TabularContent.this.rowProperties.get(i)).setRowContents(arrayList);
                            }
                        }
                        TabularContent.this.updateViews();
                        return;
                    }
                    Toast.makeText((Context)TabularContent.this.getApplicationContext(), (CharSequence)TabularContent.this.getString(2131820915), (int)0).show();
                    return;
                }
                Toast.makeText((Context)TabularContent.this.getApplicationContext(), (CharSequence)TabularContent.this.getString(2131820915), (int)0).show();
            }
        });
    }

    private void columnRemove(final int n) {
        String string = this.getString(2131821162);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getString(2131821163));
        stringBuilder.append(" ");
        stringBuilder.append(MyHelper.getTwoDigitsNo(n + 1));
        stringBuilder.append(" ?");
        MyHelper.getConfirmDialog((Context)this, string, stringBuilder.toString(), this.getString(2131821435), this.getString(2131821076), true, new AlertMagnatic(){

            public void NegativeMethod(DialogInterface dialogInterface, int n2) {
            }

            public void PositiveMethod(DialogInterface dialogInterface, int n3) {
                TabularContent.this.colProperties.remove(n);
                for (int i = 0; i < TabularContent.this.rowProperties.size(); ++i) {
                    ArrayList<TabularItems.RowContent> arrayList = ((TabularItems.RowProperties)TabularContent.this.rowProperties.get((int)i)).rowContents;
                    if (arrayList == null) continue;
                    for (int j = 0; j < arrayList.size(); ++j) {
                        if (((TabularItems.RowContent)arrayList.get((int)j)).colPosition != n) continue;
                        arrayList.remove(j);
                        break;
                    }
                    ((TabularItems.RowProperties)TabularContent.this.rowProperties.get(i)).setRowContents(arrayList);
                }
                for (int i = 0; i < TabularContent.this.rowProperties.size(); ++i) {
                    ArrayList<TabularItems.RowContent> arrayList = ((TabularItems.RowProperties)TabularContent.this.rowProperties.get((int)i)).rowContents;
                    if (arrayList == null) continue;
                    for (int j = 0; j < arrayList.size(); ++j) {
                        int n2 = ((TabularItems.RowContent)arrayList.get((int)j)).colPosition;
                        if (n2 <= n) continue;
                        ((TabularItems.RowContent)arrayList.get(j)).setColPosition(n2 - 1);
                    }
                    ((TabularItems.RowProperties)TabularContent.this.rowProperties.get(i)).setRowContents(arrayList);
                }
                TabularContent.this.updateViews();
            }
        });
    }

    private void columnSettings(final int n) {
        final Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558485);
        AppCompatImageView appCompatImageView = (AppCompatImageView)dialog.findViewById(2131362150);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView)dialog.findViewById(2131362385);
        appCompatImageView.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        final AppCompatImageView appCompatImageView3 = (AppCompatImageView)dialog.findViewById(2131362881);
        final AppCompatImageView appCompatImageView4 = (AppCompatImageView)dialog.findViewById(2131362873);
        final AppCompatImageView appCompatImageView5 = (AppCompatImageView)dialog.findViewById(2131362894);
        final TextView textView = (TextView)dialog.findViewById(2131363128);
        textView.setText((CharSequence)this.getString(2131820546));
        appCompatImageView3.setColorFilter(Color.parseColor((String)"#0094FF"));
        View.OnClickListener onClickListener = new View.OnClickListener(){

            public void onClick(View view) {
                TabularContent.this.currentTextAlign = 0;
                textView.setText((CharSequence)TabularContent.this.getString(2131820546));
                appCompatImageView3.setColorFilter(Color.parseColor((String)"#0094FF"));
                appCompatImageView4.setColorFilter(Color.parseColor((String)"#666666"));
                appCompatImageView5.setColorFilter(Color.parseColor((String)"#666666"));
            }
        };
        appCompatImageView3.setOnClickListener(onClickListener);
        View.OnClickListener onClickListener2 = new View.OnClickListener(){

            public void onClick(View view) {
                TabularContent.this.currentTextAlign = 1;
                textView.setText((CharSequence)TabularContent.this.getString(2131820544));
                appCompatImageView3.setColorFilter(Color.parseColor((String)"#666666"));
                appCompatImageView4.setColorFilter(Color.parseColor((String)"#0094FF"));
                appCompatImageView5.setColorFilter(Color.parseColor((String)"#666666"));
            }
        };
        appCompatImageView4.setOnClickListener(onClickListener2);
        View.OnClickListener onClickListener3 = new View.OnClickListener(){

            public void onClick(View view) {
                TabularContent.this.currentTextAlign = 2;
                textView.setText((CharSequence)TabularContent.this.getString(2131820547));
                appCompatImageView3.setColorFilter(Color.parseColor((String)"#666666"));
                appCompatImageView4.setColorFilter(Color.parseColor((String)"#666666"));
                appCompatImageView5.setColorFilter(Color.parseColor((String)"#0094FF"));
            }
        };
        appCompatImageView5.setOnClickListener(onClickListener3);
        int n2 = ((TabularItems.ColProperties)this.colProperties.get((int)n)).align;
        int n3 = ((TabularItems.ColProperties)this.colProperties.get((int)n)).noOfChars;
        if (n2 == 1) {
            appCompatImageView4.callOnClick();
        } else if (n2 == 2) {
            appCompatImageView5.callOnClick();
        } else {
            appCompatImageView3.callOnClick();
        }
        final TextView textView2 = (TextView)dialog.findViewById(2131363201);
        final SeekBar seekBar = (SeekBar)dialog.findViewById(2131362990);
        RelativeLayout relativeLayout = (RelativeLayout)dialog.findViewById(2131362950);
        LinearLayout linearLayout = (LinearLayout)dialog.findViewById(2131362440);
        final EditText editText = (EditText)dialog.findViewById(2131362231);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n3);
        stringBuilder.append("");
        editText.setText((CharSequence)stringBuilder.toString());
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(n3);
        stringBuilder2.append("");
        textView2.setText((CharSequence)stringBuilder2.toString());
        if (MyHelper.getPlatformVersion() >= 26) {
            linearLayout.setVisibility(8);
        } else {
            relativeLayout.setVisibility(8);
        }
        seekBar.setProgress(n3 - 1);
        seekBar.setMax(this.maxNoOfChars - 1);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){

            public void onProgressChanged(SeekBar seekBar, int n, boolean bl) {
                int n2 = n + 1;
                TextView textView = textView2;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(n2);
                stringBuilder.append("");
                textView.setText((CharSequence)stringBuilder.toString());
            }

            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
        View.OnClickListener onClickListener4 = new View.OnClickListener(){

            public void onClick(View view) {
                int n5;
                dialog.dismiss();
                int n2 = MyHelper.getPlatformVersion();
                int n3 = 1;
                if (n2 >= 26) {
                    n5 = n3 + seekBar.getProgress();
                } else {
                    String string = editText.getText().toString();
                    int n4 = MyHelper.isValueInteger(string) ? Integer.parseInt((String)string) : 5;
                    if (n4 >= n3) {
                        n3 = n4;
                    }
                    n5 = n3 > TabularContent.this.maxNoOfChars ? TabularContent.this.maxNoOfChars : n3;
                }
                TabularContent.this.colProperties.set(n, (Object)new TabularItems.ColProperties(new TabularItems(), TabularContent.this.currentTextAlign, n5));
                TabularContent.this.updateViews();
            }
        };
        appCompatImageView2.setOnClickListener(onClickListener4);
        dialog.show();
    }

    private void rowMove(final int n) {
        final Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558674);
        dialog.show();
        TextView textView = (TextView)dialog.findViewById(2131363151);
        TextView textView2 = (TextView)dialog.findViewById(2131363149);
        final EditText editText = (EditText)dialog.findViewById(2131362225);
        textView.setText((CharSequence)this.getString(2131821027));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getString(2131820861));
        stringBuilder.append(" ");
        stringBuilder.append(MyHelper.getTwoDigitsStr(n + 1));
        textView2.setText((CharSequence)Html.fromHtml((String)stringBuilder.toString()));
        editText.setInputType(2);
        InputFilter[] arrinputFilter = new InputFilter[]{new InputFilter.LengthFilter(5)};
        editText.setFilters(arrinputFilter);
        ((Button)dialog.findViewById(2131361984)).setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        ((Button)dialog.findViewById(2131362018)).setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                dialog.dismiss();
                String string = editText.getText().toString();
                if (string != null && string.trim().length() != 0) {
                    int n3;
                    int n2 = Integer.parseInt((String)string);
                    if (n2 > 0 && n2 <= TabularContent.this.rowProperties.size() && (n3 = n2 - 1) != n) {
                        TabularItems.RowProperties rowProperties = (TabularItems.RowProperties)TabularContent.this.rowProperties.get(n);
                        TabularContent.this.rowProperties.remove(n);
                        TabularContent.this.rowProperties.add(n3, (Object)rowProperties);
                        TabularContent.this.updateViews();
                        return;
                    }
                    Toast.makeText((Context)TabularContent.this.getApplicationContext(), (CharSequence)TabularContent.this.getString(2131820915), (int)0).show();
                    return;
                }
                Toast.makeText((Context)TabularContent.this.getApplicationContext(), (CharSequence)TabularContent.this.getString(2131820915), (int)0).show();
            }
        });
    }

    private void rowRemove(final int n) {
        String string = this.getString(2131821162);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getString(2131821163));
        stringBuilder.append(" ");
        stringBuilder.append(MyHelper.getTwoDigitsNo(n + 1));
        stringBuilder.append(" ?");
        MyHelper.getConfirmDialog((Context)this, string, stringBuilder.toString(), this.getString(2131821435), this.getString(2131821076), true, new AlertMagnatic(){

            public void NegativeMethod(DialogInterface dialogInterface, int n2) {
            }

            public void PositiveMethod(DialogInterface dialogInterface, int n2) {
                TabularContent.this.rowProperties.remove(n);
                TabularContent.this.updateViews();
            }
        });
    }

    private void rowSettings(final int n) {
        int n2 = ((TabularItems.RowProperties)this.rowProperties.get((int)n)).type;
        if (n2 == 1) {
            this.addHorizontalLine(true, n);
            return;
        }
        if (n2 == 0) {
            final Dialog dialog = new Dialog((Context)this);
            dialog.getWindow().requestFeature(1);
            dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
            dialog.setContentView(2131558681);
            dialog.setCancelable(true);
            dialog.show();
            final TextView textView = (TextView)dialog.findViewById(2131363202);
            AppCompatImageView appCompatImageView = (AppCompatImageView)dialog.findViewById(2131362150);
            AppCompatImageView appCompatImageView2 = (AppCompatImageView)dialog.findViewById(2131362385);
            final AppCompatButton appCompatButton = (AppCompatButton)dialog.findViewById(2131362003);
            final AppCompatButton appCompatButton2 = (AppCompatButton)dialog.findViewById(2131362072);
            final AppCompatButton appCompatButton3 = (AppCompatButton)dialog.findViewById(2131362062);
            final AppCompatButton appCompatButton4 = (AppCompatButton)dialog.findViewById(2131362050);
            appCompatButton.setText((CharSequence)this.getString(2131820717));
            appCompatButton2.setText((CharSequence)this.getString(2131821417));
            appCompatImageView.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    dialog.dismiss();
                }
            });
            appCompatButton.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    if (appCompatButton.isSelected()) {
                        appCompatButton.setTextColor(TabularContent.this.getResources().getColor(2131099821));
                    } else {
                        appCompatButton.setTextColor(-1);
                    }
                    AppCompatButton appCompatButton2 = appCompatButton;
                    appCompatButton2.setSelected(true ^ appCompatButton2.isSelected());
                }
            });
            appCompatButton2.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    if (appCompatButton2.isSelected()) {
                        appCompatButton2.setTextColor(TabularContent.this.getResources().getColor(2131099821));
                    } else {
                        appCompatButton2.setTextColor(-1);
                    }
                    AppCompatButton appCompatButton = appCompatButton2;
                    appCompatButton.setSelected(true ^ appCompatButton.isSelected());
                }
            });
            appCompatButton3.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    textView.setText((CharSequence)TabularContent.this.getString(2131821091));
                    appCompatButton3.setEnabled(false);
                    appCompatButton3.setTextColor(-1);
                    appCompatButton4.setEnabled(true);
                    appCompatButton4.setTextColor(-16777216);
                }
            });
            appCompatButton4.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    TextView textView2 = textView;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(TabularContent.this.getString(2131820816));
                    stringBuilder.append(" ");
                    stringBuilder.append(TabularContent.this.getString(2131820891));
                    textView2.setText((CharSequence)stringBuilder.toString());
                    appCompatButton3.setEnabled(true);
                    appCompatButton3.setTextColor(-16777216);
                    appCompatButton4.setEnabled(false);
                    appCompatButton4.setTextColor(-1);
                }
            });
            textView.setText((CharSequence)this.getString(2131821091));
            int n3 = ((TabularItems.RowProperties)this.rowProperties.get((int)n)).bold;
            int n4 = ((TabularItems.RowProperties)this.rowProperties.get((int)n)).underline;
            int n5 = ((TabularItems.RowProperties)this.rowProperties.get((int)n)).format;
            if (n3 == 1) {
                appCompatButton.callOnClick();
            }
            if (n4 == 1) {
                appCompatButton2.callOnClick();
            }
            if (n5 == 1) {
                appCompatButton4.callOnClick();
            } else {
                appCompatButton3.callOnClick();
            }
            View.OnClickListener onClickListener = new View.OnClickListener(){

                public void onClick(View view) {
                    dialog.dismiss();
                    int n4 = appCompatButton.isSelected();
                    int n2 = appCompatButton2.isSelected();
                    int n3 = true ^ appCompatButton4.isEnabled();
                    ((TabularItems.RowProperties)TabularContent.this.rowProperties.get(n)).setFormats(n4, n2, n3);
                    TabularContent.this.updateViews();
                }
            };
            appCompatImageView2.setOnClickListener(onClickListener);
        }
    }

    /*
     * Exception decompiling
     */
    private void saveNExit() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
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

    private void setMargins(View view, int n, int n2, int n3, int n4) {
        if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams)view.getLayoutParams()).setMargins(n, n2, n3, n4);
            view.requestLayout();
        }
    }

    private void updateViews() {
        int n;
        int n2;
        this.lloutList.removeAllViews();
        this.totalEntries = 0;
        LinearLayout linearLayout = new LinearLayout((Context)this);
        int n3 = -2;
        linearLayout.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(n3, n3));
        linearLayout.setOrientation(0);
        final int n4 = 0;
        do {
            int n5 = this.colProperties.size();
            n2 = 16843534;
            n = 5;
            if (n4 >= n5) break;
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton((Context)this);
            appCompatImageButton.setImageResource(2131231097);
            appCompatImageButton.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(((TabularItems.ColProperties)this.colProperties.get((int)n4)).noOfChars * this.charToWidthMultiplier, n3));
            TypedValue typedValue = new TypedValue();
            this.getTheme().resolveAttribute(n2, typedValue, true);
            appCompatImageButton.setBackgroundResource(typedValue.resourceId);
            if (n4 == 0) {
                int n6 = this.tabMargin;
                this.setMargins((View)appCompatImageButton, n6 + this.firstColWidth, n6, n6, n6);
            } else {
                int n7 = this.tabMargin;
                this.setMargins((View)appCompatImageButton, n7, n7, n7, n7);
            }
            appCompatImageButton.setPadding(n, n, n, n);
            appCompatImageButton.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    PopupMenu popupMenu = new PopupMenu((Context)TabularContent.this, view);
                    popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener(){

                        public boolean onMenuItemClick(MenuItem menuItem) {
                            String string = menuItem.toString();
                            if (string.equals((Object)TabularContent.this.getString(2131821214))) {
                                TabularContent.this.columnSettings(n4);
                            } else if (string.equals((Object)TabularContent.this.getString(2131821026))) {
                                TabularContent.this.columnMove(n4);
                            } else if (string.equals((Object)TabularContent.this.getString(2131821155))) {
                                TabularContent.this.columnRemove(n4);
                            }
                            return true;
                        }
                    });
                    popupMenu.getMenu().add((CharSequence)TabularContent.this.getString(2131821214));
                    popupMenu.getMenu().add((CharSequence)TabularContent.this.getString(2131821026));
                    popupMenu.getMenu().add((CharSequence)TabularContent.this.getString(2131821155));
                    popupMenu.show();
                }

            });
            linearLayout.addView((View)appCompatImageButton);
            ++n4;
        } while (true);
        this.lloutList.addView((View)linearLayout);
        for (int i = 0; i < this.rowProperties.size(); ++i) {
            int n8 = ((TabularItems.RowProperties)this.rowProperties.get((int)i)).type;
            final ArrayList<TabularItems.RowContent> arrayList = ((TabularItems.RowProperties)this.rowProperties.get((int)i)).rowContents;
            boolean bl = n8 == 1;
            LinearLayout linearLayout2 = new LinearLayout((Context)this);
            linearLayout2.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(n3, n3));
            linearLayout2.setOrientation(0);
            boolean bl2 = bl;
            int n9 = 0;
            while (n9 < this.colProperties.size()) {
                int n10;
                LinearLayout linearLayout3;
                if (n9 == 0) {
                    AppCompatImageButton appCompatImageButton = new AppCompatImageButton((Context)this);
                    appCompatImageButton.setImageResource(2131231096);
                    appCompatImageButton.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(this.firstColWidth, n3));
                    TypedValue typedValue = new TypedValue();
                    this.getTheme().resolveAttribute(n2, typedValue, true);
                    appCompatImageButton.setBackgroundResource(typedValue.resourceId);
                    int n11 = this.tabMargin;
                    n10 = n9;
                    this.setMargins((View)appCompatImageButton, n11, n11, n11, n11);
                    appCompatImageButton.setPadding(n, n, n, n);
                    appCompatImageButton.setOnClickListener(new View.OnClickListener(){

                        public void onClick(View view) {
                            PopupMenu popupMenu = new PopupMenu((Context)TabularContent.this, view);
                            popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener(){

                                public boolean onMenuItemClick(MenuItem menuItem) {
                                    String string = menuItem.toString();
                                    if (string.equals((Object)TabularContent.this.getString(2131821214))) {
                                        TabularContent.this.rowSettings(i);
                                    } else if (string.equals((Object)TabularContent.this.getString(2131821026))) {
                                        TabularContent.this.rowMove(i);
                                    } else if (string.equals((Object)TabularContent.this.getString(2131821155))) {
                                        TabularContent.this.rowRemove(i);
                                    }
                                    return true;
                                }
                            });
                            popupMenu.getMenu().add((CharSequence)TabularContent.this.getString(2131821214));
                            popupMenu.getMenu().add((CharSequence)TabularContent.this.getString(2131821026));
                            popupMenu.getMenu().add((CharSequence)TabularContent.this.getString(2131821155));
                            popupMenu.show();
                        }

                    });
                    linearLayout2.addView((View)appCompatImageButton);
                } else {
                    n10 = n9;
                }
                if (n8 == 1 && bl2) {
                    PlainPrint plainPrint = new PlainPrint((Context)this, 8);
                    TextView textView = new TextView((Context)this);
                    textView.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(n3, n3));
                    int n12 = this.tabMargin;
                    this.setMargins((View)textView, n12, n12, n12, n12);
                    textView.setPadding(10, 10, 10, 10);
                    textView.setText((CharSequence)MyHelper.getHRContent(plainPrint.getMaxChars(), ((TabularItems.RowProperties)this.rowProperties.get((int)i)).horizontalLineChar));
                    linearLayout2.addView((View)textView);
                    this.totalEntries = 1 + this.totalEntries;
                    linearLayout3 = linearLayout2;
                    bl2 = false;
                } else if (n8 == 0) {
                    TextView textView;
                    int n13;
                    String string;
                    block14 : {
                        textView = new TextView((Context)this);
                        textView.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(((TabularItems.ColProperties)this.colProperties.get((int)n10)).noOfChars * this.charToWidthMultiplier, n3));
                        int n14 = this.tabMargin;
                        this.setMargins((View)textView, n14, n14, n14, n14);
                        textView.setPadding(10, 10, 10, 10);
                        textView.setBackgroundColor(-3355444);
                        if (arrayList != null) {
                            for (int j = 0; j < arrayList.size(); ++j) {
                                if (((TabularItems.RowContent)arrayList.get((int)j)).colPosition != n10) continue;
                                String string2 = ((TabularItems.RowContent)arrayList.get((int)j)).content;
                                textView.setText((CharSequence)((TabularItems.RowContent)arrayList.get((int)j)).content);
                                this.totalEntries = 1 + this.totalEntries;
                                string = string2;
                                n13 = 1;
                                break block14;
                            }
                            string = "";
                            n13 = 0;
                        } else {
                            string = "";
                            n13 = -1;
                        }
                    }
                    final int n15 = n10;
                    linearLayout3 = linearLayout2;
                    View.OnClickListener onClickListener = new View.OnClickListener(){

                        public void onClick(View view) {
                            String string3 = n13 == 1 ? MyHelper.getValue(string) : "";
                            String string2 = TabularContent.this.getString(2131820842);
                            final Dialog dialog = new Dialog((Context)TabularContent.this);
                            dialog.getWindow().requestFeature(1);
                            dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
                            dialog.setContentView(2131558674);
                            dialog.show();
                            TextView textView = (TextView)dialog.findViewById(2131363151);
                            TextView textView2 = (TextView)dialog.findViewById(2131363149);
                            final EditText editText = (EditText)dialog.findViewById(2131362225);
                            textView.setText((CharSequence)string2);
                            textView2.setVisibility(8);
                            InputFilter[] arrinputFilter = new InputFilter[]{new InputFilter.LengthFilter(85)};
                            editText.setFilters(arrinputFilter);
                            editText.setText((CharSequence)string3);
                            ((Button)dialog.findViewById(2131361984)).setOnClickListener(new View.OnClickListener(){

                                public void onClick(View view) {
                                    dialog.dismiss();
                                }
                            });
                            ((Button)dialog.findViewById(2131362018)).setOnClickListener(new View.OnClickListener(){

                                public void onClick(View view) {
                                    dialog.dismiss();
                                    String string = MyHelper.getValue(editText.getText().toString());
                                    if (string.trim().length() == 0) {
                                        int n = n13;
                                        if (n == 1) {
                                            for (int i = 0; i < arrayList.size(); ++i) {
                                                if (((TabularItems.RowContent)arrayList.get((int)i)).colPosition != n15) continue;
                                                arrayList.remove(i);
                                                break;
                                            }
                                        }
                                    } else if (n13 == -1) {
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add((Object)new TabularItems.RowContent(new TabularItems(), n15, string));
                                        ((TabularItems.RowProperties)TabularContent.this.rowProperties.get(i)).setRowContents((ArrayList<TabularItems.RowContent>)arrayList);
                                    } else {
                                        int n = n13;
                                        if (n == 0) {
                                            arrayList.add((Object)new TabularItems.RowContent(new TabularItems(), n15, string));
                                        } else {
                                            for (int i = 0; i < arrayList.size(); ++i) {
                                                if (((TabularItems.RowContent)arrayList.get((int)i)).colPosition != n15) continue;
                                                arrayList.remove(i);
                                                break;
                                            }
                                            arrayList.add((Object)new TabularItems.RowContent(new TabularItems(), n15, string));
                                        }
                                    }
                                    TabularContent.this.updateViews();
                                }
                            });
                        }

                    };
                    textView.setOnClickListener(onClickListener);
                    linearLayout3.addView((View)textView);
                } else {
                    linearLayout3 = linearLayout2;
                }
                n9 = n10 + 1;
                linearLayout2 = linearLayout3;
                n3 = -2;
                n2 = 16843534;
                n = 5;
            }
            LinearLayout linearLayout4 = linearLayout2;
            this.lloutList.addView((View)linearLayout4);
            n3 = -2;
            n2 = 16843534;
            n = 5;
        }
        this.tabularItems.setColProperties(this.colProperties);
        this.tabularItems.setRowProperties(this.rowProperties);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    protected void addHorizontalLine(final boolean var1_1, final int var2_2) {
        block9 : {
            block5 : {
                block8 : {
                    block7 : {
                        block6 : {
                            var3_3 = new Dialog((Context)this);
                            var3_3.getWindow().requestFeature(1);
                            var3_3.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
                            var3_3.setContentView(2131558527);
                            var3_3.show();
                            ((TextView)var3_3.findViewById(2131363151)).setText((CharSequence)this.getString(2131820587));
                            var5_4 = (AppCompatImageView)var3_3.findViewById(2131362150);
                            var6_5 = (AppCompatImageView)var3_3.findViewById(2131362385);
                            var7_6 = (AppCompatButton)var3_3.findViewById(2131362003);
                            var8_7 = (RadioButton)var3_3.findViewById(2131362875);
                            var9_8 = (RadioButton)var3_3.findViewById(2131362877);
                            var10_9 = (RadioButton)var3_3.findViewById(2131362895);
                            var11_10 = (RadioButton)var3_3.findViewById(2131362901);
                            var12_11 = (RadioButton)var3_3.findViewById(2131362878);
                            var13_12 = (RadioButton)var3_3.findViewById(2131362874);
                            var14_13 = (Button)var3_3.findViewById(2131362011);
                            var15_14 = (EditText)var3_3.findViewById(2131362224);
                            var8_7.setText((CharSequence)" ---- (Dashed)");
                            var9_8.setText((CharSequence)" .... (Dotted)");
                            var10_9.setText((CharSequence)" **** (Starred)");
                            var11_10.setText((CharSequence)" ____ (Solid Underline)");
                            var16_15 = new StringBuilder();
                            var16_15.append(" ");
                            var16_15.append(this.getString(2131820845));
                            var12_11.setText((CharSequence)var16_15.toString());
                            var12_11.setVisibility(0);
                            var19_16 = new View.OnClickListener(){

                                public void onClick(View view) {
                                    var9_8.setChecked(false);
                                    var10_9.setChecked(false);
                                    var12_11.setChecked(false);
                                    var13_12.setChecked(false);
                                }
                            };
                            var8_7.setOnClickListener(var19_16);
                            var20_17 = new View.OnClickListener(){

                                public void onClick(View view) {
                                    var8_7.setChecked(false);
                                    var10_9.setChecked(false);
                                    var12_11.setChecked(false);
                                    var13_12.setChecked(false);
                                }
                            };
                            var9_8.setOnClickListener(var20_17);
                            var21_18 = new View.OnClickListener(){

                                public void onClick(View view) {
                                    var9_8.setChecked(false);
                                    var8_7.setChecked(false);
                                    var12_11.setChecked(false);
                                    var13_12.setChecked(false);
                                }
                            };
                            var10_9.setOnClickListener(var21_18);
                            var22_19 = new View.OnClickListener(){

                                public void onClick(View view) {
                                    var9_8.setChecked(false);
                                    var8_7.setChecked(false);
                                    var10_9.setChecked(false);
                                    var13_12.setChecked(false);
                                }
                            };
                            var12_11.setOnClickListener(var22_19);
                            var23_20 = new View.OnClickListener(){

                                public void onClick(View view) {
                                    var9_8.setChecked(false);
                                    var8_7.setChecked(false);
                                    var10_9.setChecked(false);
                                    var12_11.setChecked(false);
                                }
                            };
                            var13_12.setOnClickListener(var23_20);
                            var5_4.setOnClickListener(new View.OnClickListener(){

                                public void onClick(View view) {
                                    var3_3.dismiss();
                                }
                            });
                            var7_6.setOnClickListener(new View.OnClickListener(){

                                public void onClick(View view) {
                                    if (var7_6.isSelected()) {
                                        var7_6.setTextColor(TabularContent.this.getResources().getColor(2131099821));
                                    } else {
                                        var7_6.setTextColor(-1);
                                    }
                                    AppCompatButton appCompatButton = var7_6;
                                    appCompatButton.setSelected(true ^ appCompatButton.isSelected());
                                }
                            });
                            var24_21 = new View.OnClickListener(){

                                public void onClick(View view) {
                                    TabularContent tabularContent = TabularContent.this;
                                    MyHelper.getInputDialog((Context)tabularContent, tabularContent.getString(2131820854), "", 0, 1, "", TabularContent.this.getString(2131821107), TabularContent.this.getString(2131820727), true, new TextBoxInputs(){

                                        public void NegativeMethod() {
                                        }

                                        public void PositiveMethod(String string) {
                                            if (string.trim().length() != 0 && string.length() == 1) {
                                                var9_8.setChecked(false);
                                                var8_7.setChecked(false);
                                                var10_9.setChecked(false);
                                                var12_11.setChecked(false);
                                                var13_12.setVisibility(0);
                                                var13_12.setChecked(true);
                                                var15_14.setText((CharSequence)string);
                                                var15_14.setVisibility(0);
                                                var14_13.setVisibility(8);
                                            }
                                        }
                                    });
                                }

                            };
                            var14_13.setOnClickListener(var24_21);
                            var14_13.setVisibility(0);
                            if (!var1_1) break block5;
                            var32_22 = ((TabularItems.RowProperties)this.rowProperties.get((int)var2_2)).bold;
                            var33_23 = ((TabularItems.RowProperties)this.rowProperties.get((int)var2_2)).horizontalLineChar;
                            var30_24 = var8_7;
                            var30_24.setChecked(false);
                            if (var33_23.trim().length() != 0) break block6;
                            var27_25 = var12_11;
                            var34_26 = true;
                            var27_25.setChecked(var34_26);
                            break block7;
                        }
                        var27_25 = var12_11;
                        var34_26 = true;
                        var35_31 = var33_23.substring(0, (int)var34_26);
                        if (!var35_31.equals((Object)"-")) break block8;
                        var30_24.setChecked(var34_26);
                    }
                    var25_27 = var15_14;
                    var26_28 = var13_12;
                    var28_29 = var10_9;
                    ** GOTO lbl69
                }
                if (var35_31.equals((Object)"*")) {
                    var28_29 = var10_9;
                    var28_29.setChecked(var34_26);
                    var25_27 = var15_14;
                    var26_28 = var13_12;
lbl69: // 2 sources:
                    var29_30 = var9_8;
                } else {
                    var28_29 = var10_9;
                    if (var35_31.equals((Object)".")) {
                        var29_30 = var9_8;
                        var29_30.setChecked(var34_26);
                        var25_27 = var15_14;
                        var26_28 = var13_12;
                    } else {
                        var29_30 = var9_8;
                        var14_13.setVisibility(8);
                        var26_28 = var13_12;
                        var26_28.setVisibility(0);
                        var25_27 = var15_14;
                        var25_27.setVisibility(0);
                        var25_27.setText((CharSequence)var35_31);
                        var26_28.setChecked(var34_26);
                    }
                }
                if (var32_22 == var34_26) {
                    var7_6.callOnClick();
                }
                break block9;
            }
            var25_27 = var15_14;
            var26_28 = var13_12;
            var27_25 = var12_11;
            var28_29 = var10_9;
            var29_30 = var9_8;
            var30_24 = var8_7;
        }
        var31_32 = new View.OnClickListener(){

            /*
             * Enabled aggressive block sorting
             */
            public void onClick(View view) {
                String string;
                var3_3.dismiss();
                int n = var7_6.isSelected();
                if (var30_24.isChecked()) {
                    string = "---";
                } else if (var28_29.isChecked()) {
                    string = "***";
                } else if (var29_30.isChecked()) {
                    string = "...";
                } else if (var27_25.isChecked()) {
                    string = " ";
                } else if (var26_28.isChecked()) {
                    string = MyHelper.getValue(var25_27.getText().toString());
                    if (string.trim().length() == 0 || string.length() != 1) {
                        string = ".";
                    }
                } else {
                    string = "";
                }
                String string2 = string;
                if (var1_1) {
                    ArrayList<TabularItems.RowProperties> arrayList = TabularContent.this.rowProperties;
                    int n2 = var2_2;
                    TabularItems.RowProperties rowProperties = new TabularItems.RowProperties(new TabularItems(), 1, n, 0, 0, string2, null);
                    arrayList.set(n2, (Object)rowProperties);
                } else {
                    ArrayList<TabularItems.RowProperties> arrayList = TabularContent.this.rowProperties;
                    TabularItems.RowProperties rowProperties = new TabularItems.RowProperties(new TabularItems(), 1, n, 0, 0, string2, null);
                    arrayList.add((Object)rowProperties);
                }
                TabularContent.this.updateViews();
            }
        };
        var6_5.setOnClickListener(var31_32);
    }

    protected void createProgressDialog() {
        if (this.progressBarDialog == null) {
            Dialog dialog;
            this.progressBarDialog = dialog = new Dialog((Context)this);
            dialog.getWindow().requestFeature(1);
            this.progressBarDialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
            this.progressBarDialog.setContentView(2131558534);
            this.progressBarDialog.setCancelable(false);
        }
    }

    public void onBackPressed() {
        this.saveNExit();
    }

    /*
     * Exception decompiling
     */
    protected void onCreate(Bundle var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl151 : ALOAD_0 : trying to set 1 previously set to 0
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

}

