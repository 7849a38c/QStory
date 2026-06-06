package com.google.android.material.textfield;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import androidx.compose.ui.platform.RunnableC1898;
import androidx.fragment.app.AbstractC2313;
import androidx.fragment.app.AbstractComponentCallbacksC2338;
import androidx.fragment.app.C2332;
import androidx.fragment.app.C2358;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractC4343;
import lin.xposed.hook.javaplugin.view.C5546;
import lin.xposed.hook.javaplugin.view.ViewOnClickListenerC5543;
import lin.xposed.hook.view.main.MainSettingActivity;
import lin.xposed.hook.view.main.itemview.info.DirectoryUiInfo;
import p007.C6141;
import p008.C6147;
import p008.C6148;
import p010.AbstractC6151;
import p010.AbstractC6154;
import p011.RunnableC6160;
import p011.ViewOnClickListenerC6159;
import p026.AbstractC6289;
import p027.DialogC6296;
import p028.C6297;
import p028.C6298;
import p033.AbstractC6329;
import p035.AbstractC6336;
import p035.C6333;
import p035.C6341;
import p038.C6373;
import p038.ViewOnClickListenerC6372;
import p043.C6444;
import p193.C7823;
import p251.C8173;
import p257.C8194;
import p257.C8201;
import p257.C8204;
import p257.C8224;
import p257.C8229;
import p257.C8236;
import p257.RunnableC8233;
import p316.C8672;
import p319.C8697;
import p320.C8705;
import p320.C8707;
import p320.C8709;
import p321.C8718;
import p324.C8745;
import p327.C8770;
import p335.AbstractC8800;
import p352.C8869;
import p352.C8877;
import p356.C8904;
import top.suzhelan.qstory.hook.item.C5889;
import top.suzhelan.qstory.hook.item.C5890;
import top.suzhelan.qstory.hook.item.C5919;
import top.suzhelan.qstory.hook.item.ViewOnClickListenerC5903;
import top.suzhelan.qstory.hook.item.chat.C5837;
import top.suzhelan.qstory.hook.item.chat.C5841;
import top.suzhelan.qstory.hook.item.chat.C5854;
import top.suzhelan.qstory.hook.item.chat.C5863;
import top.suzhelan.qstory.hook.item.chat.ViewOnClickListenerC5830;
import top.suzhelan.qstory.hook.item.chat.ViewOnClickListenerC5839;

