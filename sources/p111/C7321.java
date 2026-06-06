package p111;

/* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7321 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f19530;

    public final boolean equals(Object obj) {
        if (obj instanceof C7321) {
            return this.f19530 == ((C7321) obj).f19530;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f19530);
    }

    public final String toString() {
        int i = this.f19530;
        return i == 1 ? "Touch" : i == 2 ? "Keyboard" : "Error";
    }
}
