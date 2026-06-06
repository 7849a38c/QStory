package androidx.compose.ui.graphics;

import p112.C7324;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C1585 extends AbstractC1581 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final C7324 f4671;

    public C1585(C7324 c7324) {
        this.f4671 = c7324;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1585) {
            return this.f4671.equals(((C1585) obj).f4671);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4671.hashCode();
    }

    @Override // androidx.compose.ui.graphics.AbstractC1581
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏 */
    public final C7324 mo2859() {
        return this.f4671;
    }
}
