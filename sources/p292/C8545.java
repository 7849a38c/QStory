package p292;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰苏世.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8545 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final int f23798;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final int f23799;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f23800;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f23801;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f23802;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C8563 f23803;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final int f23804;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final int f23805;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final int f23806;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final int f23807;

    public C8545(C8563 c8563, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.f23803 = c8563;
        this.f23802 = i;
        this.f23801 = i2;
        this.f23800 = i3;
        this.f23799 = i4;
        this.f23798 = i5;
        this.f23805 = i6;
        this.f23804 = i7;
        this.f23806 = i8;
        this.f23807 = i9;
    }

    public final String toString() {
        int i = this.f23801;
        int i2 = this.f23799;
        C8563 c8563 = this.f23803;
        if (c8563 == null) {
            return i + " " + i2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((String) c8563.f23892.get(i));
        if (i2 != -1) {
            sb.append(" extends ");
            sb.append((String) c8563.f23892.get(i2));
        }
        return sb.toString();
    }
}
