package lin.xposed.hook.view.main.itemview;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.compose.foundation.C1060;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import androidx.compose.foundation.lazy.C0755;
import androidx.compose.foundation.lazy.layout.C0679;
import androidx.compose.runtime.internal.C1251;
import androidx.recyclerview.widget.AbstractC2484;
import com.alibaba.fastjson2.JSONObject;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.dialogs.WaitDialog$TYPE;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.RunnableC3741;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.AbstractC4394;
import lin.xposed.hook.javaplugin.bean.GroupInfo;
import lin.xposed.hook.util.qq.CreateElement;
import lin.xposed.hook.util.qq.LegacyQQSendTool;
import lin.xposed.hook.util.qq.QQNTSendMsgUtils;
import lin.xposed.hook.util.qq.QQSessionUtils;
import p007.C6132;
import p007.C6140;
import p010.AbstractC6151;
import p027.DialogC6296;
import p028.C6297;
import p031.DialogC6307;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p033.AbstractC6329;
import p033.C6323;
import p033.C6325;
import p033.C6327;
import p033.DialogInterfaceOnClickListenerC6316;
import p038.C6415;
import p040.AbstractC6428;
import p052.InterfaceC6554;
import p053.AbstractC6557;
import p087.C7064;
import p217.AbstractC7964;
import p217.InterfaceC7959;
import p253.AbstractC8186;
import p257.C8194;
import p257.C8196;
import p257.C8229;
import p257.C8236;
import p257.RunnableC8233;
import p315.C8668;
import p319.C8681;
import p319.C8682;
import p319.C8687;
import p319.C8702;
import p341.C8812;
import p343.C8827;
import p356.AbstractC8892;
import p356.AbstractC8900;
import p356.C8893;
import p356.C8894;
import p356.C8895;
import p356.C8898;
import p356.C8899;
import p356.C8904;
import p356.C8906;
import p385.C9087;
import p386.C9091;
import p388.C9096;
import p388.C9102;
import top.suzhelan.plugin.sdk.online.entity.Message;
import top.suzhelan.plugin.sdk.online.net.PluginSdkConfig;
import top.suzhelan.plugin.sdk.online.presenter.C5806;
import top.suzhelan.qstory.hook.item.C5880;
import top.suzhelan.qstory.hook.item.mcp.config.C5866;
import top.suzhelan.qstory.hook.item.mcp.config.C5868;
import top.suzhelan.qstory.hook.plugin.entity.NewFriendInfo;
import top.suzhelan.qstory.ui.views.DialogXRecycleView;
import top.suzhelan.sticker.sdk.entity.OnlineStickerInfo;
import top.yukonga.miuix.kmp.utils.C6048;

