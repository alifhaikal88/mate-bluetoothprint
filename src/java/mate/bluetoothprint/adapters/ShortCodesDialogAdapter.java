/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Dialog
 *  android.content.ClipData
 *  android.content.ClipboardManager
 *  android.content.Context
 *  android.content.res.Resources
 *  android.content.res.Resources$Theme
 *  android.graphics.drawable.Drawable
 *  android.os.Handler
 *  android.os.Looper
 *  android.text.Html
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.widget.BaseAdapter
 *  android.widget.LinearLayout
 *  android.widget.RelativeLayout
 *  android.widget.TextView
 *  androidx.core.content.res.ResourcesCompat
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  mate.bluetoothprint.adapters.ShortCodesDialogAdapter$
 *  mate.bluetoothprint.adapters.ShortCodesDialogAdapter$$ExternalSyntheticLambda0
 *  mate.bluetoothprint.adapters.ShortCodesDialogAdapter$$ExternalSyntheticLambda1
 *  mate.bluetoothprint.helpers.MyHelper
 *  mate.bluetoothprint.model.ShortCodeFields
 */
package mate.bluetoothprint.adapters;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import java.util.List;
import mate.bluetoothprint.adapters.ShortCodesDialogAdapter$;
import mate.bluetoothprint.helpers.MyHelper;
import mate.bluetoothprint.model.ShortCodeFields;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class ShortCodesDialogAdapter
extends BaseAdapter {
    private final Context context;
    private final Dialog dialog;
    private final List<ShortCodeFields> shortCodes;

    public ShortCodesDialogAdapter(Context context, Dialog dialog, List<ShortCodeFields> list) {
        this.context = context;
        this.dialog = dialog;
        this.shortCodes = list;
    }

    public int getCount() {
        return this.shortCodes.size();
    }

    public Object getItem(int n2) {
        return this.shortCodes.get(n2);
    }

    public long getItemId(int n2) {
        return ((ShortCodeFields)this.shortCodes.get((int)n2)).id;
    }

    public View getView(int n2, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from((Context)this.context).inflate(2131558690, viewGroup, false);
        }
        TextView textView = (TextView)view.findViewById(2131363135);
        TextView textView2 = (TextView)view.findViewById(2131363136);
        LinearLayout linearLayout = (LinearLayout)view.findViewById(2131362510);
        RelativeLayout relativeLayout = (RelativeLayout)view.findViewById(2131362960);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("#");
        stringBuilder.append(MyHelper.getValue((String)((ShortCodeFields)this.shortCodes.get((int)n2)).code));
        stringBuilder.append("#");
        String string2 = stringBuilder.toString();
        String string3 = MyHelper.getValue((String)((ShortCodeFields)this.shortCodes.get((int)n2)).description);
        textView.setText((CharSequence)string2);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("<small>");
        stringBuilder2.append(string3);
        stringBuilder2.append("</small>");
        textView2.setText((CharSequence)Html.fromHtml((String)stringBuilder2.toString()));
        linearLayout.setOnClickListener((View.OnClickListener)new $ExternalSyntheticLambda0(this, relativeLayout, string2));
        return view;
    }

    public /* synthetic */ void lambda$getView$0$mate-bluetoothprint-adapters-ShortCodesDialogAdapter() {
        this.dialog.dismiss();
    }

    public /* synthetic */ void lambda$getView$1$mate-bluetoothprint-adapters-ShortCodesDialogAdapter(RelativeLayout relativeLayout, String string2, View view) {
        relativeLayout.setBackground(ResourcesCompat.getDrawable((Resources)relativeLayout.getResources(), (int)2131231314, (Resources.Theme)relativeLayout.getContext().getTheme()));
        ((ClipboardManager)this.context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText((CharSequence)"code", (CharSequence)string2));
        Context context = this.context;
        MyHelper.showShortToast((Context)context, (String)context.getString(2131820755));
        new Handler(Looper.getMainLooper()).postDelayed((Runnable)new $ExternalSyntheticLambda1(this), 500L);
    }
}

