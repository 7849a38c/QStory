package top.suzhelan.qstory.hook.item;

import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import com.bumptech.glide.AbstractC3056;
import p010.AbstractC6151;
import p027.DialogC6296;
import p028.C6298;
import p322.C8723;
import p391.C9111;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC5903 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ Object f16077;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ DialogC6296 f16078;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ EditText f16079;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final /* synthetic */ EditText f16080;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ EditText f16081;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f16082;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f16083;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final /* synthetic */ EditText f16084;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f16085;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ EditText f16086;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ EditText f16087;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16088 = 1;

    public /* synthetic */ ViewOnClickListenerC5903(EditText editText, EditText editText2, EditText editText3, EditText editText4, EditText editText5, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, EditText editText6, DialogC6296 dialogC6296) {
        this.f16086 = editText;
        this.f16087 = editText2;
        this.f16081 = editText3;
        this.f16080 = editText4;
        this.f16084 = editText5;
        this.f16085 = checkBox;
        this.f16082 = checkBox2;
        this.f16083 = checkBox3;
        this.f16077 = checkBox4;
        this.f16079 = editText6;
        this.f16078 = dialogC6296;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f16088;
        DialogC6296 dialogC6296 = this.f16078;
        EditText editText = this.f16079;
        Object obj = this.f16077;
        CheckBox checkBox = this.f16083;
        CheckBox checkBox2 = this.f16082;
        CheckBox checkBox3 = this.f16085;
        EditText editText2 = this.f16084;
        EditText editText3 = this.f16080;
        EditText editText4 = this.f16081;
        EditText editText5 = this.f16087;
        EditText editText6 = this.f16086;
        switch (i) {
            case 0:
                C5919 c5919 = (C5919) obj;
                String string = editText6.getText().toString();
                boolean zIsEmpty = TextUtils.isEmpty(string);
                C6298 c6298 = c5919.f16103;
                if (zIsEmpty) {
                    c6298.m11803(0L, AbstractC3056.m6668(-3540398309814587059L));
                } else {
                    c6298.m11803(Long.valueOf(string), AbstractC3056.m6668(-3540398309814587059L));
                }
                c5919.f16103.m11803(editText5.getText().toString(), AbstractC3056.m6668(-3540398850980466355L));
                c5919.f16103.m11803(editText4.getText().toString(), AbstractC3056.m6668(-3540398769376087731L));
                c5919.f16103.m11803(editText3.getText().toString(), AbstractC3056.m6668(-3540398726426414771L));
                String string2 = editText2.getText().toString();
                boolean zIsEmpty2 = TextUtils.isEmpty(string2);
                C6298 c62982 = c5919.f16103;
                if (zIsEmpty2) {
                    c62982.m11803(0L, AbstractC3056.m6668(-3540398666296872627L));
                } else {
                    c62982.m11803(Long.valueOf(string2), AbstractC3056.m6668(-3540398666296872627L));
                }
                String string3 = editText.getText().toString();
                boolean zIsEmpty3 = TextUtils.isEmpty(string3);
                C6298 c62983 = c5919.f16103;
                if (zIsEmpty3) {
                    c62983.m11803(0L, AbstractC3056.m6668(-3540398619052232371L));
                } else {
                    c62983.m11803(Long.valueOf(string3), AbstractC3056.m6668(-3540398619052232371L));
                }
                c5919.f16103.m11803(Boolean.valueOf(checkBox3.isChecked()), AbstractC3056.m6668(-3540396913950215859L));
                c5919.f16103.m11803(Boolean.valueOf(checkBox2.isChecked()), AbstractC3056.m6668(-3540396888180412083L));
                c5919.f16103.m11803(Boolean.valueOf(checkBox.isChecked()), AbstractC3056.m6668(-3540396832345837235L));
                c5919.f16103.mo11802();
                AbstractC6151.m11561(AbstractC3056.m6668(-3540485295787232947L));
                dialogC6296.dismiss();
                break;
            default:
                CheckBox checkBox4 = (CheckBox) obj;
                C9111 c9111 = C8723.f24596;
                AbstractC3056.m6668(-3540420927112367795L);
                view.getClass();
                String string4 = editText6.getText().toString();
                if (TextUtils.isEmpty(string4)) {
                    c9111.m14638(0L, AbstractC3056.m6668(-3540398309814587059L));
                } else {
                    c9111.m14638(Long.valueOf(Long.parseLong(string4)), AbstractC3056.m6668(-3540398309814587059L));
                }
                c9111.m14638(editText5.getText().toString(), AbstractC3056.m6668(-3540398850980466355L));
                c9111.m14638(editText4.getText().toString(), AbstractC3056.m6668(-3540398769376087731L));
                c9111.m14638(editText3.getText().toString(), AbstractC3056.m6668(-3540398726426414771L));
                String string5 = editText2.getText().toString();
                if (TextUtils.isEmpty(string5)) {
                    c9111.m14638(0L, AbstractC3056.m6668(-3540635928880238259L));
                } else {
                    c9111.m14638(Long.valueOf(Long.parseLong(string5)), AbstractC3056.m6668(-3540635928880238259L));
                }
                c9111.m14638(Boolean.valueOf(checkBox3.isChecked()), AbstractC3056.m6668(-3540396913950215859L));
                c9111.m14638(Boolean.valueOf(checkBox2.isChecked()), AbstractC3056.m6668(-3540635563808018099L));
                c9111.m14638(Boolean.valueOf(checkBox.isChecked()), AbstractC3056.m6668(-3540396888180412083L));
                c9111.m14638(Boolean.valueOf(checkBox4.isChecked()), AbstractC3056.m6668(-3540396832345837235L));
                String string6 = editText.getText().toString();
                if (TextUtils.isEmpty(string6)) {
                    c9111.m14638(0L, AbstractC3056.m6668(-3540398619052232371L));
                } else {
                    c9111.m14638(Long.valueOf(Long.parseLong(string6)), AbstractC3056.m6668(-3540398619052232371L));
                }
                AbstractC6151.m11561(AbstractC3056.m6668(-3540485295787232947L));
                dialogC6296.dismiss();
                break;
        }
    }

    public /* synthetic */ ViewOnClickListenerC5903(C5919 c5919, EditText editText, EditText editText2, EditText editText3, EditText editText4, EditText editText5, EditText editText6, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, DialogC6296 dialogC6296) {
        this.f16077 = c5919;
        this.f16086 = editText;
        this.f16087 = editText2;
        this.f16081 = editText3;
        this.f16080 = editText4;
        this.f16084 = editText5;
        this.f16079 = editText6;
        this.f16085 = checkBox;
        this.f16082 = checkBox2;
        this.f16083 = checkBox3;
        this.f16078 = dialogC6296;
    }
}
