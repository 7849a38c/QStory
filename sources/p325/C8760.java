package p325;

import com.bumptech.glide.AbstractC3056;
import kotlin.text.AbstractC5143;
import lin.xposed.hook.util.qq.QQEnvTool;
import p088.AbstractC7172;
import p088.C7148;

/* JADX INFO: renamed from: 飘花落叶言苏世哲兰子楪.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8760 implements InterfaceC8758 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C8760 f24684 = new C8760();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final String f24683 = AbstractC3056.m6668(-3540545846236171955L);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final String f24682 = AbstractC3056.m6668(-3540545756041858739L);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final String f24681 = AbstractC3056.m6668(-3540545695912316595L);

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final C7148 f24680 = AbstractC3056.m6655(3, null);

    @Override // p325.InterfaceC8758
    public final String getId() {
        return f24683;
    }

    @Override // p325.InterfaceC8758
    public final String getTitle() {
        return f24682;
    }

    @Override // p325.InterfaceC8758
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final Object mo14415(C7148 c7148, AbstractC7172 abstractC7172) {
        String currentUin = QQEnvTool.getCurrentUin();
        String string = currentUin != null ? AbstractC5143.m10150(currentUin).toString() : null;
        if (string == null) {
            string = AbstractC3056.m6668(-3540498958078201523L);
        }
        String currentAccountNickName = QQEnvTool.getCurrentAccountNickName();
        String string2 = currentAccountNickName != null ? AbstractC5143.m10150(currentAccountNickName).toString() : null;
        if (string2 == null) {
            string2 = AbstractC3056.m6668(-3540498958078201523L);
        }
        boolean z = (AbstractC5143.m10164(string) && AbstractC5143.m10164(string2)) ? false : true;
        AbstractC3056.m6668(-3540547847690931891L);
        C8755 c8755 = new C8755();
        AbstractC3056.m6668(-3540602977891143347L);
        c8755.m14432(string, AbstractC3056.m6668(-3540545893480812211L));
        c8755.m14432(string2, AbstractC3056.m6668(-3540545876300943027L));
        return AbstractC3056.m6699(AbstractC8754.m14428(new C7148(c8755.f24676)), abstractC7172, !z);
    }

    @Override // p325.InterfaceC8758
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final C7148 mo14416() {
        return f24680;
    }

    @Override // p325.InterfaceC8758
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final String mo14417() {
        return f24681;
    }
}
