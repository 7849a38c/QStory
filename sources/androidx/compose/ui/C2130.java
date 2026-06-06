package androidx.compose.ui;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import p052.InterfaceC6550;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: androidx.compose.ui.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2130 implements InterfaceC2129 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final InterfaceC2129 f6292;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final InterfaceC2129 f6293;

    public C2130(InterfaceC2129 interfaceC2129, InterfaceC2129 interfaceC21292) {
        this.f6293 = interfaceC2129;
        this.f6292 = interfaceC21292;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2130)) {
            return false;
        }
        C2130 c2130 = (C2130) obj;
        return this.f6293.equals(c2130.f6293) && AbstractC4394.m8917(this.f6292, c2130.f6292);
    }

    public final int hashCode() {
        return (this.f6292.hashCode() * 31) + this.f6293.hashCode();
    }

    public final String toString() {
        return AbstractC0053.m155(new StringBuilder("["), (String) mo3854("", new InterfaceC6550() { // from class: androidx.compose.ui.CombinedModifier$toString$1
            @Override // p052.InterfaceC6550
            public final String invoke(String str, InterfaceC2124 interfaceC2124) {
                if (str.length() == 0) {
                    return interfaceC2124.toString();
                }
                return str + ", " + interfaceC2124;
            }
        }), ']');
    }

    @Override // androidx.compose.ui.InterfaceC2129
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final Object mo3854(Object obj, InterfaceC6550 interfaceC6550) {
        return this.f6292.mo3854(this.f6293.mo3854(obj, interfaceC6550), interfaceC6550);
    }

    @Override // androidx.compose.ui.InterfaceC2129
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final boolean mo3855(InterfaceC6554 interfaceC6554) {
        return this.f6293.mo3855(interfaceC6554) && this.f6292.mo3855(interfaceC6554);
    }
}
