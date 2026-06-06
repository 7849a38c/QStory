package p033;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.appcompat.app.RunnableC0099;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3065;
import com.bumptech.glide.C3060;
import com.bumptech.glide.C3061;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.bumptech.glide.ComponentCallbacks2C3063;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.util.C3763;
import com.lxj.xpopup.core.C3783;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import lin.xposed.hook.view.main.itemview.ViewOnClickListenerC5561;
import p035.AbstractC6336;

/* JADX INFO: renamed from: 飘花落叶言世哲楪兰子苏.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6329 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static C6323 f17445;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static String f17446 = AbstractC3056.m6668(-3540498958078201523L);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static boolean m11881(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static void m11882(Context context) {
        AbstractC3065.m6858(context);
        C6323 c6323 = new C6323(new C3763(context, 1));
        f17445 = c6323;
        C3783 c3783 = new C3783();
        c3783.f11809 = true;
        c6323.popupInfo = c3783;
        c6323.show();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m11883(Context context, String str, String str2) {
        f17446 = AbstractC3056.m6668(-3540498958078201523L);
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.emo_pre_save, (ViewGroup) null);
        final ImageView imageView = (ImageView) linearLayout.findViewById(R.id.emo_pre_container);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        C6325 c6325 = new C6325();
        c6325.f17439 = str;
        c6325.f17441 = 2;
        c6325.f17440 = str2.toUpperCase(Locale.ROOT);
        if (str.startsWith(AbstractC3056.m6668(-3540499920150875827L))) {
            AbstractC6320.f17425.submit(new RunnableC0099(c6325, 11, new RunnableC0099(c6325, 12, imageView)));
        } else {
            c6325.f17442 = str;
            ((C3061) ComponentCallbacks2C3057.m6720(AbstractC6336.f17458).m6754(new File(c6325.f17442)).m6554()).m6744(imageView);
        }
        ArrayList<String> arrayListM11879 = AbstractC6324.m11879();
        RadioGroup radioGroup = (RadioGroup) linearLayout.findViewById(R.id.emo_pre_list_choser);
        for (String str3 : arrayListM11879) {
            RadioButton radioButton = new RadioButton(context);
            radioButton.setText(str3);
            radioButton.setTextSize(16.0f);
            radioButton.setTextColor(context.getResources().getColor(R.color.font_plugin, null));
            radioButton.setOnCheckedChangeListener(new C6319(str3, 0));
            radioGroup.addView(radioButton);
        }
        ((Button) linearLayout.findViewById(R.id.createNew)).setOnClickListener(new ViewOnClickListenerC5561(context, 3, radioGroup));
        new AlertDialog.Builder(context, m11881(context) ? 2 : 3).setTitle(AbstractC3056.m6668(-3540471092330385075L)).setView(linearLayout).setNeutralButton(AbstractC3056.m6668(-3540471070855548595L), new DialogInterfaceOnClickListenerC6318(c6325, str2)).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: 飘花落叶言世哲楪兰子苏.飘花落叶言子楪世兰苏哲
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                ComponentCallbacks2C3063 componentCallbacks2C3063M6720 = ComponentCallbacks2C3057.m6720(AbstractC6336.f17458);
                componentCallbacks2C3063M6720.getClass();
                componentCallbacks2C3063M6720.m6750(new C3060(imageView));
            }
        }).show();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m11884(ArrayList arrayList, ArrayList arrayList2, Activity activity) {
        new AlertDialog.Builder(activity, m11881(activity) ? 2 : 3).setTitle(AbstractC3056.m6668(-3540471057970646707L)).setItems((CharSequence[]) arrayList2.toArray(new String[0]), new DialogInterfaceOnClickListenerC6316(arrayList, arrayList2, activity, 0)).setOnDismissListener(new DialogInterfaceOnDismissListenerC6326(0)).show();
    }
}
