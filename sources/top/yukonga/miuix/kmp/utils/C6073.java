package top.yukonga.miuix.kmp.utils;

import androidx.compose.ui.AbstractC2128;
import androidx.compose.ui.layout.AbstractC1724;
import androidx.compose.ui.layout.InterfaceC1653;
import androidx.compose.ui.layout.InterfaceC1655;
import androidx.compose.ui.layout.InterfaceC1657;
import androidx.compose.ui.node.AbstractC1785;
import androidx.compose.ui.node.InterfaceC1773;
import androidx.compose.ui.node.InterfaceC1783;
import androidx.compose.ui.platform.AbstractC1902;
import androidx.compose.ui.platform.C1865;
import androidx.compose.ui.platform.InterfaceC1848;
import kotlin.collections.AbstractC4338;
import p205.C7898;
import p205.InterfaceC7891;

/* JADX INFO: renamed from: top.yukonga.miuix.kmp.utils.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6073 extends AbstractC2128 implements InterfaceC1783, InterfaceC1773 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public final C6069 f16623;

    public C6073(C6069 c6069) {
        this.f16623 = c6069;
    }

    /* JADX INFO: renamed from: 飘花落叶言子哲兰世苏楪, reason: contains not printable characters */
    public final void m11377() {
        InterfaceC7891 interfaceC7891 = (InterfaceC7891) AbstractC1785.m3346(this, AbstractC1902.f5587);
        C1865 c1865 = (C1865) ((InterfaceC1848) AbstractC1785.m3346(this, AbstractC1902.f5579));
        float fMo1334 = interfaceC7891.mo1334(C7898.m13313(c1865.m3474()));
        C6069 c6069 = this.f16623;
        c6069.f16602 = fMo1334;
        c6069.f16612 = interfaceC7891.mo1334(C7898.m13312(c1865.m3474()));
    }

    @Override // androidx.compose.ui.AbstractC2128
    /* JADX INFO: renamed from: 飘花落叶言子哲苏世楪兰 */
    public final void mo1125() {
        C6065 c6065;
        C6069 c6069 = this.f16623;
        c6069.f16614 = null;
        c6069.f16609 = null;
        c6069.f16608 = null;
        c6069.f16605 = null;
        c6069.m11373(0.0f);
        c6069.m11372(0.0f);
        c6069.f16604 = 0.0f;
        c6069.f16603 = 0.0f;
        C6072 c6072 = c6069.f16608;
        if (c6072 == null || (c6065 = (C6065) c6072.invoke()) == null || !c6065.m11369()) {
            return;
        }
        c6065.m11368(false);
    }

    @Override // androidx.compose.ui.AbstractC2128
    /* JADX INFO: renamed from: 飘花落叶言子哲苏楪兰世 */
    public final void mo1100() {
        m11377();
        int i = 0;
        C6068 c6068 = new C6068(this, i);
        C6069 c6069 = this.f16623;
        c6069.f16614 = c6068;
        c6069.f16609 = new C6072(this, i);
        c6069.f16608 = new C6072(this, 1);
        c6069.f16605 = new C6072(this, 2);
    }

    @Override // androidx.compose.ui.node.InterfaceC1773
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final InterfaceC1657 mo1101(InterfaceC1653 interfaceC1653, InterfaceC1655 interfaceC1655, long j) {
        interfaceC1655.getClass();
        m11377();
        AbstractC1724 abstractC1724Mo3045 = interfaceC1655.mo3045(j);
        return interfaceC1653.mo1485(abstractC1724Mo3045.f4998, abstractC1724Mo3045.f4996, AbstractC4338.m8781(), new C6060(abstractC1724Mo3045, 1, this));
    }
}
