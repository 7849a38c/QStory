package p367;

import org.luckypray.dexkit.exceptions.NonUniqueResultException;

/* JADX INFO: renamed from: 飘花落叶言苏子兰楪世哲.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8947 implements InterfaceC8952 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final NonUniqueResultException f25157;

    public C8947(NonUniqueResultException nonUniqueResultException) {
        this.f25157 = nonUniqueResultException;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8947) && this.f25157 == ((C8947) obj).f25157;
    }

    public final int hashCode() {
        return this.f25157.hashCode();
    }

    public final String toString() {
        return "NonUnique(exception=" + this.f25157 + ")";
    }
}
