package androidx.window.area;

/* JADX INFO: renamed from: androidx.window.area.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2559 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C2560 f7700;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C2560 f7701;

    public C2559(C2560 c2560, C2560 c25602) {
        this.f7701 = c2560;
        this.f7700 = c25602;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2559)) {
            return false;
        }
        C2559 c2559 = (C2559) obj;
        return this.f7701 == c2559.f7701 && this.f7700 == c2559.f7700;
    }

    public final int hashCode() {
        return this.f7700.hashCode() + (this.f7701.hashCode() * 31);
    }

    public final String toString() {
        return "Operation: " + this.f7701 + ": Status: " + this.f7700;
    }
}