/* JADX INFO: renamed from: com.google.android.material.textfield.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3182 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f10683;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f10684;

    public /* synthetic */ ViewOnClickListenerC3182(Object obj, int i) {
        this.f10684 = i;
        this.f10683 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListenerMo11192;
        int i = this.f10684;
        int i2 = 4;
        int i3 = 0;
        Object obj = this.f10683;
        switch (i) {
            case 0:
                C3178 c3178 = (C3178) obj;
                EditText editText = c3178.f10675;
                if (editText == null) {
                    return;
                }
                Editable text = editText.getText();
                if (view.hasFocus()) {
                    c3178.f10675.requestFocus();
                }
                if (text != null) {
                    text.clear();
                }
                c3178.m7268();
                return;
            case 1:
                ((C3198) obj).m7289();
                return;
            case 2:
                C3188 c3188 = (C3188) obj;
                EditText editText2 = c3188.f10738;
                if (editText2 == null) {
                    return;
                }
                int selectionEnd = editText2.getSelectionEnd();
                EditText editText3 = c3188.f10738;
                i = (editText3 == null || !(editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) ? 0 : 1;
                EditText editText4 = c3188.f10738;
                if (i != 0) {
                    editText4.setTransformationMethod(null);
                } else {
                    editText4.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
                if (selectionEnd >= 0) {
                    c3188.f10738.setSelection(selectionEnd);
                }
                c3188.m7268();
                return;
            case 3:
                C5919 c5919 = (C5919) obj;
                if (c5919.f16103 == null) {
                    c5919.f16103 = new C6298(AbstractC3056.m6668(-3540397090043874995L), AbstractC3056.m6668(-3540397077158973107L));
                }
                Context context = view.getContext();
                DialogC6296 dialogC6296 = new DialogC6296(context);
                dialogC6296.m11800(dialogC6296.m11801());
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.set_redpacket_params, (ViewGroup) null, false);
                ((TextView) viewInflate.findViewById(R.id.tv_grabHbParamTitle)).setText(AbstractC3056.m6668(-3540398365649161907L));
                EditText editText5 = (EditText) viewInflate.findViewById(R.id.delay_hb_edit);
                EditText editText6 = (EditText) viewInflate.findViewById(R.id.redpack_blacklistTroop);
                EditText editText7 = (EditText) viewInflate.findViewById(R.id.redpack_blacklistText);
                EditText editText8 = (EditText) viewInflate.findViewById(R.id.hb_reply);
                EditText editText9 = (EditText) viewInflate.findViewById(R.id.hb_reply_delay);
                EditText editText10 = (EditText) viewInflate.findViewById(R.id.hb_average);
                CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.grab_hb_toast);
                CheckBox checkBox2 = (CheckBox) viewInflate.findViewById(R.id.ordinary_hb_checkbox);
                CheckBox checkBox3 = (CheckBox) viewInflate.findViewById(R.id.exclusive_hb_checkbox);
                Button button = (Button) viewInflate.findViewById(R.id.save_red_pack_param_btn);
                editText5.setText(String.valueOf(Long.parseLong(String.valueOf(c5919.f16103.m11807(0, AbstractC3056.m6668(-3540398309814587059L))))));
                editText6.setText((CharSequence) c5919.f16103.m11807(null, AbstractC3056.m6668(-3540398850980466355L)));
                editText7.setText((CharSequence) c5919.f16103.m11807(null, AbstractC3056.m6668(-3540398769376087731L)));
                editText8.setText((CharSequence) c5919.f16103.m11807(null, AbstractC3056.m6668(-3540398726426414771L)));
                editText9.setText(String.valueOf(Long.parseLong(String.valueOf(c5919.f16103.m11807(0, AbstractC3056.m6668(-3540398666296872627L))))));
                editText10.setText(String.valueOf(Long.parseLong(String.valueOf(c5919.f16103.m11807(0, AbstractC3056.m6668(-3540398619052232371L))))));
                C6298 c6298 = c5919.f16103;
                String strM6668 = AbstractC3056.m6668(-3540396913950215859L);
                Boolean bool = Boolean.TRUE;
                checkBox.setChecked(((Boolean) c6298.m11807(bool, strM6668)).booleanValue());
                checkBox2.setChecked(((Boolean) c5919.f16103.m11807(bool, AbstractC3056.m6668(-3540396888180412083L))).booleanValue());
                checkBox3.setChecked(((Boolean) c5919.f16103.m11807(Boolean.FALSE, AbstractC3056.m6668(-3540396832345837235L))).booleanValue());
                button.setOnClickListener(new ViewOnClickListenerC5903(c5919, editText5, editText6, editText7, editText8, editText9, editText10, checkBox, checkBox2, checkBox3, dialogC6296));
                dialogC6296.setContentView(viewInflate);
                dialogC6296.show();
                return;
            case 4:
                C5889 c5889 = (C5889) obj;
                Context context2 = view.getContext();
                AbstractC3056.m6668(-3540424766813130419L);
                context2.getClass();
                String[] strArr = (String[]) c5889.f16061.keySet().toArray(new String[0]);
                C8201 c8201M13700 = C8201.m13700();
                c8201M13700.f22614 = AbstractC3056.m6668(-3540626501427023539L);
                c8201M13700.m13709();
                c8201M13700.m13710(strArr);
                c8201M13700.f22608 = new C5890(c5889);
                c8201M13700.m13713();
                return;
            case 5:
                C5854 c5854 = (C5854) obj;
                int i4 = C5854.f16010;
                Context context3 = AbstractC6336.f17458;
                AbstractC3056.m6668(-3540586833109077683L);
                context3.getClass();
                AbstractC3056.m6668(-3540495801277238963L);
                C8224 c8224 = new C8224();
                c8224.f22614 = AbstractC3056.m6668(-3540586386432478899L);
                c8224.mo13703();
                c8224.f22626 = AbstractC3056.m6668(-3540586326302936755L);
                c8224.mo13703();
                c8224.f22627 = c5854.m11201();
                c8224.mo13703();
                c8224.f22629 = AbstractC3056.m6668(-3540436273030516403L);
                c8224.mo13703();
                c8224.f22625 = AbstractC3056.m6668(-3540471070855548595L);
                c8224.mo13703();
                c8224.f22623 = new C5863(c5854, i3);
                c8224.m13713();
                return;
            case 6:
                C5841 c5841 = (C5841) obj;
                if (c5841.f16000 == null) {
                    c5841.f16000 = new C6297(AbstractC3056.m6668(-3540593967049756339L));
                }
                Context context4 = view.getContext();
                AbstractC3056.m6668(-3540424766813130419L);
                context4.getClass();
                DialogC6296 dialogC62962 = new DialogC6296(context4);
                View viewInflate2 = LayoutInflater.from(context4).inflate(R.layout.repetition_params, (ViewGroup) null, false);
                CheckBox checkBox4 = (CheckBox) viewInflate2.findViewById(R.id.repetition_doubleClick);
                C6297 c6297 = c5841.f16000;
                c6297.getClass();
                Object objM11807 = c6297.m11807(Boolean.FALSE, AbstractC3056.m6668(-3540591106601537203L));
                AbstractC3056.m6668(-3540660732316372659L);
                objM11807.getClass();
                checkBox4.setChecked(((Boolean) objM11807).booleanValue());
                EditText editText11 = (EditText) viewInflate2.findViewById(R.id.repetition_size);
                C6297 c62972 = c5841.f16000;
                c62972.getClass();
                editText11.setText(String.valueOf((Integer) c62972.m11807(26, AbstractC3056.m6668(-3540593988524592819L))));
                ((Button) viewInflate2.findViewById(R.id.repetition_save)).setOnClickListener(new ViewOnClickListenerC5830(editText11, dialogC62962, c5841, context4, checkBox4, 0));
                dialogC62962.setContentView(viewInflate2);
                dialogC62962.show();
                return;
            case 7:
                C5837 c5837 = (C5837) obj;
                if (c5837.f15985 == null) {
                    c5837.f15985 = new C6297(AbstractC3056.m6668(-3540592858948193971L));
                }
                Context context5 = view.getContext();
                AbstractC3056.m6668(-3540424766813130419L);
                context5.getClass();
                DialogC6296 dialogC62963 = new DialogC6296(context5);
                View viewInflate3 = LayoutInflater.from(context5).inflate(R.layout.repetition_params, (ViewGroup) null, false);
                CheckBox checkBox5 = (CheckBox) viewInflate3.findViewById(R.id.repetition_doubleClick);
                C6297 c62973 = c5837.f15985;
                c62973.getClass();
                Object objM118072 = c62973.m11807(Boolean.FALSE, AbstractC3056.m6668(-3540591106601537203L));
                AbstractC3056.m6668(-3540660732316372659L);
                objM118072.getClass();
                checkBox5.setChecked(((Boolean) objM118072).booleanValue());
                EditText editText12 = (EditText) viewInflate3.findViewById(R.id.repetition_size);
                C6297 c62974 = c5837.f15985;
                c62974.getClass();
                editText12.setText(String.valueOf((Integer) c62974.m11807(50, AbstractC3056.m6668(-3540593988524592819L))));
                ((Button) viewInflate3.findViewById(R.id.repetition_save)).setOnClickListener(new ViewOnClickListenerC5839(editText12, dialogC62963, checkBox5, c5837, 0));
                dialogC62963.setContentView(viewInflate3);
                dialogC62963.show();
                return;
            case 8:
                AbstractC6289 abstractC6289 = ((C6141) obj).f16752;
                if (abstractC6289 == null || (onClickListenerMo11192 = abstractC6289.mo11192()) == null) {
                    return;
                }
                onClickListenerMo11192.onClick(view);
                return;
            case 9:
                DirectoryUiInfo directoryUiInfo = (DirectoryUiInfo) obj;
                try {
                    Context context6 = view.getContext();
                    MainSettingActivity mainSettingActivity = context6 instanceof MainSettingActivity ? (MainSettingActivity) context6 : null;
                    if (mainSettingActivity == null) {
                        return;
                    }
                    String itemName = directoryUiInfo.getItemName();
                    AbstractC3056.m6668(-3540420871277792947L);
                    itemName.getClass();
                    mainSettingActivity.setTitleCenterText(itemName);
                    Bundle bundle = new Bundle();
                    bundle.putString(AbstractC3056.m6668(-3540444858670141107L), directoryUiInfo.getItemName());
                    AbstractC2313 abstractC2313M4449 = C6147.f16766.m4449();
                    AbstractC3056.m6668(-3540421330839293619L);
                    AbstractComponentCallbacksC2338 abstractComponentCallbacksC2338M4365 = abstractC2313M4449.m4365(directoryUiInfo.getItemName());
                    if (abstractComponentCallbacksC2338M4365 == null) {
                        abstractComponentCallbacksC2338M4365 = new C6148(directoryUiInfo);
                        abstractComponentCallbacksC2338M4365.m4429(bundle);
                    }
                    C2332 c2332 = new C2332(abstractC2313M4449);
                    c2332.f6845 = R.anim.slide_in_from_right;
                    c2332.f6844 = R.anim.slide_out_to_left;
                    c2332.f6843 = R.anim.fragment_pop_enter;
                    c2332.f6842 = R.anim.fragment_pop_exit;
                    if (!c2332.f6854) {
                        throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
                    }
                    c2332.f6855 = true;
                    c2332.f6858 = null;
                    MainSettingActivity.Companion.getClass();
                    c2332.m4421(R.id.itemList_container, abstractComponentCallbacksC2338M4365, directoryUiInfo.getItemName());
                    c2332.m4418(false);
                    return;
                } catch (Exception e) {
                    AbstractC6154.m11575(e);
                    return;
                }
            case 10:
                MainSettingActivity.setTitleBarAttribute$lambda$1((MainSettingActivity) obj, view);
                return;
            case 11:
                ((C6148) obj).m4433().onBackPressed();
                return;
            case 12:
                AbstractC8800.f24774.execute(new RunnableC6160((ViewOnClickListenerC6159) obj, i3));
                return;
            case 13:
                C8672.m14359(view.getContext(), ((C6333) obj).f17454);
                AbstractC6151.m11561(AbstractC3056.m6668(-3540505456363720371L));
                return;
            case 14:
                C8672.m14359(view.getContext(), ((C6341) obj).f17469);
                AbstractC6151.m11561(AbstractC3056.m6668(-3540505456363720371L));
                return;
            case 15:
                AbstractC6329.m11882((Context) obj);
                return;
            case 16:
                C6373 c6373 = (C6373) obj;
                Context context7 = view.getContext();
                DialogC6296 dialogC62964 = new DialogC6296(context7);
                View viewInflate4 = LayoutInflater.from(context7).inflate(R.layout.text_send_change, (ViewGroup) null, false);
                EditText editText13 = (EditText) viewInflate4.findViewById(R.id.messageTextPrefix_edit);
                C6297 c62975 = c6373.f17512;
                editText13.setText((CharSequence) c62975.m11806(AbstractC3056.m6668(-3540528417258884787L)));
                EditText editText14 = (EditText) viewInflate4.findViewById(R.id.messageTextSuffix_edit);
                editText14.setText((CharSequence) c62975.m11806(AbstractC3056.m6668(-3540528387194113715L)));
                EditText editText15 = (EditText) viewInflate4.findViewById(R.id.time_format);
                editText15.setText((CharSequence) c62975.m11806(AbstractC3056.m6668(-3540528339949473459L)));
                ((Button) viewInflate4.findViewById(R.id.save_send_text_btn)).setOnClickListener(new ViewOnClickListenerC6372(c6373, editText13, editText14, editText15, dialogC62964));
                dialogC62964.setContentView(viewInflate4);
                dialogC62964.show();
                return;
            case 17:
                ((DialogC6296) obj).dismiss();
                return;
            case 18:
                C6444 c6444 = (C6444) obj;
                if (c6444.f17681 == null) {
                    c6444.f17681 = new C6297(AbstractC3056.m6668(-3540485411751349939L));
                }
                Context context8 = view.getContext();
                DialogC6296 dialogC62965 = new DialogC6296(context8);
                View viewInflate5 = LayoutInflater.from(context8).inflate(R.layout.set_at_text_summary, (ViewGroup) null, false);
                EditText editText16 = (EditText) viewInflate5.findViewById(R.id.at_text_summary_edit);
                editText16.setText((String) c6444.f17681.m11806(AbstractC3056.m6668(-3540516661933395635L)));
                ((Button) viewInflate5.findViewById(R.id.save_at_text_summary_btn)).setOnClickListener(new ViewOnClickListenerC5543(c6444, editText16, dialogC62965, i2));
                dialogC62965.setContentView(viewInflate5);
                dialogC62965.show();
                return;
            case 19:
                ((C8236) obj).m13745();
                C8194 c8194M13689 = C8194.m13689(AbstractC3056.m6668(-3540565126344363699L));
                c8194M13689.f22575 = new C8173(12);
                c8194M13689.m13693();
                new Thread(new RunnableC1898(13)).start();
                return;
            case 20:
                C8709 c8709 = (C8709) obj;
                int i5 = C8709.f24571;
                C8877 c8877 = new C8877(new C2358(c8709, 23));
                c8877.m14519(c8709.f24573.m14641(String.class, AbstractC3056.m6668(-3540414342927503027L)));
                c8877.f25027.mo13704(AbstractC3056.m6668(-3540414570560769715L));
                c8877.m14518();
                return;
            case 21:
                C8707 c8707 = (C8707) obj;
                C8877 c88772 = new C8877(new C2358(c8707, 24));
                c88772.m14519(c8707.f24567.m14641(String.class, AbstractC3056.m6668(-3540414342927503027L)));
                c88772.f25027.mo13704(AbstractC3056.m6668(-3540414570560769715L));
                c88772.m14518();
                return;
            case 22:
                C8705 c8705 = (C8705) obj;
                C8877 c88773 = new C8877(new C2358(c8705, 25));
                c88773.m14519(c8705.f24563.m14641(String.class, AbstractC3056.m6668(-3540414342927503027L)));
                c88773.f25027.mo13704(AbstractC3056.m6668(-3540414570560769715L));
                c88773.m14518();
                return;
            case 23:
                int i6 = C8718.f24583;
                C8204.m13711(AbstractC3056.m6668(-3540412655005355699L), AbstractC3056.m6668(-3540412710839930547L)).mo13701(AbstractC3056.m6668(-3540488323739176627L), new C8697((C8718) obj, i));
                return;
            case 24:
                ((C8745) obj).f24652.m14384();
                return;
            case 25:
                String str = C8770.f24708;
                C8204.m13711(AbstractC3056.m6668(-3540600637133967027L) + C8770.f24709, AbstractC3056.m6668(-3540600667198738099L)).mo13701(AbstractC3056.m6668(-3540601053745794739L), new C8697((C8770) obj, 2));
                return;
            case 26:
                C8229 c8229 = (C8229) obj;
                if (c8229 != null) {
                    AbstractC3737.m8043(new RunnableC8233(c8229, i));
                    return;
                }
                return;
            case 27:
                C8869 c8869 = (C8869) obj;
                LinkedHashMap linkedHashMap = c8869.f25008.f25066;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (((Boolean) entry.getValue()).booleanValue()) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                List listM8804 = AbstractC4343.m8804(linkedHashMap2.keySet());
                if (listM8804.isEmpty()) {
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540764743539379891L));
                    return;
                }
                C8204 c8204 = new C8204();
                c8204.f22614 = AbstractC3056.m6668(-3540436775541690035L);
                c8204.mo13703();
                c8204.f22626 = AbstractC3056.m6668(-3540767462253678259L) + listM8804.size() + AbstractC3056.m6668(-3540767415009038003L);
                c8204.mo13703();
                c8204.mo13701(AbstractC3056.m6668(-3540436775541690035L), new C5546(c8869, 3, listM8804));
                c8204.f22629 = AbstractC3056.m6668(-3540436273030516403L);
                c8204.mo13703();
                c8204.m13713();
                return;
            case 28:
                C7823 c7823 = (C7823) obj;
                LinkedHashMap linkedHashMap3 = ((C8904) c7823.f21369).f25089;
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
                    if (((Boolean) entry2.getValue()).booleanValue()) {
                        linkedHashMap4.put(entry2.getKey(), entry2.getValue());
                    }
                }
                List listM88042 = AbstractC4343.m8804(linkedHashMap4.keySet());
                if (listM88042.isEmpty()) {
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540767977649753779L));
                    return;
                }
                C8204 c82042 = new C8204();
                c82042.f22614 = AbstractC3056.m6668(-3540767934700080819L);
                c82042.mo13703();
                c82042.f22626 = AbstractC3056.m6668(-3540767913225244339L) + listM88042.size() + AbstractC3056.m6668(-3540767883160473267L);
                c82042.mo13703();
                c82042.mo13701(AbstractC3056.m6668(-3540767934700080819L), new C5546(c7823, i2, listM88042));
                c82042.f22629 = AbstractC3056.m6668(-3540436273030516403L);
                c82042.mo13703();
                c82042.m13713();
                return;
            default:
                ((Switch) obj).setChecked(!r0.isChecked());
                return;
        }
    }
}
