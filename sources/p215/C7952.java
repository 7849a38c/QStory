package p215;

import p104.AbstractC7274;

/* JADX INFO: renamed from: 飘花落叶言楪世兰哲子苏.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7952 extends AbstractC7274 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C7952 f22024 = new C7952(false);

    public final boolean equals(Object obj) {
        if (obj instanceof C7952) {
            return this.f19381 == ((C7952) obj).f19381;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f19381);
    }

    public final String toString() {
        return "Loading(endOfPaginationReached=" + this.f19381 + ")";
    }
}
