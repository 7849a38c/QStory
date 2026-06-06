package androidx.compose.foundation.lazy.layout;

import androidx.appcompat.app.C0108;
import p176.AbstractC7736;

/* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C0720 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C0108 f2026;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f2027;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f2028;

    public C0720(int i, int i2, C0108 c0108) {
        this.f2028 = i;
        this.f2027 = i2;
        this.f2026 = c0108;
        if (i < 0) {
            AbstractC7736.m13056("startIndex should be >= 0");
        }
        if (i2 > 0) {
            return;
        }
        AbstractC7736.m13056("size should be > 0");
    }
}
