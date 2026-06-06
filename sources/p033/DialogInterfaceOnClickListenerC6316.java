package p033;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import java.io.File;
import java.util.ArrayList;
import p010.AbstractC6151;

/* JADX INFO: renamed from: 飘花落叶言世哲楪兰子苏.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC6316 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ Object f17413;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f17414;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Object f17415;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f17416;

    public /* synthetic */ DialogInterfaceOnClickListenerC6316(Object obj, Object obj2, Object obj3, int i) {
        this.f17416 = i;
        this.f17415 = obj;
        this.f17413 = obj2;
        this.f17414 = obj3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f17416;
        Object obj = this.f17414;
        Object obj2 = this.f17413;
        Object obj3 = this.f17415;
        switch (i2) {
            case 0:
                AbstractC6329.m11883((Context) obj, (String) ((ArrayList) obj3).get(i), (String) ((ArrayList) obj2).get(i));
                break;
            case 1:
                RadioGroup radioGroup = (RadioGroup) obj2;
                Context context = (Context) obj;
                String string = ((EditText) obj3).getText().toString();
                if (TextUtils.isEmpty(string)) {
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540471380093193907L));
                } else {
                    String strM146 = AbstractC0053.m146(new StringBuilder(), AbstractC6324.f17438, string);
                    if (new File(strM146).exists()) {
                        AbstractC6151.m11561(AbstractC3056.m6668(-3540471350028422835L));
                    } else {
                        new File(strM146).mkdirs();
                        ArrayList<String> arrayListM11879 = AbstractC6324.m11879();
                        radioGroup.removeAllViews();
                        for (String str : arrayListM11879) {
                            RadioButton radioButton = new RadioButton(context);
                            radioButton.setText(str);
                            radioButton.setTextSize(16.0f);
                            radioButton.setTextColor(context.getResources().getColor(R.color.font_plugin, null));
                            radioButton.setOnCheckedChangeListener(new C6319(str, 1));
                            radioGroup.addView(radioButton);
                        }
                    }
                }
                break;
            default:
                StringBuilder sb = new StringBuilder();
                String str2 = AbstractC6324.f17438;
                File file = new File(AbstractC0053.m146(sb, str2, (String) obj2));
                StringBuilder sbM149 = AbstractC0053.m149(str2);
                sbM149.append(((EditText) obj).getText().toString());
                file.renameTo(new File(sbM149.toString()));
                ((C6323) obj3).dismiss();
                break;
        }
    }
}
