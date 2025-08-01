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
 *  android.webkit.WebView
 *  androidx.appcompat.widget.AppCompatImageView
 *  androidx.recyclerview.widget.RecyclerView
 *  androidx.recyclerview.widget.RecyclerView$Adapter
 *  androidx.recyclerview.widget.RecyclerView$ViewHolder
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.util.ArrayList
 *  mate.bluetoothprint.interfaces.BorderSelected
 *  mate.bluetoothprint.model.Borders
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package mate.bluetoothprint.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import mate.bluetoothprint.interfaces.BorderSelected;
import mate.bluetoothprint.model.Borders;
import org.json.JSONException;
import org.json.JSONObject;

public class BorderSelectAdapter
extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private Activity activity;
    String borderRadius = "";
    BorderSelected borderSelected;
    Context context;
    String firstColor = "000000";
    private ArrayList<Borders> items;
    String padding = "";
    int thickness = 5;
    int wrapContent = 0;

    public BorderSelectAdapter(Activity activity, Context context, ArrayList<Borders> arrayList, int n, String string, String string2, int n2, BorderSelected borderSelected) {
        this.activity = activity;
        this.context = context;
        this.items = arrayList;
        this.thickness = n;
        this.padding = string2;
        this.borderRadius = string;
        this.wrapContent = n2;
        this.borderSelected = borderSelected;
    }

    static /* synthetic */ ArrayList access$100(BorderSelectAdapter borderSelectAdapter) {
        return borderSelectAdapter.items;
    }

    static /* synthetic */ Activity access$200(BorderSelectAdapter borderSelectAdapter) {
        return borderSelectAdapter.activity;
    }

    public void changeBorderRadius(String string) {
        this.borderRadius = string;
        this.notifyDataSetChanged();
    }

    public void changePadding(String string) {
        this.padding = string;
        this.notifyDataSetChanged();
    }

    public void changeThickness(int n) {
        this.thickness = n;
        this.notifyDataSetChanged();
    }

    public void changeWrapContent(int n) {
        this.wrapContent = n;
        this.notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.items.size();
    }

    public void onBindViewHolder(final RecyclerView.ViewHolder viewHolder, final int n) {
        new Thread(new Runnable(){

            /*
             * Unable to fully structure code
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Lifted jumps to return sites
             */
            public void run() {
                block51 : {
                    block43 : {
                        block50 : {
                            block49 : {
                                block46 : {
                                    block44 : {
                                        block38 : {
                                            block47 : {
                                                block48 : {
                                                    block42 : {
                                                        block41 : {
                                                            block40 : {
                                                                block39 : {
                                                                    var1_1 = viewHolder;
                                                                    if (var1_1 instanceof ItemViewHolder == false) return;
                                                                    var2_2 = (ItemViewHolder)var1_1;
                                                                    switch (((Borders)BorderSelectAdapter.access$100((BorderSelectAdapter)BorderSelectAdapter.this).get((int)n)).type) {
                                                                        default: {
                                                                            var3_3 = "none";
                                                                            ** break;
                                                                        }
                                                                        case 10: {
                                                                            var3_3 = "transparent";
                                                                            ** break;
                                                                        }
                                                                        case 9: {
                                                                            var3_3 = "dotted dashed solid double";
                                                                            ** break;
                                                                        }
                                                                        case 8: {
                                                                            var3_3 = "outset";
                                                                            ** break;
                                                                        }
                                                                        case 7: {
                                                                            var3_3 = "inset";
                                                                            ** break;
                                                                        }
                                                                        case 6: {
                                                                            var3_3 = "ridge";
                                                                            ** break;
                                                                        }
                                                                        case 5: {
                                                                            var3_3 = "groove";
                                                                            ** break;
                                                                        }
                                                                        case 4: {
                                                                            var3_3 = "double";
                                                                            ** break;
                                                                        }
                                                                        case 3: {
                                                                            var3_3 = "solid";
                                                                            ** break;
                                                                        }
                                                                        case 2: {
                                                                            var3_3 = "dashed";
                                                                            ** break;
                                                                        }
                                                                        case 1: 
                                                                    }
                                                                    var3_3 = "dotted";
lbl37: // 11 sources:
                                                                    var4_4 = var3_3;
                                                                    var5_5 = BorderSelectAdapter.this.padding.trim().length();
                                                                    var6_6 = "";
                                                                    if (var5_5 == 0) break block46;
                                                                    var10_7 = var2_2;
                                                                    var81_8 = new JSONObject(BorderSelectAdapter.this.padding);
                                                                    var83_9 = var81_8.has("0") != false ? var81_8.getInt("0") : 0;
                                                                    var84_10 = var81_8.has("1") != false ? var81_8.getInt("1") : 1;
                                                                    if (var84_10 != 0) break block38;
                                                                    var85_11 = var81_8.has("2") != false ? var81_8.getInt("2") : 0;
                                                                    if (var81_8.has("3")) {
                                                                        var110_12 = var81_8.getInt("3");
                                                                        var11_13 = var4_4;
                                                                        var86_14 = var110_12;
                                                                        break block39;
                                                                    }
                                                                    var11_13 = var4_4;
                                                                    var86_14 = 0;
                                                                }
                                                                if (var81_8.has("4")) {
                                                                    var109_15 = var81_8.getInt("4");
                                                                    var7_16 = "8";
                                                                    var87_17 = var109_15;
                                                                    break block40;
                                                                }
                                                                var7_16 = "8";
                                                                var87_17 = 0;
                                                            }
                                                            var88_18 = var81_8.has("5") != false ? var81_8.getInt("5") : 0;
                                                            if (var85_11 <= 0) break block41;
                                                            var8_19 = "9";
                                                            var104_20 = new StringBuilder();
                                                            var104_20.append(var6_6);
                                                            var9_21 = "6";
                                                            try {
                                                                var104_20.append(" padding-left: ");
                                                                var104_20.append(var85_11);
                                                                var104_20.append("px;");
                                                                var12_22 = var104_20.toString();
                                                                break block42;
                                                            }
                                                            catch (JSONException var82_27) {
                                                                break block44;
                                                            }
                                                            catch (JSONException var82_23) {}
                                                            break block47;
                                                        }
                                                        var8_19 = "9";
                                                        var9_21 = "6";
                                                        var12_22 = var6_6;
                                                    }
                                                    if (var87_17 <= 0) ** GOTO lbl96
                                                    try {
                                                        var99_30 = new StringBuilder();
                                                        var99_30.append(var12_22);
                                                        var99_30.append(" padding-top: ");
                                                        var99_30.append(var87_17);
                                                        var99_30.append("px;");
                                                        var12_22 = var99_30.toString();
lbl96: // 2 sources:
                                                        if (var88_18 > 0) {
                                                            var89_31 = new StringBuilder();
                                                            var89_31.append(var12_22);
                                                            var89_31.append(" padding-bottom: ");
                                                            var89_31.append(var88_18);
                                                            var89_31.append("px;");
                                                            var12_22 = var89_31.toString();
                                                        }
                                                        if (var86_14 > 0) {
                                                            var94_32 = new StringBuilder();
                                                            var94_32.append(var12_22);
                                                            var94_32.append(" padding-right: ");
                                                            var94_32.append(var86_14);
                                                            var94_32.append("px;");
                                                            var12_22 = var94_32.toString();
                                                        }
                                                        break block43;
                                                    }
                                                    catch (JSONException var82_29) {}
                                                    catch (JSONException var82_24) {}
                                                    break block48;
                                                    catch (JSONException var82_25) {
                                                        var7_16 = "8";
                                                    }
                                                }
                                                var8_19 = "9";
                                            }
                                            var9_21 = "6";
                                            break block44;
                                        }
                                        var7_16 = "8";
                                        var8_19 = "9";
                                        var9_21 = "6";
                                        var11_13 = var4_4;
                                        if (var83_9 > 0) {
                                            var111_33 = new StringBuilder();
                                            var111_33.append(var6_6);
                                            var111_33.append(" padding: ");
                                            var111_33.append(var83_9);
                                            var111_33.append("px;");
                                            var12_22 = var111_33.toString();
                                            break block43;
                                        }
                                        break block49;
                                        catch (JSONException var82_28) {
                                            var7_16 = "8";
                                            var8_19 = "9";
                                            var9_21 = "6";
                                            var11_13 = var4_4;
                                        }
                                    }
                                    var12_22 = var6_6;
                                    break block50;
                                }
                                var7_16 = "8";
                                var8_19 = "9";
                                var9_21 = "6";
                                var10_7 = var2_2;
                                var11_13 = var4_4;
                            }
                            var12_22 = var6_6;
                            break block43;
                        }
                        var82_26.printStackTrace();
                    }
                    if (BorderSelectAdapter.this.borderRadius.trim().length() != 0) {
                        block45 : {
                            try {
                                var32_34 = new JSONObject(BorderSelectAdapter.this.borderRadius);
                                var34_35 = var32_34.has("0") != false ? var32_34.getInt("0") : 0;
                                var35_36 = var32_34.has("1") != false ? var32_34.getInt("1") : 1;
                                if (var35_36 == 0) {
                                    var36_37 = var32_34.has("2") != false ? var32_34.getInt("2") : 0;
                                    var37_38 = var32_34.has("3") != false ? var32_34.getInt("3") : 0;
                                    var38_39 = var32_34.has("4") != false ? var32_34.getInt("4") : 0;
                                    var39_40 = var32_34.has("5") != false ? var32_34.getInt("5") : 0;
                                    var40_41 = var32_34.has("7") != false ? var32_34.getInt("7") : 0;
                                    var41_42 = var9_21;
                                    var42_43 = var32_34.has(var41_42) != false ? var32_34.getInt(var41_42) : 0;
                                    var43_44 = var8_19;
                                    var44_45 = var32_34.has(var43_44) != false ? var32_34.getInt(var43_44) : 0;
                                    var45_46 = var7_16;
                                    var46_48 = var32_34.has(var45_46) != false ? (var75_47 = var32_34.getInt(var45_46)) : 0;
                                    if (var36_37 > 0 || var37_38 > 0) {
                                        var47_49 = new StringBuilder();
                                        var47_49.append(var6_6);
                                        var47_49.append(" border-top-left-radius: ");
                                        var47_49.append(var36_37);
                                        var47_49.append("px ");
                                        var47_49.append(var37_38);
                                        var47_49.append("px;");
                                        var6_6 = var47_49.toString();
                                    }
                                    break block45;
                                }
                                var76_53 = new StringBuilder();
                                var76_53.append(" border-radius: ");
                                var76_53.append(var34_35);
                                var76_53.append("px;");
                                var6_6 = var80_54 = var76_53.toString();
                            }
                            catch (JSONException var33_55) {
                                var33_55.printStackTrace();
                            }
                            break block51;
                        }
                        if (var38_39 > 0 || var39_40 > 0) {
                            var54_50 = new StringBuilder();
                            var54_50.append(var6_6);
                            var54_50.append(" border-top-right-radius: ");
                            var54_50.append(var38_39);
                            var54_50.append("px ");
                            var54_50.append(var39_40);
                            var54_50.append("px;");
                            var6_6 = var54_50.toString();
                        }
                        if (var42_43 > 0 || var40_41 > 0) {
                            var61_51 = new StringBuilder();
                            var61_51.append(var6_6);
                            var61_51.append(" border-bottom-left-radius: ");
                            var61_51.append(var42_43);
                            var61_51.append("px ");
                            var61_51.append(var40_41);
                            var61_51.append("px;");
                            var6_6 = var61_51.toString();
                        }
                        if (var46_48 > 0 || var44_45 > 0) {
                            var68_52 = new StringBuilder();
                            var68_52.append(var6_6);
                            var68_52.append(" border-bottom-right-radius: ");
                            var68_52.append(var46_48);
                            var68_52.append("px ");
                            var68_52.append(var44_45);
                            var68_52.append("px;");
                            var6_6 = var68_52.toString();
                        }
                    }
                }
                var13_56 = BorderSelectAdapter.this.wrapContent == 1 ? "span" : "div";
                var14_57 = new StringBuilder();
                var14_57.append("<!DOCTYPE html>\n<html lang=\"en\">\n  <head>\n  <style type=\"text/css\">\n  body {padding:10px;text-align:center;}  </style>\n  </head>\n  <body>\n  <center><");
                var14_57.append(var13_56);
                var14_57.append(" style=\"border-style:");
                var14_57.append(var11_13);
                var14_57.append("; border-width:");
                var14_57.append(BorderSelectAdapter.this.thickness);
                var14_57.append("px; border-color:#");
                var14_57.append(BorderSelectAdapter.this.firstColor);
                var14_57.append("; ");
                var14_57.append(var6_6);
                var14_57.append(var12_22);
                var14_57.append("\">");
                var14_57.append(((Borders)BorderSelectAdapter.access$100((BorderSelectAdapter)BorderSelectAdapter.this).get((int)n)).description);
                var14_57.append("</");
                var14_57.append(var13_56);
                var14_57.append("></center>\n  </body>\n</html>");
                var31_58 = var14_57.toString();
                BorderSelectAdapter.access$200(BorderSelectAdapter.this).runOnUiThread(new Runnable(){

                    public void run() {
                        var10_7.myView.loadDataWithBaseURL(null, var31_58, "text/html", "utf-8", null);
                        var10_7.imgCheck.setOnClickListener(new View.OnClickListener(){

                            public void onClick(View view) {
                                if (BorderSelectAdapter.this.borderSelected != null) {
                                    BorderSelectAdapter.this.borderSelected.selected(((Borders)BorderSelectAdapter.access$100((BorderSelectAdapter)BorderSelectAdapter.this).get((int)n)).type);
                                }
                            }
                        });
                    }

                });
            }

        }).start();
    }

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int n) {
        return new ItemViewHolder(LayoutInflater.from((Context)viewGroup.getContext()).inflate(2131558478, viewGroup, false));
    }

    private static class ItemViewHolder
    extends RecyclerView.ViewHolder {
        AppCompatImageView imgCheck;
        WebView myView;

        private ItemViewHolder(View view) {
            super(view);
            this.imgCheck = (AppCompatImageView)view.findViewById(2131362343);
            this.myView = (WebView)view.findViewById(2131362775);
        }
    }

}

