package p215;

import p104.AbstractC7274;

/* JADX INFO: renamed from: 飘花落叶言楪世兰哲子苏.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7950 extends AbstractC7274 {
    public final boolean equals(Object obj) {
        if (obj instanceof C7950) {
            return this.f19381 == ((C7950) obj).f19381;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f19381);
    }

    public final String toString() {
        return "NotLoading(endOfPaginationReached=" + this.f19381 + ")";
    }
}
