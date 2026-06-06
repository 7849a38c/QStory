package p215;

import p104.AbstractC7274;

/* JADX INFO: renamed from: 飘花落叶言楪世兰哲子苏.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7953 extends AbstractC7274 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Throwable f22025;

    public C7953(Throwable th) {
        super(false);
        this.f22025 = th;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7953)) {
            return false;
        }
        C7953 c7953 = (C7953) obj;
        return this.f19381 == c7953.f19381 && this.f22025.equals(c7953.f22025);
    }

    public final int hashCode() {
        return this.f22025.hashCode() + Boolean.hashCode(this.f19381);
    }

    public final String toString() {
        return "Error(endOfPaginationReached=" + this.f19381 + ", error=" + this.f22025 + ")";
    }
}
