package lin.xposed.hook.javaplugin.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.C2473;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3065;
import com.davemorrissey.labs.subscaleview.R;
import io.ktor.client.plugins.AbstractC3932;
import java.util.ArrayList;
import kotlin.collections.AbstractC4344;
import kotlin.reflect.jvm.internal.AbstractC5061;
import lin.xposed.hook.javaplugin.view.PluginItemView;
import lin.xposed.hook.view.main.MainSettingActivity;
import lin.xposed.hook.view.main.itemview.ClearLoginInformation;
import lin.xposed.hook.view.main.itemview.ManageFriends;
import lin.xposed.hook.view.main.itemview.ManageTroops;
import lin.xposed.hook.view.main.itemview.NoticeLog;
import lin.xposed.hook.view.main.itemview.Update;
import lin.xposed.hook.view.main.itemview.UpdateLog;
import p007.AbstractC6133;
import p010.AbstractC6151;
import p027.DialogC6296;
import p038.C6394;
import p251.SharedPreferencesC8171;
import p253.AbstractC8186;
import p257.C8229;
import p273.AbstractC8336;
import p273.C8335;
import p316.C8672;
import p322.C8723;
import p325.InterfaceC8758;
import p329.C8783;
import p329.C8784;
import p356.C8906;
import p391.C9111;
import top.suzhelan.qstory.hook.item.ViewOnClickListenerC5903;
import top.suzhelan.qstory.hook.item.mcp.config.C5866;
import top.suzhelan.qstory.hook.item.mcp.config.C5867;
import top.suzhelan.qstory.hook.item.mcp.config.C5868;

