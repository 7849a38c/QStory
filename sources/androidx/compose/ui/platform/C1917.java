package androidx.compose.ui.platform;

import p205.C7901;

/* JADX INFO: renamed from: androidx.compose.ui.platform.飘花落叶言子苏哲楪世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C1917 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C1917 f5661 = new C1917(0, 0);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final long f5662;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f5663;

    public C1917(long j, long j2) {
        this.f5663 = j;
        this.f5662 = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1917) {
            C1917 c1917 = (C1917) obj;
            return C7901.m13316(this.f5663, c1917.f5663) && this.f5662 == c1917.f5662;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f5662) + (Long.hashCode(this.f5663) * 31);
    }
}
