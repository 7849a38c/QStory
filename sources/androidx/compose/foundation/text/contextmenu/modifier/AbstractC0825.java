package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.collection.C0242;
import androidx.collection.C0244;
import androidx.compose.foundation.C1067;
import androidx.compose.foundation.text.selection.C0889;
import androidx.compose.foundation.text.selection.C0914;
import androidx.compose.ui.InterfaceC2129;
import androidx.compose.ui.node.AbstractC1785;
import androidx.compose.ui.node.InterfaceC1787;
import p052.InterfaceC6550;
import p052.InterfaceC6554;
import p121.AbstractC7385;
import p121.C7381;
import p121.C7384;
import p179.C7748;

/* JADX INFO: renamed from: androidx.compose.foundation.text.contextmenu.modifier.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0825 {
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final InterfaceC2129 m1633(InterfaceC2129 interfaceC2129, C0824 c0824, InterfaceC6554 interfaceC6554, InterfaceC6554 interfaceC65542, C0914 c0914) {
        return interfaceC2129.mo3856(new C0826(c0824, interfaceC6554, interfaceC65542, c0914));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final InterfaceC2129 m1634(InterfaceC6550 interfaceC6550) {
        return new C0816(interfaceC6550);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C7384 m1635(InterfaceC1787 interfaceC1787) {
        C7381 c7381;
        C7748 c7748 = new C7748();
        AbstractC1785.m3326(interfaceC1787, C0817.f2331, new C1067(new C1067(c7748, 8), 9, new TextContextMenuModifierKt$collectTextContextMenuData$1$1(c7748)));
        C0244 c0244 = new C0244();
        C0244 c02442 = c7748.f21043;
        Object[] objArr = c02442.f1005;
        int i = c02442.f1004;
        int i2 = 0;
        int i3 = 0;
        boolean z = true;
        AbstractC7385 abstractC7385 = null;
        while (true) {
            c7381 = C7381.f20028;
            if (i3 >= i) {
                break;
            }
            AbstractC7385 abstractC73852 = (AbstractC7385) objArr[i3];
            if (!z || abstractC73852 != c7381) {
                if (abstractC73852 == c7381 && abstractC7385 == c7381) {
                    z = false;
                    break;
                    break;
                }
                if (abstractC73852 != c7381) {
                    C0244 c02443 = c7748.f21042;
                    Object[] objArr2 = c02443.f1005;
                    int i4 = c02443.f1004;
                    for (int i5 = 0; i5 < i4; i5++) {
                        if (!((Boolean) ((InterfaceC6554) objArr2[i5]).invoke(abstractC73852)).booleanValue()) {
                            z = false;
                            break;
                        }
                    }
                }
                c0244.m774(abstractC73852);
                z = false;
                abstractC7385 = abstractC73852;
            }
            i3++;
        }
        if (((AbstractC7385) (c0244.m878() ? null : c0244.f1005[c0244.f1004 - 1])) == c7381) {
            c0244.m776(c0244.f1004 - 1);
        }
        C0242 c0242 = c0244.f897;
        if (c0242 == null) {
            c0242 = new C0242(c0244, i2);
            c0244.f897 = c0242;
        }
        return new C7384(c0242);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final InterfaceC2129 m1636(InterfaceC2129 interfaceC2129, C0889 c0889) {
        return interfaceC2129.mo3856(new C0819(c0889));
    }
}
