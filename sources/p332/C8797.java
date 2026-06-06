package p332;

import androidx.compose.runtime.C1334;
import androidx.compose.ui.text.C2031;
import androidx.compose.ui.text.font.C1988;
import com.bumptech.glide.AbstractC3056;
import java.util.ArrayList;
import kotlin.C5175;
import kotlin.reflect.jvm.internal.AbstractC5061;
import lin.xposed.hook.javaplugin.bean.GroupInfo;
import lin.xposed.hook.util.qq.QQEnvTool;
import p007.AbstractC6133;
import p052.InterfaceC6539;
import p087.C7099;
import p087.C7114;
import p087.C7131;
import p333.AbstractC8798;
import p345.AbstractC8834;
import p345.AbstractC8836;
import p345.AbstractC8838;
import p345.C8843;
import p346.AbstractC8846;
import p346.AbstractC8847;
import p351.AbstractC8867;
import p383.C8998;
import p392.AbstractC9118;
import p392.AbstractC9121;
import p392.C9122;
import top.suzhelan.qstory.entity.proto.InfoSyncPush;
import top.suzhelan.qstory.entity.proto.QQMessage;

/* JADX INFO: renamed from: 飘花落叶言苏世子兰楪哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8797 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f24770;

    public /* synthetic */ C8797(int i) {
        this.f24770 = i;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        boolean zBooleanValue;
        switch (this.f24770) {
            case 0:
                return InfoSyncPush.SyncContent.GroupSyncContent._childSerializers$_anonymous_();
            case 1:
                return InfoSyncPush.SyncRecallOperateInfo._childSerializers$_anonymous_();
            case 2:
                return InfoSyncPush.SyncRecallOperateInfo.SyncInfoBody._childSerializers$_anonymous_();
            case 3:
                return QQMessage.MessageBody.RichMsg._childSerializers$_anonymous_();
            case 4:
                for (GroupInfo groupInfo : AbstractC9121.m14669()) {
                    String str = groupInfo.GroupUin;
                    int i = AbstractC8846.f24953;
                    String strM11557 = AbstractC6133.m11557(-3540417761721470643L, new StringBuilder(), str);
                    if (AbstractC8847.m14487(str) && AbstractC8847.f24956.m14641(String.class, strM11557).contains(QQEnvTool.getCurrentUin())) {
                        zBooleanValue = true;
                    } else {
                        Object objM14667 = AbstractC9121.m14667(str);
                        C9122 c9122M14679 = C9122.m14679(objM14667);
                        c9122M14679.f25499 = AbstractC3056.m6668(-3540417577037876915L);
                        c9122M14679.f25501 = Boolean.TYPE;
                        zBooleanValue = ((Boolean) c9122M14679.m14680(objM14667, new Object[0])).booleanValue();
                    }
                    if (zBooleanValue) {
                        ArrayList arrayList = AbstractC8798.f24771;
                        String str2 = groupInfo.GroupUin;
                        AbstractC3056.m6668(-3540653160289029811L);
                        str2.getClass();
                        arrayList.add(str2);
                    }
                }
                return C5175.f14739;
            case 5:
                return AbstractC8834.m14471();
            case 6:
                C1334 c1334 = AbstractC8838.f24902;
                return Boolean.TRUE;
            case 7:
                return new C8843(new C2031(0L, AbstractC9121.m14668(17), null, 0L, 0L, 0, 0L, 16777213), new C2031(0L, AbstractC9121.m14668(17), null, 0L, 0L, 0, AbstractC9121.m14665(1.2f, 8589934592L), 16646141), new C2031(0L, AbstractC9121.m14668(16), null, 0L, 0L, 0, 0L, 16777213), new C2031(0L, AbstractC9121.m14668(14), null, 0L, 0L, 0, 0L, 16777213), new C2031(0L, AbstractC9121.m14668(17), null, 0L, 0L, 0, 0L, 16777213), new C2031(0L, AbstractC9121.m14668(13), null, 0L, 0L, 0, 0L, 16777213), new C2031(0L, AbstractC9121.m14668(11), null, 0L, 0L, 0, 0L, 16777213), new C2031(0L, AbstractC9121.m14668(17), null, 0L, 0L, 0, 0L, 16777213), new C2031(0L, AbstractC9121.m14668(16), null, 0L, 0L, 0, 0L, 16777213), new C2031(0L, AbstractC9121.m14668(14), C1988.f5872, 0L, 0L, 0, 0L, 16777209), new C2031(0L, AbstractC9121.m14668(32), null, 0L, 0L, 0, 0L, 16777213), new C2031(0L, AbstractC9121.m14668(24), null, 0L, 0L, 0, 0L, 16777213), new C2031(0L, AbstractC9121.m14668(20), null, 0L, 0L, 0, 0L, 16777213), new C2031(0L, AbstractC9121.m14668(18), null, 0L, 0L, 0, 0L, 16777213));
            case 8:
                C1334 c13342 = AbstractC8836.f24900;
                return null;
            case 9:
                Class clsM14655 = AbstractC9118.m14655(AbstractC3056.m6668(-3540782533293919923L));
                clsM14655.getClass();
                Object qRouteApi = QQEnvTool.getQRouteApi(clsM14655);
                qRouteApi.getClass();
                return (String) AbstractC5061.m10031(qRouteApi, AbstractC3056.m6668(-3540782309955620531L), new Object[0]);
            case 10:
                return AbstractC8867.f25003;
            case 11:
                return new C7099(C7114.f19058, 0);
            case 12:
                return new C7099(C8998.f25291, 0);
            default:
                return new C7099(C7131.f19093, 0);
        }
    }
}
