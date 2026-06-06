package p325;

import com.bumptech.glide.AbstractC3056;
import java.util.ArrayList;
import java.util.Iterator;
import p088.AbstractC7172;
import p088.C7148;
import p088.C7153;
import p338.C8806;
import top.suzhelan.qstory.hook.plugin.entity.NewFriendInfo;
import top.yukonga.miuix.kmp.utils.C6048;

/* JADX INFO: renamed from: 飘花落叶言苏世哲兰子楪.飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8753 implements InterfaceC8758 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C8753 f24673 = new C8753();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final String f24672 = AbstractC3056.m6668(-3540549462598635187L);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final String f24671 = AbstractC3056.m6668(-3540549376699289267L);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final String f24670 = AbstractC3056.m6668(-3540549316569747123L);

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final C7148 f24669 = AbstractC3056.m6655(3, null);

    @Override // p325.InterfaceC8758
    public final String getId() {
        return f24672;
    }

    @Override // p325.InterfaceC8758
    public final String getTitle() {
        return f24671;
    }

    @Override // p325.InterfaceC8758
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final Object mo14415(C7148 c7148, AbstractC7172 abstractC7172) {
        C8806.f24793.getClass();
        ArrayList arrayListM14450 = C8806.m14450();
        AbstractC3056.m6668(-3540547847690931891L);
        C8763 c8763 = new C8763();
        AbstractC3056.m6668(-3540533734428397235L);
        Iterator it = arrayListM14450.iterator();
        while (it.hasNext()) {
            c8763.m14434(AbstractC8754.m14431(new C6048((NewFriendInfo) it.next(), 11)));
        }
        return AbstractC3056.m6699(AbstractC8754.m14428(new C7153(c8763.f24691)), abstractC7172, false);
    }

    @Override // p325.InterfaceC8758
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final C7148 mo14416() {
        return f24669;
    }

    @Override // p325.InterfaceC8758
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final String mo14417() {
        return f24670;
    }
}