/* JADX INFO: renamed from: lin.xposed.hook.view.main.itemview.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC5561 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f15331;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Object f15332;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f15333;

    public /* synthetic */ ViewOnClickListenerC5561(File file, DialogC6296 dialogC6296) {
        this.f15333 = 8;
        this.f15332 = file;
        this.f15331 = dialogC6296;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String strConcat;
        GroupInfo groupInfo;
        String str;
        int i = 1;
        int i2 = 0;
        switch (this.f15333) {
            case 0:
                Update.lambda$showUpdateDialog$3((DialogC6296) this.f15331, (View.OnClickListener) this.f15332, view);
                return;
            case 1:
                ((C6132) this.f15331).f16723.invoke((C6140) this.f15332);
                return;
            case 2:
                DialogC6307 dialogC6307 = (DialogC6307) this.f15331;
                String str2 = (String) this.f15332;
                C0679 c0679 = dialogC6307.f17391;
                if (c0679 != null) {
                    C6415 c6415 = (C6415) c0679.f1894;
                    TextView textView = ((DialogC6307) c0679.f1895).f17393;
                    if (!str2.equals(AbstractC3056.m6668(-3540532308499254963L))) {
                        Calendar calendar = Calendar.getInstance();
                        calendar.add(10, Integer.parseInt(str2.substring(0, str2.indexOf(AbstractC3056.m6668(-3540532514657685171L)))));
                        c6415.f17580.m11803(Long.valueOf(calendar.getTimeInMillis()), AbstractC3056.m6668(-3540532295614353075L));
                        textView.setText(AbstractC3056.m6668(-3540532183945203379L) + ((calendar.getTimeInMillis() - System.currentTimeMillis()) / 3600000) + AbstractC3056.m6668(-3540532716521148083L));
                        StringBuilder sb = new StringBuilder();
                        sb.append(AbstractC3056.m6668(-3540532501772783283L));
                        Date date = new Date(((Long) c6415.f17580.m11806(AbstractC3056.m6668(-3540532295614353075L))).longValue());
                        String strM6668 = AbstractC3056.m6668(-3540532484592914099L);
                        try {
                            strConcat = new SimpleDateFormat(strM6668).format(date);
                        } catch (Exception unused) {
                            strConcat = AbstractC3056.m6668(-3540532441643241139L).concat(strM6668);
                        }
                        sb.append(strConcat);
                        sb.append(AbstractC3056.m6668(-3540532982809120435L));
                        AbstractC6151.m11561(sb.toString());
                        break;
                    } else {
                        C6297 c6297 = c6415.f17580;
                        c6297.getClass();
                        c6297.f17380 = new JSONObject();
                        textView.setText(AbstractC3056.m6668(-3540532209715007155L));
                        AbstractC6151.m11561(AbstractC3056.m6668(-3540532561902325427L));
                    }
                    c6415.f17580.m11803(str2, AbstractC3056.m6668(-3540532265549582003L));
                    c6415.f17580.mo11802();
                    return;
                }
                return;
            case 3:
                Context context = (Context) this.f15331;
                RadioGroup radioGroup = (RadioGroup) this.f15332;
                EditText editText = new EditText(context);
                new AlertDialog.Builder(context, AbstractC6329.m11881(context) ? 2 : 3).setTitle(AbstractC3056.m6668(-3540471410157964979L)).setView(editText).setNeutralButton(AbstractC3056.m6668(-3540471401568030387L), new DialogInterfaceOnClickListenerC6316(editText, radioGroup, context, i)).show();
                return;
            case 4:
                C6323 c6323 = (C6323) this.f15331;
                String str3 = (String) this.f15332;
                C6323.f17429 = 0;
                c6323.m11877(str3);
                Iterator it = c6323.f17437.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).setBackgroundColor(c6323.getResources().getColor(R.color.bg_plugin, null));
                }
                view.setBackground(c6323.getResources().getDrawable(R.drawable.menu_item_base, null));
                return;
            case 5:
                C6327 c6327 = (C6327) this.f15331;
                C6325 c6325 = (C6325) this.f15332;
                if (c6325.f17441 == 2) {
                    return;
                }
                if (AbstractC6557.m12012()) {
                    Object objCreateEmojiElement = CreateElement.createEmojiElement(c6325.f17442);
                    try {
                        Object objM11826 = AbstractC6313.m11826(AbstractC6314.m11833(AbstractC3056.m6668(-3540518178056851123L)), AbstractC3056.m6668(-3540532965629251251L), objCreateEmojiElement);
                        AbstractC6313.m11832(objM11826, AbstractC3056.m6668(-3540516661933395635L), AbstractC3056.m6668(-3540471311373717171L));
                        AbstractC6313.m11832(objM11826, AbstractC3056.m6668(-3540516563149147827L), 0);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(objCreateEmojiElement);
                        QQNTSendMsgUtils.sendMsg(QQSessionUtils.getCurrentContact(), arrayList);
                    } catch (Exception e) {
                        C5880.m11235(e);
                        return;
                    }
                } else {
                    Object objBuilderPic = LegacyQQSendTool.MsgBuilder.builderPic(QQSessionUtils.getCurrentSessionInfo(), c6325.f17442);
                    LegacyQQSendTool.setPicText(objBuilderPic, AbstractC3056.m6668(-3540471311373717171L));
                    LegacyQQSendTool.sendPic(QQSessionUtils.getCurrentSessionInfo(), objBuilderPic);
                }
                c6327.f17444.setClickable(false);
                c6327.f17444.setOnTouchListener(null);
                String str4 = AbstractC6329.f17446;
                synchronized (AbstractC6329.class) {
                    C6323 c63232 = AbstractC6329.f17445;
                    if (c63232 != null) {
                        c63232.dismiss();
                    }
                    break;
                }
                return;
            case 6:
                C6415 c64152 = (C6415) this.f15331;
                Activity activity = (Activity) ((ImageView) this.f15332).getContext();
                c64152.f17580 = new C6297(AbstractC3056.m6668(-3540531947722002099L));
                DialogC6307 dialogC63072 = new DialogC6307(activity, new String[]{AbstractC3056.m6668(-3540532402988535475L), AbstractC3056.m6668(-3540532364333829811L), AbstractC3056.m6668(-3540532342858993331L), AbstractC3056.m6668(-3540532325679124147L), AbstractC3056.m6668(-3540532308499254963L)});
                TextView textView2 = dialogC63072.f17393;
                Long l = (Long) c64152.f17580.m11806(AbstractC3056.m6668(-3540532295614353075L));
                Date date2 = new Date();
                if (l == null || date2.getTime() > l.longValue()) {
                    C6297 c62972 = c64152.f17580;
                    c62972.getClass();
                    c62972.f17380 = new JSONObject();
                    c64152.f17580.m11803(AbstractC3056.m6668(-3540532308499254963L), AbstractC3056.m6668(-3540532265549582003L));
                    textView2.setText(AbstractC3056.m6668(-3540532209715007155L));
                } else {
                    long jLongValue = l.longValue() - date2.getTime();
                    long j = jLongValue / 3600000;
                    textView2.setText(AbstractC3056.m6668(-3540532183945203379L) + j + AbstractC3056.m6668(-3540532716521148083L) + ((jLongValue - (3600000 * j)) / 60000) + AbstractC3056.m6668(-3540532690751344307L));
                }
                dialogC63072.f17392 = (String) c64152.f17580.m11806(AbstractC3056.m6668(-3540532265549582003L));
                dialogC63072.f17391 = new C0679(c64152, 5, dialogC63072);
                dialogC63072.show();
                return;
            case 7:
                Dialog dialog = (Dialog) this.f15331;
                Context context2 = (Context) this.f15332;
                if (AbstractC6428.f17618.equals(AbstractC3056.m6668(-3540492588641701555L))) {
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540493078267973299L));
                    return;
                } else {
                    dialog.setContentView(AbstractC6428.m11935(dialog, context2, AbstractC6428.f17618));
                    return;
                }
            case 8:
                File file = (File) this.f15332;
                DialogC6296 dialogC6296 = (DialogC6296) this.f15331;
                AbstractC0455.m1161(file);
                dialogC6296.dismiss();
                return;
            case 9:
                AbstractC2484 abstractC2484 = (AbstractC2484) this.f15331;
                AbstractC7964 abstractC7964 = (AbstractC7964) this.f15332;
                int bindingAdapterPosition = abstractC2484.getBindingAdapterPosition();
                if (bindingAdapterPosition == -1) {
                    return;
                }
                view.getClass();
                InterfaceC7959 interfaceC7959 = abstractC7964.f22042;
                if (interfaceC7959 != null) {
                    interfaceC7959.mo1468(abstractC7964, view, bindingAdapterPosition);
                    return;
                }
                return;
            case 10:
                DialogXRecycleView dialogXRecycleView = (DialogXRecycleView) this.f15331;
                ImageView imageView = (ImageView) this.f15332;
                if (dialogXRecycleView.getVisibility() == 8) {
                    dialogXRecycleView.setVisibility(0);
                    imageView.setImageResource(android.R.drawable.arrow_up_float);
                    return;
                } else {
                    dialogXRecycleView.setVisibility(8);
                    imageView.setImageResource(android.R.drawable.arrow_down_float);
                    return;
                }
            case 11:
                ((C8702) this.f15331).f24546.invoke((File) this.f15332);
                return;
            case 12:
                List<C8687> list = (List) this.f15331;
                C8687 c8687 = (C8687) this.f15332;
                for (C8687 c86872 : list) {
                    c86872.f24497.setChecked(c86872 == c8687);
                }
                return;
            case 13:
                C8906 c8906 = (C8906) this.f15331;
                C8229 c8229 = (C8229) this.f15332;
                C5868 c5868 = C5866.f16023;
                ArrayList arrayListM14527 = c8906.m14527();
                c5868.getClass();
                C5868.m11209(arrayListM14527);
                C5868.m11211(c5868);
                AbstractC6151.m11561(AbstractC3056.m6668(-3540602350825918131L));
                if (c8229 != null) {
                    AbstractC3737.m8043(new RunnableC8233(c8229, i));
                    return;
                }
                return;
            case 14:
                TextView textView3 = (TextView) this.f15331;
                String str5 = (String) this.f15332;
                Object systemService = textView3.getContext().getSystemService(AbstractC3056.m6668(-3540502260908052147L));
                AbstractC3056.m6668(-3540602325056114355L);
                systemService.getClass();
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(AbstractC3056.m6668(-3540602556984348339L), str5));
                AbstractC6151.m11561(AbstractC3056.m6668(-3540603046610620083L));
                return;
            case 15:
                C8812 c8812 = (C8812) this.f15331;
                OnlineStickerInfo onlineStickerInfo = (OnlineStickerInfo) this.f15332;
                InterfaceC6554 interfaceC6554 = c8812.f24799;
                if (interfaceC6554 != null) {
                    interfaceC6554.invoke(onlineStickerInfo);
                    return;
                }
                return;
            case 16:
                ((C7064) ((C8827) this.f15331).f24836).invoke((File) this.f15332);
                return;
            case 17:
                C8668 c8668 = (C8668) this.f15331;
                C8895 c8895 = (C8895) this.f15332;
                int absoluteAdapterPosition = c8668.getAbsoluteAdapterPosition();
                if (absoluteAdapterPosition != -1) {
                    Object obj = c8895.f22043.get(absoluteAdapterPosition);
                    C8894 c8894 = obj instanceof C8894 ? (C8894) obj : null;
                    if (c8894 == null) {
                        return;
                    }
                    NewFriendInfo newFriendInfo = c8894.f25061;
                    String str6 = newFriendInfo.uin;
                    LinkedHashMap linkedHashMap = c8895.f25066;
                    linkedHashMap.put(str6, Boolean.valueOf(true ^ AbstractC4394.m8917(linkedHashMap.get(str6), Boolean.TRUE)));
                    c8895.m4794(absoluteAdapterPosition);
                    int i3 = newFriendInfo.categoryId;
                    for (Object obj2 : c8895.f22043) {
                        int i4 = i2 + 1;
                        if (i2 < 0) {
                            AbstractC8186.m13661();
                            throw null;
                        }
                        AbstractC8892 abstractC8892 = (AbstractC8892) obj2;
                        if ((abstractC8892 instanceof C8893) && ((C8893) abstractC8892).f25060 == i3) {
                            c8895.m4794(i2);
                        }
                        i2 = i4;
                    }
                    C0755 c0755 = c8895.f25065;
                    if (c0755 != null) {
                        c0755.invoke();
                        return;
                    }
                    return;
                }
                return;
            case 18:
                C8668 c86682 = (C8668) this.f15331;
                C8827 c8827 = (C8827) this.f15332;
                int absoluteAdapterPosition2 = c86682.getAbsoluteAdapterPosition();
                if (absoluteAdapterPosition2 == -1 || (groupInfo = (GroupInfo) c8827.f22043.get(absoluteAdapterPosition2)) == null || (str = groupInfo.GroupUin) == null) {
                    return;
                }
                ((LinkedHashMap) c8827.f24836).put(str, Boolean.valueOf(!AbstractC4394.m8917(r3.get(str), Boolean.TRUE)));
                c8827.m4794(absoluteAdapterPosition2);
                return;
            case 19:
                C8668 c86683 = (C8668) this.f15331;
                C8904 c8904 = (C8904) this.f15332;
                int absoluteAdapterPosition3 = c86683.getAbsoluteAdapterPosition();
                if (absoluteAdapterPosition3 != -1) {
                    Object obj3 = c8904.f22043.get(absoluteAdapterPosition3);
                    C8898 c8898 = obj3 instanceof C8898 ? (C8898) obj3 : null;
                    if (c8898 == null) {
                        return;
                    }
                    GroupInfo groupInfo2 = c8898.f25075;
                    boolean z = c8898.f25074;
                    if (z) {
                        return;
                    }
                    String str7 = groupInfo2.GroupUin;
                    c8904.f25089.put(str7, Boolean.valueOf(!AbstractC4394.m8917(r9.get(str7), Boolean.TRUE)));
                    c8904.m4794(absoluteAdapterPosition3);
                    if (z) {
                        i = 0;
                    } else if (groupInfo2.IsOwnerOrAdmin) {
                        i = 1;
                    }
                    for (Object obj4 : c8904.f22043) {
                        int i5 = i2 + 1;
                        if (i2 < 0) {
                            AbstractC8186.m13661();
                            throw null;
                        }
                        AbstractC8900 abstractC8900 = (AbstractC8900) obj4;
                        if ((abstractC8900 instanceof C8899) && ((C8899) abstractC8900).f25079 == i) {
                            c8904.m4794(i2);
                        }
                        i2 = i5;
                    }
                    C0755 c07552 = c8904.f25088;
                    if (c07552 != null) {
                        c07552.invoke();
                        return;
                    }
                    return;
                }
                return;
            case 20:
                C1251 c1251 = (C1251) this.f15331;
                C8827 c88272 = (C8827) this.f15332;
                EditText editText2 = (EditText) c1251.f3635;
                if (editText2 == null) {
                    AbstractC4394.m8918("inputEdit");
                    throw null;
                }
                Editable text = editText2.getText();
                if (text != null && text.length() != 0) {
                    C8194.m13689("正在发送");
                    C5806 c5806 = (C5806) c1251.f3628;
                    EditText editText3 = (EditText) c1251.f3635;
                    if (editText3 != null) {
                        c5806.m11165(editText3.getText().toString(), (String) c1251.f3629, new C1060(c1251, 14, c88272));
                        return;
                    } else {
                        AbstractC4394.m8918("inputEdit");
                        throw null;
                    }
                }
                C8194 c8194M13691 = C8194.m13691();
                if (c8194M13691 == null) {
                    new C8194();
                    return;
                }
                WaitDialog$TYPE waitDialog$TYPE = WaitDialog$TYPE.WARNING;
                c8194M13691.f22574 = "你还没有输入内容哦";
                if (c8194M13691.f22580 != waitDialog$TYPE) {
                    c8194M13691.f22578 = waitDialog$TYPE.ordinal();
                    c8194M13691.f22580 = waitDialog$TYPE;
                    if (c8194M13691.m13695() != null) {
                        C8196 c8196M13695 = c8194M13691.m13695();
                        c8196M13695.getClass();
                        AbstractC3737.m8043(new RunnableC3741(c8196M13695, 17, waitDialog$TYPE));
                    }
                }
                c8194M13691.m13693();
                if (c8194M13691.m13695() == null) {
                    c8194M13691.m13694();
                    return;
                }
                return;
            case 21:
                ((C6048) ((C8827) this.f15331).f24836).invoke((C9102) this.f15332);
                return;
            case 22:
                ((C9087) ((C8812) this.f15331).f24799).invoke((Message) this.f15332);
                return;
            case 23:
                C9096 c9096 = (C9096) this.f15331;
                C9091 c9091 = (C9091) this.f15332;
                C8194.m13689("下载中...");
                String str8 = PluginSdkConfig.getDOWNLOAD_DIR() + "/" + c9096.getPluginInfo().getName() + ".zip";
                c9091.f25401.m11160(c9096, str8, new C7064(c9091, 11, str8));
                return;
            default:
                C8668 c86684 = (C8668) this.f15331;
                C9096 c90962 = (C9096) this.f15332;
                Context context3 = c86684.itemView.getContext();
                context3.getClass();
                C1251 c12512 = new C1251(context3, c90962.getPluginInfo().getName(), c90962.getPluginId());
                int i6 = (int) (((double) context3.getResources().getDisplayMetrics().heightPixels) * 0.8d);
                C8236 c8236 = (C8236) c12512.f3627;
                c8236.f11585 = i6;
                c8236.m13744();
                c8236.f22771 = false;
                c8236.f22763 = new C8681(c12512);
                c8236.m13744();
                C8682 c8682 = new C8682(c12512, i);
                c8236.f22766 = c8682;
                if (c8236.f11579) {
                    c8682.mo8079(c8236.f22765);
                }
                c8236.m13742();
                return;
        }
    }

    public /* synthetic */ ViewOnClickListenerC5561(Object obj, int i, Object obj2) {
        this.f15333 = i;
        this.f15331 = obj;
        this.f15332 = obj2;
    }
}
