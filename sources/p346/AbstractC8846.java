package p346;

import com.bumptech.glide.AbstractC3056;
import java.util.ArrayList;
import lin.xposed.hook.javaplugin.bean.GroupMemberInfo;
import lin.xposed.hook.util.qq.QQEnvTool;
import p007.AbstractC6133;
import p010.RunnableC6152;
import p391.C9111;
import p392.C9114;
import p392.C9122;

/* JADX INFO: renamed from: 飘花落叶言苏哲子世兰楪.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8846 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final /* synthetic */ int f24953 = 0;

    static {
        AbstractC3056.m6668(-3540417667232190131L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static boolean m14483(Object obj) {
        String str = (String) C9114.m14648(String.class, AbstractC3056.m6668(-3540417598512713395L), obj);
        String strM11557 = AbstractC6133.m11557(-3540417761721470643L, new StringBuilder(), str);
        if (AbstractC8847.m14487(str) && AbstractC8847.f24956.m14641(String.class, strM11557).contains(QQEnvTool.getCurrentUin())) {
            return true;
        }
        int i = C9122.f25498;
        C9122 c9122M14677 = C9122.m14677(obj.getClass());
        c9122M14677.f25499 = AbstractC3056.m6668(-3540417577037876915L);
        c9122M14677.f25501 = Boolean.TYPE;
        return ((Boolean) c9122M14677.m14680(obj, new Object[0])).booleanValue();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static ArrayList m14484(String str) {
        ArrayList arrayList = new ArrayList();
        String str2 = AbstractC3056.m6668(-3540417761721470643L) + str;
        AbstractC8847.m14486(str);
        if (AbstractC8847.m14487(str2)) {
            return AbstractC8847.f24956.m14641(String.class, str2);
        }
        C9111 c9111 = AbstractC8847.f24956;
        c9111.getClass();
        if (c9111.f25480.contains(str2)) {
            new Thread(new RunnableC6152(str, 1));
            return c9111.m14641(String.class, str2);
        }
        for (GroupMemberInfo groupMemberInfo : C8845.m14476(str)) {
            if (groupMemberInfo.IsAdmin) {
                arrayList.add(groupMemberInfo.UserUin);
            }
        }
        AbstractC8847.m14485(str, arrayList);
        return arrayList;
    }
}
