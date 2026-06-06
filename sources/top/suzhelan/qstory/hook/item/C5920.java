package top.suzhelan.qstory.hook.item;

import android.text.TextUtils;
import androidx.appcompat.app.RunnableC0099;
import androidx.fragment.app.RunnableC2346;
import com.alibaba.fastjson2.InterfaceC2915;
import com.alibaba.fastjson2.JSONObject;
import com.bumptech.glide.AbstractC3056;
import java.math.BigDecimal;
import java.math.RoundingMode;
import lin.xposed.hook.util.qq.QQEnvTool;
import lin.xposed.hook.util.qq.QQNTSendMsgUtils;
import lin.xposed.hook.util.qq.QQNTTroopTool;
import lin.xposed.hook.util.qq.QQSessionUtils;
import p007.AbstractC6133;
import p010.AbstractC6151;
import p028.C6298;
import p337.C8805;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5920 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ C8805 f16104;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C5919 f16105;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f16106;

    public /* synthetic */ C5920(C5919 c5919, C8805 c8805, int i) {
        this.f16106 = i;
        this.f16105 = c5919;
        this.f16104 = c8805;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m11258(String str) {
        int i = this.f16106;
        C8805 c8805 = this.f16104;
        C5919 c5919 = this.f16105;
        switch (i) {
            case 0:
                new Thread(new RunnableC2346(c5919, str, c8805, 4)).start();
                break;
            default:
                JSONObject jSONObjectM6316 = InterfaceC2915.m6316(str);
                if (jSONObjectM6316.getIntValue(AbstractC3056.m6668(-3540446104210656947L)) == 0) {
                    String string = jSONObjectM6316.getJSONObject(AbstractC3056.m6668(-3540484376664231603L)).getString(AbstractC3056.m6668(-3540397704224198323L));
                    String string2 = jSONObjectM6316.getJSONObject(AbstractC3056.m6668(-3540397678454394547L)).getString(AbstractC3056.m6668(-3540397626914786995L));
                    String str2 = c8805.f24784;
                    String strReplace = c8805.f24785.replace(AbstractC3056.m6668(-3540482418159144627L), AbstractC3056.m6668(-3540498958078201523L));
                    String groupName = QQNTTroopTool.getGroupName(str2);
                    String string3 = new BigDecimal(string2).divide(new BigDecimal(100)).setScale(2, RoundingMode.HALF_UP).toString();
                    StringBuilder sb = new StringBuilder();
                    AbstractC6133.m11544(-3540397596850015923L, sb, string3);
                    AbstractC6133.m11544(-3540397519540604595L, sb, strReplace);
                    AbstractC6133.m11544(-3540397506655702707L, sb, string);
                    String strM11557 = AbstractC6133.m11557(-3540400212485099187L, sb, groupName);
                    C6298 c6298 = c5919.f16103;
                    String strM6668 = AbstractC3056.m6668(-3540396913950215859L);
                    Boolean bool = Boolean.TRUE;
                    if (((Boolean) c6298.m11807(bool, strM6668)).booleanValue()) {
                        AbstractC6151.m11561(strM11557);
                    }
                    if (!TextUtils.isEmpty((CharSequence) c5919.f16103.m11807(null, AbstractC3056.m6668(-3540398726426414771L)))) {
                        new Thread(new RunnableC0099(c5919, 6, str2)).start();
                    }
                    if (((Boolean) c5919.f16103.m11807(bool, AbstractC3056.m6668(-3540400182420328115L))).booleanValue()) {
                        QQNTSendMsgUtils.sendText(QQSessionUtils.QQNT.getContact(1, QQEnvTool.getCurrentUin()), strM11557);
                    }
                    break;
                }
                break;
        }
    }
}
