package p367;

import kotlin.jvm.internal.AbstractC4394;
import org.luckypray.dexkit.wrap.InterfaceC5732;

/* JADX INFO: renamed from: 飘花落叶言苏子兰楪世哲.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8946 implements InterfaceC8952 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC5732 f25156;

    public C8946(InterfaceC5732 interfaceC5732) {
        interfaceC5732.getClass();
        this.f25156 = interfaceC5732;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8946) && AbstractC4394.m8917(this.f25156, ((C8946) obj).f25156);
    }

    public final int hashCode() {
        return this.f25156.hashCode();
    }

    public final String toString() {
        return "Value(value=" + this.f25156 + ")";
    }
}
