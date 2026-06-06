package androidx.compose.ui.graphics;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C1590 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f4677;

    public final boolean equals(Object obj) {
        if (obj instanceof C1590) {
            return this.f4677 == ((C1590) obj).f4677;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4677);
    }

    public final String toString() {
        int i = this.f4677;
        return i == 0 ? "Argb8888" : i == 1 ? "Alpha8" : i == 2 ? "Rgb565" : i == 3 ? "F16" : i == 4 ? "Gpu" : "Unknown";
    }
}
