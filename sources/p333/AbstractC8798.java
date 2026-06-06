package p333;

import com.bumptech.glide.AbstractC3056;
import java.util.ArrayList;
import lin.xposed.hook.util.qq.QQEnvTool;
import lin.xposed.hook.util.qq.QQNTTroopTool;
import p007.AbstractC6133;
import p075.C6957;
import p348.InterfaceC8860;
import p349.C8861;

/* JADX INFO: renamed from: 飘花落叶言苏世子哲兰楪.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8798 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static ArrayList f24772 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final ArrayList f24771 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final void m14447(String str, String str2, String str3) {
        AbstractC6133.m11546(-3540653297727983283L, -3540525234688118451L, str);
        str2.getClass();
        AbstractC3056.m6668(-3540653254778310323L);
        if (f24771.contains(str) && m14448(str2)) {
            QQNTTroopTool.kickMember(str, str2, true);
            InterfaceC8860 interfaceC8860M14506 = C8861.m14506();
            String groupName = QQNTTroopTool.getGroupName(str);
            AbstractC3056.m6668(-3540423821920325299L);
            groupName.getClass();
            String currentUin = QQEnvTool.getCurrentUin();
            AbstractC3056.m6668(-3540420712364002995L);
            currentUin.getClass();
            String currentAccountNickName = QQEnvTool.getCurrentAccountNickName();
            AbstractC3056.m6668(-3540420647939493555L);
            currentAccountNickName.getClass();
            String memberName = QQNTTroopTool.getMemberName(str, str2);
            AbstractC3056.m6668(-3540653224713539251L);
            memberName.getClass();
            interfaceC8860M14506.m14501(str, groupName, currentUin, currentAccountNickName, str2, memberName, str3).mo11105(new C6957(24));
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final boolean m14448(String str) {
        AbstractC3056.m6668(-3540525234688118451L);
        str.getClass();
        if (str.equals(AbstractC3056.m6668(-3540499731172314803L))) {
            return false;
        }
        return f24772.contains(str);
    }
}