/* JADX INFO: renamed from: lin.xposed.hook.javaplugin.dialog.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC5532 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f15280;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f15280) {
            case 0:
                PluginDialog.lambda$initViews$4(view);
                return;
            case 1:
                PluginDialog.lambda$setupPluginList$5(view);
                return;
            case 2:
                PluginItemView.lambda$bindPluginInfoData$1(view);
                return;
            case 3:
                ClearLoginInformation.getOnClick$lambda$0(view);
                return;
            case 4:
                ManageFriends.getOnClick$lambda$0(view);
                return;
            case 5:
                ManageTroops.getOnClick$lambda$0(view);
                return;
            case 6:
                NoticeLog.getOnClick$lambda$0(view);
                return;
            case 7:
                Update.lambda$showUpdateDialog$2(view);
                return;
            case 8:
                UpdateLog.getOnClick$lambda$0(view);
                return;
            case 9:
                Context context = view.getContext();
                AbstractC3056.m6668(-3540424766813130419L);
                context.getClass();
                AbstractC3056.m6668(-3540495801277238963L);
                DialogC6296 dialogC6296 = new DialogC6296(context);
                dialogC6296.m11800(dialogC6296.m11801());
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.set_redpacket_params, (ViewGroup) null, false);
                AbstractC3056.m6668(-3540553907889786547L);
                viewInflate.getClass();
                View viewFindViewById = viewInflate.findViewById(R.id.tv_grabHbParamTitle);
                AbstractC3056.m6668(-3540422292911967923L);
                viewFindViewById.getClass();
                ((TextView) viewFindViewById).setText(AbstractC3056.m6668(-3540554401811025587L));
                View viewFindViewById2 = viewInflate.findViewById(R.id.delay_hb_edit);
                AbstractC3056.m6668(-3540422292911967923L);
                viewFindViewById2.getClass();
                EditText editText = (EditText) viewFindViewById2;
                EditText editText2 = (EditText) AbstractC6133.m11537(viewInflate, R.id.redpack_blacklistTroop, -3540422292911967923L);
                EditText editText3 = (EditText) AbstractC6133.m11537(viewInflate, R.id.redpack_blacklistText, -3540422292911967923L);
                EditText editText4 = (EditText) AbstractC6133.m11537(viewInflate, R.id.hb_reply, -3540422292911967923L);
                EditText editText5 = (EditText) AbstractC6133.m11537(viewInflate, R.id.hb_reply_delay, -3540422292911967923L);
                CheckBox checkBox = (CheckBox) AbstractC6133.m11537(viewInflate, R.id.grab_hb_toast, -3540422292911967923L);
                CheckBox checkBox2 = (CheckBox) AbstractC6133.m11537(viewInflate, R.id.grab_fail_toast, -3540422292911967923L);
                CheckBox checkBox3 = (CheckBox) AbstractC6133.m11537(viewInflate, R.id.ordinary_hb_checkbox, -3540422292911967923L);
                CheckBox checkBox4 = (CheckBox) AbstractC6133.m11537(viewInflate, R.id.exclusive_hb_checkbox, -3540422292911967923L);
                EditText editText6 = (EditText) AbstractC6133.m11537(viewInflate, R.id.hb_average, -3540422292911967923L);
                Button button = (Button) AbstractC6133.m11537(viewInflate, R.id.save_red_pack_param_btn, -3540422292911967923L);
                C9111 c9111 = C8723.f24596;
                String strM6668 = AbstractC3056.m6668(-3540398309814587059L);
                c9111.getClass();
                SharedPreferencesC8171 sharedPreferencesC8171 = c9111.f25480;
                editText.setText(String.valueOf(Long.parseLong(String.valueOf(sharedPreferencesC8171.getInt(strM6668, 0)))));
                editText2.setText(c9111.m14639(AbstractC3056.m6668(-3540398850980466355L), AbstractC3056.m6668(-3540498958078201523L)));
                editText3.setText(c9111.m14639(AbstractC3056.m6668(-3540398769376087731L), AbstractC3056.m6668(-3540498958078201523L)));
                editText4.setText(c9111.m14639(AbstractC3056.m6668(-3540398726426414771L), AbstractC3056.m6668(-3540498958078201523L)));
                editText5.setText(String.valueOf(Long.parseLong(String.valueOf(sharedPreferencesC8171.getInt(AbstractC3056.m6668(-3540635928880238259L), 0)))));
                checkBox.setChecked(sharedPreferencesC8171.getBoolean(AbstractC3056.m6668(-3540396913950215859L), true));
                checkBox2.setChecked(sharedPreferencesC8171.getBoolean(AbstractC3056.m6668(-3540635563808018099L), false));
                checkBox3.setChecked(sharedPreferencesC8171.getBoolean(AbstractC3056.m6668(-3540396888180412083L), true));
                checkBox4.setChecked(sharedPreferencesC8171.getBoolean(AbstractC3056.m6668(-3540396832345837235L), false));
                editText6.setText(String.valueOf(Long.parseLong(String.valueOf(sharedPreferencesC8171.getInt(AbstractC3056.m6668(-3540398619052232371L), 0)))));
                button.setOnClickListener(new ViewOnClickListenerC5903(editText, editText2, editText3, editText4, editText5, checkBox, checkBox2, checkBox3, checkBox4, editText6, dialogC6296));
                dialogC6296.setContentView(viewInflate);
                dialogC6296.show();
                return;
            case 10:
                MainSettingActivity.setTitleBarAttribute$lambda$0(view);
                return;
            case 11:
                String str = C6394.f17548;
                if (C8672.m14359(view.getContext(), C6394.f17548)) {
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540507689746714291L));
                    return;
                } else {
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540507685451746995L));
                    return;
                }
            case 12:
                if (C8672.m14359(view.getContext(), AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540519891748802227L)))) {
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540507689746714291L));
                    return;
                } else {
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540507685451746995L));
                    return;
                }
            case 13:
                AbstractC6151.m11561(AbstractC3056.m6668(-3540524985580015283L));
                return;
            case 14:
                AbstractC6151.m11561(AbstractC3056.m6668(-3540524985580015283L));
                return;
            case 15:
                AbstractC3065.f9797.dismiss();
                return;
            case 16:
                if (C8672.m14359(view.getContext(), AbstractC5061.m10021().concat(AbstractC3056.m6668(-3540483375936851635L)))) {
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540507689746714291L));
                    return;
                } else {
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540507685451746995L));
                    return;
                }
            case 17:
                return;
            case 18:
                AbstractC6151.m11561(AbstractC3056.m6668(-3540408037915512499L));
                return;
            default:
                C5868 c5868 = C5866.f16023;
                Context context2 = view.getContext();
                AbstractC3056.m6668(-3540424766813130419L);
                context2.getClass();
                c5868.getClass();
                AbstractC3056.m6668(-3540495801277238963L);
                AbstractC3056.m6668(-3540495801277238963L);
                ArrayList arrayListM11213 = C5868.m11213();
                ArrayList arrayList = new ArrayList(AbstractC4344.m8832(arrayListM11213, 10));
                int i = 0;
                for (Object obj : arrayListM11213) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC8186.m13661();
                        throw null;
                    }
                    InterfaceC8758 interfaceC8758 = (InterfaceC8758) obj;
                    String id = interfaceC8758.getId();
                    String title = interfaceC8758.getTitle();
                    String strMo14417 = interfaceC8758.mo14417();
                    C5868 c58682 = C5866.f16023;
                    String id2 = interfaceC8758.getId();
                    c58682.getClass();
                    arrayList.add(new C5867(i, id, title, strMo14417, C5868.m11212(id2)));
                    i = i2;
                }
                C8906 c8906 = new C8906(new ArrayList(arrayList));
                C2473 c2473 = new C2473(new C8784(c8906));
                C8229 c8229M13735 = C8229.m13735();
                c8229M13735.f22722 = new C8783(c8906, c2473);
                c8229M13735.m13737();
                c8229M13735.f22725 = (int) (context2.getResources().getDisplayMetrics().widthPixels * 0.92f);
                c8229M13735.m13737();
                c8229M13735.f22717 = context2.getColor(R.color.mcp_config_mask);
                c8229M13735.m13737();
                c8229M13735.m13736();
                return;
        }
    }

    public /* synthetic */ ViewOnClickListenerC5532(int i) {
        this.f15280 = i;
    }

    public /* synthetic */ ViewOnClickListenerC5532(AbstractC8336 abstractC8336, C8335 c8335) {
        this.f15280 = 17;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    private final void m10772(View view) {
    }
}
